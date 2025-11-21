package com.yoke.poseidon.live.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yoke.poseidon.live.entity.LiveRoom;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 直播房间Mapper接口
 * @Author Yoke
 * @Date 2024/05/20 下午2:05
 */
@Mapper
public interface LiveRoomMapper extends BaseMapper<LiveRoom> {

    /**
     * 根据房间ID查询直播房间
     * @param roomId 房间ID
     * @return 直播房间信息
     */
    LiveRoom selectByRoomId(@Param("roomId") String roomId);

    /**
     * 根据主播ID查询直播房间
     * @param hostId 主播ID
     * @return 直播房间列表
     */
    List<LiveRoom> selectByHostId(@Param("hostId") Long hostId);

    /**
     * 根据状态查询直播房间
     * @param status 房间状态
     * @return 直播房间列表
     */
    List<LiveRoom> selectByStatus(@Param("status") Integer status);

    /**
     * 更新房间状态
     * @param roomId 房间ID
     * @param status 房间状态
     * @return 更新结果
     */
    int updateRoomStatus(@Param("roomId") String roomId, @Param("status") Integer status);

    /**
     * 更新观看人数
     * @param roomId 房间ID
     * @param viewCount 观看人数
     * @return 更新结果
     */
    int updateViewCount(@Param("roomId") String roomId, @Param("viewCount") Integer viewCount);

    /**
     * 更新点赞数
     * @param roomId 房间ID
     * @param likeCount 点赞数
     * @return 更新结果
     */
    int updateLikeCount(@Param("roomId") String roomId, @Param("likeCount") Integer likeCount);

    /**
     * 更新评论数
     * @param roomId 房间ID
     * @param commentCount 评论数
     * @return 更新结果
     */
    int updateCommentCount(@Param("roomId") String roomId, @Param("commentCount") Integer commentCount);
}
