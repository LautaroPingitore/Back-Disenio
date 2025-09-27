package agregacion.models.dto.input;

import lombok.Data;

@Data
public class PageInputDTO {
    private Integer page;
    private Integer limit;

    public PageInputDTO(Integer page, Integer limit) {
        this.page = page != null && page >= 0 ? page : 0;
        this.limit = limit != null && limit > 0 ? limit : 10;
    }
}
