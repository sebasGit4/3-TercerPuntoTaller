/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

/**
 *
 * @author sebas
 */
import java.util.Scanner;
import Modelo.ModeloEstudiante;

public class Vista {

    private Scanner scanner;

    public Vista() {
        scanner = new Scanner(System.in);
    }

    public int pedirCantidadEstudiantes() {
        System.out.println("¿Cuantos estudiantes desea registrar?");
        return scanner.nextInt();
    }

    public void mostrarEncabezadoRegistro(int numero, int total) {
        System.out.println("==========================================");
        System.out.println("  Registrando Estudiante " + numero + " de " + total);
        System.out.println("==========================================");
    }

    public String pedirNombre() {
        System.out.println("Ingrese el nombre del estudiante:");
        scanner.nextLine();
        return scanner.nextLine();
    }

    public double pedirNotaSoftware() {
        System.out.println("Ingrese la nota de Software (0 - 5):");
        double nota = scanner.nextDouble();
        if (nota < 0 || nota > 5) {
            System.out.println("La nota deberia estar entre 0 y 5");
        }
        return nota;
    }

    public double pedirNotaHardware() {
        System.out.println("Ingrese la nota de Hardware (0 - 5):");
        double nota = scanner.nextDouble();
        if (nota < 0 || nota > 5) {
            System.out.println("La nota debería estar entre 0 y 5");
        }
        return nota;
    }

    public double pedirNotaMatematicas() {
        System.out.println("Ingrese la nota de Matematicas (0 - 5):");
        double nota = scanner.nextDouble();
        if (nota < 0 || nota > 5) {
            System.out.println("La nota deberia estar entre 0 y 5");
        }
        return nota;
    }

    public void mostrarConfirmacion(int codigo) {
        System.out.println(" Estudiante registrado con codigo: " + codigo);
        System.out.println("==========================================");
    }

    public void mostrarEncabezadoListado(int total) {
        System.out.println("═════════════════════════════════════════");
        System.out.println("    LISTADO TOTAL DE ESTUDIANTES    ");
        System.out.println("    Total registrados: " + total);
        System.out.println("═════════════════════════════════════════");
    }

    public void mostrarEstudiante(ModeloEstudiante estudiante) {
        System.out.println("==========================================");
        System.out.println(" " + estudiante.getNombre() + " - Codigo: " + estudiante.getCodigo());
        System.out.println("==========================================");
        System.out.println(" NOTAS:");
        System.out.println("   Software:    " + estudiante.getNotaDesarrollo1());
        System.out.println("   Hardware:    " + estudiante.getNotaDesarrollo2());
        System.out.println("   Matematicas: " + estudiante.getNotaMatematicas());
        System.out.println("===========================================");
        System.out.println(" DEFINITIVAS:");
        System.out.println("   Desarrollo (60%):  " + estudiante.calcularDefinitivaDesarrollo());
        System.out.println("   Matematicas (40%): " + estudiante.calcularDefinitivaMatematicas());
        System.out.println("==========================================");
        System.out.println(" DEFINITIVA TOTAL: " + estudiante.calcularDefinitiva());
        String estado = estudiante.obtenerAprobacion();
        if (estado.equals("SI Aprueba")) {
            System.out.println(" ESTADO:  " + estado);
        } else {
            System.out.println(" ESTADO:  " + estado);
        }
        System.out.println("==========================================");
    }

    public void mostrarResumen(int total, int aprobados, int reprobados, double promedio) {
        System.out.println("═════════════════════════════════════════");
        System.out.println("         RESUMEN ESTADISTICO        ");
        System.out.println("═════════════════════════════════════════");
        System.out.println(" Total estudiantes:       " + total);
        System.out.println(" Aprobados:            " + aprobados);
        System.out.println(" Reprobados:           " + reprobados);
        System.out.println(" Promedio general:     " + promedio);
        System.out.println("═════════════════════════════════════════");
    }

    // Pedir nota límite
    public double pedirNotaLimite() {
        System.out.println("==========================================");
        System.out.println("Ingrese la nota limite (0 - 4.9):");
        double notaLimite = scanner.nextDouble();
        if (notaLimite < 0.0 || notaLimite > 4.9) {
            System.out.println("La nota debe estar entre 0 y 4.9");
        }
        return notaLimite;
    }

    // Mostrar encabezado del filtro
    public void mostrarEncabezadoFiltro(double notaLimite) {
        System.out.println("==========================================");
        System.out.println(" Estudiantes con definitiva > " + notaLimite);
        System.out.println("==========================================");
    }

    // Mostrar estudiante filtrado
    public void mostrarEstudianteFiltrado(ModeloEstudiante estudiante) {
        System.out.println(" Codigo:     " + estudiante.getCodigo());
        System.out.println(" Nombre:     " + estudiante.getNombre());
        System.out.println(" Definitiva: " + estudiante.calcularDefinitiva());
        System.out.println("==========================================");
    }

    // Pedir cifra de incremento
    public double pedirCifraIncremento() {
        System.out.println("==========================================");
        System.out.println("Ingrese cifra de incremento (0 - 0.5):");
        double cifra = scanner.nextDouble();
        if (cifra < 0.0 || cifra > 0.5) {
            System.out.println("La cifra debe estar entre 0 y 0.5");
        }
        return cifra;
    }

    // Confirmar incremento
    public void mostrarConfirmacionIncremento() {
        System.out.println("==========================================");
        System.out.println(" Notas de desarrollo incrementadas");
        System.out.println("==========================================");
    }
}
