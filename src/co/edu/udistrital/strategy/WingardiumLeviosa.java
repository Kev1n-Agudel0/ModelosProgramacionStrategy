/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udistrital.strategy;

/**
 *
 * @author Estudiantes
 */
public class WingardiumLeviosa implements Hechizo {

    @Override
    public void lanzar() {
        System.out.println("WingardiumLeviosa! Levitar Objetos");
    }

    @Override
    public String toString() {
        return "WingardiumLeviosa";
    }
    
    
}
