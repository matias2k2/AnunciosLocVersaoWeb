package tinario9954.gmail.com.anunciosloc_server.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
 @Setter 
@NoArgsConstructor
@Entity
@Table(name = "profile_keys",
       uniqueConstraints = @UniqueConstraint(name = "uk_profile_key_name", columnNames = "name"))
public class ProfileKey {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 80)
    private String name;
}