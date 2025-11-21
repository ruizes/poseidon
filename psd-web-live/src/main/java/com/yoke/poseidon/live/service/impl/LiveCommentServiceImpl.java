package com.yoke.poseidon.live.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yoke.poseidon.live.entity.LiveComment;
import com.yoke.poseidon.live.mapper.LiveCommentMapper;
import com.yoke.poseidon.live.service.LiveCommentService;
import com.yoke.poseidon.live.dto.LiveCommentDto;
import com.yoke.poseidon.live.dto.PageResult;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 直播评论Service实现类
 * @Author Yoke
 * @Date 2024/05/20 下午3:20
 */
@Service
public class LiveCommentServiceImpl extends ServiceImpl<LiveCommentMapper, LiveComment> implements LiveCommentService {

    @Autowired
    private LiveCommentMapper liveCommentMapper;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long addComment(LiveCommentDto liveCommentDto) {
        LiveComment liveComment = modelMapper.map(liveCommentDto, LiveComment.class);
        liveComment.setLikeCount(0);
        liveComment.setCreateTime(LocalDateTime.now());
        liveComment.setUpdateTime(LocalDateTime.now());
        liveCommentMapper.insert(liveComment);
        return liveComment.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long replyComment(LiveCommentDto liveCommentDto) {
        LiveComment liveComment = modelMapper.map(liveCommentDto, LiveComment.class);
        liveComment.setLikeCount(0);
        liveComment.setCreateTime(LocalDateTime.now());
        liveComment.setUpdateTime(LocalDateTime.now());
        liveCommentMapper.insert(liveComment);
        return liveComment.getId();
    }

    @Override
    public List<LiveCommentDto> getCommentsByRoomId(String roomId) {
        List<LiveComment> liveComments = liveCommentMapper.selectByRoomId(roomId);
        return liveComments.stream()
                .map(liveComment -> modelMapper.map(liveComment, LiveCommentDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public PageResult<LiveCommentDto> getCommentsByRoomIdWithPage(String roomId, Integer page, Integer size) {
        int offset = (page - 1) * size;
        List<LiveComment> liveComments = liveCommentMapper.selectByRoomIdWithPage(roomId, offset, size);
        int total = liveCommentMapper.countByRoomId(roomId);
        List<LiveCommentDto> liveCommentDtos = liveComments.stream()
                .map(liveComment -> modelMapper.map(liveComment, LiveCommentDto.class))
                .collect(Collectors.toList());
        return new PageResult<>(liveCommentDtos, total, page, size);
    }

    @Override
    public List<LiveCommentDto> getCommentsByLiveId(Long liveId) {
        List<LiveComment> liveComments = liveCommentMapper.selectByLiveId(liveId);
        return liveComments.stream()
                .map(liveComment -> modelMapper.map(liveComment, LiveCommentDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<LiveCommentDto> getCommentsByUserId(Long userId) {
        List<LiveComment> liveComments = liveCommentMapper.selectByUserId(userId);
        return liveComments.stream()
                .map(liveComment -> modelMapper.map(liveComment, LiveCommentDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<LiveCommentDto> getCommentsByParentId(Long parentId) {
        List<LiveComment> liveComments = liveCommentMapper.selectByParentId(parentId);
        return liveComments.stream()
                .map(liveComment -> modelMapper.map(liveComment, LiveCommentDto.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateLikeCount(Long id, Integer likeCount) {
        return liveCommentMapper.updateLikeCount(id, likeCount) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteComment(Long id) {
        return liveCommentMapper.deleteById(id) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteCommentsByRoomId(String roomId) {
        return liveCommentMapper.deleteByRoomId(roomId) > 0;
    }

    @Override
    public Integer countCommentsByRoomId(String roomId) {
        return liveCommentMapper.countByRoomId(roomId);
    }
}
