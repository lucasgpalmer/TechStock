package app;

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

        Inventario inventario = new Inventario();

        Notebook notebook = new Notebook(
                "Lenovo IdeaPad 3",
                "Notebook para uso general",
                "Lenovo",
                10,
                750000,
                "Intel Core i5-1235U",
                16,
                TipoRAM.DDR4,
                15.6,
                512
        );

        Celular celular = new Celular(
                "Samsung Galaxy A55",
                "Celular gama media",
                "Samsung",
                15,
                450000,
                "Android",
                8,
                256,
                50,
                5000
        );

        Tablet tablet = new Tablet(
                "iPad Air",
                "Tablet para productividad",
                "Apple",
                5,
                900000,
                "iPadOS",
                8,
                11,
                256,
                true
        );

        inventario.crear(celular);
        inventario.crear(notebook);
        inventario.crear(tablet);

        for (Producto p : inventario) {
            System.out.println(p);
        }
        
        Producto eliminado = inventario.eliminar(1000);

        System.out.println("Producto eliminado: " + eliminado);
        
        for (Producto p : inventario) {
            System.out.println(p);
        }
        
        
    }

    
    @Override
    public void start(Stage stage) throws Exception {

    }

}
