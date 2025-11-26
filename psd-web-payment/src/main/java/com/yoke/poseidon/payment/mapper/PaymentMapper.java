package com.yoke.poseidon.payment.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yoke.poseidon.payment.entity.Payment;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 支付订单表 Mapper 接口
 * </p>
 *
 * @author Yoke
 * @since 2025-11-26
 */
@Mapper
public interface PaymentMapper extends BaseMapper<Payment> {

}
