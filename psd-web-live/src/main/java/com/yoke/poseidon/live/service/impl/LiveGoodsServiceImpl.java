package com.yoke.poseidon.live.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yoke.poseidon.live.entity.LiveGoods;
import com.yoke.poseidon.live.mapper.LiveGoodsMapper;
import com.yoke.poseidon.live.service.LiveGoodsService;
import com.yoke.poseidon.live.dto.LiveGoodsDto;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 直播商品Service实现类
 * @Author Yoke
 * @Date 2024/05/20 下午2:50
 */
@Service
public class LiveGoodsServiceImpl extends ServiceImpl<LiveGoodsMapper, LiveGoods> implements LiveGoodsService {

    @Autowired
    private LiveGoodsMapper liveGoodsMapper;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean mountGoods(LiveGoodsDto liveGoodsDto) {
        LiveGoods liveGoods = modelMapper.map(liveGoodsDto, LiveGoods.class);
        liveGoods.setIsOnShelf(1); // 默认上架
        liveGoods.setCreateTime(LocalDateTime.now());
        liveGoods.setUpdateTime(LocalDateTime.now());
        return liveGoodsMapper.insert(liveGoods) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean batchMountGoods(List<LiveGoodsDto> liveGoodsDtos) {
        List<LiveGoods> liveGoodsList = liveGoodsDtos.stream()
                .map(liveGoodsDto -> modelMapper.map(liveGoodsDto, LiveGoods.class))
                .collect(Collectors.toList());
        liveGoodsList.forEach(liveGoods -> {
            liveGoods.setIsOnShelf(1); // 默认上架
            liveGoods.setCreateTime(LocalDateTime.now());
            liveGoods.setUpdateTime(LocalDateTime.now());
        });
        return this.saveBatch(liveGoodsList);
    }

    @Override
    public List<LiveGoodsDto> getLiveGoodsByRoomId(String roomId) {
        List<LiveGoods> liveGoodsList = liveGoodsMapper.selectByRoomId(roomId);
        return liveGoodsList.stream()
                .map(liveGoods -> modelMapper.map(liveGoods, LiveGoodsDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<LiveGoodsDto> getOnShelfLiveGoodsByRoomId(String roomId) {
        List<LiveGoods> liveGoodsList = liveGoodsMapper.selectByRoomIdAndOnShelf(roomId, 1);
        return liveGoodsList.stream()
                .map(liveGoods -> modelMapper.map(liveGoods, LiveGoodsDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<LiveGoodsDto> getLiveGoodsByLiveId(Long liveId) {
        List<LiveGoods> liveGoodsList = liveGoodsMapper.selectByLiveId(liveId);
        return liveGoodsList.stream()
                .map(liveGoods -> modelMapper.map(liveGoods, LiveGoodsDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<LiveGoodsDto> getLiveGoodsByGoodsId(Long goodsId) {
        List<LiveGoods> liveGoodsList = liveGoodsMapper.selectByGoodsId(goodsId);
        return liveGoodsList.stream()
                .map(liveGoods -> modelMapper.map(liveGoods, LiveGoodsDto.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateLiveGoods(LiveGoodsDto liveGoodsDto) {
        LiveGoods liveGoods = modelMapper.map(liveGoodsDto, LiveGoods.class);
        liveGoods.setUpdateTime(LocalDateTime.now());
        return liveGoodsMapper.updateById(liveGoods) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean shelfGoods(Long id) {
        return liveGoodsMapper.updateOnShelfStatus(id, 1) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean unshelfGoods(Long id) {
        return liveGoodsMapper.updateOnShelfStatus(id, 0) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateSortOrder(Long id, Integer sortOrder) {
        return liveGoodsMapper.updateSortOrder(id, sortOrder) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean removeGoods(Long id) {
        return liveGoodsMapper.deleteById(id) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean clearGoodsByRoomId(String roomId) {
        return liveGoodsMapper.deleteByRoomId(roomId) > 0;
    }
}
