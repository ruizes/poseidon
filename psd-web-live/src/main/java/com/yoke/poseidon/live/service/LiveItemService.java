package com.yoke.poseidon.live.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yoke.poseidon.live.entity.LiveItem;

import java.util.List;

/**
 * <p>
 * 直播商品表 服务类
 * </p>
 *
 * @author Yoke
 * @since 2025-11-26
 */
public interface LiveItemService extends IService<LiveItem> {

    /**
     * 根据直播ID获取商品列表
     * @param liveId 直播ID
     * @return 商品列表
     */
    List<LiveItem> getItemsByLiveId(Long liveId);

}
