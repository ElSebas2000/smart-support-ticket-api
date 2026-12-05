import dao.TicketDAO;
import model.Ticket;
import service.TicketService;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final String[] PRIORIDADES = {"CRITICA", "ALTA", "MEDIA"};
    private static final String[] ESTADOS = {"ABIERTO", "EN_PROCESO", "RESUELTO"};

    public static void main(String[] args) {
        TicketDAO ticketDAO = new TicketDAO();
        TicketService ticketService = new TicketService(ticketDAO);

        try (Scanner scanner = new Scanner(System.in)) {
            boolean continuar = true;
            while (continuar) {
                mostrarMenu();
                String opcion = scanner.nextLine().trim();

                try {
                    switch (opcion) {
                        case "1":
                            crearTicket(scanner, ticketService);
                            break;
                        case "2":
                            mostrarTickets(ticketDAO.listarTickets());
                            break;
                        case "3":
                            buscarPorPrioridad(scanner, ticketDAO);
                            break;
                        case "4":
                            actualizarEstado(scanner, ticketDAO);
                            break;
                        case "0":
                            continuar = false;
                            break;
                        default:
                            System.out.println("Opción no válida.");
                    }
                } catch (SQLException e) {
                    System.err.println("Error al acceder a MySQL: " + e.getMessage());
                }
            }
        }
        System.out.println("Aplicación finalizada.");
    }

    private static void mostrarMenu() {
        System.out.println("\n=== Gestión de tickets de soporte ===");
        System.out.println("1. Crear ticket (prioridad automática)");
        System.out.println("2. Listar todos los tickets");
        System.out.println("3. Filtrar tickets por prioridad");
        System.out.println("4. Cambiar estado de un ticket");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static void crearTicket(Scanner scanner, TicketService ticketService) throws SQLException {
        System.out.print("Nombre del cliente: ");
        String clienteNombre = scanner.nextLine().trim();
        System.out.print("Email del cliente: ");
        String clienteEmail = scanner.nextLine().trim();
        System.out.print("Asunto: ");
        String asunto = scanner.nextLine().trim();
        System.out.print("Descripción: ");
        String descripcion = scanner.nextLine().trim();

        Ticket ticket = ticketService.registrarNuevoTicket(
                clienteNombre, clienteEmail, asunto, descripcion);
        System.out.println("Ticket creado con prioridad " + ticket.getPrioridad()
                + " (ID: " + ticket.getId() + ").");
    }

    private static void buscarPorPrioridad(Scanner scanner, TicketDAO ticketDAO) throws SQLException {
        System.out.println("Prioridad: 1. CRITICA  2. ALTA  3. MEDIA");
        int seleccion = leerSeleccion(scanner, PRIORIDADES.length);
        if (seleccion >= 0) {
            mostrarTickets(ticketDAO.buscarPorPrioridad(PRIORIDADES[seleccion]));
        }
    }

    private static void actualizarEstado(Scanner scanner, TicketDAO ticketDAO) throws SQLException {
        System.out.print("ID del ticket: ");
        String entradaId = scanner.nextLine().trim();
        final int id;
        try {
            id = Integer.parseInt(entradaId);
        } catch (NumberFormatException e) {
            System.out.println("El ID debe ser un número entero.");
            return;
        }

        System.out.println("Nuevo estado: 1. ABIERTO  2. EN_PROCESO  3. RESUELTO");
        int seleccion = leerSeleccion(scanner, ESTADOS.length);
        if (seleccion >= 0) {
            boolean actualizado = ticketDAO.actualizarEstado(id, ESTADOS[seleccion]);
            System.out.println(actualizado
                    ? "Estado actualizado."
                    : "No se encontró un ticket con ese ID.");
        }
    }

    private static int leerSeleccion(Scanner scanner, int cantidadOpciones) {
        System.out.print("Seleccione una opción: ");
        String entrada = scanner.nextLine().trim();
        try {
            int seleccion = Integer.parseInt(entrada) - 1;
            if (seleccion >= 0 && seleccion < cantidadOpciones) {
                return seleccion;
            }
        } catch (NumberFormatException e) {
            System.out.println("Selección no válida.");
            return -1;
        }
        System.out.println("Selección no válida.");
        return -1;
    }

    private static void mostrarTickets(List<Ticket> tickets) {
        if (tickets.isEmpty()) {
            System.out.println("No se encontraron tickets.");
            return;
        }
        for (Ticket ticket : tickets) {
            System.out.println(ticket);
        }
    }
}
