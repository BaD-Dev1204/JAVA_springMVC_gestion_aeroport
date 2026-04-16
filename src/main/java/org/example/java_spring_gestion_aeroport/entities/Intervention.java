package org.example.java_spring_gestion_aeroport.entities;

import jakarta.persistence.*;


import java.time.LocalDateTime;
import java.util.Objects;

@Entity
public class Intervention {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 150, nullable = false, unique = true)
    private String number;
    @Column(length = 500, nullable = false)
    private String object;
    @Column(nullable = false)
    private int duration;
    @Column(nullable = false)
    private LocalDateTime date;

    @ManyToOne
    @JoinColumn(name = "repair_mechanic_id", nullable = false)
    private Mechanic repairMechanic;

    @ManyToOne
    @JoinColumn(name = "verify_mechanic_id", nullable = false)
    private Mechanic verifyMechanic;

    @ManyToOne
    @JoinColumn(name = "plane_id", nullable = false)
    private Plane plane;


    public Intervention() {
    }

    public Intervention(String number, String object, int duration, Mechanic repairMechanic, Mechanic verifyMechanic, LocalDateTime date, Plane plane) {
        this.number = number;
        this.object = object;
        this.duration = duration;
        this.repairMechanic = repairMechanic;
        this.verifyMechanic = verifyMechanic;
        this.date = date;
        this.plane = plane;
    }

    public Long getId() {
        return id;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getObject() {
        return object;
    }

    public void setObject(String object) {
        this.object = object;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public Mechanic getRepairMechanic() {
        return repairMechanic;
    }

    public void setRepairMechanic(Mechanic repairMechanic) {
        this.repairMechanic = repairMechanic;
    }

    public Mechanic getVerifyMechanic() {
        return verifyMechanic;
    }

    public void setVerifyMechanic(Mechanic verifyMechanic) {
        this.verifyMechanic = verifyMechanic;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public Plane getPlane() {
        return plane;
    }

    public void setPlane(Plane plane) {
        this.plane = plane;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Intervention that)) return false;
        return Objects.equals(getId(), that.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }


    @Override
    public String toString() {
        return "Intervention{" +
                "id=" + id +
                ", number='" + number + '\'' +
                ", object='" + object + '\'' +
                ", duration=" + duration +
                ", date=" + date +
                ", repairMechanic=" + repairMechanic +
                ", verifyMechanic=" + verifyMechanic +
                ", plane=" + plane +
                '}';
    }
}
