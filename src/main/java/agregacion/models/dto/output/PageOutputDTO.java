package agregacion.models.dto.output;

import lombok.Data;

@Data
public class PageOutputDTO {
    private Integer totalPages;
    private Long totalElements;
    private Integer currentPage;
    private Object elementos;

    public PageOutputDTO(Integer totalPages, Long totalElements, Integer currentPage, Object elementos) {
        this.totalPages = totalPages;
        this.totalElements = totalElements;
        this.currentPage = currentPage;
        this.elementos = elementos;
    }
}
