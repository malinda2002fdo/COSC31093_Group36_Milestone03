package com.scms.reporting.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "reports")
public class Report {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String reportTitle;
    private String reportType;
    private String generatedBy;
    private LocalDate generatedDate;
    private String relatedService;
    private String summary;
    private double totalValue;
    private int totalRecords;
    private String status;
}