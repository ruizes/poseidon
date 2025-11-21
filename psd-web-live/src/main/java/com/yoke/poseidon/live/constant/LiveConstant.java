package com.yoke.poseidon.live.constant;

/**
 * 直播常量类
 * @Author Yoke
 * @Date 2024/05/20 下午4:35
 */
public class LiveConstant {

    /**
     * 直播状态：未开始
     */
    public static final Integer LIVE_STATUS_NOT_STARTED = 0;

    /**
     * 直播状态：进行中
     */
    public static final Integer LIVE_STATUS_LIVEING = 1;

    /**
     * 直播状态：已结束
     */
    public static final Integer LIVE_STATUS_FINISHED = 2;

    /**
     * 直播状态：已取消
     */
    public static final Integer LIVE_STATUS_CANCELED = 3;

    /**
     * 商品上架状态：未上架
     */
    public static final Integer GOODS_STATUS_OFF_SHELF = 0;

    /**
     * 商品上架状态：已上架
     */
    public static final Integer GOODS_STATUS_ON_SHELF = 1;

    /**
     * 订单状态：待支付
     */
    public static final Integer ORDER_STATUS_WAIT_PAY = 0;

    /**
     * 订单状态：已支付
     */
    public static final Integer ORDER_STATUS_PAID = 1;

    /**
     * 订单状态：已取消
     */
    public static final Integer ORDER_STATUS_CANCELED = 2;

    /**
     * 订单状态：已完成
     */
    public static final Integer ORDER_STATUS_FINISHED = 3;

    /**
     * 支付状态：未支付
     */
    public static final Integer PAY_STATUS_NOT_PAID = 0;

    /**
     * 支付状态：已支付
     */
    public static final Integer PAY_STATUS_PAID = 1;

    /**
     * 支付状态：支付失败
     */
    public static final Integer PAY_STATUS_FAILED = 2;

    /**
     * 退款状态：未退款
     */
    public static final Integer REFUND_STATUS_NOT_REFUNDED = 0;

    /**
     * 退款状态：已退款
     */
    public static final Integer REFUND_STATUS_REFUNDED = 1;

    /**
     * 退款状态：退款失败
     */
    public static final Integer REFUND_STATUS_FAILED = 2;

    /**
     * Redis键前缀：直播房间
     */
    public static final String REDIS_KEY_LIVE_ROOM = "live:room:";

    /**
     * Redis键前缀：直播商品
     */
    public static final String REDIS_KEY_LIVE_GOODS = "live:goods:";

    /**
     * Redis键前缀：直播订单
     */
    public static final String REDIS_KEY_LIVE_ORDER = "live:order:";

    /**
     * Redis键前缀：直播评论
     */
    public static final String REDIS_KEY_LIVE_COMMENT = "live:comment:";

    /**
     * Redis键前缀：直播观看人数
     */
    public static final String REDIS_KEY_LIVE_VIEW_COUNT = "live:view_count:";

    /**
     * Redis键前缀：直播点赞数
     */
    public static final String REDIS_KEY_LIVE_LIKE_COUNT = "live:like_count:";

    /**
     * Redis键前缀：直播评论数
     */
    public static final String REDIS_KEY_LIVE_COMMENT_COUNT = "live:comment_count:";

    /**
     * Redis键前缀：直播在线人数
     */
    public static final String REDIS_KEY_LIVE_ONLINE_COUNT = "live:online_count:";

    /**
     * Redis键前缀：直播热榜
     */
    public static final String REDIS_KEY_LIVE_HOT_RANK = "live:hot_rank:";

    /**
     * Redis键前缀：直播推荐
     */
    public static final String REDIS_KEY_LIVE_RECOMMEND = "live:recommend:";

    /**
     * Redis键前缀：直播历史
     */
    public static final String REDIS_KEY_LIVE_HISTORY = "live:history:";

    /**
     * Redis键前缀：直播关注
     */
    public static final String REDIS_KEY_LIVE_FOLLOW = "live:follow:";

    /**
     * Redis键前缀：直播收藏
     */
    public static final String REDIS_KEY_LIVE_COLLECT = "live:collect:";

    /**
     * Redis键前缀：直播分享
     */
    public static final String REDIS_KEY_LIVE_SHARE = "live:share:";

    /**
     * Redis键前缀：直播举报
     */
    public static final String REDIS_KEY_LIVE_REPORT = "live:report:";

    /**
     * Redis键前缀：直播封禁
     */
    public static final String REDIS_KEY_LIVE_BAN = "live:ban:";

    /**
     * Redis键前缀：直播审核
     */
    public static final String REDIS_KEY_LIVE_AUDIT = "live:audit:";

    /**
     * Redis键前缀：直播通知
     */
    public static final String REDIS_KEY_LIVE_NOTICE = "live:notice:";

    /**
     * Redis键前缀：直播消息
     */
    public static final String REDIS_KEY_LIVE_MESSAGE = "live:message:";

    /**
     * Redis键前缀：直播弹幕
     */
    public static final String REDIS_KEY_LIVE_BARrage = "live:barrage:";

    /**
     * Redis键前缀：直播礼物
     */
    public static final String REDIS_KEY_LIVE_GIFT = "live:gift:";

    /**
     * Redis键前缀：直播打赏
     */
    public static final String REDIS_KEY_LIVE_REWARD = "live:reward:";

    /**
     * Redis键前缀：直播排行榜
     */
    public static final String REDIS_KEY_LIVE_RANK = "live:rank:";

    /**
     * Redis键前缀：直播统计
     */
    public static final String REDIS_KEY_LIVE_STATISTICS = "live:statistics:";

    /**
     * Redis键前缀：直播数据
     */
    public static final String REDIS_KEY_LIVE_DATA = "live:data:";

    /**
     * Redis键前缀：直播缓存
     */
    public static final String REDIS_KEY_LIVE_CACHE = "live:cache:";

    /**
     * Redis键前缀：直播锁
     */
    public static final String REDIS_KEY_LIVE_LOCK = "live:lock:";

    /**
     * Redis键前缀：直播队列
     */
    public static final String REDIS_KEY_LIVE_QUEUE = "live:queue:";

    /**
     * Redis键前缀：直播主题
     */
    public static final String REDIS_KEY_LIVE_TOPIC = "live:topic:";

    /**
     * Redis键前缀：直播分组
     */
    public static final String REDIS_KEY_LIVE_GROUP = "live:group:";

    /**
     * Redis键前缀：直播频道
     */
    public static final String REDIS_KEY_LIVE_CHANNEL = "live:channel:";

    /**
     * Redis键前缀：直播房间列表
     */
    public static final String REDIS_KEY_LIVE_ROOM_LIST = "live:room_list:";

    /**
     * Redis键前缀：直播商品列表
     */
    public static final String REDIS_KEY_LIVE_GOODS_LIST = "live:goods_list:";

    /**
     * Redis键前缀：直播订单列表
     */
    public static final String REDIS_KEY_LIVE_ORDER_LIST = "live:order_list:";

    /**
     * Redis键前缀：直播评论列表
     */
    public static final String REDIS_KEY_LIVE_COMMENT_LIST = "live:comment_list:";

    /**
     * Redis键前缀：直播观看人数列表
     */
    public static final String REDIS_KEY_LIVE_VIEW_COUNT_LIST = "live:view_count_list:";

    /**
     * Redis键前缀：直播点赞数列表
     */
    public static final String REDIS_KEY_LIVE_LIKE_COUNT_LIST = "live:like_count_list:";

    /**
     * Redis键前缀：直播评论数列表
     */
    public static final String REDIS_KEY_LIVE_COMMENT_COUNT_LIST = "live:comment_count_list:";

    /**
     * Redis键前缀：直播在线人数列表
     */
    public static final String REDIS_KEY_LIVE_ONLINE_COUNT_LIST = "live:online_count_list:";

    /**
     * Redis键前缀：直播热榜列表
     */
    public static final String REDIS_KEY_LIVE_HOT_RANK_LIST = "live:hot_rank_list:";

    /**
     * Redis键前缀：直播推荐列表
     */
    public static final String REDIS_KEY_LIVE_RECOMMEND_LIST = "live:recommend_list:";

    /**
     * Redis键前缀：直播历史列表
     */
    public static final String REDIS_KEY_LIVE_HISTORY_LIST = "live:history_list:";

    /**
     * Redis键前缀：直播关注列表
     */
    public static final String REDIS_KEY_LIVE_FOLLOW_LIST = "live:follow_list:";

    /**
     * Redis键前缀：直播收藏列表
     */
    public static final String REDIS_KEY_LIVE_COLLECT_LIST = "live:collect_list:";

    /**
     * Redis键前缀：直播分享列表
     */
    public static final String REDIS_KEY_LIVE_SHARE_LIST = "live:share_list:";

    /**
     * Redis键前缀：直播举报列表
     */
    public static final String REDIS_KEY_LIVE_REPORT_LIST = "live:report_list:";

    /**
     * Redis键前缀：直播封禁列表
     */
    public static final String REDIS_KEY_LIVE_BAN_LIST = "live:ban_list:";

    /**
     * Redis键前缀：直播审核列表
     */
    public static final String REDIS_KEY_LIVE_AUDIT_LIST = "live:audit_list:";

    /**
     * Redis键前缀：直播通知列表
     */
    public static final String REDIS_KEY_LIVE_NOTICE_LIST = "live:notice_list:";

    /**
     * Redis键前缀：直播消息列表
     */
    public static final String REDIS_KEY_LIVE_MESSAGE_LIST = "live:message_list:";

    /**
     * Redis键前缀：直播弹幕列表
     */
    public static final String REDIS_KEY_LIVE_BARrage_LIST = "live:barrage_list:";

    /**
     * Redis键前缀：直播礼物列表
     */
    public static final String REDIS_KEY_LIVE_GIFT_LIST = "live:gift_list:";

    /**
     * Redis键前缀：直播打赏列表
     */
    public static final String REDIS_KEY_LIVE_REWARD_LIST = "live:reward_list:";

    /**
     * Redis键前缀：直播排行榜列表
     */
    public static final String REDIS_KEY_LIVE_RANK_LIST = "live:rank_list:";

    /**
     * Redis键前缀：直播统计列表
     */
    public static final String REDIS_KEY_LIVE_STATISTICS_LIST = "live:statistics_list:";

    /**
     * Redis键前缀：直播数据列表
     */
    public static final String REDIS_KEY_LIVE_DATA_LIST = "live:data_list:";

    /**
     * Redis键前缀：直播缓存列表
     */
    public static final String REDIS_KEY_LIVE_CACHE_LIST = "live:cache_list:";

    /**
     * Redis键前缀：直播锁列表
     */
    public static final String REDIS_KEY_LIVE_LOCK_LIST = "live:lock_list:";

    /**
     * Redis键前缀：直播队列列表
     */
    public static final String REDIS_KEY_LIVE_QUEUE_LIST = "live:queue_list:";

    /**
     * Redis键前缀：直播主题列表
     */
    public static final String REDIS_KEY_LIVE_TOPIC_LIST = "live:topic_list:";

    /**
     * Redis键前缀：直播分组列表
     */
    public static final String REDIS_KEY_LIVE_GROUP_LIST = "live:group_list:";

    /**
     * Redis键前缀：直播频道列表
     */
    public static final String REDIS_KEY_LIVE_CHANNEL_LIST = "live:channel_list:";
}
