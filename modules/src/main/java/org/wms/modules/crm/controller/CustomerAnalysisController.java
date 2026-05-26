package org.wms.modules.crm.controller;


import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import org.wms.common.utils.PageDTO;
import org.wms.modules.crm.domain.po.CustomerAnalysis;
import org.wms.modules.crm.domain.query.CustomerAnalysisQuery;
import org.wms.modules.crm.service.ICustomerAnalysisService;

import javax.validation.Valid;
import java.time.LocalDateTime;

/**
 * <p>
 * 客户分析统计表 前端控制器
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@RestController
@RequestMapping("/customer-analysis")
@Api(tags = "客户分析统计管理")
@RequiredArgsConstructor
public class CustomerAnalysisController {

    private final ICustomerAnalysisService customerAnalysisService;

    @ApiOperation("新增分析记录")
    @PostMapping("/add")
    public void addCustomerAnalysis(@Valid @RequestBody CustomerAnalysis customerAnalysis) {
        customerAnalysis.setCreatedTime(LocalDateTime.now());
        customerAnalysisService.save(customerAnalysis);
    }

    @ApiOperation("删除分析记录")
    @DeleteMapping("/{id}")
    public void removeCustomerAnalysisById(@PathVariable Long id) {
        customerAnalysisService.removeById(id);
    }

    @ApiOperation("修改分析记录")
    @PutMapping("/update")
    public void updateCustomerAnalysis(@RequestBody CustomerAnalysis customerAnalysis) {
        customerAnalysis.setCreatedTime(LocalDateTime.now());
        customerAnalysisService.updateById(customerAnalysis);
    }

    @ApiOperation("查询用户所有分析记录")
    @GetMapping("/{id}")
    public CustomerAnalysis getCustomerAnalysis(@PathVariable Long id) {
        return customerAnalysisService.getById(id);
    }

    @ApiOperation("分页查询分析记录")
    @GetMapping("/list")
    public PageDTO<CustomerAnalysis> pageQueryCustomerAnalysis(CustomerAnalysisQuery query) {
        return customerAnalysisService.pageQueryCustomerAnalysis(query);
    }

    @ApiOperation("根据客户ID查询最近一次分析记录")
    @GetMapping("/customer/{customerId}")
    public CustomerAnalysis getByCustomerId(@PathVariable Long customerId) {
        return customerAnalysisService.getByCustomerId(customerId);
    }

    @ApiOperation("查询高流失风险客户")
    @GetMapping("/high-churn-risk")
    public PageDTO<CustomerAnalysis> getHighChurnRisk(@RequestParam(defaultValue = "1") Integer pageNum,
                                                      @RequestParam(defaultValue = "10") Integer pageSize) {
        return customerAnalysisService.getByChurnRisk("HIGH", pageNum, pageSize);
    }

    @ApiOperation("查询高价值客户（RFM评分高）")
    @GetMapping("/high-value")
    public PageDTO<CustomerAnalysis> getHighValueCustomers(@RequestParam(defaultValue = "1") Integer pageNum,
                                                           @RequestParam(defaultValue = "10") Integer pageSize) {
        return customerAnalysisService.getHighValueCustomers(pageNum, pageSize);
    }
}