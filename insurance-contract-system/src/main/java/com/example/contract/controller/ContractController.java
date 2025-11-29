package com.example.contract.controller;

import com.example.contract.entity.Contract;
import com.example.contract.service.ContractService;
import jakarta.validation.Valid;
import org.hibernate.boot.jaxb.spi.Binding;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
public class ContractController {
    @Autowired
    private ContractService contractService;

    @GetMapping("/contracts")
    public String listContracts(@RequestParam(required = false)String type,//从URL获取筛选条件，可为Null
                                @RequestParam(defaultValue = "0")int page,//从URL获取页码，默认为0，/contracts?page=0 显示第一页
                                Model model){
        //1.首先处理type，避免NPE. 如果type为null,就用空字符串代替。
        String normalizedType = (type == null) ? "" : type.trim();

        //2.设置每页显示5条数据
        int pageSize = 5;

        //3.构造分页参数:第几页，每页数量，按ID升序排序
        Pageable pageable = PageRequest.of(page,pageSize, Sort.by("id").ascending());
                
        //4.用于接收分页结果的Page对象
        Page<Contract> contractPage;

        //5.判断是否有筛选条件
        if(normalizedType.isEmpty()){
            //没有筛选条件->查询全部数据
            contractPage = contractService.getAllContracts(pageable);
        } else {
            //如有筛选条件->按契约种类分页查询
            contractPage = contractService.getContractsByType(type,pageable);
        }

        //6.视图需要的内容
        //6.1 当前页需要显示的契约列表,contractPage.getContent()就为当前页数据，本质为List<Contract>
        model.addAttribute("contract", contractPage.getContent());
        //6.2 整个分页对象（给分页导航用，可以取总页数，是否有下一页等）
        model.addAttribute("contractPage",contractPage);
        //6.3 记录当前选中的筛选条件，用于下拉框回显
        model.addAttribute("selectedType",normalizedType.isEmpty() ? null:normalizedType);
        //6.4 记录当前是第几页,从地址栏中获得，是为了把当前页码传给前端 Thymeleaf 页面，让分页导航知道“现在是哪一页”
        model.addAttribute("currentPage",page);
        //6.5 一共有多少页（给分页按钮循环用）
        model.addAttribute("totalPages",contractPage.getTotalPages());

        //7.返回契约一览画面
        return "contract_list";
    }

    //显示详细页面，监听路径格式为 /contracts/id 的请求，例如 /contracts/3
    @GetMapping("/contracts/{id}")
    //@PathVariable 表示从路径中提取 id 作为参数使用，Model 是 Thymeleaf 使用的数据容器
    public String viewContractDetail(@PathVariable Integer id,
                                     @RequestParam(defaultValue = "0")int page,//从URL获取页码，默认为0，
                                     @RequestParam(required = false)String type,
                                     Model model){
        //根据地址栏的ID检索锲约
        Contract contract = contractService.getContractById(id);
        //检索出的锲约保存到model中
        model.addAttribute("contract",contract);
        //保存选择状态,type保存到model中
        model.addAttribute("selectedType",type);
        //保存当前页码，page保存到model中
        model.addAttribute("currentPage",page);
        return "contract_detail";
    }
    //显示契约新增画面
    @GetMapping("/contracts/create")
    public String showCreateForm(Model model){
        //准备一个空的Contract对象，供表单绑定使用
        model.addAttribute("contract",new Contract());
        return "contract_form";
    }
    //接受表单提交请求，契约新增画面保存数据
    @PostMapping("/contracts/create")
    public String createContract(@Valid @ModelAttribute Contract contract,
                                 BindingResult result){
        //验证开始日是否小于等于结束日，如果验证失败，仍然返回表单页面
        if(contract.getContractStarDate() != null && contract.getContractEndDate() !=null){
            if (contract.getContractStarDate().isAfter(contract.getContractEndDate())){
                result.rejectValue("contractStarDate",
                        "contract.start.afterEndDate");//国际化提示信息，指向properties文件
            }
        }
        if(result.hasErrors()){//验证是否为空，如果验证失败,仍然返回表单页面
            return "contract_form";
        }
        contractService.saveContract(contract);
        return "redirect:/contracts";
    }

    //显示契约修改画面
    @GetMapping("/contracts/{id}/edit")
    public String showEditForm(@PathVariable("id")Integer id,
                               @RequestParam(required = false)String type,
                               Model model){
        //根据ID检索契约资料
        Contract contract =contractService.getContractById(id);
        //检索出的数据保存到model
        model.addAttribute("contract",contract);
        //保存选择状态
        model.addAttribute("selectedType",type);
        //跳转到编辑页面(该页面与contract_form.html复用)
        return "contract_form";
    }
    //修改契约后保存操作
    @PostMapping("/contracts/{id}/edit")
    public String updateContract(@PathVariable("id")Integer id,
                                 @RequestParam(required = false)String type,
                                 @Valid @ModelAttribute Contract contract,
                                 BindingResult result,
                                 Model model){
        //验证开始日是否小于等于结束日，如果验证失败，仍然返回表单页面
        if(contract.getContractStarDate()!=null && contract.getContractEndDate()!=null){
            if(contract.getContractStarDate().isAfter(contract.getContractEndDate())){
                result.rejectValue("contractStarDate",
                        "contract.start.afterEndDate");//国际化提示信息，指向properties文件
            }
        }
        if(result.hasErrors()){//如果验证失败,仍然返回表单页面
            return "contract_form";
        }
        //存入ID，确保时修改而不是新增
        contract.setId(id);
        //调用contractService中的存储契约方法
        contractService.saveContract(contract);
        //保存选择状态
        model.addAttribute("selectedType",type);
        //重定向一览画面
        return "redirect:/contracts";
    }
    //删除契约
    @PostMapping("/contracts/{id}/delete")
    public String deleteContract(@PathVariable("id")Integer id){
        contractService.deleteContract(id);
        return "redirect:/contracts";
    }
}
