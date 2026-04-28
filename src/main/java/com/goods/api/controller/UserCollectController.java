package com.goods.api.controller;

import com.goods.api.common.BaseController;
import com.goods.api.common.ReturnMsg;
import com.goods.api.dto.UserCollectDTO;
import com.goods.api.service.UserCollectService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

import java.util.Date;

/**
 * @description: 用户收藏表对外接口层
 * @author: smart_front
 * @create: 2023.03.16 20:20:42
 */
@RestController
@RequestMapping("/userCollect")
public class UserCollectController extends BaseController<UserCollectService, UserCollectDTO> {


    @Override
    @Resource(name = "userCollectService")
    protected void setBaseService(UserCollectService userCollectService) {
        this.baseService = userCollectService;
    }

    /**
     * 默认分页查询
     *
     * @param userCollectDTO
     * @return
     */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody UserCollectDTO userCollectDTO) {
        return ReturnMsg.ok(baseService.basePage(userCollectDTO));
    }

    /**
     * 根据XML中的sql语句进行查询
     *
     * @param userCollectDTO
     * @return
     */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody UserCollectDTO userCollectDTO) {
        return ReturnMsg.ok(baseService.findList(userCollectDTO));
    }

    @Override
    protected void beforeSave(UserCollectDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }
}

