package com.example.user_crud.model;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import jakarta.persistence.GeneratedValue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.List;
package com.example.usercrud.model;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
        import jakarta.validation.constraints.*;
        import lombok.*;
@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Entité représentant un utilisateur du système")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

