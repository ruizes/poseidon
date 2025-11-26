package com.yoke.poseidon.live.controller;

import com.yoke.poseidon.live.entity.LiveComment;
import com.yoke.poseidon.live.service.LiveCommentService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 直播评论表 前端控制器
 * </p>
 *
 * @author Yoke
 * @since 2025-11-26
 */
@RestController
@RequestMapping("/liveComment")
@Api(value = "直播评论管理")
public class LiveCommentController {

    private final LiveCommentService liveCommentService;

    @Autowired
    public LiveCommentController(LiveCommentService liveCommentService) {
        this.liveCommentService = liveCommentService;
    }

    @ApiOperation(value = "根据直播ID获取评论列表", notes = "根据直播ID获取评论列表")
    @GetMapping("/list/{liveId}")
    public List<LiveComment> getCommentsByLiveId(@PathVariable Long liveId) {
        return liveCommentService.getCommentsByLiveId(liveId);
    }

    @ApiOperation(value = "根据评论ID获取回复列表", notes = "根据评论ID获取回复列表")
    @GetMapping("/replies/{commentId}")
    public List<LiveComment> getRepliesByCommentId(@PathVariable Long commentId) {
        return liveCommentService.getRepliesByCommentId(commentId);
    }

    @ApiOperation(value = "根据ID获取评论信息", notes = "根据ID获取评论信息")
    @GetMapping("/{commentId}")
    public LiveComment getLiveCommentById(@PathVariable Long commentId) {
        return liveCommentService.getById(commentId);
    }

    @ApiOperation(value = "添加直播评论", notes = "添加直播评论")
    @PostMapping
    public boolean addLiveComment(@RequestBody LiveComment liveComment) {
        return liveCommentService.save(liveComment);
    }

    @ApiOperation(value = "更新直播评论", notes = "更新直播评论")
    @PutMapping
    public boolean updateLiveComment(@RequestBody LiveComment liveComment) {
        return liveCommentService.updateById(liveComment);
    }

    @ApiOperation(value = "删除直播评论", notes = "删除直播评论")
    @DeleteMapping("/{commentId}")
    public boolean deleteLiveComment(@PathVariable Long commentId) {
        return liveCommentService.removeById(commentId);
    }

}
