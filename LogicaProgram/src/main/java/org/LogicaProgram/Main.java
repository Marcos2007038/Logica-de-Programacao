package org.LogicaProgram;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//      Questões 001-100 — Condicionais e Operadores Lógicos (Fácil)

        /*Q14: Dados três números, diga qual é o maior entre eles. (Fácil)*/

        /*Entrada: 4, 9, 2 Saída: 9*/

        String numeros="1,90,908";

        String[] newString= numeros.replaceAll("\\s+", "")
                .split(",");

        if(newString.length >5) {
            System.out.println("Entrada não valida");
            return;
        }

        //Coletas dos dados
        int valorA=Integer.parseInt(newString[0]);
        int valorB=Integer.parseInt(newString[1]);
        int valorC=Integer.parseInt(newString[2]);

        if(valorA > valorB && valorA > valorC){
            System.out.println("O valor:"+valorA);
        }else if(valorB > valorC){
            System.out.println("O valor:"+valorB);
        }else{
            System.out.println("O valor:"+valorC);
        }
    }
}
