/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udistrital.strategy;

/**
 *
 * @author Estudiantes
 */
public class Expelliarmus implements Hechizo {

    @Override
    public void lanzar() {
        System.out.println("Expelliarmus! Quitar objetos de la mano de sus victimas");
    }

    @Override
    public String toString() {
        return "WingardiumLeviosa";
    }
    
}
