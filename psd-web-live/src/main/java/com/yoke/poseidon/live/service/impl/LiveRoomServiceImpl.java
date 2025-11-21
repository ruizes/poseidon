package com.yoke.poseidon.live.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yoke.poseidon.live.entity.LiveRoom;
import com.yoke.poseidon.live.mapper.LiveRoomMapper;
import com.yoke.poseidon.live.service.LiveRoomService;
import com.yoke.poseidon.live.dto.LiveRoomDto;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 直播房间Service实现类
 * @Author Yoke
 * @Date 2024/05/20 下午2:15
 */
@Service
public class LiveRoomServiceImpl extends ServiceImpl<LiveRoomMapper, LiveRoom> implements LiveRoomService {

    @Autowired
    private LiveRoomMapper liveRoomMapper;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String createLiveRoom(LiveRoomDto liveRoomDto) {
        LiveRoom liveRoom = modelMapper.map(liveRoomDto, LiveRoom.class);
        liveRoom.setRoomId(generateRoomId());
        liveRoom.setStatus(0); // 未开播
        liveRoom.setViewCount(0);
        liveRoom.setLikeCount(0);
        liveRoom.setCommentCount(0);
        liveRoom.setCreateTime(LocalDateTime.now());
        liveRoom.setUpdateTime(LocalDateTime.now());
        liveRoomMapper.insert(liveRoom);
        return liveRoom.getRoomId();
    }

    @Override
    public LiveRoomDto getLiveRoomByRoomId(String roomId) {
        LiveRoom liveRoom = liveRoomMapper.selectByRoomId(roomId);
        if (liveRoom == null) {
            return null;
        }
        return modelMapper.map(liveRoom, LiveRoomDto.class);
    }

    @Override
    public List<LiveRoomDto> getLiveRoomsByHostId(Long hostId) {
        List<LiveRoom> liveRooms = liveRoomMapper.selectByHostId(hostId);
        return liveRooms.stream()
                .map(liveRoom -> modelMapper.map(liveRoom, LiveRoomDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<LiveRoomDto> getLiveRoomsByStatus(Integer status) {
        List<LiveRoom> liveRooms = liveRoomMapper.selectByStatus(status);
        return liveRooms.stream()
                .map(liveRoom -> modelMapper.map(liveRoom, LiveRoomDto.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateLiveRoom(LiveRoomDto liveRoomDto) {
        LiveRoom liveRoom = modelMapper.map(liveRoomDto, LiveRoom.class);
        liveRoom.setUpdateTime(LocalDateTime.now());
        return liveRoomMapper.updateById(liveRoom) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean startLive(String roomId) {
        LiveRoom liveRoom = liveRoomMapper.selectByRoomId(roomId);
        if (liveRoom == null || liveRoom.getStatus() != 0) {
            return false;
        }
        liveRoom.setStatus(1); // 直播中
        liveRoom.setStartTime(LocalDateTime.now());
        liveRoom.setUpdateTime(LocalDateTime.now());
        return liveRoomMapper.updateById(liveRoom) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean endLive(String roomId) {
        LiveRoom liveRoom = liveRoomMapper.selectByRoomId(roomId);
        if (liveRoom == null || liveRoom.getStatus() != 1) {
            return false;
        }
        liveRoom.setStatus(2); // 已结束
        liveRoom.setEndTime(LocalDateTime.now());
        liveRoom.setUpdateTime(LocalDateTime.now());
        return liveRoomMapper.updateById(liveRoom) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateViewCount(String roomId, Integer viewCount) {
        return liveRoomMapper.updateViewCount(roomId, viewCount) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateLikeCount(String roomId, Integer likeCount) {
        return liveRoomMapper.updateLikeCount(roomId, likeCount) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateCommentCount(String roomId, Integer commentCount) {
        return liveRoomMapper.updateCommentCount(roomId, commentCount) > 0;
    }

    @Override
    public List<LiveRoomDto> getAllLiveRooms() {
        List<LiveRoom> liveRooms = liveRoomMapper.selectList(null);
        return liveRooms.stream()
                .map(liveRoom -> modelMapper.map(liveRoom, LiveRoomDto.class))
                .collect(Collectors.toList());
    }

    /**
     * 生成唯一的房间ID
     * @return 房间ID
     */
    private String generateRoomId() {
        return "live_" + System.currentTimeMillis() + "_" + (int) (Math.random() * 1000);
    }
}
