package com.goods.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.goods.api.dto.OrderDetailDTO;

import java.util.List;

/**
* @description: 订单详情业务层接口
* @author: smart_front
* @create: 2023.03.15 10:22:28
*/
public interface OrderDetailService extends IService<OrderDetailDTO> {

    /**
    * 默认分页方法
    * @param orderDetailDTO
    * @return
    */
    Page<OrderDetailDTO> basePage(OrderDetailDTO orderDetailDTO);

    /**
     * 根据XML中的sql语句进行查询
     * @param orderDetailDTO
     * @return
     */
    List<OrderDetailDTO> findList(OrderDetailDTO orderDetailDTO);
}
