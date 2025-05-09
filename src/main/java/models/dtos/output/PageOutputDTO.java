package models.dtos.output;

import lombok.Data;

import java.util.List;

@Data
public class PageOutputDTO {
    private Integer page;
    private Integer per_page;
    private Integer total;
    private Integer total_pages;
    private List<Object> data;

    public PageOutputDTO(Integer page, Integer per_page, Integer total, Integer total_pages, List<Object> data) {
        this.page = page;
        this.per_page = per_page;
        this.total = total;
        this.total_pages = total_pages;
        this.data = data;
    }
}
