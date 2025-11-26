package com.yoke.poseidon.live.dto;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 分页结果类
 * @Author Yoke
 * @Date 2024/05/20 下午3:35
 */
@Data
public class PageResult<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 分页数据
     */
    private List<T> list;

    /**
     * 总记录数
     */
    private Integer total;

    /**
     * 当前页码
     */
    private Integer page;

    /**
     * 每页数量
     */
    private Integer size;

    /**
     * 总页数
     */
    private Integer pages;

    public PageResult() {
    }

    public PageResult(List<T> list, Integer total, Integer page, Integer size) {
        this.list = list;
        this.total = total;
        this.page = page;
        this.size = size;
        this.pages = (total + size - 1) / size;
    }
}
