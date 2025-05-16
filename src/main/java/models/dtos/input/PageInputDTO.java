package models.dtos.input;

import lombok.Data;

@Data
public class PageInputDTO {
    private Integer page;
    private Integer limit;

    public PageInputDTO(Integer page, Integer limit) {
        if(page < 1) {
            this.page = 1;
        } else {
            this.page = page;
        }
        if(limit > 100 || limit < 1) {
            this.limit = 10;
        } else {
            this.limit = limit;
        }
    }
}
