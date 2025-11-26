package com.yoke.poseidon.live.serviceImpl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yoke.poseidon.live.entity.LiveComment;
import com.yoke.poseidon.live.mapper.LiveCommentMapper;
import com.yoke.poseidon.live.service.LiveCommentService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 直播评论表 服务实现类
 * </p>
 *
 * @author Yoke
 * @since 2025-11-26
 */
@Service
public class LiveCommentServiceImpl extends ServiceImpl<LiveCommentMapper, LiveComment> implements LiveCommentService {

    @Override
    public List<LiveComment> getCommentsByLiveId(Long liveId) {
        QueryWrapper<LiveComment> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("live_id", liveId)
                .eq("parent_comment_id", 0)
                .eq("is_deleted", 0)
                .orderByDesc("create_time");
        return baseMapper.selectList(queryWrapper);
    }

    @Override
    public List<LiveComment> getRepliesByCommentId(Long commentId) {
        QueryWrapper<LiveComment> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("parent_comment_id", commentId)
                .eq("is_deleted", 0)
                .orderByAsc("create_time");
        return baseMapper.selectList(queryWrapper);
    }

}
