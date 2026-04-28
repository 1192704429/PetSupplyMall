package com.goods.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.goods.api.dto.CartDTO;

import java.util.List;

/**
* @description: 购物车表业务层接口
* @author: smart_front
* @create: 2023.03.15 10:22:28
*/
public interface CartService extends IService<CartDTO> {

    /**
    * 默认分页方法
    * @param cartDTO
    * @return
    */
    Page<CartDTO> basePage(CartDTO cartDTO);

    List<CartDTO> getCartByUserId(Long userId);
}
