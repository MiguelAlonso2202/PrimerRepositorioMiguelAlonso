package cuentas;

/**
 * Clase que representa una cuenta bancaria.
 * Permite realizar ingresos, retiradas y consultar el estado de la cuenta.
 * 
 * @author Miguel
 * @version 1.0
 */
public class CCuenta {

    /** Nombre del titular */
    private String nombre;

    /** Número de cuenta */
    private String cuenta;

    /** Saldo de la cuenta */
    private double saldo;

    /** Tipo de interés */
    private double tipoInteres;

    /** Constructor por defecto */
    public CCuenta() {
    }

    /**
     * Constructor con parámetros
     * 
     * @param nom nombre del titular
     * @param cue número de cuenta
     * @param sal saldo inicial
     * @param tipo tipo de interés
     */
    public CCuenta(String nom, String cue, double sal, double tipo) {
        this.nombre = nom;
        this.cuenta = cue;
        this.saldo = sal;
        this.tipoInteres = tipo;
    }

    /** @return saldo actual de la cuenta */
    public double estado() {
        return saldo;
    }

    /**
     * Ingresa una cantidad en la cuenta
     * 
     * @param cantidad importe a ingresar
     * @throws Exception si la cantidad es negativa
     */
    public void ingresar(double cantidad) throws Exception {
        if (cantidad < 0) {
            throw new Exception("No se puede ingresar una cantidad negativa");
        }
        saldo += cantidad;
    }

    /**
     * Retira una cantidad de la cuenta
     * 
     * @param cantidad importe a retirar
     * @throws Exception si la cantidad es negativa o no hay saldo suficiente
     */
    public void retirar(double cantidad) throws Exception {
        if (cantidad <= 0) {
            throw new Exception("No se puede retirar una cantidad negativa");
        }
        if (saldo < cantidad) {
            throw new Exception("No hay suficiente saldo");
        }
        saldo -= cantidad;
    }

    // Getters y Setters

    public String getNombre() {
        return nombre;
    }

    public String getCuenta() {
        return cuenta;
    }

    public double getTipoInteres() {
        return tipoInteres;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    public void setTipoInteres(double tipoInteres) {
        this.tipoInteres = tipoInteres;
    }
}