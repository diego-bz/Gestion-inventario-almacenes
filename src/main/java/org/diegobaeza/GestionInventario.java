package org.diegobaeza;

import java.util.Scanner;

public class GestionInventario {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        mostrarEncabezado();

        System.out.println("========================================");
        System.out.println("CONFIGURACIÓN DEL INVENTARIO");
        System.out.println("========================================");

        int numAlmacenes = leerEnteroPositivo(sc, "Número de almacenes: ");
        int numArticulos = leerEnteroPositivo(sc, "Número de artículos: ");

        String[] almacenes = new String[numAlmacenes];
        String[] articulos = new String[numArticulos];
        int[][] existencias = new int[numAlmacenes][numArticulos];
        int[] stockTotal = new int[numAlmacenes];

        for (int j = 0; j < numArticulos; j++) {
            articulos[j] = "Artículo " + (j + 1);
        }

        // Los almacenes (filas) se capturan al inicio para generar el menú dinámico
        capturarAlmacenes(sc, almacenes);
        System.out.println("Configuración realizada correctamente.");
        System.out.println("========================================\n");

        int opcionSalir = numAlmacenes + 5;
        int opcion;

        do {
            mostrarMenu(almacenes);
            opcion = leerEntero(sc, "Selecciona una opción: ");
            System.out.println();

            if (opcion == 1) {
                capturarArticulos(sc, articulos);
            } else if (opcion >= 2 && opcion <= numAlmacenes + 1) {
                int indiceAlmacen = opcion - 2;
                capturarInventarioAlmacen(sc, articulos, almacenes[indiceAlmacen], indiceAlmacen, existencias);
            } else if (opcion == numAlmacenes + 2) {
                mostrarInventario(almacenes, articulos, existencias);
            } else if (opcion == numAlmacenes + 3) {
                calcularStockTotal(existencias, stockTotal);
                mostrarStockTotal(almacenes, stockTotal);
            } else if (opcion == numAlmacenes + 4) {
                calcularStockTotal(existencias, stockTotal);
                ordenarBurbujaAscendente(almacenes, existencias, stockTotal);
                mostrarOrdenados(almacenes, articulos, existencias, stockTotal);
            } else if (opcion == opcionSalir) {
                System.out.println("Programa finalizado.");
            } else {
                System.out.println("Opción inválida. Selecciona un número del menú.\n");
            }
        } while (opcion != opcionSalir);

        sc.close();
    }

    public static void mostrarEncabezado() {
        System.out.println("========================================");
        System.out.println("TERCER EXAMEN DEPARTAMENTAL");
        System.out.println("Alumno: Juan Pérez López");
        System.out.println("Boleta: 2026123456");
        System.out.println("Grupo: 3IM8");
        System.out.println("Proyecto: Gestión de Inventario en Almacenes");
        System.out.println("========================================\n");
    }

    public static void capturarAlmacenes(Scanner sc, String[] almacenes) {
        for (int i = 0; i < almacenes.length; i++) {
            System.out.print("Nombre del almacén " + (i + 1) + ": ");
            almacenes[i] = sc.nextLine().trim();
        }
    }

    public static void mostrarMenu(String[] almacenes) {
        System.out.println("========================================");
        System.out.println("SISTEMA DE INVENTARIO");
        System.out.println("========================================");
        System.out.println("1. Capturar nombres de artículos");

        int numOpcion = 2;
        for (int i = 0; i < almacenes.length; i++) {
            System.out.println(numOpcion + ". Capturar inventario de " + almacenes[i]);
            numOpcion++;
        }

        System.out.println(numOpcion + ". Mostrar inventario general");
        System.out.println((numOpcion + 1) + ". Mostrar stock total por almacén");
        System.out.println((numOpcion + 2) + ". Ordenar almacenes por stock (menor a mayor)");
        System.out.println((numOpcion + 3) + ". Salir");
        System.out.println("========================================");
    }

    public static void capturarArticulos(Scanner sc, String[] articulos) {
        System.out.println("========================================");
        System.out.println("CAPTURA DE ARTÍCULOS");
        System.out.println("========================================");
        for (int j = 0; j < articulos.length; j++) {
            System.out.print("Nombre del artículo " + (j + 1) + ": ");
            articulos[j] = sc.nextLine().trim();
        }
        System.out.println("Artículos registrados correctamente.\n");
    }

    // Procedimiento único que fija la FILA (indiceAlmacen) y recorre las COLUMNAS (artículos)
    public static void capturarInventarioAlmacen(Scanner sc, String[] articulos, String nombreAlmacen,
                                                 int indiceAlmacen, int[][] existencias) {
        System.out.println("========================================");
        System.out.println("CAPTURA DE INVENTARIO - " + nombreAlmacen.toUpperCase());
        System.out.println("========================================");
        for (int j = 0; j < articulos.length; j++) {
            existencias[indiceAlmacen][j] = leerEnteroNoNegativo(sc, "Cantidad de " + articulos[j] + ": ");
        }
        System.out.println("Inventario registrado correctamente.\n");
    }

    public static void mostrarInventario(String[] almacenes, String[] articulos, int[][] existencias) {
        System.out.println("========================================");
        System.out.println("INVENTARIO GENERAL");
        System.out.println("========================================");
        System.out.printf("%-18s", "Almacén");
        for (String art : articulos) {
            System.out.printf("%-15s", art);
        }
        System.out.println();

        for (int i = 0; i < almacenes.length; i++) {
            System.out.printf("%-18s", almacenes[i]);
            for (int j = 0; j < articulos.length; j++) {
                System.out.printf("%-15d", existencias[i][j]);
            }
            System.out.println();
        }
        System.out.println("========================================\n");
    }

    public static int calcularSumaFila(int[] filaExistencias) {
        int suma = 0;
        for (int cantidad : filaExistencias) {
            suma += cantidad;
        }
        return suma;
    }

    public static void calcularStockTotal(int[][] existencias, int[] stockTotal) {
        for (int i = 0; i < existencias.length; i++) {
            stockTotal[i] = calcularSumaFila(existencias[i]);
        }
    }

    public static void mostrarStockTotal(String[] almacenes, int[] stockTotal) {
        System.out.println("========================================");
        System.out.println("STOCK TOTAL POR ALMACÉN");
        System.out.println("========================================");
        System.out.printf("%-18s %-15s%n", "Almacén", "Piezas Totales");
        for (int i = 0; i < almacenes.length; i++) {
            System.out.printf("%-18s %-15d%n", almacenes[i], stockTotal[i]);
        }
        System.out.println("========================================\n");
    }

    public static void ordenarBurbujaAscendente(String[] almacenes, int[][] existencias, int[] stockTotal) {
        int n = stockTotal.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (stockTotal[j] > stockTotal[j + 1]) {
                    int tempStock = stockTotal[j];
                    stockTotal[j] = stockTotal[j + 1];
                    stockTotal[j + 1] = tempStock;

                    String tempAlmacen = almacenes[j];
                    almacenes[j] = almacenes[j + 1];
                    almacenes[j + 1] = tempAlmacen;

                    int[] tempFila = existencias[j];
                    existencias[j] = existencias[j + 1];
                    existencias[j + 1] = tempFila;
                }
            }
        }
    }

    public static void mostrarOrdenados(String[] almacenes, String[] articulos,
                                        int[][] existencias, int[] stockTotal) {
        System.out.println("========================================");
        System.out.println("ALMACENES ORDENADOS POR STOCK (MENOR A MAYOR)");
        System.out.println("========================================");
        System.out.printf("%-18s", "Almacén");
        for (String art : articulos) {
            System.out.printf("%-15s", art);
        }
        System.out.printf("%-12s%n", "Total");

        for (int i = 0; i < almacenes.length; i++) {
            System.out.printf("%-18s", almacenes[i]);
            for (int j = 0; j < articulos.length; j++) {
                System.out.printf("%-15d", existencias[i][j]);
            }
            System.out.printf("%-12d%n", stockTotal[i]);
        }
        System.out.println("========================================\n");
    }

    public static int leerEntero(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Ingresa un número entero.");
            }
        }
    }

    public static int leerEnteroPositivo(Scanner sc, String mensaje) {
        int valor;
        do {
            valor = leerEntero(sc, mensaje);
            if (valor <= 0) {
                System.out.println("El valor debe ser mayor que cero.");
            }
        } while (valor <= 0);
        return valor;
    }

    public static int leerEnteroNoNegativo(Scanner sc, String mensaje) {
        int valor;
        do {
            valor = leerEntero(sc, mensaje);
            if (valor < 0) {
                System.out.println("La cantidad no puede ser negativa.");
            }
        } while (valor < 0);
        return valor;
    }
}