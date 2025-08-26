/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electrisidad.ct.producto;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author cr430
 */
public class GestionInventario {
    private ArrayList<Producto> inventario;
    private Scanner scanner;

    public GestionInventario() {
        inventario = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    public void mostrarMenu() {
        int opcion;
        do {
            System.out.println("\n SISTEMA DE GESTIÓN DE INVENTARIO ");
            System.out.println("1. Agregar nuevo producto");
            System.out.println("2. Eliminar producto por nombre");
            System.out.println("3. Buscar producto");
            System.out.println("4. Actualizar producto");
            System.out.println("5. Mostrar todos los productos");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
                
                switch (opcion) {
                    case 1:
                        agregarProducto();
                        break;
                    case 2:
                        eliminarProducto();
                        break;
                    case 3:
                        buscarProducto();
                        break;
                    case 4:
                        actualizarProducto();
                        break;
                    case 5:
                        mostrarProductos();
                        break;
                    case 6:
                        System.out.println("Gracias por usar el sistema");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un número válido.");
                opcion = 0;
            }
        } while (opcion != 6);
    }

    private void agregarProducto() {
        try {
            System.out.print("Ingrese el nombre del producto: ");
            String nombre = scanner.nextLine();

            System.out.print("Ingrese el precio del producto: ");
            double precio = Double.parseDouble(scanner.nextLine());
            if (precio < 0) {
                throw new IllegalArgumentException("El precio no puede ser negativo");
            }

            System.out.print("Ingrese la cantidad: ");
            int cantidad = Integer.parseInt(scanner.nextLine());
            if (cantidad < 0) {
                throw new IllegalArgumentException("La cantidad no puede ser negativa");
            }

            Producto nuevoProducto = new Producto(nombre, precio, cantidad);
            inventario.add(nuevoProducto);
            System.out.println("Producto agregado exitosamente!");

        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar un número válido para precio/cantidad.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void eliminarProducto() {
        System.out.print("Ingrese el nombre del producto a eliminar: ");
        String nombre = scanner.nextLine();

        boolean encontrado = false;
        for (int i = 0; i < inventario.size(); i++) {
            if (inventario.get(i).getNombre().equalsIgnoreCase(nombre)) {
                inventario.remove(i);
                System.out.println("Producto eliminado exitosamente!");
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Error: Producto no encontrado.");
        }
    }

    private void buscarProducto() {
        System.out.print("Ingrese el nombre del producto a buscar: ");
        String nombre = scanner.nextLine();

        boolean encontrado = false;
        for (Producto producto : inventario) {
            if (producto.getNombre().equalsIgnoreCase(nombre)) {
                System.out.println("Producto encontrado:");
                System.out.println(producto.mostrarInfo());
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Error: Producto no encontrado.");
        }
    }

    private void actualizarProducto() {
        System.out.print("Ingrese el nombre del producto a actualizar: ");
        String nombre = scanner.nextLine();

        boolean encontrado = false;
        for (Producto producto : inventario) {
            if (producto.getNombre().equalsIgnoreCase(nombre)) {
                encontrado = true;
                System.out.println("Producto encontrado: " + producto.mostrarInfo());
                
                try {
                    System.out.print("Ingrese nuevo precio (deje vacío para mantener actual): ");
                    String precioStr = scanner.nextLine();
                    if (!precioStr.isEmpty()) {
                        double nuevoPrecio = Double.parseDouble(precioStr);
                        if (nuevoPrecio < 0) {
                            throw new IllegalArgumentException("El precio no puede ser negativo");
                        }
                        producto.setPrecio(nuevoPrecio);
                    }

                    System.out.print("Ingrese nueva cantidad (deje vacío para mantener actual): ");
                    String cantidadStr = scanner.nextLine();
                    if (!cantidadStr.isEmpty()) {
                        int nuevaCantidad = Integer.parseInt(cantidadStr);
                        if (nuevaCantidad < 0) {
                            throw new IllegalArgumentException("La cantidad no puede ser negativa");
                        }
                        producto.setCantidad(nuevaCantidad);
                    }

                    System.out.println("Producto actualizado exitosamente");
                    
                } catch (NumberFormatException e) {
                    System.out.println("Error: Debe ingresar un numero válido.");
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Error: Producto no encontrado.");
        }
    }

    private void mostrarProductos() {
        if (inventario.isEmpty()) {
            System.out.println("No hay productos en el inventario.");
        } else {
            System.out.println("\n LISTA DE PRODUCTOS EN STOCK ");
            for (int i = 0; i < inventario.size(); i++) {
                System.out.println((i + 1) + ". " + inventario.get(i).mostrarInfo());
            }
        }
    }

public static void main(String[] args) {
        GestionInventario sistema = new GestionInventario();
        sistema.mostrarMenu();
    }
}
