/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.time.LocalDateTime;

public class cita {
    private int id;
    private String cliente;
    private String servicio;
    private String empleado;
    private LocalDateTime fechaHora;

    public cita() {}

    public cita(int id, String cliente, String servicio, String empleado, LocalDateTime fechaHora) {
        this.id = id;
        this.cliente = cliente;
        this.servicio = servicio;
        this.empleado = empleado;
        this.fechaHora = fechaHora;
    }

    public cita(String cliente, String servicio, String empleado, LocalDateTime fechaHora) {
        this.cliente = cliente;
        this.servicio = servicio;
        this.empleado = empleado;
        this.fechaHora = fechaHora;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }
    public String getServicio() { return servicio; }
    public void setServicio(String servicio) { this.servicio = servicio; }
    public String getEmpleado() { return empleado; }
    public void setEmpleado(String empleado) { this.empleado = empleado; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }

    @Override
    public String toString() {
        return id + " | " + cliente + " | " + servicio + " | " + empleado + " | " + fechaHora;
    }
}

/**
 *
 * @author LENOVO
 */

