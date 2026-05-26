package org.wms.modules.crm.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import org.wms.common.utils.PageDTO;
import org.wms.modules.crm.domain.po.Customer;
import org.wms.modules.crm.domain.query.CustomerQuery;
import org.wms.modules.crm.service.ICustomerService;

/**
 * <p>
 * 客户表 前端控制器
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor
public class CustomerController {
    public final ICustomerService iCustomerService;
    @PostMapping("/add")
    public void addCustomer(@RequestBody Customer customer){
        iCustomerService.save(customer);
    }

    @DeleteMapping("{id}")
    public void removeCustomerById(@PathVariable Long id){
        iCustomerService.removeById(id);
    }
    @PutMapping("")
    public void updateCustomer(@RequestBody Customer customer){
        iCustomerService.updateById(customer);
    }
    @GetMapping("{id}")
    public Customer getCustomer(@PathVariable Long id){
        return iCustomerService.getById(id);
    }
    @GetMapping("/list")
    public PageDTO<Customer> pageQueryCustomer(CustomerQuery customerQuery){
        return iCustomerService.pageQueryCustomer(customerQuery);
    }
}
