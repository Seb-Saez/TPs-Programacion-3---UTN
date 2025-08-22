package TP1_colecciones;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Alumno a1 = new Alumno("Jorge", 4);
        Alumno a2= new Alumno("David", 7);
        Alumno a3 = new Alumno("Seba", 9);
        Alumno a4 = new Alumno("Carlos", 10);
        Alumno a5 = new Alumno("Marcelo", 6);

        List<Alumno> arrayAlumnos = new ArrayList<>();
        arrayAlumnos.add(a1);
        arrayAlumnos.add(a2);
        arrayAlumnos.add(a3);
        arrayAlumnos.add(a4);
        arrayAlumnos.add(a5);

        for (Alumno i : arrayAlumnos){
            System.out.println(i);
        }
    }
}
