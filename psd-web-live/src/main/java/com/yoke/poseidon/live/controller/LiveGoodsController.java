package com.yoke.poseidon.live.controller;

import com.yoke.poseidon.live.dto.LiveGoodsDto;
import com.yoke.poseidon.live.service.LiveGoodsService;
import com.yoke.poseidon.live.common.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 直播商品Controller
 * @Author Yoke
 * @Date 2024/05/20 下午2:55
 */
@RestController
@RequestMapping("/live/goods")
@Api(tags = "直播商品管理")
public class LiveGoodsController {

    @Autowired
    private LiveGoodsService liveGoodsService;

    @PostMapping("/mount")
    @ApiOperation("挂载商品到直播房间")
    public Result<Boolean> mountGoods(@RequestBody LiveGoodsDto liveGoodsDto) {
        try {
            boolean result = liveGoodsService.mountGoods(liveGoodsDto);
            if (result) {
                return Result.success(true, "商品挂载成功");
            } else {
                return Result.error("商品挂载失败");
            }
        } catch (Exception e) {
            return Result.error("商品挂载失败：" + e.getMessage());
        }
    }

    @PostMapping("/batchMount")
    @ApiOperation("批量挂载商品到直播房间")
    public Result<Boolean> batchMountGoods(@RequestBody List<LiveGoodsDto> liveGoodsDtos) {
        try {
            boolean result = liveGoodsService.batchMountGoods(liveGoodsDtos);
            if (result) {
                return Result.success(true, "商品批量挂载成功");
            } else {
                return Result.error("商品批量挂载失败");
            }
        } catch (Exception e) {
            return Result.error("商品批量挂载失败：" + e.getMessage());
        }
    }

    @GetMapping("/getByRoom/{roomId}")
    @ApiOperation("根据房间ID查询直播商品")
    @ApiImplicitParam(name = "roomId", value = "房间ID", required = true, dataType = "String", paramType = "path")
    public Result<List<LiveGoodsDto>> getLiveGoodsByRoomId(@PathVariable String roomId) {
        try {
            List<LiveGoodsDto> liveGoodsDtos = liveGoodsService.getLiveGoodsByRoomId(roomId);
            return Result.success(liveGoodsDtos, "查询成功");
        } catch (Exception e) {
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    @GetMapping("/getOnShelfByRoom/{roomId}")
    @ApiOperation("根据房间ID查询上架的直播商品")
    @ApiImplicitParam(name = "roomId", value = "房间ID", required = true, dataType = "String", paramType = "path")
    public Result<List<LiveGoodsDto>> getOnShelfLiveGoodsByRoomId(@PathVariable String roomId) {
        try {
            List<LiveGoodsDto> liveGoodsDtos = liveGoodsService.getOnShelfLiveGoodsByRoomId(roomId);
            return Result.success(liveGoodsDtos, "查询成功");
        } catch (Exception e) {
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    @GetMapping("/getByLive/{liveId}")
    @ApiOperation("根据直播ID查询直播商品")
    @ApiImplicitParam(name = "liveId", value = "直播ID", required = true, dataType = "Long", paramType = "path")
    public Result<List<LiveGoodsDto>> getLiveGoodsByLiveId(@PathVariable Long liveId) {
        try {
            List<LiveGoodsDto> liveGoodsDtos = liveGoodsService.getLiveGoodsByLiveId(liveId);
            return Result.success(liveGoodsDtos, "查询成功");
        } catch (Exception e) {
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    @GetMapping("/getByGoods/{goodsId}")
    @ApiOperation("根据商品ID查询直播商品")
    @ApiImplicitParam(name = "goodsId", value = "商品ID", required = true, dataType = "Long", paramType = "path")
    public Result<List<LiveGoodsDto>> getLiveGoodsByGoodsId(@PathVariable Long goodsId) {
        try {
            List<LiveGoodsDto> liveGoodsDtos = liveGoodsService.getLiveGoodsByGoodsId(goodsId);
            return Result.success(liveGoodsDtos, "查询成功");
        } catch (Exception e) {
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    @PutMapping("/update")
    @ApiOperation("更新直播商品信息")
    public Result<Boolean> updateLiveGoods(@RequestBody LiveGoodsDto liveGoodsDto) {
        try {
            boolean result = liveGoodsService.updateLiveGoods(liveGoodsDto);
            if (result) {
                return Result.success(true, "商品信息更新成功");
            } else {
                return Result.error("商品信息更新失败");
            }
        } catch (Exception e) {
            return Result.error("商品信息更新失败：" + e.getMessage());
        }
    }

    @PutMapping("/shelf/{id}")
    @ApiOperation("上架商品")
    @ApiImplicitParam(name = "id", value = "商品ID", required = true, dataType = "Long", paramType = "path")
    public Result<Boolean> shelfGoods(@PathVariable Long id) {
        try {
            boolean result = liveGoodsService.shelfGoods(id);
            if (result) {
                return Result.success(true, "商品上架成功");
            } else {
                return Result.error("商品上架失败");
            }
        } catch (Exception e) {
            return Result.error("商品上架失败：" + e.getMessage());
        }
    }

    @PutMapping("/unshelf/{id}")
    @ApiOperation("下架商品")
    @ApiImplicitParam(name = "id", value = "商品ID", required = true, dataType = "Long", paramType = "path")
    public Result<Boolean> unshelfGoods(@PathVariable Long id) {
        try {
            boolean result = liveGoodsService.unshelfGoods(id);
            if (result) {
                return Result.success(true, "商品下架成功");
            } else {
                return Result.error("商品下架失败");
            }
        } catch (Exception e) {
            return Result.error("商品下架失败：" + e.getMessage());
        }
    }

    @PutMapping("/updateSortOrder/{id}/{sortOrder}")
    @ApiOperation("更新商品排序")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "id", value = "商品ID", required = true, dataType = "Long", paramType = "path"),
            @ApiImplicitParam(name = "sortOrder", value = "排序顺序", required = true, dataType = "Integer", paramType = "path")
    })
    public Result<Boolean> updateSortOrder(@PathVariable Long id, @PathVariable Integer sortOrder) {
        try {
            boolean result = liveGoodsService.updateSortOrder(id, sortOrder);
            if (result) {
                return Result.success(true, "商品排序更新成功");
            } else {
                return Result.error("商品排序更新失败");
            }
        } catch (Exception e) {
            return Result.error("商品排序更新失败：" + e.getMessage());
        }
    }

    @DeleteMapping("/remove/{id}")
    @ApiOperation("从直播房间移除商品")
    @ApiImplicitParam(name = "id", value = "商品ID", required = true, dataType = "Long", paramType = "path")
    public Result<Boolean> removeGoods(@PathVariable Long id) {
        try {
            boolean result = liveGoodsService.removeGoods(id);
            if (result) {
                return Result.success(true, "商品移除成功");
            } else {
                return Result.error("商品移除失败");
            }
        } catch (Exception e) {
            return Result.error("商品移除失败：" + e.getMessage());
        }
    }

    @DeleteMapping("/clearByRoom/{roomId}")
    @ApiOperation("清空房间内的所有商品")
    @ApiImplicitParam(name = "roomId", value = "房间ID", required = true, dataType = "String", paramType = "path")
    public Result<Boolean> clearGoodsByRoomId(@PathVariable String roomId) {
        try {
            boolean result = liveGoodsService.clearGoodsByRoomId(roomId);
            if (result) {
                return Result.success(true, "房间商品清空成功");
            } else {
                return Result.error("房间商品清空失败");
            }
        } catch (Exception e) {
            return Result.error("房间商品清空失败：" + e.getMessage());
        }
    }
}
