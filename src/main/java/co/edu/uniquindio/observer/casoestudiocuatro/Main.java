package co.edu.uniquindio.observer.casoestudiocuatro;

import co.edu.uniquindio.observer.casoEstudioDos.PlataformaVentas;

public class Main {

    public static ECommerce eCommerce = new ECommerce();
    public static Integer datos =1000;

    public static void main(String[] args) {
        agregarDatos();
        buscarPorCodigo();
        mostrarProductosPrecio();
        insertarMuchosDatos();

    }

    private static void insertarMuchosDatos() {
        long inicio = System.nanoTime();
        Runtime runtime = Runtime.getRuntime();
        long memoriaAntes = runtime.totalMemory() - runtime.freeMemory();
        for(int datos = 1; datos <= 1000; datos++){
            eCommerce.agregarProductoLinked(
                    new Producto(
                            "Producto" + datos,
                            Math.random()*5000
                    ),"COD" + datos
            );
        }
        long memoriaDespues = runtime.totalMemory() - runtime.freeMemory();
        long fin = System.nanoTime();
        System.out.println("Tiempo: " + (fin - inicio) + " ns");
        System.out.println("Memoria: " + (memoriaDespues - memoriaAntes) + " bytes");
    }

    private static void mostrarProductosPrecio() {
        long inicio = System.nanoTime();
        Runtime runtime = Runtime.getRuntime();
        long memoriaAntes = runtime.totalMemory() - runtime.freeMemory();
        String productos=eCommerce.mostrarOrdenProucto().toString();
        long memoriaDespues = runtime.totalMemory() - runtime.freeMemory();
        long fin = System.nanoTime();
        System.out.println(productos);
        System.out.println("Tiempo: " + (fin - inicio) + " ns");
        System.out.println("Memoria: " + (memoriaDespues - memoriaAntes) + " bytes");
    }

    private static void agregarDatos() {
        for(int datos = 1; datos <= 1000; datos++){
            eCommerce.agregarProducto(
                    new Producto(
                            "Producto" + datos,
                            Math.random()*5000
                    ),"COD" + datos
            );
        }
    }

    private static void buscarPorCodigo() {
        long inicioTiempo = System.nanoTime();
        Runtime runtime = Runtime.getRuntime();
        runtime.gc();
        long memoriaAntes = runtime.totalMemory() - runtime.freeMemory();
        Producto resultado = eCommerce.buscarProductoCodigo("COD" + datos/2);
        long memoriaDespues = runtime.totalMemory() - runtime.freeMemory();
        long finTiempo = System.nanoTime();
        long tiempoTranscurrido = finTiempo - inicioTiempo;
        long memoriaUsada = memoriaDespues - memoriaAntes;
        System.out.println("Producto encontrado: " + resultado);
        System.out.println("Tiempo transcurrido: " + tiempoTranscurrido + " nanosegundos");
        System.out.println("Memoria usada: " + memoriaUsada + " bytes");
    }






}
