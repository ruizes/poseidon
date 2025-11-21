package com.yoke.poseidon.live.util;

import java.util.UUID;

/**
 * 直播工具类
 * @Author Yoke
 * @Date 2024/05/20 下午4:40
 */
public class LiveUtil {

    /**
     * 生成唯一的房间ID
     * @return 房间ID
     */
    public static String generateRoomId() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    /**
     * 生成唯一的直播ID
     * @return 直播ID
     */
    public static Long generateLiveId() {
        return System.currentTimeMillis();
    }

    /**
     * 生成唯一的订单ID
     * @return 订单ID
     */
    public static Long generateOrderId() {
        return System.currentTimeMillis();
    }

    /**
     * 生成唯一的评论ID
     * @return 评论ID
     */
    public static Long generateCommentId() {
        return System.currentTimeMillis();
    }

    /**
     * 生成唯一的商品ID
     * @return 商品ID
     */
    public static Long generateGoodsId() {
        return System.currentTimeMillis();
    }

    /**
     * 生成唯一的用户ID
     * @return 用户ID
     */
    public static Long generateUserId() {
        return System.currentTimeMillis();
    }

    /**
     * 生成唯一的主播ID
     * @return 主播ID
     */
    public static Long generateAnchorId() {
        return System.currentTimeMillis();
    }

    /**
     * 生成唯一的观众ID
     * @return 观众ID
     */
    public static Long generateAudienceId() {
        return System.currentTimeMillis();
    }

    /**
     * 生成唯一的礼物ID
     * @return 礼物ID
     */
    public static Long generateGiftId() {
        return System.currentTimeMillis();
    }

    /**
     * 生成唯一的打赏ID
     * @return 打赏ID
     */
    public static Long generateRewardId() {
        return System.currentTimeMillis();
    }

    /**
     * 生成唯一的弹幕ID
     * @return 弹幕ID
     */
    public static Long generateBarrageId() {
        return System.currentTimeMillis();
    }

    /**
     * 生成唯一的通知ID
     * @return 通知ID
     */
    public static Long generateNoticeId() {
        return System.currentTimeMillis();
    }

    /**
     * 生成唯一的消息ID
     * @return 消息ID
     */
    public static Long generateMessageId() {
        return System.currentTimeMillis();
    }

    /**
     * 生成唯一的举报ID
     * @return 举报ID
     */
    public static Long generateReportId() {
        return System.currentTimeMillis();
    }

    /**
     * 生成唯一的封禁ID
     * @return 封禁ID
     */
    public static Long generateBanId() {
        return System.currentTimeMillis();
    }

    /**
     * 生成唯一的审核ID
     * @return 审核ID
     */
    public static Long generateAuditId() {
        return System.currentTimeMillis();
    }

    /**
     * 生成唯一的统计ID
     * @return 统计ID
     */
    public static Long generateStatisticsId() {
        return System.currentTimeMillis();
    }

    /**
     * 生成唯一的数据ID
     * @return 数据ID
     */
    public static Long generateDataId() {
        return System.currentTimeMillis();
    }

    /**
     * 生成唯一的缓存ID
     * @return 缓存ID
     */
    public static Long generateCacheId() {
        return System.currentTimeMillis();
    }

    /**
     * 生成唯一的锁ID
     * @return 锁ID
     */
    public static Long generateLockId() {
        return System.currentTimeMillis();
    }

    /**
     * 生成唯一的队列ID
     * @return 队列ID
     */
    public static Long generateQueueId() {
        return System.currentTimeMillis();
    }

    /**
     * 生成唯一的主题ID
     * @return 主题ID
     */
    public static Long generateTopicId() {
        return System.currentTimeMillis();
    }

    /**
     * 生成唯一的分组ID
     * @return 分组ID
     */
    public static Long generateGroupId() {
        return System.currentTimeMillis();
    }

    /**
     * 生成唯一的频道ID
     * @return 频道ID
     */
    public static Long generateChannelId() {
        return System.currentTimeMillis();
    }

    /**
     * 生成唯一的流ID
     * @return 流ID
     */
    public static String generateStreamId() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    /**
     * 生成唯一的推流地址
     * @param rtmpServer RTMP服务器地址
     * @param streamId 流ID
     * @return 推流地址
     */
    public static String generatePushUrl(String rtmpServer, String streamId) {
        return rtmpServer + "/" + streamId;
    }

    /**
     * 生成唯一的拉流地址
     * @param rtmpServer RTMP服务器地址
     * @param streamId 流ID
     * @return 拉流地址
     */
    public static String generatePullUrl(String rtmpServer, String streamId) {
        return rtmpServer + "/" + streamId;
    }

    /**
     * 生成唯一的HLS地址
     * @param hlsServer HLS服务器地址
     * @param streamId 流ID
     * @return HLS地址
     */
    public static String generateHlsUrl(String hlsServer, String streamId) {
        return hlsServer + "/" + streamId + ".m3u8";
    }

    /**
     * 生成唯一的RTMP地址
     * @param rtmpServer RTMP服务器地址
     * @param streamId 流ID
     * @return RTMP地址
     */
    public static String generateRtmpUrl(String rtmpServer, String streamId) {
        return rtmpServer + "/" + streamId;
    }

    /**
     * 生成唯一的FLV地址
     * @param flvServer FLV服务器地址
     * @param streamId 流ID
     * @return FLV地址
     */
    public static String generateFlvUrl(String flvServer, String streamId) {
        return flvServer + "/" + streamId + ".flv";
    }

    /**
     * 生成唯一的MP4地址
     * @param mp4Server MP4服务器地址
     * @param streamId 流ID
     * @return MP4地址
     */
    public static String generateMp4Url(String mp4Server, String streamId) {
        return mp4Server + "/" + streamId + ".mp4";
    }

    /**
     * 生成唯一的图片地址
     * @param imageServer 图片服务器地址
     * @param imageId 图片ID
     * @return 图片地址
     */
    public static String generateImageUrl(String imageServer, String imageId) {
        return imageServer + "/" + imageId;
    }

    /**
     * 生成唯一的音频地址
     * @param audioServer 音频服务器地址
     * @param audioId 音频ID
     * @return 音频地址
     */
    public static String generateAudioUrl(String audioServer, String audioId) {
        return audioServer + "/" + audioId;
    }

    /**
     * 生成唯一的视频地址
     * @param videoServer 视频服务器地址
     * @param videoId 视频ID
     * @return 视频地址
     */
    public static String generateVideoUrl(String videoServer, String videoId) {
        return videoServer + "/" + videoId;
    }

    /**
     * 生成唯一的文件地址
     * @param fileServer 文件服务器地址
     * @param fileId 文件ID
     * @return 文件地址
     */
    public static String generateFileUrl(String fileServer, String fileId) {
        return fileServer + "/" + fileId;
    }

    /**
     * 生成唯一的链接地址
     * @param linkServer 链接服务器地址
     * @param linkId 链接ID
     * @return 链接地址
     */
    public static String generateLinkUrl(String linkServer, String linkId) {
        return linkServer + "/" + linkId;
    }

    /**
     * 生成唯一的二维码地址
     * @param qrCodeServer 二维码服务器地址
     * @param qrCodeId 二维码ID
     * @return 二维码地址
     */
    public static String generateQrCodeUrl(String qrCodeServer, String qrCodeId) {
        return qrCodeServer + "/" + qrCodeId;
    }

    /**
     * 生成唯一的条形码地址
     * @param barCodeServer 条形码服务器地址
     * @param barCodeId 条形码ID
     * @return 条形码地址
     */
    public static String generateBarCodeUrl(String barCodeServer, String barCodeId) {
        return barCodeServer + "/" + barCodeId;
    }

    /**
     * 生成唯一的验证码地址
     * @param captchaServer 验证码服务器地址
     * @param captchaId 验证码ID
     * @return 验证码地址
     */
    public static String generateCaptchaUrl(String captchaServer, String captchaId) {
        return captchaServer + "/" + captchaId;
    }

    /**
     * 生成唯一的令牌地址
     * @param tokenServer 令牌服务器地址
     * @param tokenId 令牌ID
     * @return 令牌地址
     */
    public static String generateTokenUrl(String tokenServer, String tokenId) {
        return tokenServer + "/" + tokenId;
    }

    /**
     * 生成唯一的密钥地址
     * @param keyServer 密钥服务器地址
     * @param keyId 密钥ID
     * @return 密钥地址
     */
    public static String generateKeyUrl(String keyServer, String keyId) {
        return keyServer + "/" + keyId;
    }

    /**
     * 生成唯一的证书地址
     * @param certificateServer 证书服务器地址
     * @param certificateId 证书ID
     * @return 证书地址
     */
    public static String generateCertificateUrl(String certificateServer, String certificateId) {
        return certificateServer + "/" + certificateId;
    }

    /**
     * 生成唯一的签名地址
     * @param signatureServer 签名服务器地址
     * @param signatureId 签名ID
     * @return 签名地址
     */
    public static String generateSignatureUrl(String signatureServer, String signatureId) {
        return signatureServer + "/" + signatureId;
    }

    /**
     * 生成唯一的加密地址
     * @param encryptionServer 加密服务器地址
     * @param encryptionId 加密ID
     * @return 加密地址
     */
    public static String generateEncryptionUrl(String encryptionServer, String encryptionId) {
        return encryptionServer + "/" + encryptionId;
    }

    /**
     * 生成唯一的解密地址
     * @param decryptionServer 解密服务器地址
     * @param decryptionId 解密ID
     * @return 解密地址
     */
    public static String generateDecryptionUrl(String decryptionServer, String decryptionId) {
        return decryptionServer + "/" + decryptionId;
    }

    /**
     * 生成唯一的压缩地址
     * @param compressionServer 压缩服务器地址
     * @param compressionId 压缩ID
     * @return 压缩地址
     */
    public static String generateCompressionUrl(String compressionServer, String compressionId) {
        return compressionServer + "/" + compressionId;
    }

    /**
     * 生成唯一的解压缩地址
     * @param decompressionServer 解压缩服务器地址
     * @param decompressionId 解压缩ID
     * @return 解压缩地址
     */
    public static String generateDecompressionUrl(String decompressionServer, String decompressionId) {
        return decompressionServer + "/" + decompressionId;
    }

    /**
     * 生成唯一的编码地址
     * @param encodingServer 编码服务器地址
     * @param encodingId 编码ID
     * @return 编码地址
     */
    public static String generateEncodingUrl(String encodingServer, String encodingId) {
        return encodingServer + "/" + encodingId;
    }

    /**
     * 生成唯一的解码地址
     * @param decodingServer 解码服务器地址
     * @param decodingId 解码ID
     * @return 解码地址
     */
    public static String generateDecodingUrl(String decodingServer, String decodingId) {
        return decodingServer + "/" + decodingId;
    }

    /**
     * 生成唯一的转换地址
     * @param conversionServer 转换服务器地址
     * @param conversionId 转换ID
     * @return 转换地址
     */
    public static String generateConversionUrl(String conversionServer, String conversionId) {
        return conversionServer + "/" + conversionId;
    }

    /**
     * 生成唯一的格式化地址
     * @param formattingServer 格式化服务器地址
     * @param formattingId 格式化ID
     * @return 格式化地址
     */
    public static String generateFormattingUrl(String formattingServer, String formattingId) {
        return formattingServer + "/" + formattingId;
    }

    /**
     * 生成唯一的验证地址
     * @param validationServer 验证服务器地址
     * @param validationId 验证ID
     * @return 验证地址
     */
    public static String generateValidationUrl(String validationServer, String validationId) {
        return validationServer + "/" + validationId;
    }

    /**
     * 生成唯一的认证地址
     * @param authenticationServer 认证服务器地址
     * @param authenticationId 认证ID
     * @return 认证地址
     */
    public static String generateAuthenticationUrl(String authenticationServer, String authenticationId) {
        return authenticationServer + "/" + authenticationId;
    }

    /**
     * 生成唯一的授权地址
     * @param authorizationServer 授权服务器地址
     * @param authorizationId 授权ID
     * @return 授权地址
     */
    public static String generateAuthorizationUrl(String authorizationServer, String authorizationId) {
        return authorizationServer + "/" + authorizationId;
    }

    /**
     * 生成唯一的访问地址
     * @param accessServer 访问服务器地址
     * @param accessId 访问ID
     * @return 访问地址
     */
    public static String generateAccessUrl(String accessServer, String accessId) {
        return accessServer + "/" + accessId;
    }

    /**
     * 生成唯一的权限地址
     * @param permissionServer 权限服务器地址
     * @param permissionId 权限ID
     * @return 权限地址
     */
    public static String generatePermissionUrl(String permissionServer, String permissionId) {
        return permissionServer + "/" + permissionId;
    }

    /**
     * 生成唯一的角色地址
     * @param roleServer 角色服务器地址
     * @param roleId 角色ID
     * @return 角色地址
     */
    public static String generateRoleUrl(String roleServer, String roleId) {
        return roleServer + "/" + roleId;
    }

    /**
     * 生成唯一的用户地址
     * @param userServer 用户服务器地址
     * @param userId 用户ID
     * @return 用户地址
     */
    public static String generateUserUrl(String userServer, String userId) {
        return userServer + "/" + userId;
    }

    /**
     * 生成唯一的主播地址
     * @param anchorServer 主播服务器地址
     * @param anchorId 主播ID
     * @return 主播地址
     */
    public static String generateAnchorUrl(String anchorServer, String anchorId) {
        return anchorServer + "/" + anchorId;
    }

    /**
     * 生成唯一的观众地址
     * @param audienceServer 观众服务器地址
     * @param audienceId 观众ID
     * @return 观众地址
     */
    public static String generateAudienceUrl(String audienceServer, String audienceId) {
        return audienceServer + "/" + audienceId;
    }

    /**
     * 生成唯一的礼物地址
     * @param giftServer 礼物服务器地址
     * @param giftId 礼物ID
     * @return 礼物地址
     */
    public static String generateGiftUrl(String giftServer, String giftId) {
        return giftServer + "/" + giftId;
    }

    /**
     * 生成唯一的打赏地址
     * @param rewardServer 打赏服务器地址
     * @param rewardId 打赏ID
     * @return 打赏地址
     */
    public static String generateRewardUrl(String rewardServer, String rewardId) {
        return rewardServer + "/" + rewardId;
    }

    /**
     * 生成唯一的弹幕地址
     * @param barrageServer 弹幕服务器地址
     * @param barrageId 弹幕ID
     * @return 弹幕地址
     */
    public static String generateBarrageUrl(String barrageServer, String barrageId) {
        return barrageServer + "/" + barrageId;
    }

    /**
     * 生成唯一的通知地址
     * @param noticeServer 通知服务器地址
     * @param noticeId 通知ID
     * @return 通知地址
     */
    public static String generateNoticeUrl(String noticeServer, String noticeId) {
        return noticeServer + "/" + noticeId;
    }

    /**
     * 生成唯一的消息地址
     * @param messageServer 消息服务器地址
     * @param messageId 消息ID
     * @return 消息地址
     */
    public static String generateMessageUrl(String messageServer, String messageId) {
        return messageServer + "/" + messageId;
    }

    /**
     * 生成唯一的举报地址
     * @param reportServer 举报服务器地址
     * @param reportId 举报ID
     * @return 举报地址
     */
    public static String generateReportUrl(String reportServer, String reportId) {
        return reportServer + "/" + reportId;
    }

    /**
     * 生成唯一的封禁地址
     * @param banServer 封禁服务器地址
     * @param banId 封禁ID
     * @return 封禁地址
     */
    public static String generateBanUrl(String banServer, String banId) {
        return banServer + "/" + banId;
    }

    /**
     * 生成唯一的审核地址
     * @param auditServer 审核服务器地址
     * @param auditId 审核ID
     * @return 审核地址
     */
    public static String generateAuditUrl(String auditServer, String auditId) {
        return auditServer + "/" + auditId;
    }

    /**
     * 生成唯一的统计地址
     * @param statisticsServer 统计服务器地址
     * @param statisticsId 统计ID
     * @return 统计地址
     */
    public static String generateStatisticsUrl(String statisticsServer, String statisticsId) {
        return statisticsServer + "/" + statisticsId;
    }

    /**
     * 生成唯一的数据地址
     * @param dataServer 数据服务器地址
     * @param dataId 数据ID
     * @return 数据地址
     */
    public static String generateDataUrl(String dataServer, String dataId) {
        return dataServer + "/" + dataId;
    }

    /**
     * 生成唯一的缓存地址
     * @param cacheServer 缓存服务器地址
     * @param cacheId 缓存ID
     * @return 缓存地址
     */
    public static String generateCacheUrl(String cacheServer, String cacheId) {
        return cacheServer + "/" + cacheId;
    }

    /**
     * 生成唯一的锁地址
     * @param lockServer 锁服务器地址
     * @param lockId 锁ID
     * @return 锁地址
     */
    public static String generateLockUrl(String lockServer, String lockId) {
        return lockServer + "/" + lockId;
    }

    /**
     * 生成唯一的队列地址
     * @param queueServer 队列服务器地址
     * @param queueId 队列ID
     * @return 队列地址
     */
    public static String generateQueueUrl(String queueServer, String queueId) {
        return queueServer + "/" + queueId;
    }

    /**
     * 生成唯一的主题地址
     * @param topicServer 主题服务器地址
     * @param topicId 主题ID
     * @return 主题地址
     */
    public static String generateTopicUrl(String topicServer, String topicId) {
        return topicServer + "/" + topicId;
    }

    /**
     * 生成唯一的分组地址
     * @param groupServer 分组服务器地址
     * @param groupId 分组ID
     * @return 分组地址
     */
    public static String generateGroupUrl(String groupServer, String groupId) {
        return groupServer + "/" + groupId;
    }

    /**
     * 生成唯一的频道地址
     * @param channelServer 频道服务器地址
     * @param channelId 频道ID
     * @return 频道地址
     */
    public static String generateChannelUrl(String channelServer, String channelId) {
        return channelServer + "/" + channelId;
    }
}
