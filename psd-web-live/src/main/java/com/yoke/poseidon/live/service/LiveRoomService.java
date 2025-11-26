package com.yoke.poseidon.live.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yoke.poseidon.live.entity.LiveRoom;
import com.yoke.poseidon.live.dto.LiveRoomDto;

import java.util.List;

/**
 * 直播房间Service接口
 * @Author Yoke
 * @Date 2024/05/20 下午2:10
 */
public interface LiveRoomService extends IService<LiveRoom> {

    /**
     * 创建直播房间
     * @param liveRoomDto 直播房间信息
     * @return 直播房间ID
     */
    String createLiveRoom(LiveRoomDto liveRoomDto);

    /**
     * 根据房间ID查询直播房间
     * @param roomId 房间ID
     * @return 直播房间信息
     */
    LiveRoomDto getLiveRoomByRoomId(String roomId);

    /**
     * 根据主播ID查询直播房间
     * @param hostId 主播ID
     * @return 直播房间列表
     */
    List<LiveRoomDto> getLiveRoomsByHostId(Long hostId);

    /**
     * 根据状态查询直播房间
     * @param status 房间状态
     * @return 直播房间列表
     */
    List<LiveRoomDto> getLiveRoomsByStatus(Integer status);

    /**
     * 更新直播房间信息
     * @param liveRoomDto 直播房间信息
     * @return 更新结果
     */
    boolean updateLiveRoom(LiveRoomDto liveRoomDto);

    /**
     * 开始直播
     * @param roomId 房间ID
     * @return 操作结果
     */
    boolean startLive(String roomId);

    /**
     * 结束直播
     * @param roomId 房间ID
     * @return 操作结果
     */
    boolean endLive(String roomId);

    /**
     * 更新观看人数
     * @param roomId 房间ID
     * @param viewCount 观看人数
     * @return 操作结果
     */
    boolean updateViewCount(String roomId, Integer viewCount);

    /**
     * 更新点赞数
     * @param roomId 房间ID
     * @param likeCount 点赞数
     * @return 操作结果
     */
    boolean updateLikeCount(String roomId, Integer likeCount);

    /**
     * 更新评论数
     * @param roomId 房间ID
     * @param commentCount 评论数
     * @return 操作结果
     */
    boolean updateCommentCount(String roomId, Integer commentCount);

    /**
     * 获取所有直播房间
     * @return 直播房间列表
     */
    List<LiveRoomDto> getAllLiveRooms();
}
