package org.example;

import javax.swing.*;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
         String azul="\u001B[34m";
        System.out.println(azul+"Emp");

        Scanner leerteclado=new Scanner(System.in);
        String nombre;
        String direcccion;
        String ciudad;
        Integer estrato;
        Integer telefono;
        Integer contrato;

        System.out.println("Digita tu nombre ☺");
        nombre=leerteclado.nextLine();

        System.out.println("Cual es tu direccion✨");
        direcccion=leerteclado.nextLine();

        System.out.println("Ciudad en la que vives🏙");
        ciudad=leerteclado.nextLine();

        System.out.println("a que estrato perteneces🏙");
        estrato=leerteclado.nextInt();
        if (estrato==1){
            System.out.println("Felicidades tienes un 50% de descuento");
        }
        else if (estrato==2) {
            System.out.println("felicidades tienes un descuento del 25%");
        } else if (estrato==3) {
            System.out.println("felisidades tienes un descuento del 10%");
        } else
            System.out.println(" lo siento no tienes descuento");
        System.out.println("Digita un numero telefonico📞");
        telefono=leerteclado.nextInt();

        System.out.println("numero de contrato🧾");
        contrato=leerteclado.nextInt();









        }
    }
