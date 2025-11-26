package com.yoke.poseidon.live.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.yoke.poseidon.live.entity.Live;
import com.yoke.poseidon.live.service.LiveService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * <p>
 * 直播表 前端控制器
 * </p>
 *
 * @author Yoke
 * @since 2025-11-26
 */
@RestController
@RequestMapping("/live")
@Api(value = "直播管理")
public class LiveController {

    private final LiveService liveService;

    @Autowired
    public LiveController(LiveService liveService) {
        this.liveService = liveService;
    }

    @ApiOperation(value = "获取直播列表", notes = "获取直播列表")
    @GetMapping("/list")
    public List<Live> getLiveList() {
        return liveService.list();
    }

    @ApiOperation(value = "分页获取直播列表", notes = "分页获取直播列表")
    @GetMapping("/page/{current}/{size}")
    public IPage<Live> getLivePage(@PathVariable Integer current, @PathVariable Integer size) {
        Page<Live> page = new Page<>(current, size);
        return liveService.page(page);
    }

    @ApiOperation(value = "根据ID获取直播信息", notes = "根据ID获取直播信息")
    @GetMapping("/{liveId}")
    public Live getLiveById(@PathVariable Long liveId) {
        return liveService.getById(liveId);
    }

    @ApiOperation(value = "创建直播", notes = "创建直播")
    @PostMapping
    public boolean createLive(@RequestBody Live live) {
        return liveService.save(live);
    }

    @ApiOperation(value = "更新直播", notes = "更新直播")
    @PutMapping
    public boolean updateLive(@RequestBody Live live) {
        return liveService.updateById(live);
    }

    @ApiOperation(value = "删除直播", notes = "删除直播")
    @DeleteMapping("/{liveId}")
    public boolean deleteLive(@PathVariable Long liveId) {
        return liveService.removeById(liveId);
    }

}
