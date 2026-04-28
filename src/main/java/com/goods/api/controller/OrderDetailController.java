package com.goods.api.controller;

import com.goods.api.common.BaseController;
import com.goods.api.common.ReturnMsg;
import com.goods.api.dto.OrderDetailDTO;
import com.goods.api.service.OrderDetailService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

import java.util.Date;

/**
 * @description: 订单详情对外接口层
 * @author: smart_front
 * @create: 2023.03.15 10:22:28
 */
@RestController
@RequestMapping("/orderDetail")
public class OrderDetailController extends BaseController<OrderDetailService, OrderDetailDTO> {


    @Override
    @Resource(name = "orderDetailService")
    protected void setBaseService(OrderDetailService orderDetailService) {
        this.baseService = orderDetailService;
    }

    /**
     * 默认分页查询
     *
     * @param orderDetailDTO
     * @return
     */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody OrderDetailDTO orderDetailDTO) {
        return ReturnMsg.ok(baseService.basePage(orderDetailDTO));
    }

    @Override
    protected void beforeSave(OrderDetailDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }

    /**
     * 根据XML中的sql语句进行查询
     * @param entity
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody OrderDetailDTO entity) throws Exception {
        return ReturnMsg.ok(baseService.findList(entity));
    }

}

