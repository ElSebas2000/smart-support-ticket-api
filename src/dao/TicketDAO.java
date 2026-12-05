package dao;

import config.DatabaseConnection;
import model.Ticket;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class TicketDAO {
    private static final String INSERT_TICKET =
            "INSERT INTO tickets (cliente_nombre, cliente_email, asunto, descripcion, prioridad, estado) " +
                    "VALUES (?, ?, ?, ?, ?, ?)";
    private static final String SELECT_ALL =
            "SELECT id, cliente_nombre, cliente_email, asunto, descripcion, prioridad, estado, fecha_creacion " +
                    "FROM tickets ORDER BY id";
    private static final String SELECT_BY_PRIORITY =
            "SELECT id, cliente_nombre, cliente_email, asunto, descripcion, prioridad, estado, fecha_creacion " +
                    "FROM tickets WHERE prioridad = ? ORDER BY id";
    private static final String UPDATE_STATE =
            "UPDATE tickets SET estado = ? WHERE id = ?";

    public void crearTicket(Ticket ticket) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     INSERT_TICKET, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, ticket.getClienteNombre());
            statement.setString(2, ticket.getClienteEmail());
            statement.setString(3, ticket.getAsunto());
            statement.setString(4, ticket.getDescripcion());
            statement.setString(5, ticket.getPrioridad());
            statement.setString(6, ticket.getEstado());
            statement.executeUpdate();

            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    ticket.setId(generatedKeys.getInt(1));
                }
            }
        }
    }

    public List<Ticket> listarTickets() throws SQLException {
        List<Ticket> tickets = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_ALL);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                tickets.add(mapearTicket(resultSet));
            }
        }
        return tickets;
    }

    public List<Ticket> buscarPorPrioridad(String prioridad) throws SQLException {
        List<Ticket> tickets = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_BY_PRIORITY)) {
            statement.setString(1, prioridad);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    tickets.add(mapearTicket(resultSet));
                }
            }
        }
        return tickets;
    }

    public boolean actualizarEstado(int id, String nuevoEstado) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(UPDATE_STATE)) {
            statement.setString(1, nuevoEstado);
            statement.setInt(2, id);
            return statement.executeUpdate() > 0;
        }
    }

    private Ticket mapearTicket(ResultSet resultSet) throws SQLException {
        return new Ticket(
                resultSet.getInt("id"),
                resultSet.getString("cliente_nombre"),
                resultSet.getString("cliente_email"),
                resultSet.getString("asunto"),
                resultSet.getString("descripcion"),
                resultSet.getString("prioridad"),
                resultSet.getString("estado"),
                resultSet.getTimestamp("fecha_creacion")
        );
    }
}
