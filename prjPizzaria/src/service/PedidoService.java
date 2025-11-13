package service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import dao.PedidoDAO;
import model.Pedido;

public class PedidoService {

    private ArrayList<Pedido> pedidos;

    public PedidoService() {
        // carrega pedidos do arquivo ao iniciar
        this.pedidos = PedidoDAO.carregar();
    }

    public void salvarDados() {
        PedidoDAO.salvar(pedidos);
    }
    public void adicionar(Pedido p) {
        pedidos.add(p);
        System.out.println("Pedido adicionado com sucesso.");
    }

    public void listar() {
        System.out.println("\n--- Pedidos Abertos ---");
        if (pedidos.isEmpty()) {
            System.out.println("Nenhum pedido cadastrado.");
            return;
        }
        pedidos.forEach(System.out::println);
    }

    public Pedido buscarPorNumero(int numero) {
        for (Pedido p : pedidos) {
            if (p.getNumero() == numero) {
                return p;
            }
        }
        return null; // pesquisa linear
    }

    public void ordenarPorValor() {
        Collections.sort(pedidos, Comparator.comparingDouble(Pedido::getValor));
        System.out.println("Pedidos ordenados por valor.");
    }

    public void ordenarPorCliente() {
        Collections.sort(pedidos, Comparator.comparing(Pedido::getCliente));
        System.out.println("Pedidos ordenados por nome do cliente.");
    }

    public boolean remover(Pedido p) {
        return pedidos.remove(p);
    }

    public ArrayList<Pedido> getPedidos() {
        return pedidos;
    }
}
