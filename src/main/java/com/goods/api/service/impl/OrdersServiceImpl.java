package com.goods.api.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.goods.api.dao.OrdersDao;
import com.goods.api.dto.EchartsDTO;
import com.goods.api.dto.OrderDetailDTO;
import com.goods.api.dto.OrdersDTO;
import com.goods.api.service.OrderDetailService;
import com.goods.api.service.OrdersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @description: 订单管理业务层实现类
 * @author: smart_front
 * @create: 2023.03.15 10:22:28
 */
@Service("ordersService")
public class OrdersServiceImpl extends ServiceImpl<OrdersDao, OrdersDTO> implements OrdersService {

    @Autowired
    private OrderDetailService orderDetailService;

    @Override
    public Page<OrdersDTO> basePage(OrdersDTO ordersDTO) {
        if (null != ordersDTO.getCurrent() && null != ordersDTO.getPageSize())
            ordersDTO.setCurrent((ordersDTO.getCurrent() - 1) * ordersDTO.getPageSize());
        List<OrdersDTO> list = this.baseMapper.findList(ordersDTO);
        int count = this.baseMapper.findPageCount(ordersDTO);
        Page<OrdersDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

    @Override
    public Map<String, List<OrdersDTO>> getOrderByUserId(Long userId) {
        OrdersDTO ordersDTO = new OrdersDTO();
        ordersDTO.setUserId(userId);
        List<OrdersDTO> orderList1 = this.baseMapper.findList(ordersDTO);
        Map<String, List<OrdersDTO>> hashMap = new HashMap<>();
        if (CollectionUtil.isNotEmpty(orderList1)) {
            for (OrdersDTO dto : orderList1) {
                OrderDetailDTO orderDetailDTO = new OrderDetailDTO();
                orderDetailDTO.setOrderId(dto.getId());
                List<OrderDetailDTO> detailDTOS = orderDetailService.findList(orderDetailDTO);
                dto.setDetails(detailDTOS);
            }
            hashMap.put("orderList1", orderList1);
            hashMap.put("orderList2", orderList1.stream().filter(item -> item.getStatus().equals(0)).collect(Collectors.toList()));
            hashMap.put("orderList3", orderList1.stream().filter(item -> item.getStatus().equals(1)).collect(Collectors.toList()));
            hashMap.put("orderList4", orderList1.stream().filter(item -> item.getStatus().equals(2)).collect(Collectors.toList()));
            hashMap.put("orderList5", orderList1.stream().filter(item -> item.getStatus().equals(3)).collect(Collectors.toList()));
            hashMap.put("orderList6", orderList1.stream().filter(item -> item.getStatus().equals(4)).collect(Collectors.toList()));
        }
        return hashMap;
    }

    @Override
    public List<EchartsDTO> getOrderTotalDay(Integer day) {
        return this.baseMapper.getOrderTotalDay(day);
    }

    @Override
    public List<EchartsDTO> typeCount() {
        return baseMapper.typeCount();
    }

    @Override
    public List<EchartsDTO> typeMoney() {
        return baseMapper.typeMoney();
    }

}
