package com.yoke.poseidon.live.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yoke.poseidon.live.entity.LiveOrder;
import com.yoke.poseidon.live.mapper.LiveOrderMapper;
import com.yoke.poseidon.live.service.LiveOrderService;
import com.yoke.poseidon.live.dto.LiveOrderDto;
import com.yoke.poseidon.live.dto.PageResult;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 直播订单Service实现类
 * @Author Yoke
 * @Date 2024/05/20 下午3:55
 */
@Service
public class LiveOrderServiceImpl extends ServiceImpl<LiveOrderMapper, LiveOrder> implements LiveOrderService {

    @Autowired
    private LiveOrderMapper liveOrderMapper;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean syncOrder(LiveOrderDto liveOrderDto) {
        LiveOrder liveOrder = modelMapper.map(liveOrderDto, LiveOrder.class);
        liveOrder.setCreateTime(LocalDateTime.now());
        liveOrder.setUpdateTime(LocalDateTime.now());
        return liveOrderMapper.insert(liveOrder) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean syncOrders(List<LiveOrderDto> liveOrderDtos) {
        List<LiveOrder> liveOrders = liveOrderDtos.stream()
                .map(liveOrderDto -> {
                    LiveOrder liveOrder = modelMapper.map(liveOrderDto, LiveOrder.class);
                    liveOrder.setCreateTime(LocalDateTime.now());
                    liveOrder.setUpdateTime(LocalDateTime.now());
                    return liveOrder;
                })
                .collect(Collectors.toList());
        return liveOrderMapper.insertBatch(liveOrders) > 0;
    }

    @Override
    public List<LiveOrderDto> getOrdersByRoomId(String roomId) {
        List<LiveOrder> liveOrders = liveOrderMapper.selectByRoomId(roomId);
        return liveOrders.stream()
                .map(liveOrder -> modelMapper.map(liveOrder, LiveOrderDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<LiveOrderDto> getOrdersByLiveId(Long liveId) {
        List<LiveOrder> liveOrders = liveOrderMapper.selectByLiveId(liveId);
        return liveOrders.stream()
                .map(liveOrder -> modelMapper.map(liveOrder, LiveOrderDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public LiveOrderDto getOrderByOrderId(Long orderId) {
        LiveOrder liveOrder = liveOrderMapper.selectByOrderId(orderId);
        return modelMapper.map(liveOrder, LiveOrderDto.class);
    }

    @Override
    public List<LiveOrderDto> getOrdersByUserId(Long userId) {
        List<LiveOrder> liveOrders = liveOrderMapper.selectByUserId(userId);
        return liveOrders.stream()
                .map(liveOrder -> modelMapper.map(liveOrder, LiveOrderDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<LiveOrderDto> getOrdersByGoodsId(Long goodsId) {
        List<LiveOrder> liveOrders = liveOrderMapper.selectByGoodsId(goodsId);
        return liveOrders.stream()
                .map(liveOrder -> modelMapper.map(liveOrder, LiveOrderDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<LiveOrderDto> getOrdersByRoomIdAndOrderStatus(String roomId, Integer orderStatus) {
        Map<String, Object> params = Map.of("roomId", roomId, "orderStatus", orderStatus);
        List<LiveOrder> liveOrders = liveOrderMapper.selectByRoomIdAndOrderStatus(params);
        return liveOrders.stream()
                .map(liveOrder -> modelMapper.map(liveOrder, LiveOrderDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<LiveOrderDto> getOrdersByRoomIdAndPayStatus(String roomId, Integer payStatus) {
        Map<String, Object> params = Map.of("roomId", roomId, "payStatus", payStatus);
        List<LiveOrder> liveOrders = liveOrderMapper.selectByRoomIdAndPayStatus(params);
        return liveOrders.stream()
                .map(liveOrder -> modelMapper.map(liveOrder, LiveOrderDto.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateOrderStatus(Long orderId, Integer orderStatus) {
        Map<String, Object> params = Map.of("orderId", orderId, "orderStatus", orderStatus, "updateTime", LocalDateTime.now());
        return liveOrderMapper.updateOrderStatus(params) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updatePayStatus(Long orderId, Integer payStatus) {
        Map<String, Object> params = Map.of("orderId", orderId, "payStatus", payStatus, "updateTime", LocalDateTime.now());
        return liveOrderMapper.updatePayStatus(params) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateRefundStatus(Long orderId, Integer refundStatus) {
        Map<String, Object> params = Map.of("orderId", orderId, "refundStatus", refundStatus, "updateTime", LocalDateTime.now());
        return liveOrderMapper.updateRefundStatus(params) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteOrder(Long id) {
        return liveOrderMapper.deleteById(id) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteOrdersByRoomId(String roomId) {
        return liveOrderMapper.deleteByRoomId(roomId) > 0;
    }

    @Override
    public Integer countOrdersByRoomId(String roomId) {
        return liveOrderMapper.countByRoomId(roomId);
    }

    @Override
    public BigDecimal sumTotalAmountByRoomId(String roomId) {
        return liveOrderMapper.sumTotalAmountByRoomId(roomId);
    }
}
