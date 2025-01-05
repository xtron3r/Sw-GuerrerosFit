/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author PC-EXEQ
 */
public class Horario {
    private int id;
    private Usuario usuario;
    private String dia;
    private String entrenamiento;

    public Horario() {
    }

    public Horario(int id, Usuario usuario, String dia, String entrenamiento) {
        this.id = id;
        this.usuario = usuario;
        this.dia = dia;
        this.entrenamiento = entrenamiento;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public String getDia() {
        return dia;
    }

    public void setDia(String dia) {
        this.dia = dia;
    }

    public String getEntrenamiento() {
        return entrenamiento;
    }

    public void setEntrenamiento(String entrenamiento) {
        this.entrenamiento = entrenamiento;
    }
    
    
}
