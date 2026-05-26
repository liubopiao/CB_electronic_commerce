package org.wms.modules.crm.controller;


import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import org.wms.common.utils.PageDTO;
import org.wms.modules.crm.domain.po.ContactRecord;
import org.wms.modules.crm.domain.query.ContactRecordQuery;
import org.wms.modules.crm.service.IContactRecordService;

import javax.validation.Valid;
import java.time.LocalDateTime;

/**
 * <p>
 * 客户联系记录表 前端控制器
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
/**
 * 客户联系记录控制器
 */
@RestController
@RequestMapping("/contact-record")
@Api(tags = "客户联系记录管理")
@RequiredArgsConstructor
public class ContactRecordController {

    private final IContactRecordService contactRecordService;

    @ApiOperation("新增联系记录")
    @PostMapping("/add")
    public void addContactRecord(@Valid @RequestBody ContactRecord contactRecord) {
        contactRecord.setCreatedTime(LocalDateTime.now());
        contactRecordService.save(contactRecord);
    }

    @ApiOperation("删除联系记录")
    @DeleteMapping("/{id}")
    public void removeContactRecordById(@PathVariable Long id) {
        contactRecordService.removeById(id);
    }

    @ApiOperation("修改联系记录")
    @PutMapping("/update")
    public void updateContactRecord(@RequestBody ContactRecord contactRecord) {
        contactRecord.setCreatedTime(LocalDateTime.now());
        contactRecordService.updateById(contactRecord);
    }

    @ApiOperation("查询联系记录详情")
    @GetMapping("/{id}")
    public ContactRecord getContactRecord(@PathVariable Long id) {
        return contactRecordService.getById(id);
    }

    @ApiOperation("分页查询联系记录")
    @GetMapping("/list")
    public PageDTO<ContactRecord> pageQueryContactRecord(ContactRecordQuery query) {
        return contactRecordService.pageQueryContactRecord(query);
    }

    @ApiOperation("根据客户ID查询联系记录")
    @GetMapping("/customer/{customerId}")
    public PageDTO<ContactRecord> getByCustomerId(@PathVariable Long customerId,
                                                  @RequestParam(defaultValue = "1") Integer pageNum,
                                                  @RequestParam(defaultValue = "10") Integer pageSize) {
        return contactRecordService.getByCustomerId(customerId, pageNum, pageSize);
    }

    @ApiOperation("查询待跟进的联系记录")
    @GetMapping("/pending-followup")
    public PageDTO<ContactRecord> getPendingFollowUp(@RequestParam(defaultValue = "1") Integer pageNum,
                                                     @RequestParam(defaultValue = "10") Integer pageSize) {
        return contactRecordService.getPendingFollowUp(pageNum, pageSize);
    }

    @ApiOperation("完成跟进")
    @PutMapping("/complete-followup/{id}")
    public void completeFollowUp(@PathVariable Long id) {
        contactRecordService.completeFollowUp(id);
    }
}
