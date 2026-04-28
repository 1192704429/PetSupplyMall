package com.goods.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.goods.api.dto.UserCollectDTO;

import java.util.List;

/**
* @description: 用户收藏表业务层接口
* @author: smart_front
* @create: 2023.03.16 20:20:42
*/
public interface UserCollectService extends IService<UserCollectDTO> {

    /**
    * 默认分页方法
    * @param userCollectDTO
    * @return
    */
    Page<UserCollectDTO> basePage(UserCollectDTO userCollectDTO);


    /**
    * 根据XML中的sql语句进行查询
    * @param userCollectDTO
    * @return
    */
    List<UserCollectDTO> findList(UserCollectDTO userCollectDTO);

}
