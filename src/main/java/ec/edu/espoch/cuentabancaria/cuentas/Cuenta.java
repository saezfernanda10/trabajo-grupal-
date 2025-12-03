/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.cuentabancaria.cuentas;

/**
 *
 * @author PERSONAL
 */
public class Cuenta {
//atributos

    protected float saldo;
    protected int consignaciones = 0;
    protected int retiros = 0;
    protected float tasaAnual;
    protected float comisionMensual = 0;
//constructor 

    public Cuenta(float saldo, float tasaAnual) {
        this.saldo = saldo;
        this.tasaAnual = tasaAnual;
    }
    //metodos 

    public boolean consignar(float cantidad) {
        //consignar una cantidad de dinero en la cuenta actualizando su saldo 
        saldo = saldo + cantidad;

        return false;
    }

    public boolean retirar(float cantidad) {
        boolean resp = false;

        if (cantidad <= saldo) {
            saldo = saldo - cantidad;
            resp = true;
        }

        return resp;
    }

    public void calcularInteres() {
        float tasaMensual = tasaAnual / 12 / 100; 
        float interesMensual = saldo * tasaMensual;
        saldo =  saldo-interesMensual;

    }

    
    
    public void extractoMensual() {
        saldo = saldo-comisionMensual;
        
calcularInteres();
    }

    public void imprimir() {
        
        System.out.println(  );
    }

    @Override
    public String toString() {
        return "Cuenta{" + "saldo=" + saldo + ", consignaciones=" + consignaciones + ", retiros=" + retiros + ", tasaAnual=" + tasaAnual + ", comisionMensual=" + comisionMensual + '}';
    }

}
