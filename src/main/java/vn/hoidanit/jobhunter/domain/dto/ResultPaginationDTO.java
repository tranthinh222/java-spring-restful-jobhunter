package vn.hoidanit.jobhunter.domain.dto;

import lombok.Data;

@Data
public class ResultPaginationDTO {
    private Meta meta;
    private Object result;

    @Data
    public static class Meta {
        private long page;
        private long pageSize;
        private long pages;
        private long total;
    }
}
