package ec.edu.espe.menajames_examen_3parcial_reserva.repository;

import java.util.Optional;
import ec.edu.espe.menajames_examen_3parcial_reserva.model.RoomReservation;
public interface ReservationRepository {
    RoomReservation save(RoomReservation roomReservation );
    Optional<RoomReservation> findbyId(String id);
    //Mena James Captura 3
    Boolean exitsByReservedEmail(String reservedByEmail );
}

