package com.guerra.coleccionesactividad4;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author Martín_Guerra
 */
public class ColeccionesActividad4 {
    public static void main(String[] args) {
        Map <String, Curso> cursos = new HashMap();
        cursos.put("3a", new Curso("Programación 4", "Pedro Pérez"));
        cursos.put("4b", new Curso("Estadística","Lautaro Martinez"));
        cursos.put("5c", new Curso("Inglés","Susan Calvin"));
        
        Curso curso1 = cursos.get("3a");
        System.out.println("Recuperado:" + curso1);
        
        System.out.println("Lista de cursos:");
        for(Map.Entry<String, Curso>entry:cursos.entrySet()){
            System.out.println(entry);
            
        }
    }
}
