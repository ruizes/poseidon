package com.yoke.poseidon.live.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yoke.poseidon.live.entity.LiveComment;

import java.util.List;

/**
 * <p>
 * 直播评论表 服务类
 * </p>
 *
 * @author Yoke
 * @since 2025-11-26
 */
public interface LiveCommentService extends IService<LiveComment> {

    /**
     * 根据直播ID获取评论列表
     * @param liveId 直播ID
     * @return 评论列表
     */
    List<LiveComment> getCommentsByLiveId(Long liveId);

    /**
     * 根据评论ID获取回复列表
     * @param commentId 评论ID
     * @return 回复列表
     */
    List<LiveComment> getRepliesByCommentId(Long commentId);

}
