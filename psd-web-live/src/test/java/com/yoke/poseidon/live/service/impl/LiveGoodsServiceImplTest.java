package com.yoke.poseidon.live.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.yoke.poseidon.live.entity.LiveGoods;
import com.yoke.poseidon.live.mapper.LiveGoodsMapper;
import com.yoke.poseidon.live.service.LiveGoodsService;
import com.yoke.poseidon.live.dto.LiveGoodsDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.*;

/**
 * 直播商品服务实现类测试
 * @Author Yoke
 * @Date 2024/05/20 下午4:40
 */
@ExtendWith(MockitoExtension.class)
public class LiveGoodsServiceImplTest {

    @Mock
    private LiveGoodsMapper liveGoodsMapper;

    @Mock
    private ModelMapper modelMapper;

    @InjectMocks
    private LiveGoodsServiceImpl liveGoodsService;

    private LiveGoods liveGoods;
    private LiveGoodsDto liveGoodsDto;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        liveGoods = new LiveGoods();
        liveGoods.setId(1L);
        liveGoods.setLiveId(123456789L);
        liveGoods.setRoomId("room123");
        liveGoods.setGoodsId(222222222L);
        liveGoods.setGoodsName("测试商品");
        liveGoods.setGoodsPrice(new BigDecimal(99.99));
        liveGoods.setGoodsImage("https://example.com/image.jpg");
        liveGoods.setGoodsUrl("https://example.com/goods/123");
        liveGoods.setSortOrder(1);
        liveGoods.setIsOnShelf(1);

        liveGoodsDto = new LiveGoodsDto();
        liveGoodsDto.setId(1L);
        liveGoodsDto.setLiveId(123456789L);
        liveGoodsDto.setRoomId("room123");
        liveGoodsDto.setGoodsId(222222222L);
        liveGoodsDto.setGoodsName("测试商品");
        liveGoodsDto.setGoodsPrice(new BigDecimal(99.99));
        liveGoodsDto.setGoodsImage("https://example.com/image.jpg");
        liveGoodsDto.setGoodsUrl("https://example.com/goods/123");
        liveGoodsDto.setSortOrder(1);
        liveGoodsDto.setIsOnShelf(1);

        when(modelMapper.map(liveGoodsDto, LiveGoods.class)).thenReturn(liveGoods);
        when(modelMapper.map(liveGoods, LiveGoodsDto.class)).thenReturn(liveGoodsDto);
    }

    @Test
    public void testMountGoods() {
        when(liveGoodsMapper.insert(any(LiveGoods.class))).thenReturn(1);

        boolean result = liveGoodsService.mountGoods(liveGoodsDto);
        Assertions.assertTrue(result);
        verify(liveGoodsMapper, times(1)).insert(any(LiveGoods.class));

        // 测试挂载失败
        when(liveGoodsMapper.insert(any(LiveGoods.class))).thenReturn(0);

        result = liveGoodsService.mountGoods(liveGoodsDto);
        Assertions.assertFalse(result);
    }

    @Test
    public void testBatchMountGoods() {
        List<LiveGoodsDto> liveGoodsDtos = new ArrayList<>();
        liveGoodsDtos.add(liveGoodsDto);

        List<LiveGoods> liveGoodsList = new ArrayList<>();
        liveGoodsList.add(liveGoods);

        when(modelMapper.map(any(LiveGoodsDto.class), eq(LiveGoods.class))).thenReturn(liveGoods);
        when(liveGoodsMapper.insertBatchSomeColumn(anyList())).thenReturn(1);

        boolean result = liveGoodsService.batchMountGoods(liveGoodsDtos);
        Assertions.assertTrue(result);
        verify(liveGoodsMapper, times(1)).insertBatchSomeColumn(anyList());

        // 测试批量挂载失败
        when(liveGoodsMapper.insertBatchSomeColumn(anyList())).thenReturn(0);

        result = liveGoodsService.batchMountGoods(liveGoodsDtos);
        Assertions.assertFalse(result);
    }

    @Test
    public void testGetLiveGoodsByRoomId() {
        List<LiveGoods> liveGoodsList = new ArrayList<>();
        liveGoodsList.add(liveGoods);

        when(liveGoodsMapper.selectByRoomId(anyString())).thenReturn(liveGoodsList);

        List<LiveGoodsDto> result = liveGoodsService.getLiveGoodsByRoomId("room123");
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        verify(liveGoodsMapper, times(1)).selectByRoomId(anyString());
    }

    @Test
    public void testGetOnShelfLiveGoodsByRoomId() {
        List<LiveGoods> liveGoodsList = new ArrayList<>();
        liveGoodsList.add(liveGoods);

        when(liveGoodsMapper.selectByRoomIdAndOnShelf(anyString(), eq(1))).thenReturn(liveGoodsList);

        List<LiveGoodsDto> result = liveGoodsService.getOnShelfLiveGoodsByRoomId("room123");
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        verify(liveGoodsMapper, times(1)).selectByRoomIdAndOnShelf(anyString(), eq(1));
    }

    @Test
    public void testGetLiveGoodsByLiveId() {
        List<LiveGoods> liveGoodsList = new ArrayList<>();
        liveGoodsList.add(liveGoods);

        when(liveGoodsMapper.selectByLiveId(anyLong())).thenReturn(liveGoodsList);

        List<LiveGoodsDto> result = liveGoodsService.getLiveGoodsByLiveId(123456789L);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        verify(liveGoodsMapper, times(1)).selectByLiveId(anyLong());
    }

    @Test
    public void testGetLiveGoodsByGoodsId() {
        List<LiveGoods> liveGoodsList = new ArrayList<>();
        liveGoodsList.add(liveGoods);

        when(liveGoodsMapper.selectByGoodsId(anyLong())).thenReturn(liveGoodsList);

        List<LiveGoodsDto> result = liveGoodsService.getLiveGoodsByGoodsId(222222222L);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        verify(liveGoodsMapper, times(1)).selectByGoodsId(anyLong());
    }

    @Test
    public void testUpdateLiveGoods() {
        when(liveGoodsMapper.updateById(any(LiveGoods.class))).thenReturn(1);

        boolean result = liveGoodsService.updateLiveGoods(liveGoodsDto);
        Assertions.assertTrue(result);
        verify(liveGoodsMapper, times(1)).updateById(any(LiveGoods.class));

        // 测试更新失败
        when(liveGoodsMapper.updateById(any(LiveGoods.class))).thenReturn(0);

        result = liveGoodsService.updateLiveGoods(liveGoodsDto);
        Assertions.assertFalse(result);
    }

    @Test
    public void testShelfGoods() {
        when(liveGoodsMapper.updateOnShelfStatus(anyLong(), eq(1))).thenReturn(1);

        boolean result = liveGoodsService.shelfGoods(1L);
        Assertions.assertTrue(result);
        verify(liveGoodsMapper, times(1)).updateOnShelfStatus(anyLong(), eq(1));

        // 测试上架失败
        when(liveGoodsMapper.updateOnShelfStatus(anyLong(), eq(1))).thenReturn(0);

        result = liveGoodsService.shelfGoods(1L);
        Assertions.assertFalse(result);
    }

    @Test
    public void testUnshelfGoods() {
        when(liveGoodsMapper.updateOnShelfStatus(anyLong(), eq(0))).thenReturn(1);

        boolean result = liveGoodsService.unshelfGoods(1L);
        Assertions.assertTrue(result);
        verify(liveGoodsMapper, times(1)).updateOnShelfStatus(anyLong(), eq(0));

        // 测试下架失败
        when(liveGoodsMapper.updateOnShelfStatus(anyLong(), eq(0))).thenReturn(0);

        result = liveGoodsService.unshelfGoods(1L);
        Assertions.assertFalse(result);
    }

    @Test
    public void testUpdateSortOrder() {
        when(liveGoodsMapper.updateSortOrder(anyLong(), anyInt())).thenReturn(1);

        boolean result = liveGoodsService.updateSortOrder(1L, 2);
        Assertions.assertTrue(result);
        verify(liveGoodsMapper, times(1)).updateSortOrder(anyLong(), anyInt());

        // 测试更新排序失败
        when(liveGoodsMapper.updateSortOrder(anyLong(), anyInt())).thenReturn(0);

        result = liveGoodsService.updateSortOrder(1L, 2);
        Assertions.assertFalse(result);
    }

    @Test
    public void testRemoveGoods() {
        when(liveGoodsMapper.deleteById(anyLong())).thenReturn(1);

        boolean result = liveGoodsService.removeGoods(1L);
        Assertions.assertTrue(result);
        verify(liveGoodsMapper, times(1)).deleteById(anyLong());

        // 测试移除失败
        when(liveGoodsMapper.deleteById(anyLong())).thenReturn(0);

        result = liveGoodsService.removeGoods(1L);
        Assertions.assertFalse(result);
    }

    @Test
    public void testClearGoodsByRoomId() {
        when(liveGoodsMapper.deleteByRoomId(anyString())).thenReturn(1);

        boolean result = liveGoodsService.clearGoodsByRoomId("room123");
        Assertions.assertTrue(result);
        verify(liveGoodsMapper, times(1)).deleteByRoomId(anyString());

        // 测试清空失败
        when(liveGoodsMapper.deleteByRoomId(anyString())).thenReturn(0);

        result = liveGoodsService.clearGoodsByRoomId("room123");
        Assertions.assertFalse(result);
    }
}