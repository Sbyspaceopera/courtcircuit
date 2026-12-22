package org.example.courtcircuit.dataAccess.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "producer")
public class ProducerEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "name")
    private String name;

    @ManyToOne
    @JoinColumn(name = "locality_id")
    private LocalityEntity locality;

    public ProducerEntity() {
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalityEntity getLocality() { return locality; }
    public void setLocality(LocalityEntity locality) { this.locality = locality; }
}