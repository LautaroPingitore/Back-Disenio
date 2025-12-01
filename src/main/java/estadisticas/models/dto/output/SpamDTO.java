package estadisticas.models.dto.output;

import estadisticas.models.entities.CantSpam;
import lombok.Data;

@Data
public class SpamDTO {
    private Long cantNoSpam;
    private Long cantSpam;

    public static SpamDTO from(CantSpam c) {
        SpamDTO dto = new SpamDTO();
        dto.setCantNoSpam(c.getCantNoSpam());
        dto.setCantSpam(c.getCantSpam());
        return dto;
    }
}
