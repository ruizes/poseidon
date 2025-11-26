package com.yoke.poseidon.live.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yoke.poseidon.live.entity.LiveRoom;
import com.yoke.poseidon.live.entity.LiveProduct;
import com.yoke.poseidon.live.entity.LiveMessage;
import com.yoke.poseidon.live.mapper.LiveRoomMapper;
import com.yoke.poseidon.live.mapper.LiveProductMapper;
import com.yoke.poseidon.live.mapper.LiveMessageMapper;
import com.yoke.poseidon.live.service.LiveRoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 直播间表 服务实现类
 * </p>
 *
 * @author yoke
 * @since 2024-05-20
 */
@Service
public class LiveRoomServiceImpl extends ServiceImpl<LiveRoomMapper, LiveRoom> implements LiveRoomService {

    @Autowired
    private LiveRoomMapper liveRoomMapper;

    @Autowired
    private LiveProductMapper liveProductMapper;

    @Autowired
    private LiveMessageMapper liveMessageMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public LiveRoom createLiveRoom(LiveRoom liveRoom) {
        liveRoom.setStatus(0) // 未开播
                .setViewerCount(0)
                .setTotalViewerCount(0)
                .setLikeCount(0)
                .setShareCount(0)
                .setCreateTime(LocalDateTime.now())
                .setUpdateTime(LocalDateTime.now());

        liveRoomMapper.insert(liveRoom);
        return liveRoom;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public LiveRoom startLive(Long liveRoomId) {
        LiveRoom liveRoom = liveRoomMapper.selectById(liveRoomId);
        if (liveRoom == null) {
            throw new RuntimeException("直播间不存在");
        }

        liveRoom.setStatus(1) // 直播中
                .setStartTime(LocalDateTime.now())
                .setUpdateTime(LocalDateTime.now());

        liveRoomMapper.updateById(liveRoom);
        return liveRoom;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public LiveRoom endLive(Long liveRoomId) {
        LiveRoom liveRoom = liveRoomMapper.selectById(liveRoomId);
        if (liveRoom == null) {
            throw new RuntimeException("直播间不存在");
        }

        liveRoom.setStatus(2) // 已结束
                .setEndTime(LocalDateTime.now())
                .setViewerCount(0)
                .setUpdateTime(LocalDateTime.now());

        liveRoomMapper.updateById(liveRoom);
        return liveRoom;
    }

    @Override
    public List<LiveRoom> getLiveRoomList(Integer status) {
        if (status == null) {
            return liveRoomMapper.selectList(null);
        } else {
            return liveRoomMapper.selectList(
                    new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<LiveRoom>()
                            .eq("status", status)
            );
        }
    }

    @Override
    public LiveRoom getLiveRoomDetail(Long liveRoomId) {
        return liveRoomMapper.selectById(liveRoomId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public LiveProduct addProductToLive(LiveProduct liveProduct) {
        liveProduct.setIsOnSale(1) // 上架
                .setSoldCount(0)
                .setCreateTime(LocalDateTime.now())
                .setUpdateTime(LocalDateTime.now());

        liveProductMapper.insert(liveProduct);
        return liveProduct;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean removeProductFromLive(Long liveProductId) {
        LiveProduct liveProduct = liveProductMapper.selectById(liveProductId);
        if (liveProduct == null) {
            return false;
        }

        liveProduct.setIsOnSale(0) // 下架
                .setUpdateTime(LocalDateTime.now());

        liveProductMapper.updateById(liveProduct);
        return true;
    }

    @Override
    public List<LiveProduct> getLiveProductList(Long liveRoomId) {
        return liveProductMapper.selectList(
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<LiveProduct>()
                        .eq("live_room_id", liveRoomId)
                        .eq("is_on_sale", 1)
                        .orderByAsc("sort_order")
        );
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public LiveMessage sendLiveMessage(LiveMessage liveMessage) {
        liveMessage.setCreateTime(LocalDateTime.now());
        liveMessageMapper.insert(liveMessage);
        return liveMessage;
    }

    @Override
    public List<LiveMessage> getLiveMessageList(Long liveRoomId, Long lastMessageId, Integer limit) {
        com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<LiveMessage> queryWrapper = new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<LiveMessage>()
                .eq("live_room_id", liveRoomId)
                .orderByDesc("create_time");

        if (lastMessageId != null) {
            queryWrapper.lt("id", lastMessageId);
        }

        if (limit != null && limit > 0) {
            queryWrapper.last("LIMIT " + limit);
        }

        return liveMessageMapper.selectList(queryWrapper);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean increaseViewerCount(Long liveRoomId) {
        LiveRoom liveRoom = liveRoomMapper.selectById(liveRoomId);
        if (liveRoom == null) {
            return false;
        }

        liveRoom.setViewerCount(liveRoom.getViewerCount() + 1)
                .setTotalViewerCount(liveRoom.getTotalViewerCount() + 1)
                .setUpdateTime(LocalDateTime.now());

        liveRoomMapper.updateById(liveRoom);
        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean decreaseViewerCount(Long liveRoomId) {
        LiveRoom liveRoom = liveRoomMapper.selectById(liveRoomId);
        if (liveRoom == null) {
            return false;
        }

        if (liveRoom.getViewerCount() > 0) {
            liveRoom.setViewerCount(liveRoom.getViewerCount() - 1)
                    .setUpdateTime(LocalDateTime.now());

            liveRoomMapper.updateById(liveRoom);
        }

        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean increaseLikeCount(Long liveRoomId, Integer count) {
        LiveRoom liveRoom = liveRoomMapper.selectById(liveRoomId);
        if (liveRoom == null) {
            return false;
        }

        liveRoom.setLikeCount(liveRoom.getLikeCount() + count)
                .setUpdateTime(LocalDateTime.now());

        liveRoomMapper.updateById(liveRoom);
        return true;
    }

}
