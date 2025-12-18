package com.example.contract.service;


import com.example.contract.entity.Contract;
import com.example.contract.repository.ContractRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


import java.time.LocalDate;
import java.util.List;

public interface ContractService{
    //---------无分页时可用,目前废除----------------
    // 取得所有契約資料
    //List<Contract> getAllConstracts();
    //根據保險種類篩選契約資料
    //List<Contract> getContractsByType(String contractType);
    //------------------------------------------


    //---------分页用------------------
    Page<Contract> getAllContracts(Pageable pageable);
    //分页 + 筛选条件：按契约种类
    //Page<Contract> getContractsByType(String selectedType,Pageable pageable);
    //多条件+分页查询
    Page<Contract> searchContracts(String type,
                                   String name,
                                   LocalDate startForm,
                                   LocalDate endTo,
                                   Pageable pageable);


    //根據契約 ID 查詢單一契約資料（用於詳細畫面）
    Contract  getContractById(Integer id);
    //新增加契约数据
    void saveContract(Contract contract);
    //删除一条契约
    void deleteContract (Integer id);
}