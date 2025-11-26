package com.yoke.poseidon.live.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 直播商品DTO
 * @Author Yoke
 * @Date 2024/05/20 下午3:00
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class LiveGoodsDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long id;

    /**
     * 直播ID
     */
    private Long liveId;

    /**
     * 房间ID
     */
    private String roomId;

    /**
     * 商品ID
     */
    private Long goodsId;

    /**
     * 商品名称
     */
    private String goodsName;

    /**
     * 商品价格
     */
    private BigDecimal goodsPrice;

    /**
     * 商品图片
     */
    private String goodsImage;

    /**
     * 商品链接
     */
    private String goodsUrl;

    /**
     * 排序顺序
     */
    private Integer sortOrder;

    /**
     * 是否上架：0-下架，1-上架
     */
    private Integer isOnShelf;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
}
