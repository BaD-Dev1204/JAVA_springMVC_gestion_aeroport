package org.example.java_spring_gestion_aeroport.entities.pilot;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Objects;

@Entity
public class PilotPlaneType {

    @EmbeddedId
    private PilotPlaneTypeId id;

    @Column(nullable = false)
    private int nbrHour;

    @ManyToOne
    @MapsId("pilotId")
    private Pilot pilot;

    @ManyToOne
    @MapsId("planeTypeId")
    private PlaneType planeType;


    public PilotPlaneType() {
    }

    public PilotPlaneType(int nbrHour, Pilot pilot, PlaneType planeType) {
        this.nbrHour = nbrHour;
        this.pilot = pilot;
        this.planeType = planeType;
    }

    public int getNbrHour() {
        return nbrHour;
    }

    public void setNbrHour(int nbrHour) {
        this.nbrHour = nbrHour;
    }

    public Pilot getPilot() {
        return pilot;
    }

    public void setPilot(Pilot pilot) {
        this.pilot = pilot;
    }

    public PlaneType getPlaneType() {
        return planeType;
    }

    public void setPlaneType(PlaneType planeType) {
        this.planeType = planeType;
    }

    @Embeddable
    public static class PilotPlaneTypeId implements Serializable {

        private Long pilotId;
        private Long planeTypeId;

        public PilotPlaneTypeId() {
        }

        public PilotPlaneTypeId(Long pilotId, Long planeTypeId) {
            this.pilotId = pilotId;
            this.planeTypeId = planeTypeId;
        }

        public Long getPilotId() {
            return pilotId;
        }

        public void setPilotId(Long pilotId) {
            this.pilotId = pilotId;
        }

        public Long getPlaneTypeId() {
            return planeTypeId;
        }

        public void setPlaneTypeId(Long planeTypeId) {
            this.planeTypeId = planeTypeId;
        }

        @Override
        public boolean equals(Object o) {
            if (!(o instanceof PilotPlaneTypeId that)) return false;
            return Objects.equals(pilotId, that.pilotId) && Objects.equals(planeTypeId, that.planeTypeId);
        }

        @Override
        public int hashCode() {
            return Objects.hash(pilotId, planeTypeId);
        }

        @Override
        public String toString() {
            return "PilotPlaneTypeId{" +
                    "pilotId=" + pilotId +
                    ", planeTypeId=" + planeTypeId +
                    '}';
        }
    }

}
