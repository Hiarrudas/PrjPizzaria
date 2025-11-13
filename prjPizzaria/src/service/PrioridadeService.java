package service;

import java.util.PriorityQueue;

import model.Pedido;

public class PrioridadeService {

    // menor tempo de preparo = maior prioridade
    private PriorityQueue<Pedido> filaPrioritaria =
            new PriorityQueue<>((p1, p2) -> Integer.compare(p1.getTempoPreparo(), p2.getTempoPreparo()));

    public void adicionarPrioritario(Pedido p) {
        filaPrioritaria.offer(p);
        System.out.println("Pedido adicionado na fila prioritária: " + p.getNumero());
    }

    public Pedido processarProximo() {
        return filaPrioritaria.poll();
    }

    public void listar() {
        System.out.println("\n--- Pedidos Prioritários ---");
        if (filaPrioritaria.isEmpty()) {
            System.out.println("Nenhum pedido prioritário.");
            return;
        }
        filaPrioritaria.forEach(System.out::println);
    }

    public boolean removerSePresente(Pedido p) {
        return filaPrioritaria.remove(p);
    }
}
