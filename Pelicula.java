/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_biblioteca;

/**
 *
 * @author Alberto
 */
public class Pelicula extends Recurso {
    private String director;
    
    public void setDirector(String director) {
        this.director = director;
    }

    public String getDirector() {
        return director;
    }
    
    
    @Override
    public String toString(){
    return "Pelicula: " + getTitulo() + ", autor: " + getDirector() + ", ano: " + getAno();
    }
    
}
