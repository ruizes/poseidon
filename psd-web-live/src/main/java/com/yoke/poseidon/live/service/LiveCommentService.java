package com.yoke.poseidon.live.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yoke.poseidon.live.entity.LiveComment;
import com.yoke.poseidon.live.dto.LiveCommentDto;
import com.yoke.poseidon.live.dto.PageResult;

import java.util.List;

/**
 * 直播评论Service接口
 * @Author Yoke
 * @Date 2024/05/20 下午3:15
 */
public interface LiveCommentService extends IService<LiveComment> {

    /**
     * 发表评论
     * @param liveCommentDto 评论信息
     * @return 评论ID
     */
    Long addComment(LiveCommentDto liveCommentDto);

    /**
     * 回复评论
     * @param liveCommentDto 评论信息
     * @return 评论ID
     */
    Long replyComment(LiveCommentDto liveCommentDto);

    /**
     * 根据房间ID查询直播评论
     * @param roomId 房间ID
     * @return 直播评论列表
     */
    List<LiveCommentDto> getCommentsByRoomId(String roomId);

    /**
     * 根据房间ID分页查询直播评论
     * @param roomId 房间ID
     * @param page 页码
     * @param size 每页数量
     * @return 分页评论结果
     */
    PageResult<LiveCommentDto> getCommentsByRoomIdWithPage(String roomId, Integer page, Integer size);

    /**
     * 根据直播ID查询直播评论
     * @param liveId 直播ID
     * @return 直播评论列表
     */
    List<LiveCommentDto> getCommentsByLiveId(Long liveId);

    /**
     * 根据用户ID查询直播评论
     * @param userId 用户ID
     * @return 直播评论列表
     */
    List<LiveCommentDto> getCommentsByUserId(Long userId);

    /**
     * 根据父评论ID查询直播评论
     * @param parentId 父评论ID
     * @return 直播评论列表
     */
    List<LiveCommentDto> getCommentsByParentId(Long parentId);

    /**
     * 更新评论点赞数
     * @param id 评论ID
     * @param likeCount 点赞数
     * @return 操作结果
     */
    boolean updateLikeCount(Long id, Integer likeCount);

    /**
     * 删除评论
     * @param id 评论ID
     * @return 操作结果
     */
    boolean deleteComment(Long id);

    /**
     * 删除房间内的所有评论
     * @param roomId 房间ID
     * @return 操作结果
     */
    boolean deleteCommentsByRoomId(String roomId);

    /**
     * 查询房间内的评论总数
     * @param roomId 房间ID
     * @return 评论总数
     */
    Integer countCommentsByRoomId(String roomId);
}
