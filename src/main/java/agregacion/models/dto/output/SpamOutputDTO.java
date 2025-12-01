package agregacion.models.dto.output;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SpamOutputDTO {
    private Long noSpam;
    private Long spam;
}
