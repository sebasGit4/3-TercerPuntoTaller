/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.estudiantestecnologia;
/**
 *
 * @author sebas
 */
import Modelo.ModeloEstudiante;
import Vista.Vista;

public class EstudiantesTecnologia {
    
    public static void main(String[] args) {
        // Instanciar
        Vista vista = new Vista();
        
        // Pedir cantidad de estudiantes
        int cantidadEstudiantes = vista.pedirCantidadEstudiantes();
        
        // Crear el arreglo para almacenar los estudiantes
        ModeloEstudiante[] estudiantes = new ModeloEstudiante[cantidadEstudiantes]; // tamaño igual a la cantidad de estudiantes
        
        // Registrar estudiantes
        for (int i = 0; i < cantidadEstudiantes; i++) {
            vista.mostrarEncabezadoRegistro(i + 1, cantidadEstudiantes);
            ModeloEstudiante estudiante = new ModeloEstudiante();
            int codigoGenerado = 21001 + i;
            
            String nombre = vista.pedirNombre();
            double notaSoftware = vista.pedirNotaSoftware();
            double notaHardware = vista.pedirNotaHardware();
            double notaMatematicas = vista.pedirNotaMatematicas();
            
            estudiante.setCodigo(codigoGenerado);
            estudiante.setNombre(nombre);
            estudiante.setNotaDesarrollo1(notaSoftware);
            estudiante.setNotaDesarrollo2(notaHardware);
            estudiante.setNotaMatematicas(notaMatematicas);
            estudiantes[i] = estudiante;
            
            vista.mostrarConfirmacion(codigoGenerado);
        }
        
        // Mostrar encabezado del listado
        vista.mostrarEncabezadoListado(cantidadEstudiantes);
        
        // mostrar cada estudiante
        for (int i = 0; i < estudiantes.length; i++) {
            if (estudiantes[i] != null) {
                vista.mostrarEstudiante(estudiantes[i]);
            }
        }
        
        // Calcular datos
        int aprobados = 0;
        int reprobados = 0;
        double sumaNotas = 0;
        for (int i = 0; i < estudiantes.length; i++) {
            if (estudiantes[i] != null) {
                if (estudiantes[i].obtenerAprobacion().equals("SI APRUEBA")) {
                    aprobados++;
                } else {
                    reprobados++;
                }
                sumaNotas += estudiantes[i].calcularDefinitiva();
            }
        }
        double promedio = sumaNotas / cantidadEstudiantes;
        
        //  Mostrar resumen
        vista.mostrarResumen(cantidadEstudiantes, aprobados, reprobados, promedio);

        // Filtrar por nota limite
        double notaLimite = vista.pedirNotaLimite();
        vista.mostrarEncabezadoFiltro(notaLimite);
        for (int i = 0; i < estudiantes.length; i++) {
            if (estudiantes[i] != null) {
                if (estudiantes[i].superaNotaLimite(notaLimite)) {
                    vista.mostrarEstudianteFiltrado(estudiantes[i]);
                }
            }
        }

        //  Incrementar notas de desarrollo
        double cifra = vista.pedirCifraIncremento();
        for (int i = 0; i < estudiantes.length; i++) {
            if (estudiantes[i] != null) {
                estudiantes[i].incrementarNotaDesarrollo(cifra);
            }
        }
        vista.mostrarConfirmacionIncremento();
    }
}
