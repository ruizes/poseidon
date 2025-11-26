package com.yoke.poseidon.payment.controller;

import com.yoke.poseidon.payment.entity.Payment;
import com.yoke.poseidon.payment.service.PaymentService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 支付订单表 前端控制器
 * </p>
 *
 * @author Yoke
 * @since 2025-11-26
 */
@RestController
@RequestMapping("/payment")
@Api(value = "支付管理")
public class PaymentController {

    private final PaymentService paymentService;

    @Autowired
    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @ApiOperation(value = "发起支付", notes = "发起支付")
    @PostMapping("/initiate")
    public boolean initiatePayment(@RequestBody Payment payment) {
        return paymentService.initiatePayment(payment);
    }

    @ApiOperation(value = "查询支付状态", notes = "查询支付状态")
    @GetMapping("/status/{paymentId}")
    public Integer queryPaymentStatus(@PathVariable Long paymentId) {
        return paymentService.queryPaymentStatus(paymentId);
    }

    @ApiOperation(value = "处理支付回调", notes = "处理支付回调")
    @PostMapping("/callback/{paymentMethod}")
    public boolean handlePaymentCallback(@PathVariable Integer paymentMethod, @RequestBody String callbackData) {
        return paymentService.handlePaymentCallback(paymentMethod, callbackData);
    }

    @ApiOperation(value = "发起退款", notes = "发起退款")
    @PostMapping("/refund/{paymentId}")
    public boolean initiateRefund(@PathVariable Long paymentId) {
        return paymentService.initiateRefund(paymentId);
    }

    @ApiOperation(value = "根据ID获取支付信息", notes = "根据ID获取支付信息")
    @GetMapping("/{paymentId}")
    public Payment getPaymentById(@PathVariable Long paymentId) {
        return paymentService.getById(paymentId);
    }

    @ApiOperation(value = "更新支付信息", notes = "更新支付信息")
    @PutMapping
    public boolean updatePayment(@RequestBody Payment payment) {
        return paymentService.updateById(payment);
    }

    @ApiOperation(value = "删除支付信息", notes = "删除支付信息")
    @DeleteMapping("/{paymentId}")
    public boolean deletePayment(@PathVariable Long paymentId) {
        return paymentService.removeById(paymentId);
    }

}
