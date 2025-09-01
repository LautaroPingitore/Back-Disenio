package Z_deprecados.dto.output;

import lombok.Data;

import java.util.List;

@Data
public class PageOutputDTO {
    private Integer page;
    private Integer per_page;
    private long total;
    private Integer total_pages;
    private List<Object> data;

    public PageOutputDTO(Integer page, Integer per_page, long total, List<Object> data) {
        this.page = page;
        this.per_page = per_page;
        this.total = total;
        this.total_pages = (int) Math.ceil((double) total / per_page);
        this.data = data;
    }
}
