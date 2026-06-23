package Implementacion;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Pedido implements Runnable {

    private final int numeroPedido;

    private static final DateTimeFormatter FORMATO = 
        DateTimeFormatter.ofPattern("HH:mm:ss");

    public Pedido(int numeroPedido) {
        this.numeroPedido = numeroPedido;
    }

    @Override
    public void run() {
        String hilo = Thread.currentThread().getName();
        String horaInicio = LocalTime.now().format(FORMATO);

        System.out.println("Pedido #" + numeroPedido  + " iniciado por " + hilo + "  Hora inicio: " + horaInicio);

        try {
            int duracion = (int)(Math.random() * 2000) + 1000;
            Thread.sleep(duracion);
        } catch (InterruptedException e) {
            System.out.println("Pedido #" + numeroPedido + " interrumpido.");
            Thread.currentThread().interrupt();
        }

        String horaFin = LocalTime.now().format(FORMATO);
        System.out.println("Pedido #" + numeroPedido  + " finalizado por " + hilo  + " Hora fin: " + horaFin);
    }
}