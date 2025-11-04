package dev.joaountura.crm.models;

import dev.joaountura.crm.models.enums.Stage;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Builder.Default
    @Column(unique = true)
    private UUID externalId = UUID.randomUUID();

    @NotNull
    @Size(min = 4, max = 20, message = "Name must be between 4 and 20 characters long")
    private String name;

    @Email(message = "Must be a valid email")
    private String email;

    private String number;

    private Stage stage;

    @ManyToOne
    private Campaign campaign;

    @CreationTimestamp
    @Column(updatable = false)
    private Instant created_at;

    @OneToMany(mappedBy = "client")
    private List<StageUpdate> stageUpdates;

}
