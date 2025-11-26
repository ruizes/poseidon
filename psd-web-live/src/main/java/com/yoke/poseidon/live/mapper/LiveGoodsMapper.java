package com.yoke.poseidon.live.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yoke.poseidon.live.entity.LiveGoods;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 直播商品Mapper接口
 * @Author Yoke
 * @Date 2024/05/20 下午2:40
 */
@Mapper
public interface LiveGoodsMapper extends BaseMapper<LiveGoods> {

    /**
     * 根据房间ID查询直播商品
     * @param roomId 房间ID
     * @return 直播商品列表
     */
    List<LiveGoods> selectByRoomId(@Param("roomId") String roomId);

    /**
     * 根据房间ID和上架状态查询直播商品
     * @param roomId 房间ID
     * @param isOnShelf 是否上架：0-下架，1-上架
     * @return 直播商品列表
     */
    List<LiveGoods> selectByRoomIdAndOnShelf(@Param("roomId") String roomId, @Param("isOnShelf") Integer isOnShelf);

    /**
     * 根据直播ID查询直播商品
     * @param liveId 直播ID
     * @return 直播商品列表
     */
    List<LiveGoods> selectByLiveId(@Param("liveId") Long liveId);

    /**
     * 根据商品ID查询直播商品
     * @param goodsId 商品ID
     * @return 直播商品列表
     */
    List<LiveGoods> selectByGoodsId(@Param("goodsId") Long goodsId);

    /**
     * 更新商品上架状态
     * @param id 商品ID
     * @param isOnShelf 是否上架：0-下架，1-上架
     * @return 更新结果
     */
    int updateOnShelfStatus(@Param("id") Long id, @Param("isOnShelf") Integer isOnShelf);

    /**
     * 更新商品排序
     * @param id 商品ID
     * @param sortOrder 排序顺序
     * @return 更新结果
     */
    int updateSortOrder(@Param("id") Long id, @Param("sortOrder") Integer sortOrder);

    /**
     * 删除房间内的所有商品
     * @param roomId 房间ID
     * @return 删除结果
     */
    int deleteByRoomId(@Param("roomId") String roomId);
}
