package com.yoke.poseidon.live.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yoke.poseidon.live.entity.LiveOrder;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * 直播订单Mapper接口
 * @Author Yoke
 * @Date 2024/05/20 下午3:45
 */
@Mapper
public interface LiveOrderMapper extends BaseMapper<LiveOrder> {

    /**
     * 批量插入直播订单
     * @param liveOrders 直播订单列表
     * @return 插入结果
     */
    int insertBatch(@Param("list") List<LiveOrder> liveOrders);

    /**
     * 根据房间ID查询直播订单
     * @param roomId 房间ID
     * @return 直播订单列表
     */
    List<LiveOrder> selectByRoomId(@Param("roomId") String roomId);

    /**
     * 根据直播ID查询直播订单
     * @param liveId 直播ID
     * @return 直播订单列表
     */
    List<LiveOrder> selectByLiveId(@Param("liveId") Long liveId);

    /**
     * 根据订单ID查询直播订单
     * @param orderId 订单ID
     * @return 直播订单
     */
    LiveOrder selectByOrderId(@Param("orderId") Long orderId);

    /**
     * 根据用户ID查询直播订单
     * @param userId 用户ID
     * @return 直播订单列表
     */
    List<LiveOrder> selectByUserId(@Param("userId") Long userId);

    /**
     * 根据商品ID查询直播订单
     * @param goodsId 商品ID
     * @return 直播订单列表
     */
    List<LiveOrder> selectByGoodsId(@Param("goodsId") Long goodsId);

    /**
     * 根据房间ID和订单状态查询直播订单
     * @param params 参数Map
     * @return 直播订单列表
     */
    List<LiveOrder> selectByRoomIdAndOrderStatus(@Param("params") Map<String, Object> params);

    /**
     * 根据房间ID和支付状态查询直播订单
     * @param params 参数Map
     * @return 直播订单列表
     */
    List<LiveOrder> selectByRoomIdAndPayStatus(@Param("params") Map<String, Object> params);

    /**
     * 更新订单状态
     * @param params 参数Map
     * @return 更新结果
     */
    int updateOrderStatus(@Param("params") Map<String, Object> params);

    /**
     * 更新支付状态
     * @param params 参数Map
     * @return 更新结果
     */
    int updatePayStatus(@Param("params") Map<String, Object> params);

    /**
     * 更新退款状态
     * @param params 参数Map
     * @return 更新结果
     */
    int updateRefundStatus(@Param("params") Map<String, Object> params);

    /**
     * 删除房间内的所有订单
     * @param roomId 房间ID
     * @return 删除结果
     */
    int deleteByRoomId(@Param("roomId") String roomId);

    /**
     * 查询房间内的订单总数
     * @param roomId 房间ID
     * @return 订单总数
     */
    int countByRoomId(@Param("roomId") String roomId);

    /**
     * 查询房间内的订单总金额
     * @param roomId 房间ID
     * @return 订单总金额
     */
    BigDecimal sumTotalAmountByRoomId(@Param("roomId") String roomId);
}
