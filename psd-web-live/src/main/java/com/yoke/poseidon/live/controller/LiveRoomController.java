package com.yoke.poseidon.live.controller;

import com.yoke.poseidon.live.dto.LiveRoomDto;
import com.yoke.poseidon.live.service.LiveRoomService;
import com.yoke.poseidon.live.common.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 直播房间Controller
 * @Author Yoke
 * @Date 2024/05/20 下午2:20
 */
@RestController
@RequestMapping("/live/room")
@Api(tags = "直播房间管理")
public class LiveRoomController {

    @Autowired
    private LiveRoomService liveRoomService;

    @PostMapping("/create")
    @ApiOperation("创建直播房间")
    public Result<String> createLiveRoom(@RequestBody LiveRoomDto liveRoomDto) {
        try {
            String roomId = liveRoomService.createLiveRoom(liveRoomDto);
            return Result.success(roomId, "直播房间创建成功");
        } catch (Exception e) {
            return Result.error("直播房间创建失败：" + e.getMessage());
        }
    }

    @GetMapping("/get/{roomId}")
    @ApiOperation("根据房间ID查询直播房间")
    @ApiImplicitParam(name = "roomId", value = "房间ID", required = true, dataType = "String", paramType = "path")
    public Result<LiveRoomDto> getLiveRoomByRoomId(@PathVariable String roomId) {
        try {
            LiveRoomDto liveRoomDto = liveRoomService.getLiveRoomByRoomId(roomId);
            if (liveRoomDto == null) {
                return Result.error("直播房间不存在");
            }
            return Result.success(liveRoomDto, "查询成功");
        } catch (Exception e) {
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    @GetMapping("/getByHost/{hostId}")
    @ApiOperation("根据主播ID查询直播房间")
    @ApiImplicitParam(name = "hostId", value = "主播ID", required = true, dataType = "Long", paramType = "path")
    public Result<List<LiveRoomDto>> getLiveRoomsByHostId(@PathVariable Long hostId) {
        try {
            List<LiveRoomDto> liveRoomDtos = liveRoomService.getLiveRoomsByHostId(hostId);
            return Result.success(liveRoomDtos, "查询成功");
        } catch (Exception e) {
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    @GetMapping("/getByStatus/{status}")
    @ApiOperation("根据状态查询直播房间")
    @ApiImplicitParam(name = "status", value = "房间状态：0-未开播，1-直播中，2-已结束", required = true, dataType = "Integer", paramType = "path")
    public Result<List<LiveRoomDto>> getLiveRoomsByStatus(@PathVariable Integer status) {
        try {
            List<LiveRoomDto> liveRoomDtos = liveRoomService.getLiveRoomsByStatus(status);
            return Result.success(liveRoomDtos, "查询成功");
        } catch (Exception e) {
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    @PutMapping("/update")
    @ApiOperation("更新直播房间信息")
    public Result<Boolean> updateLiveRoom(@RequestBody LiveRoomDto liveRoomDto) {
        try {
            boolean result = liveRoomService.updateLiveRoom(liveRoomDto);
            if (result) {
                return Result.success(true, "更新成功");
            } else {
                return Result.error("更新失败");
            }
        } catch (Exception e) {
            return Result.error("更新失败：" + e.getMessage());
        }
    }

    @PutMapping("/start/{roomId}")
    @ApiOperation("开始直播")
    @ApiImplicitParam(name = "roomId", value = "房间ID", required = true, dataType = "String", paramType = "path")
    public Result<Boolean> startLive(@PathVariable String roomId) {
        try {
            boolean result = liveRoomService.startLive(roomId);
            if (result) {
                return Result.success(true, "直播已开始");
            } else {
                return Result.error("直播开始失败");
            }
        } catch (Exception e) {
            return Result.error("直播开始失败：" + e.getMessage());
        }
    }

    @PutMapping("/end/{roomId}")
    @ApiOperation("结束直播")
    @ApiImplicitParam(name = "roomId", value = "房间ID", required = true, dataType = "String", paramType = "path")
    public Result<Boolean> endLive(@PathVariable String roomId) {
        try {
            boolean result = liveRoomService.endLive(roomId);
            if (result) {
                return Result.success(true, "直播已结束");
            } else {
                return Result.error("直播结束失败");
            }
        } catch (Exception e) {
            return Result.error("直播结束失败：" + e.getMessage());
        }
    }

    @PutMapping("/updateViewCount/{roomId}/{viewCount}")
    @ApiOperation("更新观看人数")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "roomId", value = "房间ID", required = true, dataType = "String", paramType = "path"),
            @ApiImplicitParam(name = "viewCount", value = "观看人数", required = true, dataType = "Integer", paramType = "path")
    })
    public Result<Boolean> updateViewCount(@PathVariable String roomId, @PathVariable Integer viewCount) {
        try {
            boolean result = liveRoomService.updateViewCount(roomId, viewCount);
            if (result) {
                return Result.success(true, "观看人数更新成功");
            } else {
                return Result.error("观看人数更新失败");
            }
        } catch (Exception e) {
            return Result.error("观看人数更新失败：" + e.getMessage());
        }
    }

    @PutMapping("/updateLikeCount/{roomId}/{likeCount}")
    @ApiOperation("更新点赞数")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "roomId", value = "房间ID", required = true, dataType = "String", paramType = "path"),
            @ApiImplicitParam(name = "likeCount", value = "点赞数", required = true, dataType = "Integer", paramType = "path")
    })
    public Result<Boolean> updateLikeCount(@PathVariable String roomId, @PathVariable Integer likeCount) {
        try {
            boolean result = liveRoomService.updateLikeCount(roomId, likeCount);
            if (result) {
                return Result.success(true, "点赞数更新成功");
            } else {
                return Result.error("点赞数更新失败");
            }
        } catch (Exception e) {
            return Result.error("点赞数更新失败：" + e.getMessage());
        }
    }

    @PutMapping("/updateCommentCount/{roomId}/{commentCount}")
    @ApiOperation("更新评论数")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "roomId", value = "房间ID", required = true, dataType = "String", paramType = "path"),
            @ApiImplicitParam(name = "commentCount", value = "评论数", required = true, dataType = "Integer", paramType = "path")
    })
    public Result<Boolean> updateCommentCount(@PathVariable String roomId, @PathVariable Integer commentCount) {
        try {
            boolean result = liveRoomService.updateCommentCount(roomId, commentCount);
            if (result) {
                return Result.success(true, "评论数更新成功");
            } else {
                return Result.error("评论数更新失败");
            }
        } catch (Exception e) {
            return Result.error("评论数更新失败：" + e.getMessage());
        }
    }

    @GetMapping("/getAll")
    @ApiOperation("获取所有直播房间")
    public Result<List<LiveRoomDto>> getAllLiveRooms() {
        try {
            List<LiveRoomDto> liveRoomDtos = liveRoomService.getAllLiveRooms();
            return Result.success(liveRoomDtos, "查询成功");
        } catch (Exception e) {
            return Result.error("查询失败：" + e.getMessage());
        }
    }
}
