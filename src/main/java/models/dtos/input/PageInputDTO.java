package models.dtos.input;

import lombok.Data;

@Data
public class PageInputDTO {
    private Integer page;
    private Integer limit;

    public PageInputDTO(Integer page, Integer limit) {
        this.page = (page != null) ? page : 1;
        this.limit = (limit != null) ? limit : 10;
    }

}
