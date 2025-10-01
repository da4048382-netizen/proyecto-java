package com.colegio;

import com.colegio.dao.*;
import com.colegio.model.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            EstudianteDAO estDao = new EstudianteDAO();
            MateriaDAO matDao = new MateriaDAO();
            MatriculaDAO mtDao = new MatriculaDAO();
            NotaDAO notaDao = new NotaDAO();
            MaestroDAO maestroDao = new MaestroDAO();
            HorarioDAO horarioDao = new HorarioDAO();

            System.out.println("--- Lista de estudiantes actuales ---");
            for (Estudiante e : estDao.findAll()) System.out.println(e);

            System.out.println("\n--- Lista de materias con maestro ---");
            for (String s : matDao.findMateriasConMaestro()) System.out.println(s);

            System.out.println("\n--- Insertando un estudiante de ejemplo ---");
            Estudiante nuevo = new Estudiante("Prueba","Alumno", true, LocalDate.now());
            int idEst = estDao.insert(nuevo);
            System.out.println("Estudiante insertado con id = " + idEst);

            System.out.println("\n--- Insertando materia de ejemplo ---");
            Materia nuevaM = new Materia("Programación Avanzada", 1);
            int idMat = matDao.insert(nuevaM);
            System.out.println("Materia insertada id = " + idMat);

            System.out.println("\n--- Matriculando estudiante en materia ---");
            Matricula mat = new Matricula(idEst, idMat, true);
            int idMatricula = mtDao.insert(mat);
            System.out.println("Matricula id = " + idMatricula);

            System.out.println("\n--- Registrando nota ---");
            Nota n = new Nota(idMatricula, 4.75, LocalDate.now());
            int idNota = notaDao.insert(n);
            System.out.println("Nota registrada id = " + idNota);

            System.out.println("\n--- Materias del estudiante (JOIN) ---");
            List<String> materias = estDao.getMateriasDeEstudiante(idEst);
            materias.forEach(System.out::println);

            System.out.println("\n--- Notas del estudiante (JOIN) ---");
            List<String> notas = notaDao.getNotasPorEstudiante(idEst);
            notas.forEach(System.out::println);

            System.out.println("\n--- Horarios actuales ---");
            for (String h : horarioDao.findAll()) System.out.println(h);

            System.out.println("\n--- Demo finalizada ---");

        } catch (Exception ex) {
            ex.printStackTrace();
            System.err.println("Asegúrate de que la base de datos 'colegio' existe y las credenciales en src/main/resources/db.properties son correctas.");
        }
    }
}
