package proxy.models.dto.input;

import lombok.Data;

@Data
public class PPageInputDTO {
    private Integer page;
    private Integer limit;

    public PPageInputDTO(Integer page, Integer limit) {
        this.page = page < 0 ? 1 : page;
        this.limit = limit < 1 ? 10 : limit;
    }
}
