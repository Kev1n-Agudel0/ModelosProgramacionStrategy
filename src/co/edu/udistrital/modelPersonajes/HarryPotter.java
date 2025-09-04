/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udistrital.modelPersonajes;

import co.edu.udistrital.model.Personaje;
import co.edu.udistrital.strategy.Hechizo;

/**
 *
 * @author Estudiantes
 */
public class HarryPotter extends Personaje {
    public HarryPotter(Hechizo hechizo) {
        super(hechizo);
    }

    @Override
    public void MostrarPersonaje() {
        System.out.println("Harry Potter ha usado el hechizo: " + getHechizo());
    }
}

