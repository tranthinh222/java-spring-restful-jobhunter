package vn.hoidanit.jobhunter.domain.dto;

import lombok.Data;

@Data
public class Meta {
    private long page;
    private long pageSize;
    private long pages;
    private long total;
}
