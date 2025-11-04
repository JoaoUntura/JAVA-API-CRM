package dev.joaountura.crm.models;

import dev.joaountura.crm.models.enums.TrafficPlatform;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Campaign {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Builder.Default
    @Column(unique = true)
    private UUID externalId = UUID.randomUUID();

    @Builder.Default
    private Boolean active = true;

    private String name;

    private TrafficPlatform trafficPlatform;

    @OneToMany
    private List<CampaignMetric> campaignMetrics;

    @OneToMany
    private List<Client> clients;

    private List<String> ad_url;

    @CreationTimestamp
    @Column(updatable = false)
    private Instant created_at;

    private LocalDateTime finish_date;

}
