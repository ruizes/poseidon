package com.yoke.poseidon.live.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 直播表
 * </p>
 *
 * @author Yoke
 * @since 2025-11-26
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("live")
public class Live implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 直播ID
     */
    @TableId(value = "live_id", type = IdType.AUTO)
    private Long liveId;

    /**
     * 主播ID
     */
    private Long anchorId;

    /**
     * 直播标题
     */
    private String liveTitle;

    /**
     * 直播封面
     */
    private String liveCover;

    /**
     * 直播状态：0-未开始，1-直播中，2-已结束，3-已取消
     */
    private Integer liveStatus;

    /**
     * 开始时间
     */
    private Date startTime;

    /**
     * 结束时间
     */
    private Date endTime;

    /**
     * 观看人数
     */
    private Integer viewerCount;

    /**
     * 点赞人数
     */
    private Integer likeCount;

    /**
     * 评论人数
     */
    private Integer commentCount;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;

    /**
     * 是否删除：0-未删除，1-已删除
     */
    private Integer isDeleted;

}
