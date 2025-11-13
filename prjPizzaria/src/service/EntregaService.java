package service;

import java.util.LinkedList;
import java.util.Queue;

import model.Pedido;

public class EntregaService {

    private Queue<Pedido> fila = new LinkedList<>();

    public void enfileirar(Pedido p) {
        fila.offer(p);
        System.out.println("Pedido enfileirado para entrega: " + p.getNumero());
    }

    public Pedido entregarProximo() {
        return fila.poll(); // remove da fila
    }

    public Pedido verProximo() {
        return fila.peek(); // não remove
    }

    public boolean estaVazia() {
        return fila.isEmpty();
    }

    public void listar() {
        System.out.println("\n--- Fila de Entregas ---");
        if (fila.isEmpty()) {
            System.out.println("Fila vazia.");
            return;
        }
        fila.forEach(System.out::println);
    }

    public boolean removerSePresente(Pedido p) {
        return fila.remove(p); // caso precise tirar da fila
    }
}
