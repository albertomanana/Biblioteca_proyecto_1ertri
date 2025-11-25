/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_biblioteca;

import java.util.ArrayList;
import java.util.Comparator;

/**
 *
 * @author Alberto
 */
public class Biblioteca {
    private ArrayList<Recurso> recursos;
    
    public Biblioteca(){
        recursos = new ArrayList<>();
    }
    
    public void agregarRecurso(Recurso r){
    recursos.add(r);
    }
    
    public void listarRecursos() {
        for (Recurso r : recursos){
            System.out.println(r);
        }
    }
    
//    public void buscarPorTitulo(String texto){
//        
//        for (Recurso r: recursos){
//            if (r.getTitulo().toLowerCase().contains(texto.toLowerCase()));{
//                System.out.println(r);
//
//        
//        }
//      }
//      }






public void buscarPorTitulo(String texto) {
    for (Recurso r : recursos) {
        if (r.getTitulo().toLowerCase().contains(texto.toLowerCase())) {
            System.out.println(r);
        }
    }
}    
    
    
    
    
//    public void buscarPorTitulo(String texto){
//    if(texto == null || texto.trim().isEmpty()) {
//        System.out.println("Debes escribir un texto para buscar.");
//        return;
//    }
//
//    boolean encontrado = false;
//    for (Recurso r : recursos){
//        if (r.getTitulo().toLowerCase().contains(texto.toLowerCase())){
//            System.out.println(r);
//            encontrado = true;
//        }
//    }
//    if (!encontrado)
//        System.out.println("No se ha encontrado ningún recurso");
//}
//    
    
    
    
    
    
    
    
    
    
    
    public void eliminarPorTitulo(String texto){
        for (int i = 0; i < recursos.size(); i++){
            if (recursos.get(i).getTitulo().equalsIgnoreCase(texto)){
                recursos.remove(i);
                System.out.println("Recurso eliminado");
            return;
            }
        }
        System.out.println("No se ha encontrado ningun recurso");
    }
    
    public void ordenarPorTitulo(){
        recursos.sort(Comparator.comparing(r -> r.getTitulo().toLowerCase()));
        System.out.println("Recursos ordenados por título.");
    }
    
    public void ordenarPorAno(){
        recursos.sort(Comparator.comparingInt(r -> r.getAno()));
        System.out.println("Recursos ordenados por año.");
    }
    
}
