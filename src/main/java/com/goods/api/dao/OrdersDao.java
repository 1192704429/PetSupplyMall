package com.goods.api.dao;

import com.goods.api.common.BaseDao;
import com.goods.api.dto.EchartsDTO;
import com.goods.api.dto.OrdersDTO;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
* @description: 订单管理持久层
* @author: smart_front
* @create: 2023.03.15 10:22:28
*/
public interface OrdersDao extends BaseDao<OrdersDTO> {

    @Select("\n" +
            "SELECT DATE(create_time) AS name, SUM(CAST(total_price AS DECIMAL(10,2))) AS value\n" +
            "FROM orders\n" +
            "WHERE status != 0 and  `status` != 4\n" +
            "AND create_time >= NOW() - INTERVAL #{num} DAY\n" +
            "GROUP BY DATE(create_time)\n" +
            "ORDER BY name;\n")
    List<EchartsDTO> getOrderTotalDay(Integer day);

    @Select("select t.type_name as name ,type_id,count(*) value from goods g left join type t on t.id = g.type_id group by type_id")
    List<EchartsDTO> typeCount();

    @Select("select t.type_name as name,g.type_id,sum(o.num * g.price) as value from order_detail o left join goods g on g.id =  o.good_id left join type t on t.id = g.type_id group by g.type_id")
    List<EchartsDTO> typeMoney();
}
