/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package main;

import dao.CitaDAO;
import model.cita;

import java.time.LocalDateTime;

public class MainApp {
    public static void main(String[] args) {
        CitaDAO dao = new CitaDAO();

        // 1) Insertar - modifica los datos si quieres
        cita nueva = new cita("Ana López", "Manicure", "María Pérez", LocalDateTime.of(2025, 8, 12, 10, 30));
        dao.insertar(nueva);

        // 2) Listar
        System.out.println("Listado de citas:");
        dao.listar().forEach(System.out::println);

        // 3) Actualizar ejemplo (asegúrate de que exista id=1)
        cita actualizar = new cita(1, "Ana López", "Pedicure", "María Pérez", LocalDateTime.of(2025, 8, 12, 12, 0));
        dao.actualizar(actualizar);

        // 4) Eliminar ejemplo (asegúrate de que exista id=2)
        dao.eliminar(2);
    }
}

  

