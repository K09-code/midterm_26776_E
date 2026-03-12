package auca.ac.rw.hostelAllocation.domain;

import java.util.UUID;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "provinces")
public class Province {

    @Id
    @Column(name = "province_id")
    private UUID id = UUID.randomUUID(); // auto-generates a unique ID

    @Column(name = "province_name")
    private String name;

    @Column(name = "province_code", unique = true) // no two provinces share the same code
    private String code;

    // Getters and Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
}
