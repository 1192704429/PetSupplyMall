package com.goods.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.goods.api.dto.EchartsDTO;
import com.goods.api.dto.OrdersDTO;

import java.util.*;

/**
* @description: 订单管理业务层接口
* @author: smart_front
* @create: 2023.03.15 10:22:28
*/
public interface OrdersService extends IService<OrdersDTO> {

    /**
    * 默认分页方法
    * @param ordersDTO
    * @return
    */
    Page<OrdersDTO> basePage(OrdersDTO ordersDTO);

    Map<String,List<OrdersDTO>> getOrderByUserId(Long userId);

    List<EchartsDTO> getOrderTotalDay(Integer day);

    List<EchartsDTO> typeCount();

    List<EchartsDTO> typeMoney();
}
