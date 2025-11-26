package com.yoke.poseidon.live.dto;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 直播订单DTO类
 * @Author Yoke
 * @Date 2024/05/20 下午4:05
 */
@Data
public class LiveOrderDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long id;

    /**
     * 直播ID
     */
    private Long liveId;

    /**
     * 房间ID
     */
    private String roomId;

    /**
     * 订单ID
     */
    private Long orderId;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 商品ID
     */
    private Long goodsId;

    /**
     * 商品名称
     */
    private String goodsName;

    /**
     * 商品价格
     */
    private BigDecimal goodsPrice;

    /**
     * 商品数量
     */
    private Integer goodsQuantity;

    /**
     * 订单总金额
     */
    private BigDecimal totalAmount;

    /**
     * 订单状态：0-待支付，1-已支付，2-已取消，3-已完成
     */
    private Integer orderStatus;

    /**
     * 支付状态：0-未支付，1-已支付，2-支付失败
     */
    private Integer payStatus;

    /**
     * 退款状态：0-未退款，1-已退款，2-退款失败
     */
    private Integer refundStatus;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
}
