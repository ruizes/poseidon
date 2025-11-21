package com.yoke.poseidon.live.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.yoke.poseidon.live.entity.LiveOrder;
import com.yoke.poseidon.live.mapper.LiveOrderMapper;
import com.yoke.poseidon.live.service.LiveOrderService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.*;

/**
 * 直播订单服务实现类测试
 * @Author Yoke
 * @Date 2024/05/20 下午4:40
 */
@ExtendWith(MockitoExtension.class)
@SpringBootTest
@Transactional
public class LiveOrderServiceImplTest {

    @Mock
    private LiveOrderMapper liveOrderMapper;

    @InjectMocks
    private LiveOrderServiceImpl liveOrderService;

    private LiveOrder liveOrder;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        liveOrder = new LiveOrder();
        liveOrder.setOrderId(123456789L);
        liveOrder.setLiveId(987654321L);
        liveOrder.setRoomId("room123");
        liveOrder.setUserId(111111111L);
        liveOrder.setGoodsId(222222222L);
        liveOrder.setGoodsName("测试商品");
        liveOrder.setGoodsPrice(new BigDecimal(99.99));
        liveOrder.setGoodsQuantity(1);
        liveOrder.setOrderAmount(new BigDecimal(99.99));
        liveOrder.setOrderStatus(1);
        liveOrder.setPayStatus(0);
        liveOrder.setRefundStatus(0);
    }

    @Test
    public void testSyncOrder() {
        // 测试新增订单
        when(liveOrderMapper.selectOne(any(QueryWrapper.class))).thenReturn(null);
        when(liveOrderMapper.insert(any(LiveOrder.class))).thenReturn(1);

        boolean result = liveOrderService.syncOrder(liveOrder);
        Assertions.assertTrue(result);
        verify(liveOrderMapper, times(1)).insert(any(LiveOrder.class));

        // 测试更新订单
        when(liveOrderMapper.selectOne(any(QueryWrapper.class))).thenReturn(liveOrder);
        when(liveOrderMapper.updateById(any(LiveOrder.class))).thenReturn(1);

        result = liveOrderService.syncOrder(liveOrder);
        Assertions.assertTrue(result);
        verify(liveOrderMapper, times(1)).updateById(any(LiveOrder.class));

        // 测试同步失败
        when(liveOrderMapper.selectOne(any(QueryWrapper.class))).thenReturn(liveOrder);
        when(liveOrderMapper.updateById(any(LiveOrder.class))).thenReturn(0);

        result = liveOrderService.syncOrder(liveOrder);
        Assertions.assertFalse(result);
    }

    @Test
    public void testBatchSyncOrders() {
        List<LiveOrder> orders = new ArrayList<>();
        orders.add(liveOrder);

        // 测试批量同步成功
        when(liveOrderMapper.selectOne(any(QueryWrapper.class))).thenReturn(null);
        when(liveOrderMapper.insert(any(LiveOrder.class))).thenReturn(1);

        boolean result = liveOrderService.batchSyncOrders(orders);
        Assertions.assertTrue(result);
        verify(liveOrderMapper, times(1)).insert(any(LiveOrder.class));

        // 测试批量同步失败
        when(liveOrderMapper.selectOne(any(QueryWrapper.class))).thenReturn(null);
        when(liveOrderMapper.insert(any(LiveOrder.class))).thenReturn(0);

        result = liveOrderService.batchSyncOrders(orders);
        Assertions.assertFalse(result);
    }

    @Test
    public void testGetOrderByOrderId() {
        when(liveOrderMapper.selectById(anyLong())).thenReturn(liveOrder);

        LiveOrder result = liveOrderService.getOrderByOrderId(123456789L);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(123456789L, result.getOrderId());
        verify(liveOrderMapper, times(1)).selectById(anyLong());
    }

    @Test
    public void testGetOrdersByRoomId() {
        List<LiveOrder> orders = new ArrayList<>();
        orders.add(liveOrder);

        when(liveOrderMapper.selectList(any(QueryWrapper.class))).thenReturn(orders);

        List<LiveOrder> result = liveOrderService.getOrdersByRoomId("room123");
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        verify(liveOrderMapper, times(1)).selectList(any(QueryWrapper.class));
    }

    @Test
    public void testGetOrdersByLiveId() {
        List<LiveOrder> orders = new ArrayList<>();
        orders.add(liveOrder);

        when(liveOrderMapper.selectList(any(QueryWrapper.class))).thenReturn(orders);

        List<LiveOrder> result = liveOrderService.getOrdersByLiveId(987654321L);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        verify(liveOrderMapper, times(1)).selectList(any(QueryWrapper.class));
    }

    @Test
    public void testGetOrdersByUserId() {
        List<LiveOrder> orders = new ArrayList<>();
        orders.add(liveOrder);

        when(liveOrderMapper.selectList(any(QueryWrapper.class))).thenReturn(orders);

        List<LiveOrder> result = liveOrderService.getOrdersByUserId(111111111L);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        verify(liveOrderMapper, times(1)).selectList(any(QueryWrapper.class));
    }

    @Test
    public void testGetOrdersByGoodsId() {
        List<LiveOrder> orders = new ArrayList<>();
        orders.add(liveOrder);

        when(liveOrderMapper.selectList(any(QueryWrapper.class))).thenReturn(orders);

        List<LiveOrder> result = liveOrderService.getOrdersByGoodsId(222222222L);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        verify(liveOrderMapper, times(1)).selectList(any(QueryWrapper.class));
    }

    @Test
    public void testUpdateOrderStatus() {
        when(liveOrderMapper.selectById(anyLong())).thenReturn(liveOrder);
        when(liveOrderMapper.updateById(any(LiveOrder.class))).thenReturn(1);

        boolean result = liveOrderService.updateOrderStatus(123456789L, 2);
        Assertions.assertTrue(result);
        Assertions.assertEquals(2, liveOrder.getOrderStatus());
        verify(liveOrderMapper, times(1)).updateById(any(LiveOrder.class));

        // 测试更新失败
        when(liveOrderMapper.selectById(anyLong())).thenReturn(null);

        result = liveOrderService.updateOrderStatus(123456789L, 2);
        Assertions.assertFalse(result);
    }

    @Test
    public void testUpdatePayStatus() {
        when(liveOrderMapper.selectById(anyLong())).thenReturn(liveOrder);
        when(liveOrderMapper.updateById(any(LiveOrder.class))).thenReturn(1);

        boolean result = liveOrderService.updatePayStatus(123456789L, 1);
        Assertions.assertTrue(result);
        Assertions.assertEquals(1, liveOrder.getPayStatus());
        verify(liveOrderMapper, times(1)).updateById(any(LiveOrder.class));

        // 测试更新失败
        when(liveOrderMapper.selectById(anyLong())).thenReturn(null);

        result = liveOrderService.updatePayStatus(123456789L, 1);
        Assertions.assertFalse(result);
    }

    @Test
    public void testUpdateRefundStatus() {
        when(liveOrderMapper.selectById(anyLong())).thenReturn(liveOrder);
        when(liveOrderMapper.updateById(any(LiveOrder.class))).thenReturn(1);

        boolean result = liveOrderService.updateRefundStatus(123456789L, 1);
        Assertions.assertTrue(result);
        Assertions.assertEquals(1, liveOrder.getRefundStatus());
        verify(liveOrderMapper, times(1)).updateById(any(LiveOrder.class));

        // 测试更新失败
        when(liveOrderMapper.selectById(anyLong())).thenReturn(null);

        result = liveOrderService.updateRefundStatus(123456789L, 1);
        Assertions.assertFalse(result);
    }

    @Test
    public void testDeleteOrder() {
        when(liveOrderMapper.selectById(anyLong())).thenReturn(liveOrder);
        when(liveOrderMapper.deleteById(anyLong())).thenReturn(1);

        boolean result = liveOrderService.deleteOrder(123456789L);
        Assertions.assertTrue(result);
        verify(liveOrderMapper, times(1)).deleteById(anyLong());

        // 测试删除失败
        when(liveOrderMapper.selectById(anyLong())).thenReturn(null);

        result = liveOrderService.deleteOrder(123456789L);
        Assertions.assertFalse(result);
    }

    @Test
    public void testCountOrdersByRoomId() {
        when(liveOrderMapper.selectCount(any(QueryWrapper.class))).thenReturn(10L);

        Long result = liveOrderService.countOrdersByRoomId("room123");
        Assertions.assertEquals(10L, result);
        verify(liveOrderMapper, times(1)).selectCount(any(QueryWrapper.class));
    }

    @Test
    public void testCountOrdersByLiveId() {
        when(liveOrderMapper.selectCount(any(QueryWrapper.class))).thenReturn(10L);

        Long result = liveOrderService.countOrdersByLiveId(987654321L);
        Assertions.assertEquals(10L, result);
        verify(liveOrderMapper, times(1)).selectCount(any(QueryWrapper.class));
    }

    @Test
    public void testCountOrdersByUserId() {
        when(liveOrderMapper.selectCount(any(QueryWrapper.class))).thenReturn(10L);

        Long result = liveOrderService.countOrdersByUserId(111111111L);
        Assertions.assertEquals(10L, result);
        verify(liveOrderMapper, times(1)).selectCount(any(QueryWrapper.class));
    }

    @Test
    public void testCountOrdersByGoodsId() {
        when(liveOrderMapper.selectCount(any(QueryWrapper.class))).thenReturn(10L);

        Long result = liveOrderService.countOrdersByGoodsId(222222222L);
        Assertions.assertEquals(10L, result);
        verify(liveOrderMapper, times(1)).selectCount(any(QueryWrapper.class));
    }

    @Test
    public void testGetTotalAmountByRoomId() {
        when(liveOrderMapper.selectList(any(QueryWrapper.class))).thenReturn(List.of(liveOrder));

        BigDecimal result = liveOrderService.getTotalAmountByRoomId("room123");
        Assertions.assertEquals(new BigDecimal(99.99), result);
        verify(liveOrderMapper, times(1)).selectList(any(QueryWrapper.class));
    }

    @Test
    public void testGetTotalAmountByLiveId() {
        when(liveOrderMapper.selectList(any(QueryWrapper.class))).thenReturn(List.of(liveOrder));

        BigDecimal result = liveOrderService.getTotalAmountByLiveId(987654321L);
        Assertions.assertEquals(new BigDecimal(99.99), result);
        verify(liveOrderMapper, times(1)).selectList(any(QueryWrapper.class));
    }

    @Test
    public void testGetTotalAmountByUserId() {
        when(liveOrderMapper.selectList(any(QueryWrapper.class))).thenReturn(List.of(liveOrder));

        BigDecimal result = liveOrderService.getTotalAmountByUserId(111111111L);
        Assertions.assertEquals(new BigDecimal(99.99), result);
        verify(liveOrderMapper, times(1)).selectList(any(QueryWrapper.class));
    }

    @Test
    public void testGetTotalAmountByGoodsId() {
        when(liveOrderMapper.selectList(any(QueryWrapper.class))).thenReturn(List.of(liveOrder));

        BigDecimal result = liveOrderService.getTotalAmountByGoodsId(222222222L);
        Assertions.assertEquals(new BigDecimal(99.99), result);
        verify(liveOrderMapper, times(1)).selectList(any(QueryWrapper.class));
    }
}
