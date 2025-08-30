/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.registroatletas;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author user
 */
public class Atleta {

    String nombre;
    int edad;
    String disciplina;
    String departamento;
    List<Sesion> sesiones = new ArrayList<Sesion>();

    public Atleta(String nombre, int edad, String disciplina, String departamento) {
        this.nombre = nombre;
        this.edad = edad;
        this.disciplina = disciplina;
        this.departamento = departamento;
    }

    public void agregarSesion(Sesion s) {
        sesiones.add(s);
    }

    public double mejorRendimiento() {
        if (sesiones.isEmpty()) {
            return 0;
        }
        double max = sesiones.get(0).valorRendimiento;
        for (Sesion s : sesiones) {
            if (s.valorRendimiento > max) {
                max = s.valorRendimiento;
            }
        }
        return max;
    }

    public double promedioRendimiento() {
        if (sesiones.isEmpty()) {
            return 0;
        }
        double total = 0;
        for (Sesion s : sesiones) {
            total += s.valorRendimiento;
        }
        return total / sesiones.size();
    }
}
