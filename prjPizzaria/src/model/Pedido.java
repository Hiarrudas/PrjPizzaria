package model;

import java.io.Serializable;

public class Pedido implements Serializable {
	 private static final long serialVersionUID = 1L;
	
    private int numero;
    private String cliente;
    private String sabor;
    private String tamanho; // P, M, G
    private double valor;
    private int tempoPreparo; // em minutos, usado na fila prioritária

    public Pedido(int numero, String cliente, String sabor, String tamanho, double valor, int tempoPreparo) {
        this.numero = numero;
        this.cliente = cliente;
        this.sabor = sabor;
        this.tamanho = tamanho;
        this.valor = valor;
        this.tempoPreparo = tempoPreparo;
    }

    // GETTERS

    public int getNumero() {
        return numero;
    }

    public String getCliente() {
        return cliente;
    }

    public String getSabor() {
        return sabor;
    }

    public String getTamanho() {
        return tamanho;
    }

    public double getValor() {
        return valor;
    }

    public int getTempoPreparo() {
        return tempoPreparo;
    }

    // SETTERS

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public void setSabor(String sabor) {
        this.sabor = sabor;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public void setTempoPreparo(int tempoPreparo) {
        this.tempoPreparo = tempoPreparo;
    }

    @Override
    public String toString() {
        return "Pedido nº " + numero +
                " | Cliente: " + cliente +
                " | Sabor: " + sabor +
                " | Tam: " + tamanho +
                " | Valor: R$ " + String.format("%.2f", valor) +
                " | Preparo: " + tempoPreparo + " min";
    }
    
    
}
