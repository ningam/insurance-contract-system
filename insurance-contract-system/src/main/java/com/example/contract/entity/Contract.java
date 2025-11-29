package com.example.contract.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;
import java.util.Date;

@Entity
@Table(name = "contracts")
public class Contract {
    //表示ID为主键
    @Id
    //主键的生成策略为数据库自增
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    //校验字段不能为空，
    @NotBlank(message = "{contract.name.required}")
    //将customerName映射到表的name
    @Column(name = "name")
    private String contractName;

    //校验字段不能为空
    @NotBlank(message = "{contract.type.required}")
    //将contractType映射到表的type
    @Column(name = "type")
    private String contractType;

    //校验字段不能为空
    @NotNull(message = "{contract.startDate.required}")
    //将contractStarDate映射到表的starDate
    @Column(name = "starDate")
    //约束时间格式
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate contractStarDate;

    //校验字段不能为空
    @NotNull(message = "{contract.endDate.required}")
    //将contractEndDate映射到表的endDate
    @Column(name = "endDate")
    //约束时间格式
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate contractEndDate;


    //各个字段的Getter与Setter方法
    public Integer getId(){
        return id;
    }
    public void setId(Integer id){
        this.id = id;
    }
    public String getContractName(){
        return contractName;
    }
    public void setContractName(String contractName){
        this.contractName = contractName;
    }
    public String getContractType(){
        return contractType;
    }
    public void setContractType(String contractType){
        this.contractType  = contractType;
    }
    public LocalDate getContractStarDate(){
        return contractStarDate;
    }
    public void setContractStarDate(LocalDate contractStarDate){
        this.contractStarDate = contractStarDate;
    }
    public LocalDate getContractEndDate(){
        return contractEndDate;
    }
    public void setContractEndDate(LocalDate contractEndDate){
        this.contractEndDate = contractEndDate;
    }

}
