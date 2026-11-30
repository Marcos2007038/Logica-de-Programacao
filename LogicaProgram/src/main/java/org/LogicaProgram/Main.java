package org.LogicaProgram;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//      Questões 001-100 — Condicionais e Operadores Lógicos (Fácil)

        /*Q15: Dado o número de um dia da semana (1 a 7, sendo 1 = domingo), diga se é dia útil ou fim de semana. (Fácil)*/

        /*Entrada: 3 Saída: Dia útil*/
        
        int dia_numero=2;

        if(dia_numero <=0 && dia_numero<=7){
            System.out.println("Tem que ser um número entre 1 e 7");
            return;
        }

        if(dia_numero == 1 || dia_numero==7){
            System.out.println("Fim de semana");
            return;
        }else{
            System.out.println("É um dia útil");
            return;
        }

    }
}
