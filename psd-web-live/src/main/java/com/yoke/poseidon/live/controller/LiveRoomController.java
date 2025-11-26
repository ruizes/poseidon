package com.yoke.poseidon.live.controller;

import com.yoke.poseidon.live.entity.LiveRoom;
import com.yoke.poseidon.live.entity.LiveProduct;
import com.yoke.poseidon.live.entity.LiveMessage;
import com.yoke.poseidon.live.service.LiveRoomService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 直播间表 前端控制器
 * </p>
 *
 * @author yoke
 * @since 2024-05-20
 */
@RestController
@RequestMapping("/live-room")
@Api(tags = "直播服务接口")
public class LiveRoomController {

    @Autowired
    private LiveRoomService liveRoomService;

    @PostMapping("/create")
    @ApiOperation("创建直播间")
    public ResponseEntity<LiveRoom> createLiveRoom(@RequestBody LiveRoom liveRoom) {
        LiveRoom createdLiveRoom = liveRoomService.createLiveRoom(liveRoom);
        return ResponseEntity.ok(createdLiveRoom);
    }

    @PostMapping("/{liveRoomId}/start")
    @ApiOperation("开始直播")
    public ResponseEntity<LiveRoom> startLive(@PathVariable Long liveRoomId) {
        LiveRoom liveRoom = liveRoomService.startLive(liveRoomId);
        return ResponseEntity.ok(liveRoom);
    }

    @PostMapping("/{liveRoomId}/end")
    @ApiOperation("结束直播")
    public ResponseEntity<LiveRoom> endLive(@PathVariable Long liveRoomId) {
        LiveRoom liveRoom = liveRoomService.endLive(liveRoomId);
        return ResponseEntity.ok(liveRoom);
    }

    @GetMapping("/list")
    @ApiOperation("获取直播间列表")
    public ResponseEntity<List<LiveRoom>> getLiveRoomList(@RequestParam(required = false) Integer status) {
        List<LiveRoom> liveRoomList = liveRoomService.getLiveRoomList(status);
        return ResponseEntity.ok(liveRoomList);
    }

    @GetMapping("/{liveRoomId}")
    @ApiOperation("获取直播间详情")
    public ResponseEntity<LiveRoom> getLiveRoomDetail(@PathVariable Long liveRoomId) {
        LiveRoom liveRoom = liveRoomService.getLiveRoomDetail(liveRoomId);
        return ResponseEntity.ok(liveRoom);
    }

    @PostMapping("/product/add")
    @ApiOperation("挂载商品到直播间")
    public ResponseEntity<LiveProduct> addProductToLive(@RequestBody LiveProduct liveProduct) {
        LiveProduct addedLiveProduct = liveRoomService.addProductToLive(liveProduct);
        return ResponseEntity.ok(addedLiveProduct);
    }

    @PostMapping("/product/{liveProductId}/remove")
    @ApiOperation("从直播间移除商品")
    public ResponseEntity<Boolean> removeProductFromLive(@PathVariable Long liveProductId) {
        boolean result = liveRoomService.removeProductFromLive(liveProductId);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{liveRoomId}/products")
    @ApiOperation("获取直播间商品列表")
    public ResponseEntity<List<LiveProduct>> getLiveProductList(@PathVariable Long liveRoomId) {
        List<LiveProduct> liveProductList = liveRoomService.getLiveProductList(liveRoomId);
        return ResponseEntity.ok(liveProductList);
    }

    @PostMapping("/message/send")
    @ApiOperation("发送直播消息")
    public ResponseEntity<LiveMessage> sendLiveMessage(@RequestBody LiveMessage liveMessage) {
        LiveMessage sentLiveMessage = liveRoomService.sendLiveMessage(liveMessage);
        return ResponseEntity.ok(sentLiveMessage);
    }

    @GetMapping("/{liveRoomId}/messages")
    @ApiOperation("获取直播消息列表")
    public ResponseEntity<List<LiveMessage>> getLiveMessageList(
            @PathVariable Long liveRoomId,
            @RequestParam(required = false) Long lastMessageId,
            @RequestParam(defaultValue = "50") Integer limit) {
        List<LiveMessage> liveMessageList = liveRoomService.getLiveMessageList(liveRoomId, lastMessageId, limit);
        return ResponseEntity.ok(liveMessageList);
    }

    @PostMapping("/{liveRoomId}/viewer/increase")
    @ApiOperation("增加直播间观看人数")
    public ResponseEntity<Boolean> increaseViewerCount(@PathVariable Long liveRoomId) {
        boolean result = liveRoomService.increaseViewerCount(liveRoomId);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/{liveRoomId}/viewer/decrease")
    @ApiOperation("减少直播间观看人数")
    public ResponseEntity<Boolean> decreaseViewerCount(@PathVariable Long liveRoomId) {
        boolean result = liveRoomService.decreaseViewerCount(liveRoomId);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/{liveRoomId}/like/increase")
    @ApiOperation("增加直播间点赞数")
    public ResponseEntity<Boolean> increaseLikeCount(@PathVariable Long liveRoomId, @RequestParam Integer count) {
        boolean result = liveRoomService.increaseLikeCount(liveRoomId, count);
        return ResponseEntity.ok(result);
    }

}
