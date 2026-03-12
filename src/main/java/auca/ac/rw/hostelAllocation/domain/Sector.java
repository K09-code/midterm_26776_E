package auca.ac.rw.hostelAllocation.domain;

import java.util.UUID;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "sectors")
public class Sector {

    @Id
    @Column(name = "sector_id")
    private UUID id = UUID.randomUUID();

    @Column(name = "sector_name")
    private String name;

    @Column(name = "sector_code", unique = true)
    private String code;

    @ManyToOne // many sectors belong to one district
    @JoinColumn(name = "district_id") // foreign key column in sectors table
    private District district;

    // Getters and Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public District getDistrict() { return district; }
    public void setDistrict(District district) { this.district = district; }
}
