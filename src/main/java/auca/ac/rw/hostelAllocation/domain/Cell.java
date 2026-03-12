package auca.ac.rw.hostelAllocation.domain;

import java.util.UUID;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "cells")
public class Cell {

    @Id
    @Column(name = "cell_id")
    private UUID id = UUID.randomUUID();

    @Column(name = "cell_name")
    private String name;

    @Column(name = "cell_code", unique = true)
    private String code;

    @ManyToOne // many cells belong to one sector
    @JoinColumn(name = "sector_id") // foreign key column in cells table
    private Sector sector;

    // Getters and Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public Sector getSector() { return sector; }
    public void setSector(Sector sector) { this.sector = sector; }
}
