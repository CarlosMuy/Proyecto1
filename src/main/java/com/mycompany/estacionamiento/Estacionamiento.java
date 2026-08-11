/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.estacionamiento;

import java.util.Scanner;
import java.util.Random;

public class Estacionamiento {

    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();
    
    static char[][] tablero = new char[10][10];
    static String[][] placas = new String[10][10];
    
    static int Totalvehiculos = 0;
    static double Totalingresos = 0.0;
    
    static int filaEntrada, colEntrada;
    static int filaSalida, colSalida;
      
    public static void main(String[] args) {
        iniciarTablero();
        mostrarMenu();
       
    }
    public static void mostrarMenu(){
        int opcion = 0;
        do{
            System.out.println("\n===== SISTEMA DE ESTACIONAMIENTO =====");
            System.out.println("1. Ingresar vehiculo");
            System.out.println("2. Retirar vehiculo");
            System.out.println("3. Mostrar estacionamiento");
            System.out.println("4. Buscar vehiculo");
            System.out.println("5. Mostrar ruta mas corta");
            System.out.println("6. Mostrar Ingresos Totales");
            System.out.println("7. Salir");
            
            if (scanner.hasNextInt()) {
               opcion = scanner.nextInt();
               scanner.nextLine();
               
               switch (opcion) {
                   case 1: ingresarVehiculo(); break;
                   case 2: retirarVehiculo(); break;
                   case 3: mostrarEstacionamiento(); break;
                   case 4: buscarVehiculo(); break;
                   case 5: calcularRutacorta(); break;
                   case 6: mostrarIngresos(); break;
                   case 7: System.out.println("Saliendo del progrma..."); break;
                   default: System.out.println("Opcion no valida");
               }
            } else {
                System.out.println("Por favor, ingrese un número válido.");
                scanner.nextLine();
            }
        } while (opcion != 7);
    }
    
    public static void iniciarTablero() {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (i == 0 || i == 9 || j == 0 || j == 9) {
                    tablero[i][j] = 'L';
                }
                placas[i][j] = "";
            }
        }
        int idxE = random.nextInt(32);
        int idxS;
        do {
            idxS = random.nextInt(32);
        } while (idxS == idxE);
        int[] posE = obtenerCoordenadaPerimetro(idxE);
                filaEntrada = posE[0];
                colEntrada = posE[1];
                tablero[filaEntrada][colEntrada] = 'E';
                
        int[] posS = obtenerCoordenadaPerimetro(idxS);
        filaSalida = posS[0];
        colSalida = posS[1];
        tablero[filaSalida][colSalida] = 'S';
    }
    public static void ingresarVehiculo() {
        if (contarOcupados() >= 64) {
            System.out.println("El estacionamiento está lleno.");
            return;
        }
        System.out.println("Ingrese la placa del vehiculo (P###LL): ");
        String placa = scanner.nextLine().trim();
        
        if (!validarPlaca(placa)) {
            System.out.println("Error: Formato de placa inválido. ");
            return;
        }
        
        if(existePlaca(placa)) {
            System.out.println("Error: El numero de placa ya se encuentra registrado");
            return;
            
        }
    }
   
        
    }

 