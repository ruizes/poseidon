package com.yoke.poseidon.live.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yoke.poseidon.live.entity.LiveComment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 直播评论Mapper接口
 * @Author Yoke
 * @Date 2024/05/20 下午3:10
 */
@Mapper
public interface LiveCommentMapper extends BaseMapper<LiveComment> {

    /**
     * 根据房间ID查询直播评论
     * @param roomId 房间ID
     * @return 直播评论列表
     */
    List<LiveComment> selectByRoomId(@Param("roomId") String roomId);

    /**
     * 根据房间ID分页查询直播评论
     * @param roomId 房间ID
     * @param offset 偏移量
     * @param limit 每页数量
     * @return 直播评论列表
     */
    List<LiveComment> selectByRoomIdWithPage(@Param("roomId") String roomId, @Param("offset") Integer offset, @Param("limit") Integer limit);

    /**
     * 根据直播ID查询直播评论
     * @param liveId 直播ID
     * @return 直播评论列表
     */
    List<LiveComment> selectByLiveId(@Param("liveId") Long liveId);

    /**
     * 根据用户ID查询直播评论
     * @param userId 用户ID
     * @return 直播评论列表
     */
    List<LiveComment> selectByUserId(@Param("userId") Long userId);

    /**
     * 根据父评论ID查询直播评论
     * @param parentId 父评论ID
     * @return 直播评论列表
     */
    List<LiveComment> selectByParentId(@Param("parentId") Long parentId);

    /**
     * 更新评论点赞数
     * @param id 评论ID
     * @param likeCount 点赞数
     * @return 更新结果
     */
    int updateLikeCount(@Param("id") Long id, @Param("likeCount") Integer likeCount);

    /**
     * 删除房间内的所有评论
     * @param roomId 房间ID
     * @return 删除结果
     */
    int deleteByRoomId(@Param("roomId") String roomId);

    /**
     * 查询房间内的评论总数
     * @param roomId 房间ID
     * @return 评论总数
     */
    int countByRoomId(@Param("roomId") String roomId);
}
