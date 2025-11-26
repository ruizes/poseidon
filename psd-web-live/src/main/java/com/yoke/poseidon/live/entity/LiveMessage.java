package com.yoke.poseidon.live.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * <p>
 * 直播消息表
 * </p>
 *
 * @author yoke
 * @since 2024-05-20
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("live_message")
public class LiveMessage {

    private static final long serialVersionUID = 1L;

    /**
     * 消息ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 直播间ID
     */
    private Long liveRoomId;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 用户名称
     */
    private String userName;

    /**
     * 用户头像URL
     */
    private String userAvatar;

    /**
     * 消息类型：1-文本消息，2-礼物消息，3-系统消息
     */
    private Integer messageType;

    /**
     * 消息内容
     */
    private String content;

    /**
     * 礼物ID（如果是礼物消息）
     */
    private Long giftId;

    /**
     * 礼物名称（如果是礼物消息）
     */
    private String giftName;

    /**
     * 礼物数量（如果是礼物消息）
     */
    private Integer giftCount;

    /**
     * 礼物价值（如果是礼物消息）
     */
    private Integer giftValue;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

}
