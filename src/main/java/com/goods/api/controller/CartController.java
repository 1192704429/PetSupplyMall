package com.goods.api.controller;

import com.goods.api.common.BaseController;
import com.goods.api.common.ReturnMsg;
import com.goods.api.dto.CartDTO;
import com.goods.api.service.CartService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

import java.util.Date;

/**
 * @description: 购物车表对外接口层
 * @author: smart_front
 * @create: 2023.03.15 10:22:28
 */
@RestController
@RequestMapping("/cart")
public class CartController extends BaseController<CartService, CartDTO> {

    @Override
    @Resource(name = "cartService")
    protected void setBaseService(CartService cartService) {
        this.baseService = cartService;
    }

    /**
     * 默认分页查询
     *
     * @param cartDTO
     * @return
     */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody CartDTO cartDTO) {
        return ReturnMsg.ok(baseService.basePage(cartDTO));
    }

    @Override
    protected void beforeSave(CartDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }

    @GetMapping("/get/cart/userId/{userId}")
    public ReturnMsg getCartByUserId(@PathVariable("userId") Long userId) {
        return ReturnMsg.ok(baseService.getCartByUserId(userId));
    }

}

