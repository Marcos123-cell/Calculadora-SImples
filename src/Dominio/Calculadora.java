package Dominio;

import org.w3c.dom.ls.LSOutput;

public class Calculadora {
    private double n1;
    private double n2;

    public double getN1() {
        return n1;
    }

    public void setN1(double n1) {
        this.n1 = n1;
    }

    public double getN2() {
        return n2;
    }

    public void setN2(double n2) {
        this.n2 = n2;
    }

    public void somar(){
        double soma = this.n1 + this.n2;
        System.out.println("\nA soma de " + this.n1 + " e " + this.n2 + " é " +  soma);
    }

    public void subtrair(){
        double subtracao = this.n1 - this.n2;
        System.out.println("\nA subtração de " + this.n1 + " por " + this.n2 + " é " + subtracao) ;
    }

    public void multi(){
        double multiplicacao = this.n1 * this.n2;
        System.out.println("\nA multiplicação de " + this.n1 + " e " + this.n2 + " é " + multiplicacao) ;
    }

    public void divi(){
        double divisao = this.n1 / this.n2;
        System.out.println("\nA divisao de " + this.n1 + " por " + this.n2 + " é " + divisao) ;
    }
}
