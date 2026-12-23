package app;

import java.util.ArrayList;
import java.util.List;
import javafx.application.Application;
import javafx.stage.Stage;
import model.Celular;
import model.Notebook;
import model.Producto;
import model.Tablet;
import model.TipoRAM;
import service.Inventario;

public class Principal extends Application {

    public static void main(String[] args) {

        Notebook notebook1 = new Notebook(
                "Lenovo IdeaPad 3",
                "Notebook para uso general",
                "Lenovo",
                10, 750000,
                "Intel Core i5-1235U",
                16, TipoRAM.DDR4,
                15.6, 512
        );

        Notebook notebook2 = new Notebook(
                "ASUS TUF Gaming F15",
                "Notebook para gaming",
                "ASUS",
                0, 1500000,
                "Intel Core i7-12700H",
                32, TipoRAM.DDR5,
                15.6, 1024
        );

        Celular celular1 = new Celular(
                "Samsung Galaxy A55",
                "Celular gama media",
                "Samsung",
                15, 450000,
                "Android",
                8, 256, 50, 5000
        );

        Celular celular2 = new Celular(
                "iPhone 15",
                "Celular gama alta",
                "Apple",
                3, 1200000,
                "iOS",
                6, 128, 48, 3349
        );

        Tablet tablet1 = new Tablet(
                "iPad Air",
                "Tablet para productividad",
                "Apple",
                5, 900000,
                "iPadOS",
                8, 11, 256, true
        );

        Tablet tablet2 = new Tablet(
                "Samsung Galaxy Tab A9",
                "Tablet para uso cotidiano",
                "Samsung",
                0, 250000,
                "Android",
                4, 8.7, 64, false
        );

        List<Producto> productos = new ArrayList<>();
        Inventario inventario = new Inventario();

        productos.add(notebook1);
        productos.add(notebook2);
        productos.add(celular1);
        productos.add(celular2);
        productos.add(tablet1);
        productos.add(tablet2);

        inventario.crearTodos(productos);

        System.out.println("=== INVENTARIO ANTES DE MODIFICAR ===");
        inventario.forEach(System.out::println);

        try {
            inventario.modificarSi(
                    p -> p.getMarca().equals("Samsung"),
                    p -> p.reducirStock(5),
                    p -> p.getStock() >= 5
            );
            System.out.println("\nModificación realizada correctamente.");
        } catch (IllegalArgumentException e) {
            System.out.println("\nError: " + e.getMessage());
        }

        System.out.println("\n=== INVENTARIO DESPUÉS DE MODIFICAR ===");
        inventario.forEach(System.out::println);
    }

    @Override
    public void start(Stage stage) throws Exception {

    }

}
