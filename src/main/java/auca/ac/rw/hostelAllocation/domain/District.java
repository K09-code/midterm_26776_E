package auca.ac.rw.hostelAllocation.domain;

import java.util.UUID;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "districts")
public class District {

    @Id
    @Column(name = "district_id")
    private UUID id = UUID.randomUUID();

    @Column(name = "district_name")
    private String name;

    @Column(name = "district_code", unique = true)
    private String code;

    @ManyToOne // many districts can belong to one province
    @JoinColumn(name = "province_id") // this creates a foreign key column in the districts table
    private Province province;

    // Getters and Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public Province getProvince() { return province; }
    public void setProvince(Province province) { this.province = province; }
}
