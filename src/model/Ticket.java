package model;

import java.sql.Timestamp;

public class Ticket {
    private int id;
    private String clienteNombre;
    private String clienteEmail;
    private String asunto;
    private String descripcion;
    private String prioridad;
    private String estado;
    private Timestamp fechaCreacion;

    public Ticket() {
    }

    public Ticket(int id, String clienteNombre, String clienteEmail, String asunto,
                  String descripcion, String prioridad, String estado, Timestamp fechaCreacion) {
        this.id = id;
        this.clienteNombre = clienteNombre;
        this.clienteEmail = clienteEmail;
        this.asunto = asunto;
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.estado = estado;
        this.fechaCreacion = fechaCreacion;
    }

    public Ticket(String clienteNombre, String clienteEmail, String asunto, String descripcion) {
        this.clienteNombre = clienteNombre;
        this.clienteEmail = clienteEmail;
        this.asunto = asunto;
        this.descripcion = descripcion;
        this.estado = "ABIERTO";
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getClienteNombre() {
        return clienteNombre;
    }

    public void setClienteNombre(String clienteNombre) {
        this.clienteNombre = clienteNombre;
    }

    public String getClienteEmail() {
        return clienteEmail;
    }

    public void setClienteEmail(String clienteEmail) {
        this.clienteEmail = clienteEmail;
    }

    public String getAsunto() {
        return asunto;
    }

    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Timestamp getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Timestamp fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "id=" + id +
                ", clienteNombre='" + clienteNombre + '\'' +
                ", clienteEmail='" + clienteEmail + '\'' +
                ", asunto='" + asunto + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", prioridad='" + prioridad + '\'' +
                ", estado='" + estado + '\'' +
                ", fechaCreacion=" + fechaCreacion +
                '}';
    }
}
