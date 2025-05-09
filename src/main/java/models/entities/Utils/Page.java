package models.entities.Utils;

import lombok.Data;


@Data
public class Page {
    private Integer page;
    private Integer limit;

    public Page(Integer page, Integer limit) {
        this.page = (page != null) ? page : 1;
        this.limit = (limit != null) ? limit : 10;
    }
}
