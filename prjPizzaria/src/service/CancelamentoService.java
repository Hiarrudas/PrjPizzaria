package service;

import java.util.Stack;

import model.Pedido;

public class CancelamentoService {

    private Stack<Pedido> cancelados = new Stack<>();

    public void cancelar(Pedido p) {
        cancelados.push(p);
        System.out.println("Pedido cancelado e armazenado no histórico: " + p.getNumero());
    }

    public Pedido verUltimo() {
        if (cancelados.isEmpty()) {
            return null;
        }
        return cancelados.peek();
    }

    public Pedido desfazerUltimo() {
        if (cancelados.isEmpty()) {
            return null;
        }
        return cancelados.pop();
    }

    public void listar() {
        System.out.println("\n--- Pedidos Cancelados (Histórico) ---");
        if (cancelados.isEmpty()) {
            System.out.println("Nenhum pedido cancelado.");
            return;
        }
        cancelados.forEach(System.out::println);
    }
}

