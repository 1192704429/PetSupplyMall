package com.goods.api.controller;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.lang.UUID;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.goods.api.common.BaseController;
import com.goods.api.common.ReturnMsg;
import com.goods.api.dto.EchartsDTO;
import com.goods.api.dto.GoodsDTO;
import com.goods.api.dto.OrderDetailDTO;
import com.goods.api.dto.OrdersDTO;
import com.goods.api.entity.Goods;
import com.goods.api.service.GoodsService;
import com.goods.api.service.OrderDetailService;
import com.goods.api.service.OrdersService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

import org.springframework.beans.factory.annotation.Autowired;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @description: 订单管理对外接口层
 * @author: smart_front
 * @create: 2023.03.15 10:22:28
 */
@RestController
@RequestMapping("/orders")
public class OrdersController extends BaseController<OrdersService, OrdersDTO> {

    @Autowired
    private OrderDetailService orderDetailService;

    @Autowired
    private GoodsService goodsService;

    @Override
    @Resource(name = "ordersService")
    protected void setBaseService(OrdersService ordersService) {
        this.baseService = ordersService;
    }

    /**
     * 默认分页查询
     *
     * @param ordersDTO
     * @return
     */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody OrdersDTO ordersDTO) {
        Page<OrdersDTO> ordersDTOPage = baseService.basePage(ordersDTO);
        List<OrdersDTO> pageRecords = ordersDTOPage.getRecords();
        if(CollectionUtil.isNotEmpty(pageRecords)) {
            for (OrdersDTO pageRecord : pageRecords) {
                OrderDetailDTO orderDetailDTO = new OrderDetailDTO();
                orderDetailDTO.setOrderId(pageRecord.getId());
                pageRecord.setDetails( orderDetailService.findList(orderDetailDTO));
            }
        }
        return ReturnMsg.ok(ordersDTOPage);
    }

    @GetMapping("/echarts/{day}")
    public ReturnMsg echarts(@PathVariable Integer day) {
        // 最近几天营业额
        List<EchartsDTO> totalMoney = this.baseService.getOrderTotalDay(day);
        // 不同分类下面的产品数量
        List<EchartsDTO> typeCount = this.baseService.typeCount();
        // 不同分类的营业额
        List<EchartsDTO> typeMoney = this.baseService.typeMoney();
        HashMap<String, Object> map = new HashMap<>();
        map.put("totalMoney", totalMoney);
        map.put("typeCount", typeCount);
        map.put("typeMoney", typeMoney);
        return ReturnMsg.ok(map);
    }

    @Override
    protected void beforeSave(OrdersDTO entity) throws Exception {
        entity.setOrderNo(UUID.randomUUID().toString().substring(0, 16));
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }

    @Override
    protected void beforeUpdate(OrdersDTO entity) throws Exception {
        if(entity.getStatus() == 2) {
            OrderDetailDTO orderDetailDTO = new OrderDetailDTO();
            orderDetailDTO.setOrderId(entity.getId());
            List<OrderDetailDTO> list = orderDetailService.findList(orderDetailDTO);
            // 修改宠物为下架状态
            List<GoodsDTO> collect = list.stream().map(item -> {
                GoodsDTO goodsDTO = new GoodsDTO();
                goodsDTO.setId(item.getGoodId());
                goodsDTO.setBanner(0);
                return goodsDTO;
            }).collect(Collectors.toList());
            goodsService.updateBatchById(collect);
        }
        super.beforeUpdate(entity);
    }

    @GetMapping("/get/order/userId/{userId}")
    public ReturnMsg getOrderByUserId(@PathVariable("userId") Long userId) {
        return ReturnMsg.ok(baseService.getOrderByUserId(userId));
    }

    @Override
    protected void beforeRemoveById(Long id) throws Exception {
        LambdaQueryWrapper<OrderDetailDTO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(OrderDetailDTO::getOrderId, id);
        orderDetailService.remove(queryWrapper);
        super.beforeRemoveById(id);
    }

}

