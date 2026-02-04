package ec.edu.espe.menajames_examen_3parcial_reserva.service;

import ec.edu.espe.menajames_examen_3parcial_reserva.dto.ReservationResponse;
import ec.edu.espe.menajames_examen_3parcial_reserva.model.RoomReservation;
import ec.edu.espe.menajames_examen_3parcial_reserva.repository.ReservationRepository;

public class ReservationService {
    private final ReservationRepository reservationRepository;
    private final UserPolicyClient userPolicyClient;
    public ReservationService(ReservationRepository reservationRepository,
                              UserPolicyClient userPolicyClient) {
        this.reservationRepository = reservationRepository;
        this.userPolicyClient = userPolicyClient;
    }
    // James Mena - Captura 6
    public ReservationResponse createReservation(String roomCode,String reservedByEmail, int hours, String status) {
        // VALIDACIÓN DE NEGOCIO: roomCode
        if (roomCode == null || roomCode.trim().isEmpty()) {
            throw new IllegalArgumentException("invalid room code");
        }
        // VALIDACIÓN DE NEGOCIO: email
        if (reservedByEmail == null || reservedByEmail.trim().isEmpty()
                || !reservedByEmail.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException("invalid email address");
        }
        //James Mena Captura 7
        // VALIDACIÓN DE NEGOCIO: hours (1 a 8)
        if (hours <= 0 || hours > 8) {
            throw new IllegalArgumentException("invalid hours range");
        }
        // usuario bloqueado
        if (userPolicyClient.isBloquead(reservedByEmail)) {
            throw new IllegalStateException("user bloquead by policy");
        } //James Mena Cpatura 8
        // sala ya reservada
        if (reservationRepository.exitsByReservedEmail(reservedByEmail)) {
            throw new IllegalStateException("room already reserved");
        } //James Mena Captura 9
        // CREACIÓN DE LA ENTIDAD RESERVA
        RoomReservation roomReservation =
                new RoomReservation(roomCode, reservedByEmail, hours, status);

        reservationRepository.save(roomReservation);
        // DTO
        return new ReservationResponse(
                roomReservation.getRoomCode(),
                roomReservation.getReservedByEmail(),
                roomReservation.getHours(),
                roomReservation.getStatus()
        );
    }
}