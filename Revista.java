/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_biblioteca;

/**
 *
 * @author Alberto
 */
public class Revista extends Recurso {
    private String editor;
    
    public void setEditor(String editor) {
        this.editor = editor;
    }

    public String getEditor() {
        return editor;
    }
    
    
    
    @Override
    public String toString(){
    return "Revista: " + getTitulo() + ", autor: " + getEditor() + ", ano: " + getAno();
    }
    
}
