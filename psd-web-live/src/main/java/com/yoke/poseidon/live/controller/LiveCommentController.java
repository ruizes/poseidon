package com.yoke.poseidon.live.controller;

import com.yoke.poseidon.live.service.LiveCommentService;
import com.yoke.poseidon.live.dto.LiveCommentDto;
import com.yoke.poseidon.live.dto.PageResult;
import com.yoke.poseidon.live.common.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 直播评论Controller
 * @Author Yoke
 * @Date 2024/05/20 下午3:25
 */
@RestController
@RequestMapping("/live/comment")
@Api(tags = "直播评论管理")
public class LiveCommentController {

    @Autowired
    private LiveCommentService liveCommentService;

    @PostMapping("/add")
    @ApiOperation("发表评论")
    public Result<Long> addComment(@RequestBody LiveCommentDto liveCommentDto) {
        Long commentId = liveCommentService.addComment(liveCommentDto);
        return Result.success(commentId, "评论发表成功");
    }

    @PostMapping("/reply")
    @ApiOperation("回复评论")
    public Result<Long> replyComment(@RequestBody LiveCommentDto liveCommentDto) {
        Long commentId = liveCommentService.replyComment(liveCommentDto);
        return Result.success(commentId, "评论回复成功");
    }

    @GetMapping("/room/{roomId}")
    @ApiOperation("根据房间ID查询直播评论")
    public Result<List<LiveCommentDto>> getCommentsByRoomId(@PathVariable String roomId) {
        List<LiveCommentDto> liveCommentDtos = liveCommentService.getCommentsByRoomId(roomId);
        return Result.success(liveCommentDtos, "查询成功");
    }

    @GetMapping("/room/{roomId}/page")
    @ApiOperation("根据房间ID分页查询直播评论")
    public Result<PageResult<LiveCommentDto>> getCommentsByRoomIdWithPage(@PathVariable String roomId, 
                                                                          @RequestParam(defaultValue = "1") Integer page, 
                                                                          @RequestParam(defaultValue = "20") Integer size) {
        PageResult<LiveCommentDto> pageResult = liveCommentService.getCommentsByRoomIdWithPage(roomId, page, size);
        return Result.success(pageResult, "查询成功");
    }

    @GetMapping("/live/{liveId}")
    @ApiOperation("根据直播ID查询直播评论")
    public Result<List<LiveCommentDto>> getCommentsByLiveId(@PathVariable Long liveId) {
        List<LiveCommentDto> liveCommentDtos = liveCommentService.getCommentsByLiveId(liveId);
        return Result.success(liveCommentDtos, "查询成功");
    }

    @GetMapping("/user/{userId}")
    @ApiOperation("根据用户ID查询直播评论")
    public Result<List<LiveCommentDto>> getCommentsByUserId(@PathVariable Long userId) {
        List<LiveCommentDto> liveCommentDtos = liveCommentService.getCommentsByUserId(userId);
        return Result.success(liveCommentDtos, "查询成功");
    }

    @GetMapping("/parent/{parentId}")
    @ApiOperation("根据父评论ID查询直播评论")
    public Result<List<LiveCommentDto>> getCommentsByParentId(@PathVariable Long parentId) {
        List<LiveCommentDto> liveCommentDtos = liveCommentService.getCommentsByParentId(parentId);
        return Result.success(liveCommentDtos, "查询成功");
    }

    @PutMapping("/{id}/likeCount")
    @ApiOperation("更新评论点赞数")
    public Result<Boolean> updateLikeCount(@PathVariable Long id, @RequestParam Integer likeCount) {
        boolean result = liveCommentService.updateLikeCount(id, likeCount);
        return result ? Result.success(true, "更新成功") : Result.failed("更新失败");
    }

    @DeleteMapping("/{id}")
    @ApiOperation("删除评论")
    public Result<Boolean> deleteComment(@PathVariable Long id) {
        boolean result = liveCommentService.deleteComment(id);
        return result ? Result.success(true, "删除成功") : Result.failed("删除失败");
    }

    @DeleteMapping("/room/{roomId}")
    @ApiOperation("删除房间内的所有评论")
    public Result<Boolean> deleteCommentsByRoomId(@PathVariable String roomId) {
        boolean result = liveCommentService.deleteCommentsByRoomId(roomId);
        return result ? Result.success(true, "删除成功") : Result.failed("删除失败");
    }

    @GetMapping("/room/{roomId}/count")
    @ApiOperation("查询房间内的评论总数")
    public Result<Integer> countCommentsByRoomId(@PathVariable String roomId) {
        Integer count = liveCommentService.countCommentsByRoomId(roomId);
        return Result.success(count, "查询成功");
    }
}
