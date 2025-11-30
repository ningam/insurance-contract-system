package com.example.contract.service;

import com.example.contract.entity.Contract;
import com.example.contract.repository.ContractRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContractServiceImpl implements ContractService{

    @Autowired
    private ContractRepository contractRepository;

    @Override
    public Page<Contract> getAllContracts(Pageable pageable){
        return contractRepository.findAll(pageable);
    }

    @Override
    public Page<Contract> getContractsByType(String selectedType, Pageable pageable){
        if(selectedType==null || selectedType.trim().isEmpty()){
            return contractRepository.findAll(pageable);
        }
        return contractRepository.findByContractType(selectedType, pageable);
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
