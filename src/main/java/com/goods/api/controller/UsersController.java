package com.goods.api.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.goods.api.common.BaseController;
import com.goods.api.common.ReturnMsg;
import com.goods.api.dto.UsersDTO;
import com.goods.api.service.UsersService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

import java.util.Date;
import java.util.List;
import java.util.UUID;

import cn.hutool.core.collection.CollectionUtil;

/**
 * @description: 用户管理对外接口层
 * @author: smart_front
 * @create: 2023.03.15 10:22:28
 */
@RestController
@RequestMapping("/users")
public class UsersController extends BaseController<UsersService, UsersDTO> {


    @Override
    @Resource(name = "usersService")
    protected void setBaseService(UsersService usersService) {
        this.baseService = usersService;
    }

    /**
     * 默认分页查询
     *
     * @param usersDTO
     * @return
     */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody UsersDTO usersDTO) {
        return ReturnMsg.ok(baseService.basePage(usersDTO));
    }

    @Override
    protected void beforeSave(UsersDTO entity) throws Exception {
        LambdaQueryWrapper<UsersDTO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(UsersDTO::getUserName, entity.getUserName());
        List<UsersDTO> usersDTOS = this.baseService.list(queryWrapper);
        if (CollectionUtil.isNotEmpty(usersDTOS)) throw new Exception("该用户名已经注册!");
        entity.setCreateTime(new Date());
        entity.setNickName(UUID.randomUUID().toString().substring(0, 8));
        entity.setHeadImg("https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2022-05-09/f2623747-22cd-4faa-8c37-bf53f88fe34d_2.png");
        super.beforeSave(entity);
    }


    @PostMapping("/login")
    public ReturnMsg login(@RequestBody UsersDTO usersDTO) throws Exception {
        LambdaQueryWrapper<UsersDTO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(UsersDTO::getUserName, usersDTO.getUserName()).eq(UsersDTO::getPassWord, usersDTO.getPassWord()).last("limit 1");
        UsersDTO baseServiceOne = this.baseService.getOne(queryWrapper);
        if (baseServiceOne == null) throw new Exception("账号或者密码有误!");
        baseServiceOne.setPassWord("");
        return ReturnMsg.ok(baseServiceOne);
    }

}

