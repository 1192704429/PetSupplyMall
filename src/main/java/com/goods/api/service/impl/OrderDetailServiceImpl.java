package com.goods.api.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.goods.api.dao.OrderDetailDao;
import com.goods.api.dto.OrderDetailDTO;
import com.goods.api.service.OrderDetailService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @description: 订单详情业务层实现类
 * @author: smart_front
 * @create: 2023.03.15 10:22:28
 */
@Service("orderDetailService")
public class OrderDetailServiceImpl extends ServiceImpl<OrderDetailDao, OrderDetailDTO> implements OrderDetailService {

    @Override
    public Page<OrderDetailDTO> basePage(OrderDetailDTO orderDetailDTO) {
        if (null != orderDetailDTO.getCurrent() && null != orderDetailDTO.getPageSize())
            orderDetailDTO.setCurrent((orderDetailDTO.getCurrent() - 1) * orderDetailDTO.getPageSize());
        List<OrderDetailDTO> list = this.baseMapper.findList(orderDetailDTO);
        int count = this.baseMapper.findPageCount(orderDetailDTO);
        Page<OrderDetailDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

    @Override
    public List<OrderDetailDTO> findList(OrderDetailDTO orderDetailDTO) {
        return this.baseMapper.findList(orderDetailDTO);
    }

}
