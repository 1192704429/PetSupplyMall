package com.goods.api.controller;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.goods.api.common.BaseController;
import com.goods.api.common.ReturnMsg;
import com.goods.api.dto.CommentDTO;
import com.goods.api.dto.GoodsDTO;
import com.goods.api.service.CommentService;
import com.goods.api.service.GoodsService;
import com.goods.api.common.BaseSelectEntity;
import com.goods.api.dto.TypeDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

import com.goods.api.service.TypeService;

import javax.annotation.Resource;

import org.springframework.beans.factory.annotation.Autowired;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @description: 宠物信息管理对外接口层
 * @author: smart_front
 * @create: 2023.03.15 10:22:28
 */
@RestController
@RequestMapping("/goods")
public class GoodsController extends BaseController<GoodsService, GoodsDTO> {

    @Autowired
    private TypeService typeService;

    @Autowired
    private CommentService commentService;


    @Value("${smart.logo}")
    private String logo;

    @Value("${smart.name}")
    private String name;

    @Value("${smart.tel}")
    private String tel;

    Map<String, String> aboutMap = new HashMap<>();


    @Override
    @Resource(name = "goodsService")
    protected void setBaseService(GoodsService goodsService) {
        this.baseService = goodsService;
    }

    /**
     * 默认分页查询
     *
     * @param goodsDTO
     * @return
     */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody GoodsDTO goodsDTO) {
        return ReturnMsg.ok(baseService.basePage(goodsDTO));
    }

    @GetMapping("/all/type")
    public ReturnMsg allType() {
        List<BaseSelectEntity> list = new ArrayList<>();
        List<TypeDTO> dtos = typeService.list();
        for (TypeDTO dto : dtos) {
            BaseSelectEntity baseSelectEntity = new BaseSelectEntity();
            baseSelectEntity.setKey(dto.getId());
            baseSelectEntity.setValue(dto.getTypeName());
            list.add(baseSelectEntity);
        }
        return ReturnMsg.ok(list);
    }


    @GetMapping("/detail/{id}")
    public ReturnMsg getDetail(@PathVariable Long id) {
        CommentDTO dto = new CommentDTO();
        dto.setGoodsId(id);
        List<CommentDTO> list = commentService.findList(dto);
        return ReturnMsg.ok(list);
    }

    @Override
    protected ReturnMsg afterGetById(GoodsDTO entity) throws Exception {
        if (entity != null) {
            Long typeId = entity.getTypeId();
            TypeDTO serviceById = typeService.getById(typeId);
            if (serviceById != null) entity.setTypeName(serviceById.getTypeName());
        }
        return super.afterGetById(entity);
    }

    @GetMapping("/banner")
    public ReturnMsg getBanner() {
        LambdaQueryWrapper<GoodsDTO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(GoodsDTO::getBanner, 0);
        return ReturnMsg.ok(baseService.list(queryWrapper));
    }

    @GetMapping("/index")
    public ReturnMsg getIndexData() {
        LambdaQueryWrapper<GoodsDTO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(GoodsDTO::getIsIndex, 0);
        List<GoodsDTO> list1 = baseService.list(queryWrapper);
        Map<String, List<GoodsDTO>> map = new HashMap<>();
        map.put("list1",list1);

        LambdaQueryWrapper<GoodsDTO> queryWrapper1 = new LambdaQueryWrapper<>();
        queryWrapper1.orderByDesc(GoodsDTO::getId).last("limit 5");

        List<GoodsDTO> list2 = baseService.list(queryWrapper1);

        map.put("list2",list2);
        return ReturnMsg.ok(map);
    }


    @GetMapping("/getAbout")
    public ReturnMsg getAbout() {
        if (StrUtil.isEmpty(aboutMap.get("logo"))) {
            Map<String, String> hashMap = new HashMap<>();
            hashMap.put("logo", logo);
            hashMap.put("name", name);
            hashMap.put("tel", tel);
            return ReturnMsg.ok(hashMap);
        } else {
            return ReturnMsg.ok(aboutMap);
        }


    }

    @PostMapping("/saveAbout")
    public ReturnMsg page(@RequestBody Map<String, String> hashMap) {
        aboutMap = hashMap;
        return ReturnMsg.ok();
    }

}

