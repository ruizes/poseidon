package com.yoke.poseidon.payment.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yoke.poseidon.payment.entity.Payment;
import com.yoke.poseidon.payment.entity.Refund;

import java.math.BigDecimal;

/**
 * <p>
 * 支付订单表 服务类
 * </p>
 *
 * @author yoke
 * @since 2024-05-20
 */
public interface PaymentService extends IService<Payment> {

    /**
     * 创建支付订单
     *
     * @param orderId         订单ID
     * @param userId          用户ID
     * @param amount          支付金额
     * @param paymentMethod   支付方式
     * @return 支付订单信息
     */
    Payment createPaymentOrder(Long orderId, Long userId, BigDecimal amount, Integer paymentMethod);

    /**
     * 处理支付回调
     *
     * @param transactionId 第三方支付交易号
     * @param paymentMethod 支付方式
     * @param status        支付状态
     * @return 处理结果
     */
    boolean handlePaymentCallback(String transactionId, Integer paymentMethod, Integer status);

    /**
     * 发起退款
     *
     * @param paymentId     支付订单ID
     * @param refundAmount  退款金额
     * @param refundReason  退款原因
     * @return 退款记录信息
     */
    Refund initiateRefund(Long paymentId, BigDecimal refundAmount, String refundReason);

    /**
     * 处理退款回调
     *
     * @param refundTransactionId 第三方退款交易号
     * @param paymentMethod       支付方式
     * @param status              退款状态
     * @return 处理结果
     */
    boolean handleRefundCallback(String refundTransactionId, Integer paymentMethod, Integer status);

    /**
     * 根据订单ID查询支付信息
     *
     * @param orderId 订单ID
     * @return 支付订单信息
     */
    Payment getPaymentByOrderId(Long orderId);

}
