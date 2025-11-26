package com.yoke.poseidon.payment.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yoke.poseidon.payment.entity.Payment;

/**
 * <p>
 * 支付订单表 服务类
 * </p>
 *
 * @author Yoke
 * @since 2025-11-26
 */
public interface PaymentService extends IService<Payment> {

    /**
     * 发起支付
     * @param payment 支付订单信息
     * @return 支付结果
     */
    boolean initiatePayment(Payment payment);

    /**
     * 查询支付状态
     * @param paymentId 支付订单ID
     * @return 支付状态
     */
    Integer queryPaymentStatus(Long paymentId);

    /**
     * 处理支付回调
     * @param paymentMethod 支付方式
     * @param callbackData 回调数据
     * @return 处理结果
     */
    boolean handlePaymentCallback(Integer paymentMethod, String callbackData);

    /**
     * 发起退款
     * @param paymentId 支付订单ID
     * @return 退款结果
     */
    boolean initiateRefund(Long paymentId);

}
