package com.yoke.poseidon.live.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yoke.poseidon.live.entity.LiveGoods;
import com.yoke.poseidon.live.dto.LiveGoodsDto;

import java.util.List;

/**
 * 直播商品Service接口
 * @Author Yoke
 * @Date 2024/05/20 下午2:45
 */
public interface LiveGoodsService extends IService<LiveGoods> {

    /**
     * 挂载商品到直播房间
     * @param liveGoodsDto 直播商品信息
     * @return 操作结果
     */
    boolean mountGoods(LiveGoodsDto liveGoodsDto);

    /**
     * 批量挂载商品到直播房间
     * @param liveGoodsDtos 直播商品信息列表
     * @return 操作结果
     */
    boolean batchMountGoods(List<LiveGoodsDto> liveGoodsDtos);

    /**
     * 根据房间ID查询直播商品
     * @param roomId 房间ID
     * @return 直播商品列表
     */
    List<LiveGoodsDto> getLiveGoodsByRoomId(String roomId);

    /**
     * 根据房间ID查询上架的直播商品
     * @param roomId 房间ID
     * @return 直播商品列表
     */
    List<LiveGoodsDto> getOnShelfLiveGoodsByRoomId(String roomId);

    /**
     * 根据直播ID查询直播商品
     * @param liveId 直播ID
     * @return 直播商品列表
     */
    List<LiveGoodsDto> getLiveGoodsByLiveId(Long liveId);

    /**
     * 根据商品ID查询直播商品
     * @param goodsId 商品ID
     * @return 直播商品列表
     */
    List<LiveGoodsDto> getLiveGoodsByGoodsId(Long goodsId);

    /**
     * 更新直播商品信息
     * @param liveGoodsDto 直播商品信息
     * @return 操作结果
     */
    boolean updateLiveGoods(LiveGoodsDto liveGoodsDto);

    /**
     * 上架商品
     * @param id 商品ID
     * @return 操作结果
     */
    boolean shelfGoods(Long id);

    /**
     * 下架商品
     * @param id 商品ID
     * @return 操作结果
     */
    boolean unshelfGoods(Long id);

    /**
     * 更新商品排序
     * @param id 商品ID
     * @param sortOrder 排序顺序
     * @return 操作结果
     */
    boolean updateSortOrder(Long id, Integer sortOrder);

    /**
     * 从直播房间移除商品
     * @param id 商品ID
     * @return 操作结果
     */
    boolean removeGoods(Long id);

    /**
     * 清空房间内的所有商品
     * @param roomId 房间ID
     * @return 操作结果
     */
    boolean clearGoodsByRoomId(String roomId);
}
