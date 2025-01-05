/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.util.Date;

/**
 *
 * @author PC-EXEQ
 */
public class Pago {
    private int id;
    private double monto;
    private Date fechaPago;
    private int idMembresia;

    public Pago() {
    }

    public Pago(int id, double monto, Date fechaPago, int idMembresia) {
        this.id = id;
        this.monto = monto;
        this.fechaPago = fechaPago;
        this.idMembresia = idMembresia;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public Date getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(Date fechaPago) {
        this.fechaPago = fechaPago;
    }

    public int getIdMembresia() {
        return idMembresia;
    }

    public void setIdMembresia(int idMembresia) {
        this.idMembresia = idMembresia;
    }
    
    
}
