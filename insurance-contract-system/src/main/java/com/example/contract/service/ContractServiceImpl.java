package com.example.contract.service;

import com.example.contract.entity.Contract;
import com.example.contract.repository.ContractRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import jakarta.persistence.criteria.Predicate;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class ContractServiceImpl implements ContractService{

    @Autowired
    private ContractRepository contractRepository;

    @Override
    public Page<Contract> getAllContracts(Pageable pageable){
        return contractRepository.findAll(pageable);
    }

    /**
    @Override
    public Page<Contract> getContractsByType(String selectedType, Pageable pageable){
        if(selectedType==null || selectedType.trim().isEmpty()){
            return contractRepository.findAll(pageable);
        }
        return contractRepository.findByContractType(selectedType, pageable);
    }
    **/


    @Override
    public Page<Contract> searchContracts(String type,
                                          String name,
                                          LocalDate startForm,
                                          LocalDate endTo,
                                          Pageable pageable){
        //使用Specification构建动态查询
        Specification<Contract> spec = (root,query,cb) ->{
            //predicate 用来存放所有where条件
            List<Predicate> predicates = new ArrayList<>();
            //=====条件1：契约种类
            if(type != null && !type.isBlank()){
                // 相当于 where contractType = ?
                predicates.add(cb.equal(root.get("contractType"),type));
            }
            //=====条件2：契约者名（部分一致）
            if(name != null && !name.isBlank()){
                predicates.add(cb.like(root.get("contractName"),"%" + name + "%"));
            }
            //=====条件3：契约开始日(检索开始日期之后的数据contract_star_date >= startForm)
            if(startForm != null){
                predicates.add(cb.greaterThanOrEqualTo(root.get("contractStarDate"),startForm));
            }
            //=====条件4：契约结束日(检索终了日期之前的数据)
            if(endTo != null){
                predicates.add(cb.lessThanOrEqualTo(root.get("contractEndDate"),endTo));
            }
            //将所有条件用AND连接
            return cb.and(predicates.toArray(new Predicate[0]));
        };
        //执行分页查询
        return contractRepository.findAll(spec,pageable);
    }


    @Override
    public Contract getContractById(Integer id) {
        // 根據主鍵 ID 查找契約資料，若不存在則回傳 null
        return contractRepository.findById(id).orElse(null);
    }
    @Override //呼出Repository中的save方法
    public  void saveContract(Contract contract){
        contractRepository.save(contract);
    }
    @Override
    public void deleteContract(Integer id){
        contractRepository.deleteById(id);
    }
}
