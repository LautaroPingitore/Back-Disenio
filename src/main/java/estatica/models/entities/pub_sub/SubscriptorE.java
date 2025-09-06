package estatica.models.entities.pub_sub;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@Entity @Table(name = "subscriptor")
@NoArgsConstructor
public class SubscriptorE {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "url", nullable = false, unique = true)
    private String url;

    @Column(name = "header", nullable = false)
    private String header;

    @Column(name = "token", nullable = false)
    private String token;
}
