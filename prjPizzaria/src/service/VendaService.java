package service;

import java.util.HashMap;
import java.util.Map;

public class VendaService {

    private Map<String, Integer> vendas = new HashMap<>();

    public void registrarVenda(String sabor) {
        vendas.put(sabor, vendas.getOrDefault(sabor, 0) + 1);
    }

    public int consultarTotal(String sabor) {
        return vendas.getOrDefault(sabor, 0);
    }

    public void listarTodas() {
        System.out.println("\n--- Vendas por Sabor ---");
        if (vendas.isEmpty()) {
            System.out.println("Nenhuma venda registrada.");
            return;
        }
        vendas.forEach((s, qtd) -> System.out.println(s + ": " + qtd));
    }

    public void ranking() {
        System.out.println("\n--- Ranking de Sabores Mais Vendidos ---");
        if (vendas.isEmpty()) {
            System.out.println("Nenhuma venda registrada.");
            return;
        }
        vendas.entrySet().stream()
                .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
                .forEach(e -> System.out.println(e.getKey() + " - " + e.getValue() + " vendas"));
    }
}

