package ec.edu.espe.menajames_examen_3parcial_reserva.dto;

public class ReservationResponse {
    private String roomCode;
    private String reservedByEmail;
    private double hours;

    private String status;
   //Mena James Cpatura 4
    public ReservationResponse(String roomCode, String reservedByEmail, double hours,String status) {
        this.roomCode = roomCode;
        this.reservedByEmail = reservedByEmail;
        this.hours = hours;
        this.status = status;
    }

    public String getRoomCode() {
        return roomCode;
    }
    public void setRoomCode(String roomCode) {
        this.roomCode = roomCode;
    }
    public String getReservedByEmail() {
        return reservedByEmail;
    }
    public void setReservedByEmail(String reservedByEmail) {
        this.reservedByEmail = reservedByEmail;
    }
    //Mena James Captura 5
    public double getHours() {
        return hours;
    }

    public void setHours(double hours) {
        this.hours = hours;
    }
}
