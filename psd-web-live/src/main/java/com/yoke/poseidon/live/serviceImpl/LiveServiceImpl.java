package com.yoke.poseidon.live.serviceImpl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yoke.poseidon.live.entity.Live;
import com.yoke.poseidon.live.mapper.LiveMapper;
import com.yoke.poseidon.live.service.LiveService;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 直播表 服务实现类
 * </p>
 *
 * @author Yoke
 * @since 2025-11-26
 */
@Service
public class LiveServiceImpl extends ServiceImpl<LiveMapper, Live> implements LiveService {

}
