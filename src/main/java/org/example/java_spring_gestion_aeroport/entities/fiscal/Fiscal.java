package org.example.java_spring_gestion_aeroport.entities.fiscal;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public class Fiscal{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 150, nullable = false)
    private String name;

    @Embedded
    private Address address;

    @Column(length = 150, nullable = false, unique = true)
    private String phoneNumber;

    public Fiscal() {
    }

    public Fiscal(String name, Address address, String phoneNumber) {
        this.name = name;
        this.address = address;
        this.phoneNumber = phoneNumber;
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

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Fiscal fiscal)) return false;
        return Objects.equals(getId(), fiscal.getId()) && Objects.equals(getName(), fiscal.getName()) && Objects.equals(getAddress(), fiscal.getAddress()) && Objects.equals(getPhoneNumber(), fiscal.getPhoneNumber());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getName(), getAddress(), getPhoneNumber());
    }

    @Override
    public String toString() {
        return "Fiscal{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", address=" + address +
                ", phoneNumber='" + phoneNumber + '\'' +
                '}';
    }
}
