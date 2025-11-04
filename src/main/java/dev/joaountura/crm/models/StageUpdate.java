package dev.joaountura.crm.models;

import dev.joaountura.crm.models.enums.Stage;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StageUpdate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Builder.Default
    private UUID externalId = UUID.randomUUID();

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    private Stage previousStage;

    private Stage newStage;

    @Builder.Default
    private Instant update_date = Instant.now();

}
