    package com.example.contract.repository;


    import com.example.contract.entity.Contract;
    import jakarta.validation.constraints.NotBlank;
    import org.springframework.data.jpa.repository.JpaRepository;
    import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
    import org.springframework.stereotype.Repository;
    import org.springframework.data.domain.Page;
    import org.springframework.data.domain.Pageable;

    import java.time.LocalDate;
    import java.util.List;
    @Repository // 标记这个接口是 Spring 的 Repository 层（相当于“数据库操作员”）
    public interface ContractRepository extends JpaRepository<Contract,Integer>,//JpaRepository只用于findByxxx
            JpaSpecificationExecutor<Contract> {//JpaSpecificationExecutor能用Specification

        //根据保险种类查询,该方法用于不分页需求时时（可保留）
        List<Contract> findByContractType(String contractType);

        //根据保险种类查询,当前可分页用，指定返回Page类型用于分页。
        // Page类型包含：当前页数据、总条数、总页数、是否有上一页下一页
        Page<Contract> findByContractType( String contractType, Pageable pageable);
    }
