package org.example.java_spring_gestion_aeroport.entities.pilot;

import jakarta.persistence.*;
import org.example.java_spring_gestion_aeroport.entities.fiscal.Address;
import org.example.java_spring_gestion_aeroport.entities.fiscal.Fiscal;


import java.util.HashSet;
import java.util.Set;

/**
 * Représente un pilote.
 * Hérite de Fiscal.
 */
@Entity
public class Pilot extends Fiscal {

    @Column(nullable = false)
    private String brevetNumber;

    @OneToMany(mappedBy = "pilot")
    private Set<PilotPlaneType> pilotPlaneTypes = new HashSet<>();


    public Pilot() {}

    public Pilot(String name, Address address, String phoneNumber, String brevetNumber) {
        super(name, address, phoneNumber);
        this.brevetNumber = brevetNumber;
    }

    public String getBrevetNumber() {
        return brevetNumber;
    }

    public void setBrevetNumber(String brevetNumber) {
        this.brevetNumber = brevetNumber;
    }

    public Set<PilotPlaneType> getPilotPlaneTypes() {
        return pilotPlaneTypes;
    }

    public void setPilotPlaneTypes(Set<PilotPlaneType> pilotPlaneTypes) {
        this.pilotPlaneTypes = pilotPlaneTypes;
    }


}