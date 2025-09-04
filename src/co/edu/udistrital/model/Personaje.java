/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udistrital.model;

import co.edu.udistrital.strategy.Hechizo;

/**
 *
 * @author Estudiantes
 */
public abstract class Personaje {
    private Hechizo hechizo;

    public Personaje(Hechizo hechizo) {
        this.hechizo = hechizo;
    }

    public Hechizo getHechizo() {
        return hechizo;
    }

    public void setHechizo(Hechizo hechizo) {
        this.hechizo = hechizo;
    }

    public void ejecutarHechizo() {
        if (hechizo != null) {
            hechizo.lanzar();
        } else {
            System.out.println("Este personaje no tiene hechizo asignado.");
        }
    }

    // Método abstracto que cada personaje implementa
    public abstract void MostrarPersonaje();
}

