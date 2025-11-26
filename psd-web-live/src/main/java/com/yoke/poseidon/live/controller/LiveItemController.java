package com.yoke.poseidon.live.controller;

import com.yoke.poseidon.live.entity.LiveItem;
import com.yoke.poseidon.live.service.LiveItemService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 直播商品表 前端控制器
 * </p>
 *
 * @author Yoke
 * @since 2025-11-26
 */
@RestController
@RequestMapping("/liveItem")
@Api(value = "直播商品管理")
public class LiveItemController {

    private final LiveItemService liveItemService;

    @Autowired
    public LiveItemController(LiveItemService liveItemService) {
        this.liveItemService = liveItemService;
    }

    @ApiOperation(value = "根据直播ID获取商品列表", notes = "根据直播ID获取商品列表")
    @GetMapping("/list/{liveId}")
    public List<LiveItem> getItemsByLiveId(@PathVariable Long liveId) {
        return liveItemService.getItemsByLiveId(liveId);
    }

    @ApiOperation(value = "根据ID获取直播商品信息", notes = "根据ID获取直播商品信息")
    @GetMapping("/{liveItemId}")
    public LiveItem getLiveItemById(@PathVariable Long liveItemId) {
        return liveItemService.getById(liveItemId);
    }

    @ApiOperation(value = "添加直播商品", notes = "添加直播商品")
    @PostMapping
    public boolean addLiveItem(@RequestBody LiveItem liveItem) {
        return liveItemService.save(liveItem);
    }

    @ApiOperation(value = "更新直播商品", notes = "更新直播商品")
    @PutMapping
    public boolean updateLiveItem(@RequestBody LiveItem liveItem) {
        return liveItemService.updateById(liveItem);
    }

    @ApiOperation(value = "删除直播商品", notes = "删除直播商品")
    @DeleteMapping("/{liveItemId}")
    public boolean deleteLiveItem(@PathVariable Long liveItemId) {
        return liveItemService.removeById(liveItemId);
    }

}
