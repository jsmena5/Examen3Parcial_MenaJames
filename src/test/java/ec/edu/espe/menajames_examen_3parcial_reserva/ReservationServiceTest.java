package ec.edu.espe.menajames_examen_3parcial_reserva;

import ec.edu.espe.menajames_examen_3parcial_reserva.dto.ReservationResponse;
import ec.edu.espe.menajames_examen_3parcial_reserva.model.RoomReservation;
import ec.edu.espe.menajames_examen_3parcial_reserva.repository.ReservationRepository;
import ec.edu.espe.menajames_examen_3parcial_reserva.service.ReservationService;
import ec.edu.espe.menajames_examen_3parcial_reserva.service.UserPolicyClient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
//James Mena Cpatura 10
class ReservationServiceTest {
    private ReservationRepository reservationRepository;
    private UserPolicyClient userPolicyClient;
    private ReservationService reservationService;

    @BeforeEach
    void setUp() {
        reservationRepository = mock(ReservationRepository.class);
        userPolicyClient = mock(UserPolicyClient.class);
        reservationService = new ReservationService(reservationRepository, userPolicyClient);
    } //James Mena Captura 11

    // 1. Creación exitosa de una reserva con datos válidos
    @Test //Mena James Captura 12
    void createReservation_validData_shouldSaveAndReturnResponse() {
        // ARRANGE
        String roomCode = "A101";
        String email = "jsmena5@espe.edu.ec";
        int hours = 4;
        String status = "CREATED";
        when(userPolicyClient.isBloquead(email)).thenReturn(false);
        when(reservationRepository.exitsByReservedEmail(email)).thenReturn(false);
        when(reservationRepository.save(any(RoomReservation.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
        // ACT
        ReservationResponse response =
                reservationService.createReservation(roomCode, email, hours, status);
        // ASSERT
        assertNotNull(response);
        assertEquals(roomCode, response.getRoomCode());
        assertEquals(email, response.getReservedByEmail());
        assertEquals(hours, response.getHours());
        // VERIFY //James Mena Captura 13
        verify(userPolicyClient, times(1)).isBloquead(email);
        verify(reservationRepository, times(1)).exitsByReservedEmail(email);
        verify(reservationRepository, times(1)).save(any(RoomReservation.class));
    }
    // 3. Error por número de horas fuera del rango permitido.
    @Test
    void createReservation_invalidHours_shouldThrowException() {
        // ARRANGE
        String roomCode = "A101";
        String email = "jsmena5@espe.edu.ec";
        int hours = 12; // fuera del rango permitido
        String status = "CREATED";
        // ACT & ASSERT
        assertThrows(IllegalArgumentException.class, () ->
                reservationService.createReservation(roomCode, email, hours, status)
        );//James Mena Captura 17
        // VERIFY
        verifyNoInteractions(userPolicyClient);
        verifyNoInteractions(reservationRepository);
    }

    // 4. Error cuando la sala ya se encuentra reservada.
    @Test
    void createReservation_blockedUser_shouldThrowException() {
        // ARRANGE
        String roomCode = "A101";
        String email = "jsmena5@espe.edu.ec";
        int hours = 2;
        String status = "ACTIVE";

        when(userPolicyClient.isBloquead(email)).thenReturn(true);

        // ACT & ASSERT
        assertThrows(IllegalStateException.class, () ->
                reservationService.createReservation(roomCode, email, hours, status)
        );

        // VERIFY
        verify(userPolicyClient, times(1)).isBloquead(email);
        verifyNoInteractions(reservationRepository);
    }


    // 4. Error cuando la sala ya se encuentra reservada.
    @Test
    void createReservation_alreadyReserved_shouldThrowException() {
        // ARRANGE
        String roomCode = "A101";
        String email = "jsmena5@espe.edu.ec";
        int hours = 3;
        String status = "CREATED";
        System.out.println(" Captura 20");

        when(userPolicyClient.isBloquead(email)).thenReturn(false);
        when(reservationRepository.exitsByReservedEmail(email)).thenReturn(true);
        // ACT & ASSERT
        assertThrows(IllegalStateException.class, () ->
                reservationService.createReservation(roomCode, email, hours, status)
        );//Mena James Captura 19
        // VERIFY
        verify(userPolicyClient, times(1)).isBloquead(email);
        verify(reservationRepository, times(1)).exitsByReservedEmail(email);
        verify(reservationRepository, never()).save(any());
    }
}