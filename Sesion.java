/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.registroatletas;

/**
 *
 * @author user
 */
public class Sesion {

    String fecha;
    String tipoEntrenamiento;
    double valorRendimiento;

    public Sesion(String fecha, String tipoEntrenamiento, double valorRendimiento) {
        this.fecha = fecha;
        this.tipoEntrenamiento = tipoEntrenamiento;
        this.valorRendimiento = valorRendimiento;
    }
}