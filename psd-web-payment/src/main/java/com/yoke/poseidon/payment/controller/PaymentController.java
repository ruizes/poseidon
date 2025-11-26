package com.yoke.poseidon.payment.controller;

import com.yoke.poseidon.payment.entity.Payment;
import com.yoke.poseidon.payment.entity.Refund;
import com.yoke.poseidon.payment.service.PaymentService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

/**
 * <p>
 * 支付订单表 前端控制器
 * </p>
 *
 * @author yoke
 * @since 2024-05-20
 */
@RestController
@RequestMapping("/payment")
@Api(tags = "支付服务接口")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/create")
    @ApiOperation("创建支付订单")
    public ResponseEntity<Payment> createPaymentOrder(
            @RequestParam Long orderId,
            @RequestParam Long userId,
            @RequestParam BigDecimal amount,
            @RequestParam Integer paymentMethod) {
        Payment payment = paymentService.createPaymentOrder(orderId, userId, amount, paymentMethod);
        return ResponseEntity.ok(payment);
    }

    @PostMapping("/callback")
    @ApiOperation("处理支付回调")
    public ResponseEntity<Boolean> handlePaymentCallback(
            @RequestParam String transactionId,
            @RequestParam Integer paymentMethod,
            @RequestParam Integer status) {
        boolean result = paymentService.handlePaymentCallback(transactionId, paymentMethod, status);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/refund/initiate")
    @ApiOperation("发起退款")
    public ResponseEntity<Refund> initiateRefund(
            @RequestParam Long paymentId,
            @RequestParam BigDecimal refundAmount,
            @RequestParam String refundReason) {
        Refund refund = paymentService.initiateRefund(paymentId, refundAmount, refundReason);
        return ResponseEntity.ok(refund);
    }

    @PostMapping("/refund/callback")
    @ApiOperation("处理退款回调")
    public ResponseEntity<Boolean> handleRefundCallback(
            @RequestParam String refundTransactionId,
            @RequestParam Integer paymentMethod,
            @RequestParam Integer status) {
        boolean result = paymentService.handleRefundCallback(refundTransactionId, paymentMethod, status);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/order/{orderId}")
    @ApiOperation("根据订单ID查询支付信息")
    public ResponseEntity<Payment> getPaymentByOrderId(@PathVariable Long orderId) {
        Payment payment = paymentService.getPaymentByOrderId(orderId);
        return ResponseEntity.ok(payment);
    }

    @GetMapping("/{id}")
    @ApiOperation("根据ID查询支付订单")
    public ResponseEntity<Payment> getPaymentById(@PathVariable Long id) {
        Payment payment = paymentService.getById(id);
        return ResponseEntity.ok(payment);
    }

}
