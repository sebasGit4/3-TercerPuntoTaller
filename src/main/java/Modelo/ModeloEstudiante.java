/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
/**
 *
 * @author sebas
 */
public class ModeloEstudiante {

    private int codigo;
    private int Nestudiantes;
    private String nombre;
    private double notaDesarrollo1;
    private double notaDesarrollo2;
    private double notaMatematicas;
    private String finalDesarrollo;
    private String finalMate;

    public ModeloEstudiante() {
    }

    public ModeloEstudiante(int codigo, int Nestudiantes, double notaDesarrollo1,double notaDesarrollo2, double notaMatematicas,String finalDesarrollo, String finalMate) {
        this.codigo = codigo;
        this.Nestudiantes = Nestudiantes;
        this.notaDesarrollo1 = notaDesarrollo1;
        this.notaDesarrollo2 = notaDesarrollo2;
        this.notaMatematicas = notaMatematicas;
        this.finalDesarrollo = finalDesarrollo;
        this.finalMate = finalMate;
    }

    public int getCodigo() {
        return codigo;
    }
    
    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
    
    public int getNestudiantes() {
        return Nestudiantes;
    }
    
    public void setNestudiantes(int Nestudiantes) {
        this.Nestudiantes = Nestudiantes;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public double getNotaDesarrollo1() {
        return notaDesarrollo1;
    }
    
    public void setNotaDesarrollo1(double notaDesarrollo1) {
        this.notaDesarrollo1 = notaDesarrollo1;
    }
    
    public double getNotaDesarrollo2() {
        return notaDesarrollo2;
    }
    
    public void setNotaDesarrollo2(double notaDesarrollo2) {
        this.notaDesarrollo2 = notaDesarrollo2;
    }
    
    public double getNotaMatematicas() {
        return notaMatematicas;
    }
    
    public void setNotaMatematicas(double notaMatematicas) {
        this.notaMatematicas = notaMatematicas;
    }
    
    public String getFinalDesarrollo() {
        return finalDesarrollo;
    }
    
    public void setFinalDesarrollo(String finalDesarrollo) {
        this.finalDesarrollo = finalDesarrollo;
    }
    
    public String getFinalMate() {
        return finalMate;
    }
    
    public void setFinalMate(String finalMate) {
        this.finalMate = finalMate;
    }
    
    //metodo asignar codigos 
    public int codigoEstudiante() {
        this.codigo = 21000 + this.Nestudiantes;
        return this.codigo;
    }
    
    //metodo calcular definitiva desarrollo
    public double calcularDefinitivaDesarrollo() {
        double notaSoft = this.notaDesarrollo1 * 0.30;
        double notaHard = this.notaDesarrollo2 * 0.30;
        double definitiva = notaSoft + notaHard;
        return definitiva;
    }
    
    //metodo calcular definitiva matematicas
    public double calcularDefinitivaMatematicas() {
        double notaMate = this.notaMatematicas * 0.40;
        return notaMate;
    }
    
    //metodo calcular definitiva general 
    public double calcularDefinitiva() {
        double defDesarrollo = this.calcularDefinitivaDesarrollo();
        double defMatematicas = this.calcularDefinitivaMatematicas();
        double definitivaTotal = defDesarrollo + defMatematicas;
        return definitivaTotal;
    }
    
    //metodo obtener aprobacion
    public String obtenerAprobacion() {
        double definitiva = this.calcularDefinitiva();
        if (definitiva >= 3.5) {
            return "SI APRUEBA";
        } else {
            return "NO APRUEBA";
        }
    }

    // verificar si supera la nota limite
    public boolean superaNotaLimite(double notaLimite) {
        if (this.calcularDefinitiva() > notaLimite) {
            return true;
        } else {
            return false;
        }
    }

    // incrementar nota de desarrollo
    public void incrementarNotaDesarrollo(double cifra) {
        // verificar Software
        if (this.notaDesarrollo1 + cifra <= 5.0) {
            this.notaDesarrollo1 = this.notaDesarrollo1 + cifra;
        } else {
            this.notaDesarrollo1 = 5.0;
        }
        // verificar Hardware
        if (this.notaDesarrollo2 + cifra <= 5.0) {
            this.notaDesarrollo2 = this.notaDesarrollo2 + cifra;
        } else {
            this.notaDesarrollo2 = 5.0;
        }
    }
}
