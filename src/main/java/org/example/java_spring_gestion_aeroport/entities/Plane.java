package org.example.java_spring_gestion_aeroport.entities;

import jakarta.persistence.*;
import org.example.java_spring_gestion_aeroport.entities.fiscal.Fiscal;
import org.example.java_spring_gestion_aeroport.entities.pilot.PlaneType;


import java.time.LocalDate;
import java.util.Objects;

@Entity
public class Plane {
    @Id
    private Long id;
    @Column(length = 150, nullable = false, unique = true)
    private String imma;
    @Column(nullable = false)
    private LocalDate buyDate;

    @ManyToOne
    @JoinColumn(name = "plane_type_id", nullable = false)
    private PlaneType planeType;

    @ManyToOne
    @JoinColumn(name = "fiscal_id", nullable = false)
    private Fiscal fiscal;

    public Plane() {
    }

    public Plane(String imma, LocalDate buyDate, PlaneType planeType, Fiscal fiscal) {
        this.imma = imma;
        this.buyDate = buyDate;
        this.planeType = planeType;
        this.fiscal = fiscal;
    }

    public Long getId() {
        return id;
    }

    public String getImma() {
        return imma;
    }

    public void setImma(String imma) {
        this.imma = imma;
    }

    public LocalDate getBuyDate() {
        return buyDate;
    }

    public void setBuyDate(LocalDate buyDate) {
        this.buyDate = buyDate;
    }

    public Fiscal getFiscal() {
        return fiscal;
    }

    public void setFiscal(Fiscal fiscal) {
        this.fiscal = fiscal;
    }

    public PlaneType getPlaneType() {
        return planeType;
    }

    public void setPlaneType(PlaneType planeType) {
        this.planeType = planeType;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Plane plane)) return false;
        return Objects.equals(getId(), plane.getId()) && Objects.equals(getImma(), plane.getImma());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getImma());
    }

    @Override
    public String toString() {
        return "Plane{" +
                "id=" + id +
                ", imma='" + imma + '\'' +
                ", planeType=" + planeType +
                '}';
    }
}
