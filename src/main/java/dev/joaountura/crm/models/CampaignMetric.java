package dev.joaountura.crm.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.time.LocalDate;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CampaignMetric {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "campaign_id", nullable = false)
    private Campaign campaign;

    @Column(nullable = false)
    private LocalDate date;

    private BigDecimal impressions;
    private BigDecimal clicks;
    private BigDecimal acquisitions;

    @Column(precision = 12, scale = 2)
    private BigDecimal budget;

    @Column(precision = 12, scale = 2)
    private BigDecimal spend;

    @Column(precision = 12, scale = 2)
    private BigDecimal additional_expenses;

    @Column(precision = 12, scale = 2)
    private BigDecimal gross_revenue;

    @Column(precision = 12, scale = 2)
    private BigDecimal taxes;

    @Column(precision = 12, scale = 2)
    private BigDecimal fees;

    @Column
    private Integer leads;

    @Column(precision = 12, scale = 4)
    private BigDecimal netSales;

    @Column(precision = 12, scale = 4)
    private BigDecimal profit;

    @Column(precision = 12, scale = 4)
    private BigDecimal profitMargin;

    @Column(precision = 12, scale = 4)
    private BigDecimal roas;

    @Column(precision = 12, scale = 4)
    private BigDecimal roi;

    @Column(precision = 12, scale = 4)
    private BigDecimal cpc;

    @Column(precision = 12, scale = 4)
    private BigDecimal cpl;

    @Column(precision = 12, scale = 4)
    private BigDecimal cpa;

    @Column(precision = 12, scale = 4)
    private BigDecimal cpm;

    @Column(precision = 12, scale = 4)
    private BigDecimal ctr;

    @CreationTimestamp
    @Column(updatable = false)
    private Instant createdAt;


    @PrePersist
    @PreUpdate
    public void calculateMetrics() {
        this.leads = campaign != null && campaign.getClients() != null
                ? campaign.getClients().size()
                : 0;

        this.netSales = gross_revenue != null && taxes != null && fees != null
                ? gross_revenue.subtract(taxes).subtract(fees)
                : BigDecimal.ZERO;

        this.profit = netSales.subtract(spend != null ? spend : BigDecimal.ZERO);

        this.profitMargin = (netSales != null && netSales.compareTo(BigDecimal.ZERO) != 0)
                ? profit.divide(netSales, 4, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;

        this.roas = (spend != null && spend.compareTo(BigDecimal.ZERO) != 0 && gross_revenue != null)
                ? gross_revenue.divide(spend, 4, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;

        this.roi = (spend != null && spend.compareTo(BigDecimal.ZERO) != 0)
                ? profit.divide(spend, 4, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;

        this.cpc = (clicks != null && clicks.compareTo(BigDecimal.ZERO) != 0 && spend != null)
                ? spend.divide(clicks, 4, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;

        this.cpl = (leads != 0 && spend != null)
                ? spend.divide(BigDecimal.valueOf(leads), 4, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;

        this.cpa = (acquisitions != null && acquisitions.compareTo(BigDecimal.ZERO) != 0 && spend != null)
                ? spend.divide(acquisitions, 4, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;

        this.cpm = (impressions != null && impressions.compareTo(BigDecimal.ZERO) != 0 && spend != null)
                ? spend.divide(impressions, 4, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(1000))
                : BigDecimal.ZERO;

        this.ctr = (impressions != null && impressions.compareTo(BigDecimal.ZERO) != 0 && clicks != null)
                ? clicks.divide(impressions, 4, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;
    }
}
