package com.yoke.poseidon.live.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yoke.poseidon.live.entity.LiveOrder;
import com.yoke.poseidon.live.dto.LiveOrderDto;
import com.yoke.poseidon.live.dto.PageResult;

import java.math.BigDecimal;
import java.util.List;

/**
 * 直播订单Service接口
 * @Author Yoke
 * @Date 2024/05/20 下午3:50
 */
public interface LiveOrderService extends IService<LiveOrder> {

    /**
     * 同步订单
     * @param liveOrderDto 订单信息
     * @return 操作结果
     */
    boolean syncOrder(LiveOrderDto liveOrderDto);

    /**
     * 批量同步订单
     * @param liveOrderDtos 订单信息列表
     * @return 操作结果
     */
    boolean syncOrders(List<LiveOrderDto> liveOrderDtos);

    /**
     * 根据房间ID查询直播订单
     * @param roomId 房间ID
     * @return 直播订单列表
     */
    List<LiveOrderDto> getOrdersByRoomId(String roomId);

    /**
     * 根据直播ID查询直播订单
     * @param liveId 直播ID
     * @return 直播订单列表
     */
    List<LiveOrderDto> getOrdersByLiveId(Long liveId);

    /**
     * 根据订单ID查询直播订单
     * @param orderId 订单ID
     * @return 直播订单
     */
    LiveOrderDto getOrderByOrderId(Long orderId);

    /**
     * 根据用户ID查询直播订单
     * @param userId 用户ID
     * @return 直播订单列表
     */
    List<LiveOrderDto> getOrdersByUserId(Long userId);

    /**
     * 根据商品ID查询直播订单
     * @param goodsId 商品ID
     * @return 直播订单列表
     */
    List<LiveOrderDto> getOrdersByGoodsId(Long goodsId);

    /**
     * 根据房间ID和订单状态查询直播订单
     * @param roomId 房间ID
     * @param orderStatus 订单状态
     * @return 直播订单列表
     */
    List<LiveOrderDto> getOrdersByRoomIdAndOrderStatus(String roomId, Integer orderStatus);

    /**
     * 根据房间ID和支付状态查询直播订单
     * @param roomId 房间ID
     * @param payStatus 支付状态
     * @return 直播订单列表
     */
    List<LiveOrderDto> getOrdersByRoomIdAndPayStatus(String roomId, Integer payStatus);

    /**
     * 更新订单状态
     * @param orderId 订单ID
     * @param orderStatus 订单状态
     * @return 操作结果
     */
    boolean updateOrderStatus(Long orderId, Integer orderStatus);

    /**
     * 更新支付状态
     * @param orderId 订单ID
     * @param payStatus 支付状态
     * @return 操作结果
     */
    boolean updatePayStatus(Long orderId, Integer payStatus);

    /**
     * 更新退款状态
     * @param orderId 订单ID
     * @param refundStatus 退款状态
     * @return 操作结果
     */
    boolean updateRefundStatus(Long orderId, Integer refundStatus);

    /**
     * 删除订单
     * @param id 订单ID
     * @return 操作结果
     */
    boolean deleteOrder(Long id);

    /**
     * 删除房间内的所有订单
     * @param roomId 房间ID
     * @return 操作结果
     */
    boolean deleteOrdersByRoomId(String roomId);

    /**
     * 查询房间内的订单总数
     * @param roomId 房间ID
     * @return 订单总数
     */
    Integer countOrdersByRoomId(String roomId);

    /**
     * 查询房间内的订单总金额
     * @param roomId 房间ID
     * @return 订单总金额
     */
    BigDecimal sumTotalAmountByRoomId(String roomId);
}
