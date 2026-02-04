package ec.edu.espe.menajames_examen_3parcial_reserva.model;
import java.util.UUID;
public class RoomReservation {
    private final String id;
    private final String roomCode;
    private final String reservedByEmail;
    private double hours;
    private final String status;
    //James Mena Captura 1
    public RoomReservation(String roomCode, String reservedByEmail, double hours, String status) {
        this.id = UUID.randomUUID().toString();
        this.roomCode = roomCode;
        this.reservedByEmail = reservedByEmail;
        this.hours= hours;
        this.status = status;
    }

    public String getId() {
        return id;
    }
    public String getRoomCode() {
        return roomCode;
    }
    public String getReservedByEmail() {
        return reservedByEmail;
    }
    public double getHours() {
        return hours;
    }
    //James Mena Captura 2
    public void setHours(double hours) {
        this.hours = hours;
    }

    public String getStatus() {
        return status;
    }

}
