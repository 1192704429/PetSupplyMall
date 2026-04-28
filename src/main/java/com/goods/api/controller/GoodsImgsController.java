package com.goods.api.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.goods.api.common.BaseController;
import com.goods.api.common.ReturnMsg;
import com.goods.api.dto.GoodsImgsDTO;
import com.goods.api.service.GoodsImgsService;
import com.goods.api.common.BaseSelectEntity;
import com.goods.api.dto.GoodsDTO;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

import com.goods.api.service.GoodsService;

import javax.annotation.Resource;

import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

/**
 * @description: 宠物图片管理对外接口层
 * @author: smart_front
 * @create: 2023.03.15 10:22:28
 */
@RestController
@RequestMapping("/goodsImgs")
public class GoodsImgsController extends BaseController<GoodsImgsService, GoodsImgsDTO> {

    @Autowired
    private GoodsService goodsService;

    @Override
    @Resource(name = "goodsImgsService")
    protected void setBaseService(GoodsImgsService goodsImgsService) {
        this.baseService = goodsImgsService;
    }

    /**
     * 默认分页查询
     *
     * @param goodsImgsDTO
     * @return
     */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody GoodsImgsDTO goodsImgsDTO) {
        return ReturnMsg.ok(baseService.basePage(goodsImgsDTO));
    }

    @GetMapping("/all/goods")
    public ReturnMsg allGoods() {
        List<BaseSelectEntity> list = new ArrayList<>();
        List<GoodsDTO> dtos = goodsService.list();
        for (GoodsDTO dto : dtos) {
            BaseSelectEntity baseSelectEntity = new BaseSelectEntity();
            baseSelectEntity.setKey(dto.getId());
            baseSelectEntity.setValue(dto.getName());
            list.add(baseSelectEntity);
        }
        return ReturnMsg.ok(list);
    }

    @GetMapping("/get/all/{goodsId}")
    public ReturnMsg allImg(@PathVariable Long goodsId) {
        LambdaQueryWrapper<GoodsImgsDTO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(GoodsImgsDTO::getGoodId, goodsId);
        return ReturnMsg.ok(this.baseService.list(queryWrapper));
    }

}

