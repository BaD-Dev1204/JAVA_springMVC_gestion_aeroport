package org.example.java_spring_gestion_aeroport.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import org.example.java_spring_gestion_aeroport.entities.fiscal.Address;
import org.example.java_spring_gestion_aeroport.entities.fiscal.Fiscal;
import org.example.java_spring_gestion_aeroport.entities.pilot.PlaneType;


import java.util.HashSet;
import java.util.Set;


@Entity
public class Mechanic extends Fiscal {

    @ManyToMany
    @JoinTable(
            name = "mechanicPlaneType",
            joinColumns = @JoinColumn(name = "mechanicId"),
            inverseJoinColumns = @JoinColumn(name = "planeTypeId")
    )
    private Set<PlaneType> repairablePlaneTypes = new HashSet<>();

    public Mechanic() {
    }

    public Mechanic(String name, Address address, String phoneNumber) {
        super(name, address, phoneNumber);
    }

    public Set<PlaneType> getRepairablePlaneTypes() {
        return repairablePlaneTypes;
    }

    public void setRepairablePlaneTypes(Set<PlaneType> repairablePlaneTypes) {
        this.repairablePlaneTypes = repairablePlaneTypes;
    }

    public void addPlaneType(PlaneType planeType) {
        this.repairablePlaneTypes.add(planeType);
    }

    public void removePlaneType(PlaneType planeType) {
        this.repairablePlaneTypes.remove(planeType);
    }
}