package com.yoke.poseidon.payment.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yoke.poseidon.payment.entity.Refund;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 退款记录表 Mapper 接口
 * </p>
 *
 * @author yoke
 * @since 2024-05-20
 */
@Mapper
public interface RefundMapper extends BaseMapper<Refund> {

}
