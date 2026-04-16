package org.example.java_spring_gestion_aeroport.entities.pilot;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Entity
public class PlaneType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 150, nullable = false)
    private String name;
    @Column(length = 150, nullable = false)
    private String constructorName;
    @Column(nullable = false)
    private Double enginePower;
    @Column(nullable = false)
    private int nbrPlaces;

    @OneToMany(mappedBy = "planeType")
    private Set<PilotPlaneType> pilotPlaneTypes = new HashSet<>();

    public PlaneType() {
    }

    public PlaneType(String name, String constructorName, Double enginePower, int nbrPlaces) {
        this.name = name;
        this.constructorName = constructorName;
        this.enginePower = enginePower;
        this.nbrPlaces = nbrPlaces;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getEnginePower() {
        return enginePower;
    }

    public void setEnginePower(Double enginePower) {
        this.enginePower = enginePower;
    }

    public String getConstructorName() {
        return constructorName;
    }

    public void setConstructorName(String constructorName) {
        this.constructorName = constructorName;
    }

    public int getNbrPlaces() {
        return nbrPlaces;
    }

    public void setNbrPlaces(int nbrPlaces) {
        this.nbrPlaces = nbrPlaces;
    }


    @Override
    public boolean equals(Object o) {
        if (!(o instanceof PlaneType planeType)) return false;
        return Objects.equals(getId(), planeType.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "PlaneType{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", constructorName='" + constructorName + '\'' +
                ", enginePower=" + enginePower +
                ", nbrPlaces=" + nbrPlaces +
                ", pilotPlaneTypes=" + pilotPlaneTypes +
                '}';
    }
}
