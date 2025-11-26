package com.yoke.poseidon.live.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yoke.poseidon.live.entity.LiveMessage;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 直播消息表 Mapper 接口
 * </p>
 *
 * @author yoke
 * @since 2024-05-20
 */
@Mapper
public interface LiveMessageMapper extends BaseMapper<LiveMessage> {

}
