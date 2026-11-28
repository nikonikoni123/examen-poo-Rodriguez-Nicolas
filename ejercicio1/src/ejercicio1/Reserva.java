/*
 * NOTA: ESTE COMENTARIO FUE AYUDADO A ESCRIBIR POR IA. El resto del codigo fue escrito por un humano. 
 * Reserva:
 * Representa la reserva de una sala del coworking por parte de un cliente
 * en una franja de horas enteras (horaInicio, horaFin).
 * Datos:
 * - sala : Sala = sala reservada
 * - cliente : String = nombre de quien reserva
 * - personas : int = numero de asistentes
 * - horaInicio : int = hora de inicio (incluida)
 * - horaFin : int = hora de fin (excluida)
 * 
 * Invariante lo garantiza Coworking antes de crearla:
 *   HORA_APERTURA <= horaInicio < horaFin <= HORA_CIERRE
 *   0 < personas <= sala.capacidad
 *
 * Operaciones:
 * - Reserva(Sala sala, String cliente, int personas, int horaInicio, int horaFin)
 *   recibe los cinco datos y crea la reserva
 * - getSala() : no recibe nada, devuelve Sala
 * - getCliente() : no recibe nada, devuelve String
 * - getHoraInicio() : no recibe nada, devuelve int
 * - getHoraFin() : no recibe nada, devuelve int
 * - calcularDuracion() : no recibe nada, devuelve int
 *   horas reservadas = horaFin - horaInicio
 * - calcularCosto() : no recibe nada, devuelve double
 *   duracion * precioHora de la sala 10% de descuento si dura 4 horas o mas
 * - seCruzaCon(Reserva otra) : recibe otra Reserva, devuelve boolean
 *   true si ambas son de la misma sala y sus franjas se solapan
 *   (this.horaInicio < otra.horaFin && otra.horaInicio < this.horaFin)
 */
package ejercicio1;

public class Reserva {
    private Sala sala;
    private String cliente;
    private int personas;
    private int horaInicio;
    private int horaFin;

    public Reserva(Sala sala, String cliente, int personas, int horaInicio, int horaFin) {
        this.sala = sala;
        this.cliente = cliente;
        this.personas = personas;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }

    public Sala getSala() { return sala; }
    public String getCliente() { return cliente; }
    public int getHoraInicio() { return horaInicio; }
    public int getHoraFin() { return horaFin; }

    public int calcularDuracion() {
        return horaFin - horaInicio;
    }

    public double calcularCosto() {
        double costo = calcularDuracion() * sala.getPrecioHora();
        if (calcularDuracion() >= 4) {costo = costo * 0.9;}
        return costo;
    }

    public boolean seCruzaCon(Reserva otra) {
        return this.sala == otra.sala
                && this.horaInicio < otra.horaFin
                && otra.horaInicio < this.horaFin;
    }
}
