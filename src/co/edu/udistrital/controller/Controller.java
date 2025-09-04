/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udistrital.controller;

import co.edu.udistrital.model.Personaje;
import co.edu.udistrital.modelPersonajes.*;
import co.edu.udistrital.strategy.*;
import co.edu.udistrital.view.Vista;

/**
 *
 * @author Estudiantes
 */
public class Controller {
    
    private Vista vista;

    public Controller() {
        vista = new Vista();
    }
    
    public void run() {

        vista.mostrarInformacion("Bienvenido al mundo de Harry PotterElige un personaje para invocar:\n1. Harry Potter\n2. Hermione Granger\n3. Ron Weasley");

        int opcion = Integer.parseInt(vista.leerDato("Opcion:\n"));

        Personaje personaje = null;

        switch (opcion) {
            case 1 -> personaje = new HarryPotter(new ExpectoPatronum());
            case 2 -> personaje = new HermioneGranger(new WingardiumLeviosa());
            case 3 -> personaje = new RonWeasly(new Expelliarmus());
            default -> {
                vista.mostrarInformacion("Opción invalida. Saliendo del juego.");
                return;
            }
        }
        
        personaje.MostrarPersonaje();
        personaje.ejecutarHechizo();

        int cambiar = Integer.parseInt(vista.leerDato("\n¿Deseas cambiar el hechizo de " + personaje.getClass().getSimpleName() + "? (1/0)"));

        if (cambiar == 1) {
            vista.mostrarInformacion("Elige un nuevo hechizo:\n1. Expecto Patronum\n2. Expelliarmus\n3. Oculus Reparo\n4. Wingardium Leviosa");

            int nuevo = Integer.parseInt(vista.leerDato("Opcion:"));
            Hechizo hechizo = switch (nuevo) {
                case 1 -> new ExpectoPatronum();
                case 2 -> new Expelliarmus();
                case 3 -> new OculusReparo();
                case 4 -> new WingardiumLeviosa();
                default -> null;
            };

            if (hechizo != null) {
                personaje.setHechizo(hechizo);
                vista.mostrarInformacion("\nEl hechizo ha sido cambiado exitosamente.");
                personaje.MostrarPersonaje();
                personaje.ejecutarHechizo();
            } else {
                vista.mostrarInformacion("Hechizo invalido, manteniendo el actual.");
            }
        }

        vista.mostrarInformacion("\nGracias por jugar!");
    }
}
    
    
