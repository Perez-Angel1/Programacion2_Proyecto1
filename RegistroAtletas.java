/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.registroatletas;

import com.google.gson.Gson;
import java.io.*;
import java.util.*;

/**
 *
 * @author user
 */
public class RegistroAtletas {

    static List<Atleta> atletas = new ArrayList<Atleta>();
    static final String ARCHIVO = "atletas.json";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        cargarDatos();

        while (true) {
            System.out.println("1. Registrar atleta\n2. Agregar sesión\n3. Consultar atleta\n4. Guardar y salir");
            int op = sc.nextInt();
            sc.nextLine();
            switch (op) {
                case 1:
                    registrarAtleta(sc);
                    break;
                case 2:
                    agregarSesion(sc);
                    break;
                case 3:
                    consultarAtleta(sc);
                    break;
                case 4:
                    guardarDatos();
                    return;
            }
        }
    }

    static void registrarAtleta(Scanner sc) {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Edad: ");
        int edad = sc.nextInt();
        sc.nextLine();
        System.out.print("Disciplina: ");
        String d = sc.nextLine();
        System.out.print("Departamento: ");
        String dep = sc.nextLine();
        atletas.add(new Atleta(nombre, edad, d, dep));
    }

    static void agregarSesion(Scanner sc) {
        System.out.print("Nombre del atleta: ");
        String nombre = sc.nextLine();
        Atleta a = buscarAtleta(nombre);
        if (a == null) {
            System.out.println("No encontrado.");
            return;
        }
        System.out.print("Fecha: ");
        String fecha = sc.nextLine();
        System.out.print("Tipo: ");
        String tipo = sc.nextLine();
        System.out.print("Rendimiento: ");
        double val = sc.nextDouble();
        sc.nextLine();
        a.agregarSesion(new Sesion(fecha, tipo, val));
    }

    static void consultarAtleta(Scanner sc) {
        System.out.print("Nombre del atleta: ");
        String nombre = sc.nextLine();
        Atleta a = buscarAtleta(nombre);
        if (a == null) {
            System.out.println("No encontrado.");
            return;
        }
        System.out.println("Sesiones:");
        for (Sesion s : a.sesiones) {
            System.out.println(s.fecha + " - " + s.tipoEntrenamiento + " - " + s.valorRendimiento);
        }
        System.out.println("Mejor rendimiento: " + a.mejorRendimiento());
        System.out.println("Promedio: " + a.promedioRendimiento());
    }

    static Atleta buscarAtleta(String nombre) {
        for (Atleta a : atletas) {
            if (a.nombre.equalsIgnoreCase(nombre)) {
                return a;
            }
        }
        return null;
    }

    static void guardarDatos() {
        try ( Writer w = new FileWriter(ARCHIVO)) {
            new Gson().toJson(atletas, w);
            System.out.println("Datos guardados.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    static void cargarDatos() {
        try ( Reader r = new FileReader(ARCHIVO)) {
            Atleta[] data = new Gson().fromJson(r, Atleta[].class);
            if (data != null) {
                atletas = new ArrayList<Atleta>(Arrays.asList(data));
            }
        } catch (IOException e) {
            System.out.println("No se encontró archivo, se creará nuevo.");
        }
    }
}
