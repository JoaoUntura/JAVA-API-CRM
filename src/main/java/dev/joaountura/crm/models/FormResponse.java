package dev.joaountura.crm.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FormResponse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Builder.Default
    @Column(unique = true)
    private UUID externalId = UUID.randomUUID();

    @ManyToOne
    private Form form;

    @ManyToOne
    private Client client;

    @OneToMany(mappedBy = "formResponse" , cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Answer> answerList;

}
