package co.edu.uniquindio.observer.casoEstudioDos;

import java.util.List;

public class Main {

    public static PlataformaVentas plataforma = new PlataformaVentas();
    public static Integer datos =1000;

    public static void main(String[] args) {
        buscarProductoPorCodigo();
        productosOrdenadosPrecio();
        medirTiempoInsercion();
        filtrarCategoria();

    }

    private static void filtrarCategoria() {
        for (int i = 0; i < datos; i++) {
            plataforma.agregarProductoOrden(new Producto(
                    "cat" + (i % 5), "cod" + i, Math.random() * 100));
        }
        Long inicio = System.nanoTime();
        List<Producto> productosAseo = plataforma.productosPorCategoria("Aseo");
        productosAseo.forEach(System.out::println);
        Long fin = System.nanoTime();
        double tiempoMs = (fin - inicio) / 1_000_000.0;
        System.out.println("Filtrar por categoria" +": " + tiempoMs + " ms");
    }

        private static void productosOrdenadosPrecio() {
            for (int i = 0; i < datos; i++) {
                plataforma.agregarProductoOrden(new Producto(
                        "cat" + (i % 5), "cod" + i, Math.random() * 100));
            }
            Long inicio = System.nanoTime();
            plataforma.mostrarProductos();
            Long fin = System.nanoTime();
            double tiempoMs = (fin - inicio) / 1_000_000.0;
            System.out.println("Tiempo de impresion orden: " + tiempoMs + " ms");
        }

        private static void buscarProductoPorCodigo () {
            for (int i = 0; i < datos; i++) {
                plataforma.agregarProductoCodigo(new Producto(
                        "cat" + (i % 5), "cod" + i, Math.random() * 100));
            }
            Long inicio = System.nanoTime();
            Producto p = plataforma.buscarProductoCodigo("cod" + datos / 2);
            Long fin = System.nanoTime();
            double tiempoMs = (fin - inicio) / 1_000_000.0;
            System.out.println("Tiempo de búsqueda: " + tiempoMs + " ms");
        }

        private static void medirTiempoInsercion () {
            Long inicio = System.nanoTime();
            for (int i = 0; i < datos; i++) {
                plataforma.agregarProducto(new Producto(
                        "cat" + (i % 5), "cod" + i, Math.random() * 100));
            }
            Long fin = System.nanoTime();
            double tiempoMs = (fin - inicio) / 1_000_000.0;
            System.out.println("Datos: " + datos + " Tiempo: " + tiempoMs + " ms");
        }
}
