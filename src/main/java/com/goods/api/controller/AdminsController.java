package com.goods.api.controller;

import com.goods.api.common.BaseController;
import com.goods.api.common.ReturnMsg;
import com.goods.api.dto.AdminsDTO;
import com.goods.api.service.AdminsService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
* @description: 管理员管理对外接口层
* @author: smart_front
* @create: 2023.03.15 10:22:28
*/
@RestController
@RequestMapping("/admins")
public class AdminsController extends BaseController<AdminsService, AdminsDTO> {


    @Override
    @Resource(name = "adminsService")
    protected void setBaseService(AdminsService adminsService) {
        this.baseService = adminsService;
    }

    /**
    * 默认分页查询
    * @param adminsDTO
    * @return
    */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody AdminsDTO adminsDTO) {
        return ReturnMsg.ok(baseService.basePage(adminsDTO));
    }

}

