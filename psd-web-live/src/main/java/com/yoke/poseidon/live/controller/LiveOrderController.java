package com.yoke.poseidon.live.controller;

import com.yoke.poseidon.live.service.LiveOrderService;
import com.yoke.poseidon.live.dto.LiveOrderDto;
import com.yoke.poseidon.live.common.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

/**
 * 直播订单Controller
 * @Author Yoke
 * @Date 2024/05/20 下午4:00
 */
@RestController
@RequestMapping("/live/order")
@Api(tags = "直播订单管理")
public class LiveOrderController {

    @Autowired
    private LiveOrderService liveOrderService;

    @PostMapping("/sync")
    @ApiOperation("同步订单")
    public Result<Boolean> syncOrder(@RequestBody LiveOrderDto liveOrderDto) {
        boolean result = liveOrderService.syncOrder(liveOrderDto);
        return result ? Result.success(true, "订单同步成功") : Result.failed("订单同步失败");
    }

    @PostMapping("/sync/batch")
    @ApiOperation("批量同步订单")
    public Result<Boolean> syncOrders(@RequestBody List<LiveOrderDto> liveOrderDtos) {
        boolean result = liveOrderService.syncOrders(liveOrderDtos);
        return result ? Result.success(true, "订单批量同步成功") : Result.failed("订单批量同步失败");
    }

    @GetMapping("/room/{roomId}")
    @ApiOperation("根据房间ID查询直播订单")
    public Result<List<LiveOrderDto>> getOrdersByRoomId(@PathVariable String roomId) {
        List<LiveOrderDto> liveOrderDtos = liveOrderService.getOrdersByRoomId(roomId);
        return Result.success(liveOrderDtos, "查询成功");
    }

    @GetMapping("/live/{liveId}")
    @ApiOperation("根据直播ID查询直播订单")
    public Result<List<LiveOrderDto>> getOrdersByLiveId(@PathVariable Long liveId) {
        List<LiveOrderDto> liveOrderDtos = liveOrderService.getOrdersByLiveId(liveId);
        return Result.success(liveOrderDtos, "查询成功");
    }

    @GetMapping("/order/{orderId}")
    @ApiOperation("根据订单ID查询直播订单")
    public Result<LiveOrderDto> getOrderByOrderId(@PathVariable Long orderId) {
        LiveOrderDto liveOrderDto = liveOrderService.getOrderByOrderId(orderId);
        return Result.success(liveOrderDto, "查询成功");
    }

    @GetMapping("/user/{userId}")
    @ApiOperation("根据用户ID查询直播订单")
    public Result<List<LiveOrderDto>> getOrdersByUserId(@PathVariable Long userId) {
        List<LiveOrderDto> liveOrderDtos = liveOrderService.getOrdersByUserId(userId);
        return Result.success(liveOrderDtos, "查询成功");
    }

    @GetMapping("/goods/{goodsId}")
    @ApiOperation("根据商品ID查询直播订单")
    public Result<List<LiveOrderDto>> getOrdersByGoodsId(@PathVariable Long goodsId) {
        List<LiveOrderDto> liveOrderDtos = liveOrderService.getOrdersByGoodsId(goodsId);
        return Result.success(liveOrderDtos, "查询成功");
    }

    @GetMapping("/room/{roomId}/orderStatus/{orderStatus}")
    @ApiOperation("根据房间ID和订单状态查询直播订单")
    public Result<List<LiveOrderDto>> getOrdersByRoomIdAndOrderStatus(@PathVariable String roomId, 
                                                                      @PathVariable Integer orderStatus) {
        List<LiveOrderDto> liveOrderDtos = liveOrderService.getOrdersByRoomIdAndOrderStatus(roomId, orderStatus);
        return Result.success(liveOrderDtos, "查询成功");
    }

    @GetMapping("/room/{roomId}/payStatus/{payStatus}")
    @ApiOperation("根据房间ID和支付状态查询直播订单")
    public Result<List<LiveOrderDto>> getOrdersByRoomIdAndPayStatus(@PathVariable String roomId, 
                                                                   @PathVariable Integer payStatus) {
        List<LiveOrderDto> liveOrderDtos = liveOrderService.getOrdersByRoomIdAndPayStatus(roomId, payStatus);
        return Result.success(liveOrderDtos, "查询成功");
    }

    @PutMapping("/{orderId}/orderStatus/{orderStatus}")
    @ApiOperation("更新订单状态")
    public Result<Boolean> updateOrderStatus(@PathVariable Long orderId, @PathVariable Integer orderStatus) {
        boolean result = liveOrderService.updateOrderStatus(orderId, orderStatus);
        return result ? Result.success(true, "订单状态更新成功") : Result.failed("订单状态更新失败");
    }

    @PutMapping("/{orderId}/payStatus/{payStatus}")
    @ApiOperation("更新支付状态")
    public Result<Boolean> updatePayStatus(@PathVariable Long orderId, @PathVariable Integer payStatus) {
        boolean result = liveOrderService.updatePayStatus(orderId, payStatus);
        return result ? Result.success(true, "支付状态更新成功") : Result.failed("支付状态更新失败");
    }

    @PutMapping("/{orderId}/refundStatus/{refundStatus}")
    @ApiOperation("更新退款状态")
    public Result<Boolean> updateRefundStatus(@PathVariable Long orderId, @PathVariable Integer refundStatus) {
        boolean result = liveOrderService.updateRefundStatus(orderId, refundStatus);
        return result ? Result.success(true, "退款状态更新成功") : Result.failed("退款状态更新失败");
    }

    @DeleteMapping("/{id}")
    @ApiOperation("删除订单")
    public Result<Boolean> deleteOrder(@PathVariable Long id) {
        boolean result = liveOrderService.deleteOrder(id);
        return result ? Result.success(true, "订单删除成功") : Result.failed("订单删除失败");
    }

    @DeleteMapping("/room/{roomId}")
    @ApiOperation("删除房间内的所有订单")
    public Result<Boolean> deleteOrdersByRoomId(@PathVariable String roomId) {
        boolean result = liveOrderService.deleteOrdersByRoomId(roomId);
        return result ? Result.success(true, "房间订单删除成功") : Result.failed("房间订单删除失败");
    }

    @GetMapping("/room/{roomId}/count")
    @ApiOperation("查询房间内的订单总数")
    public Result<Integer> countOrdersByRoomId(@PathVariable String roomId) {
        Integer count = liveOrderService.countOrdersByRoomId(roomId);
        return Result.success(count, "查询成功");
    }

    @GetMapping("/room/{roomId}/sum")
    @ApiOperation("查询房间内的订单总金额")
    public Result<BigDecimal> sumTotalAmountByRoomId(@PathVariable String roomId) {
        BigDecimal sum = liveOrderService.sumTotalAmountByRoomId(roomId);
        return Result.success(sum, "查询成功");
    }
}
