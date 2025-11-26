package com.yoke.poseidon.payment.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yoke.poseidon.payment.entity.Payment;
import com.yoke.poseidon.payment.entity.Refund;
import com.yoke.poseidon.payment.mapper.PaymentMapper;
import com.yoke.poseidon.payment.mapper.RefundMapper;
import com.yoke.poseidon.payment.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 支付订单表 服务实现类
 * </p>
 *
 * @author yoke
 * @since 2024-05-20
 */
@Service
public class PaymentServiceImpl extends ServiceImpl<PaymentMapper, Payment> implements PaymentService {

    @Autowired
    private PaymentMapper paymentMapper;

    @Autowired
    private RefundMapper refundMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Payment createPaymentOrder(Long orderId, Long userId, BigDecimal amount, Integer paymentMethod) {
        Payment payment = new Payment();
        payment.setOrderId(orderId)
                .setUserId(userId)
                .setAmount(amount)
                .setPaymentMethod(paymentMethod)
                .setStatus(0) // 待支付
                .setCreateTime(LocalDateTime.now())
                .setUpdateTime(LocalDateTime.now());

        paymentMapper.insert(payment);
        return payment;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean handlePaymentCallback(String transactionId, Integer paymentMethod, Integer status) {
        // 根据第三方交易号查询支付订单
        Payment payment = paymentMapper.selectOne(
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<Payment>()
                        .eq("transaction_id", transactionId)
                        .eq("payment_method", paymentMethod)
        );

        if (payment == null) {
            return false;
        }

        // 更新支付状态
        payment.setStatus(status)
                .setPaymentTime(LocalDateTime.now())
                .setUpdateTime(LocalDateTime.now());

        paymentMapper.updateById(payment);
        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Refund initiateRefund(Long paymentId, BigDecimal refundAmount, String refundReason) {
        // 查询支付订单
        Payment payment = paymentMapper.selectById(paymentId);
        if (payment == null) {
            throw new RuntimeException("支付订单不存在");
        }

        // 创建退款记录
        Refund refund = new Refund();
        refund.setPaymentId(paymentId)
                .setOrderId(payment.getOrderId())
                .setUserId(payment.getUserId())
                .setRefundAmount(refundAmount)
                .setStatus(0) // 待退款
                .setRefundReason(refundReason)
                .setCreateTime(LocalDateTime.now())
                .setUpdateTime(LocalDateTime.now());

        refundMapper.insert(refund);
        return refund;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean handleRefundCallback(String refundTransactionId, Integer paymentMethod, Integer status) {
        // 根据第三方退款交易号查询退款记录
        Refund refund = refundMapper.selectOne(
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<Refund>()
                        .eq("refund_transaction_id", refundTransactionId)
        );

        if (refund == null) {
            return false;
        }

        // 更新退款状态
        refund.setStatus(status)
                .setRefundTime(LocalDateTime.now())
                .setUpdateTime(LocalDateTime.now());

        refundMapper.updateById(refund);

        // 如果退款成功，更新支付订单状态为已退款
        if (status == 1) {
            Payment payment = paymentMapper.selectById(refund.getPaymentId());
            if (payment != null) {
                payment.setStatus(3) // 已退款
                        .setUpdateTime(LocalDateTime.now());
                paymentMapper.updateById(payment);
            }
        }

        return true;
    }

    @Override
    public Payment getPaymentByOrderId(Long orderId) {
        return paymentMapper.selectOne(
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<Payment>()
                        .eq("order_id", orderId)
        );
    }

}
