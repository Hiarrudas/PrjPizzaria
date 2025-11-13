package service;

import java.util.HashSet;
import java.util.Set;

public class SaborService {

    private Set<String> sabores = new HashSet<>();

    public void adicionar(String sabor) {
        if (sabores.add(sabor)) {
            System.out.println("Sabor adicionado: " + sabor);
        } else {
            System.out.println("Sabor já cadastrado, ignorando duplicata.");
        }
    }

    public void remover(String sabor) {
        if (sabores.remove(sabor)) {
            System.out.println("Sabor removido: " + sabor);
        } else {
            System.out.println("Sabor não encontrado.");
        }
    }

    public boolean existe(String sabor) {
        return sabores.contains(sabor);
    }

    public void listar() {
        System.out.println("\n--- Sabores Disponíveis ---");
        if (sabores.isEmpty()) {
            System.out.println("Nenhum sabor cadastrado.");
            return;
        }
        sabores.forEach(System.out::println);
    }

    public Set<String> getSabores() {
        return sabores;
    }
}
