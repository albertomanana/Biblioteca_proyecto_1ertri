/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_biblioteca;

/**
 *
 * @author Alberto
 */
public class Libro extends Recurso {
    private String autor;
    
    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getAutor() {
        return autor;
    }
    
    @Override
    public String toString(){
    return "Libro: " + getTitulo() + ", autor: " + getAutor() + ", ano: " + getAno();
    }
       
}
