package auca.ac.rw.hostelAllocation.domain;

import java.util.UUID;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "villages")
public class Village {

    @Id
    @Column(name = "village_id")
    private UUID id = UUID.randomUUID();

    @Column(name = "village_name")
    private String name;

    @Column(name = "village_code", unique = true)
    private String code;

    @ManyToOne // many villages belong to one cell
    @JoinColumn(name = "cell_id") // foreign key column in villages table
    private Cell cell;

    // Getters and Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public Cell getCell() { return cell; }
    public void setCell(Cell cell) { this.cell = cell; }
}
