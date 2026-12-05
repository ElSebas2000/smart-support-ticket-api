package service;

import dao.TicketDAO;
import model.Ticket;

import java.sql.SQLException;
import java.util.Locale;
import java.util.Objects;

public class TicketService {
    private static final String[] PALABRAS_CRITICAS = {
            "caida", "servidor", "pago", "hackeo", "error 500"
    };
    private static final String[] PALABRAS_ALTAS = {
            "lento", "factura", "acceso", "contraseña"
    };

    private final TicketDAO ticketDAO;

    public TicketService(TicketDAO ticketDAO) {
        this.ticketDAO = Objects.requireNonNull(ticketDAO, "ticketDAO no puede ser null");
    }

    public Ticket registrarNuevoTicket(String clienteNombre, String clienteEmail,
                                       String asunto, String descripcion) throws SQLException {
        Objects.requireNonNull(asunto, "asunto no puede ser null");
        Objects.requireNonNull(descripcion, "descripcion no puede ser null");

        String texto = (asunto + " " + descripcion).toLowerCase(Locale.ROOT);
        Ticket ticket = new Ticket(clienteNombre, clienteEmail, asunto, descripcion);
        ticket.setPrioridad(determinarPrioridad(texto));
        ticketDAO.crearTicket(ticket);
        return ticket;
    }

    private String determinarPrioridad(String texto) {
        if (contienePalabraClave(texto, PALABRAS_CRITICAS)) {
            return "CRITICA";
        }
        if (contienePalabraClave(texto, PALABRAS_ALTAS)) {
            return "ALTA";
        }
        return "MEDIA";
    }

    private boolean contienePalabraClave(String texto, String[] palabrasClave) {
        for (String palabraClave : palabrasClave) {
            if (texto.contains(palabraClave)) {
                return true;
            }
        }
        return false;
    }
}
