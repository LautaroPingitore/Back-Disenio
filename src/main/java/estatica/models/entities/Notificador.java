package estatica.models.entities;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Notificador {
    private String url;
    private String token;
    private String header;
}
