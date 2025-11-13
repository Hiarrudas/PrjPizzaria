package dao;

import java.io.*;
import java.util.ArrayList;

import model.Pedido;

public class PedidoDAO {

    private static final String ARQUIVO = "pedidos.dat";

    public static void salvar(ArrayList<Pedido> pedidos) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARQUIVO))) {
            oos.writeObject(pedidos);
            System.out.println("Pedidos salvos em " + ARQUIVO);
        } catch (IOException e) {
            System.out.println("Erro ao salvar pedidos: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static ArrayList<Pedido> carregar() {
        File f = new File(ARQUIVO);
        if (!f.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARQUIVO))) {
            return (ArrayList<Pedido>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Erro ao carregar pedidos: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
