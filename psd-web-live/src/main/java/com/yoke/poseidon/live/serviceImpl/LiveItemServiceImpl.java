package com.yoke.poseidon.live.serviceImpl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yoke.poseidon.live.entity.LiveItem;
import com.yoke.poseidon.live.mapper.LiveItemMapper;
import com.yoke.poseidon.live.service.LiveItemService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 直播商品表 服务实现类
 * </p>
 *
 * @author Yoke
 * @since 2025-11-26
 */
@Service
public class LiveItemServiceImpl extends ServiceImpl<LiveItemMapper, LiveItem> implements LiveItemService {

    @Override
    public List<LiveItem> getItemsByLiveId(Long liveId) {
        QueryWrapper<LiveItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("live_id", liveId)
                .eq("is_deleted", 0)
                .orderByAsc("sort_order");
        return baseMapper.selectList(queryWrapper);
    }

}
