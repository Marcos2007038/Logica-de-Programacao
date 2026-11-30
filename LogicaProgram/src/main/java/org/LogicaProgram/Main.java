package org.LogicaProgram;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//      Questões 001-100 — Condicionais e Operadores Lógicos (Fácil)

        /*Q16: Dada a velocidade de um carro em uma via com limite de 80 km/h, diga se o motorista está acima do limite. (Fácil)*/

        /*Entrada: 95 Saída: Acima do limite*/

        int velocidade=81;

        if(velocidade <= 0 && velocidade >= 350){
            System.out.println("Valores não válidos");
            return;
        }

        String rest="";

        if(velocidade > 0 && velocidade <=80){
            rest="Lento";
        } else if (velocidade > 80 && velocidade <= 200) {
            rest="Mediano";
        }else{
            rest="Rápido";
        }


        System.out.println("A sua velocidade é: "+rest);
    }
}
