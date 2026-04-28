package com.goods.api.controller;

import com.goods.api.common.BaseController;
import com.goods.api.common.ReturnMsg;
import com.goods.api.dto.TypeDTO;
import com.goods.api.service.TypeService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.Date;

/**
* @description: 宠物分类对外接口层
* @author: smart_front
* @create: 2023.03.15 10:22:28
*/
@RestController
@RequestMapping("/type")
public class TypeController extends BaseController<TypeService, TypeDTO> {


    @Override
    @Resource(name = "typeService")
    protected void setBaseService(TypeService typeService) {
        this.baseService = typeService;
    }

    /**
    * 默认分页查询
    * @param typeDTO
    * @return
    */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody TypeDTO typeDTO) {
        return ReturnMsg.ok(baseService.basePage(typeDTO));
    }


    @Override
    protected void beforeSave(TypeDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }
}

