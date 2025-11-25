/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proyecto_biblioteca;

import java.util.Scanner;

/**
 *
 * @author Alberto
 */
public class Proyecto_biblioteca {

    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        Scanner sc = new Scanner (System.in);
        int opcion = 0;
        int tipo = 0;
        
        do { 
            System.out.println("Menu");
            System.out.println("1. Agregar recurso");
            System.out.println("2. Listar recursos");
            System.out.println("3. Buscar recursos");
            System.out.println("4. Eliminar recurso");
            System.out.println("5. Ordenar por titulo");
            System.out.println("6. Ordenar por ano");
            System.out.println("7. Salir");
            System.out.println("Elige una opcion: ");
            
            opcion = sc.nextInt();
            sc.nextLine();
            
                switch (opcion){
                    
                    case 1 -> { 
                        //MINI MENU PARA SELECCIONAR RECURSOS
                        System.out.println("Que recurso quieres anadir?");
                        System.out.println("1. Libro");
                        System.out.println("2. Revista");
                        System.out.println("3. Pelicula");
                        System.out.println("4. Volver atras");
                        System.out.println("Elige una opcion: ");
                        
                        tipo = sc.nextInt();
                        sc.nextLine(); 
                        
                        if (tipo ==4){
                        break;
                        
                        }
                  
                           
                        System.out.println("Introduce el titulo");
                        String titulo = sc.nextLine();
                        
                        System.out.println("Introduce el ano");
                        int ano = sc.nextInt();
                        sc.nextLine();
                        
                       //AUTOR, DIRECTOR O EDITOR DEL RECURSO
                       
                                    switch (tipo) {
                                        
                                        //CASO 1: AUTOR
                                        case 1 ->                         {
                                                System.out.println("Introduce el autor: ");
                                                String autor = sc.nextLine();//GUARDAR AUTOR
                                                Libro recurso = new Libro();//CREAR NUEVO RECURSO
                                                ((Libro)recurso).setTitulo(titulo);//IMPLEMENTAR EL TITULO
                                                ((Libro)recurso).setAno(ano);//IMPLEMENTAR EL AÑO
                                                ((Libro)recurso).setAutor(autor);//
                                                System.out.println("Recurso anadido");
                                                biblioteca.agregarRecurso(recurso);
                                            }
                                        case 2 ->                         {
                                                System.out.println("Introduce el editor: ");
                                                String editor = sc.nextLine();
                                                Revista recurso = new Revista();
                                                recurso.setTitulo(titulo);
                                                recurso.setAno(ano);
                                                ((Revista)recurso).setEditor(editor);
                                                System.out.println("Recurso anadido");
                                                biblioteca.agregarRecurso(recurso);
                                            }
                                        case 3 ->                         {
                                                System.out.println("Introduce el director: ");
                                                String director = sc.nextLine();
                                                Pelicula recurso = new Pelicula();
                                                recurso.setTitulo(titulo);
                                                recurso.setAno(ano);
                                                ((Pelicula)recurso).setDirector(director);
                                                System.out.println("Recurso anadido");
                                                biblioteca.agregarRecurso(recurso);
                                            }
                                        default -> {
                                            System.out.println("Opción no valida");
                                        }
                                    }
          
                  
                    }
                    case 2 -> {
                        biblioteca.listarRecursos();
                    }
                    
                    case 3 -> {
                        //BUSCAR , NO FUNCIONA
                    System.out.println("Introduce el titulo del recurso que deseas buscar");
                    //sc.nextLine();
                    String texto = sc.nextLine();                    
                    biblioteca.buscarPorTitulo(texto);
                        System.out.println("Texto introducido: " +texto);
                    }
                    
                    //ELIMINAR , FUNCIONANDO!!
                    case 4 -> {
                        System.out.println("Introduce el titulo del recurso que deseas eliminar");
                        //sc.nextLine();
                        String texto = sc.nextLine();
                        biblioteca.eliminarPorTitulo(texto);
                    }
                    
                    case 5 -> {
                        biblioteca.ordenarPorTitulo();
                        biblioteca.listarRecursos();
                    }
                    
                    case 6 ->{
                        biblioteca.ordenarPorAno();
                        biblioteca.listarRecursos();
                    }
                    
                    default ->
                        System.out.println("Opcion no valida");
                    
                }
                    
        }while (opcion !=7); 
        System.out.println("Gracias");
    }
    
}

