package com.yoke.poseidon.live.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yoke.poseidon.live.entity.LiveRoom;
import com.yoke.poseidon.live.entity.LiveProduct;
import com.yoke.poseidon.live.entity.LiveMessage;

import java.util.List;

/**
 * <p>
 * 直播间表 服务类
 * </p>
 *
 * @author yoke
 * @since 2024-05-20
 */
public interface LiveRoomService extends IService<LiveRoom> {

    /**
     * 创建直播间
     *
     * @param liveRoom 直播间信息
     * @return 直播间信息
     */
    LiveRoom createLiveRoom(LiveRoom liveRoom);

    /**
     * 开始直播
     *
     * @param liveRoomId 直播间ID
     * @return 直播间信息
     */
    LiveRoom startLive(Long liveRoomId);

    /**
     * 结束直播
     *
     * @param liveRoomId 直播间ID
     * @return 直播间信息
     */
    LiveRoom endLive(Long liveRoomId);

    /**
     * 获取直播间列表
     *
     * @param status 直播间状态（可选）
     * @return 直播间列表
     */
    List<LiveRoom> getLiveRoomList(Integer status);

    /**
     * 获取直播间详情
     *
     * @param liveRoomId 直播间ID
     * @return 直播间详情
     */
    LiveRoom getLiveRoomDetail(Long liveRoomId);

    /**
     * 挂载商品到直播间
     *
     * @param liveProduct 直播商品信息
     * @return 直播商品信息
     */
    LiveProduct addProductToLive(LiveProduct liveProduct);

    /**
     * 从直播间移除商品
     *
     * @param liveProductId 直播商品ID
     * @return 操作结果
     */
    boolean removeProductFromLive(Long liveProductId);

    /**
     * 获取直播间商品列表
     *
     * @param liveRoomId 直播间ID
     * @return 直播商品列表
     */
    List<LiveProduct> getLiveProductList(Long liveRoomId);

    /**
     * 发送直播消息
     *
     * @param liveMessage 直播消息信息
     * @return 直播消息信息
     */
    LiveMessage sendLiveMessage(LiveMessage liveMessage);

    /**
     * 获取直播消息列表
     *
     * @param liveRoomId 直播间ID
     * @param lastMessageId 最后一条消息ID（可选，用于分页）
     * @param limit 限制数量
     * @return 直播消息列表
     */
    List<LiveMessage> getLiveMessageList(Long liveRoomId, Long lastMessageId, Integer limit);

    /**
     * 增加直播间观看人数
     *
     * @param liveRoomId 直播间ID
     * @return 操作结果
     */
    boolean increaseViewerCount(Long liveRoomId);

    /**
     * 减少直播间观看人数
     *
     * @param liveRoomId 直播间ID
     * @return 操作结果
     */
    boolean decreaseViewerCount(Long liveRoomId);

    /**
     * 增加直播间点赞数
     *
     * @param liveRoomId 直播间ID
     * @param count 增加数量
     * @return 操作结果
     */
    boolean increaseLikeCount(Long liveRoomId, Integer count);

}
