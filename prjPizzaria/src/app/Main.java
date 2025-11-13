package app;

import java.util.Scanner;

import model.Pedido;
import service.*;

public class Main {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        SaborService saborService = new SaborService();
        PedidoService pedidoService = new PedidoService();
        EntregaService entregaService = new EntregaService();
        PrioridadeService prioridadeService = new PrioridadeService();
        CancelamentoService cancelamentoService = new CancelamentoService();
        VendaService vendaService = new VendaService();

        int opcao;

        do {
            mostrarMenuPrincipal();
            opcao = lerInt("Escolha uma opção: ");

            switch (opcao) {
                case 1:
                    menuSabores(saborService);
                    break;
                case 2:
                    menuPedidos(pedidoService);
                    break;
                case 3:
                    menuFilaEntregas(pedidoService, entregaService, vendaService);
                    break;
                case 4:
                    menuPrioritarios(pedidoService, prioridadeService, vendaService);
                    break;
                case 5:
                    menuCancelamentos(pedidoService, entregaService, prioridadeService, cancelamentoService);
                    break;
                case 6:
                    menuVendas(vendaService);
                    break;
                case 0:
                    System.out.println("Salvando dados...");
                    pedidoService.salvarDados();
                    System.out.println("Encerrando sistema...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        scanner.close();
    }

    // ===== MENUS =====

    private static void mostrarMenuPrincipal() {
        System.out.println("\n=== Pizzaria Java Delícia ===");
        System.out.println("1 - Gerenciar Sabores");
        System.out.println("2 - Gerenciar Pedidos");
        System.out.println("3 - Fila de Entregas");
        System.out.println("4 - Pedidos Prioritários");
        System.out.println("5 - Cancelamentos");
        System.out.println("6 - Vendas / Ranking");
        System.out.println("0 - Sair");
    }

    private static void menuSabores(SaborService saborService) {
        int op;
        do {
            System.out.println("\n--- Menu Sabores ---");
            System.out.println("1 - Adicionar sabor");
            System.out.println("2 - Remover sabor");
            System.out.println("3 - Listar sabores");
            System.out.println("4 - Verificar se sabor existe");
            System.out.println("0 - Voltar");
            op = lerInt("Opção: ");

            switch (op) {
                case 1:
                    System.out.print("Digite o sabor: ");
                    String sAdd = scanner.nextLine();
                    saborService.adicionar(sAdd);
                    break;
                case 2:
                    System.out.print("Digite o sabor para remover: ");
                    String sRem = scanner.nextLine();
                    saborService.remover(sRem);
                    break;
                case 3:
                    saborService.listar();
                    break;
                case 4:
                    System.out.print("Digite o sabor para verificar: ");
                    String sVer = scanner.nextLine();
                    System.out.println(
                            saborService.existe(sVer) ?
                                    "Sabor cadastrado." :
                                    "Sabor NÃO cadastrado.");
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida.");
            }

        } while (op != 0);
    }

    private static void menuPedidos(PedidoService pedidoService) {
        int op;
        do {
            System.out.println("\n--- Menu Pedidos ---");
            System.out.println("1 - Cadastrar novo pedido");
            System.out.println("2 - Listar pedidos");
            System.out.println("3 - Buscar pedido pelo número");
            System.out.println("4 - Ordenar pedidos por valor");
            System.out.println("5 - Ordenar pedidos por nome do cliente");
            System.out.println("0 - Voltar");
            op = lerInt("Opção: ");

            switch (op) {
                case 1:
                    cadastrarPedido(pedidoService);
                    break;
                case 2:
                    pedidoService.listar();
                    break;
                case 3:
                    int numBusca = lerInt("Número do pedido: ");
                    Pedido encontrado = pedidoService.buscarPorNumero(numBusca);
                    if (encontrado != null) {
                        System.out.println("Encontrado: " + encontrado);
                    } else {
                        System.out.println("Pedido não encontrado.");
                    }
                    break;
                case 4:   
                    pedidoService.ordenarPorValor();
                    pedidoService.listar();
                    break;
                case 5:   
                    pedidoService.ordenarPorCliente();
                    pedidoService.listar();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida.");
            }

        } while (op != 0);
    }

    private static void menuFilaEntregas(PedidoService pedidoService,
                                         EntregaService entregaService,
                                         VendaService vendaService) {

        int op;
        do {
            System.out.println("\n--- Menu Fila de Entregas ---");
            System.out.println("1 - Enfileirar pedido");
            System.out.println("2 - Entregar próximo pedido");
            System.out.println("3 - Ver próximo da fila (sem entregar)");
            System.out.println("4 - Listar fila");
            System.out.println("0 - Voltar");
            op = lerInt("Opção: ");

            switch (op) {
                case 1:
                    int num = lerInt("Número do pedido a enfileirar: ");
                    Pedido p = pedidoService.buscarPorNumero(num);
                    if (p != null) {
                        entregaService.enfileirar(p);
                    } else {
                        System.out.println("Pedido não encontrado.");
                    }
                    break;
                case 2:
                    Pedido entregue = entregaService.entregarProximo();
                    if (entregue != null) {
                        System.out.println("Pedido entregue: " + entregue);
                        vendaService.registrarVenda(entregue.getSabor());
                    } else {
                        System.out.println("Fila vazia.");
                    }
                    break;
                case 3:
                    Pedido prox = entregaService.verProximo();
                    if (prox != null) {
                        System.out.println("Próximo da fila: " + prox);
                    } else {
                        System.out.println("Fila vazia.");
                    }
                    break;
                case 4:
                    entregaService.listar();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida.");
            }

        } while (op != 0);
    }

    private static void menuPrioritarios(PedidoService pedidoService,
                                         PrioridadeService prioridadeService,
                                         VendaService vendaService) {

        int op;
        do {
            System.out.println("\n--- Menu Pedidos Prioritários ---");
            System.out.println("1 - Adicionar pedido à fila prioritária");
            System.out.println("2 - Processar próximo prioritário");
            System.out.println("3 - Listar prioritários");
            System.out.println("0 - Voltar");
            op = lerInt("Opção: ");

            switch (op) {
                case 1:
                    int num = lerInt("Número do pedido: ");
                    Pedido p = pedidoService.buscarPorNumero(num);
                    if (p != null) {
                        prioridadeService.adicionarPrioritario(p);
                    } else {
                        System.out.println("Pedido não encontrado.");
                    }
                    break;
                case 2:
                    Pedido atendido = prioridadeService.processarProximo();
                    if (atendido != null) {
                        System.out.println("Pedido prioritário atendido: " + atendido);
                        vendaService.registrarVenda(atendido.getSabor());
                    } else {
                        System.out.println("Nenhum pedido prioritário.");
                    }
                    break;
                case 3:
                    prioridadeService.listar();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida.");
            }

        } while (op != 0);
    }

    private static void menuCancelamentos(PedidoService pedidoService,
                                          EntregaService entregaService,
                                          PrioridadeService prioridadeService,
                                          CancelamentoService cancelamentoService) {

        int op;
        do {
            System.out.println("\n--- Menu Cancelamentos ---");
            System.out.println("1 - Cancelar pedido");
            System.out.println("2 - Ver último pedido cancelado");
            System.out.println("3 - Desfazer último cancelamento");
            System.out.println("4 - Listar histórico de cancelados");
            System.out.println("0 - Voltar");
            op = lerInt("Opção: ");

            switch (op) {
                case 1:
                    int num = lerInt("Número do pedido a cancelar: ");
                    Pedido p = pedidoService.buscarPorNumero(num);
                    if (p != null) {
                        // remove de filas, se estiverem
                        entregaService.removerSePresente(p);
                        prioridadeService.removerSePresente(p);
                        cancelamentoService.cancelar(p);
                        // (opcional) também remover da lista de pedidos abertos
                        pedidoService.remover(p);
                    } else {
                        System.out.println("Pedido não encontrado.");
                    }
                    break;
                case 2:
                    Pedido ultimo = cancelamentoService.verUltimo();
                    if (ultimo != null) {
                        System.out.println("Último cancelado: " + ultimo);
                    } else {
                        System.out.println("Nenhum pedido cancelado.");
                    }
                    break;
                case 3:
                    Pedido restaurado = cancelamentoService.desfazerUltimo();
                    if (restaurado != null) {
                        pedidoService.adicionar(restaurado);
                        System.out.println("Cancelamento desfeito. Pedido voltou para pedidos abertos.");
                    } else {
                        System.out.println("Nenhum cancelamento para desfazer.");
                    }
                    break;
                case 4:
                    cancelamentoService.listar();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida.");
            }

        } while (op != 0);
    }

    private static void menuVendas(VendaService vendaService) {
        int op;
        do {
            System.out.println("\n--- Menu Vendas / Ranking ---");
            System.out.println("1 - Listar vendas por sabor");
            System.out.println("2 - Mostrar ranking de sabores");
            System.out.println("3 - Consultar total vendido de um sabor");
            System.out.println("0 - Voltar");
            op = lerInt("Opção: ");

            switch (op) {
                case 1:
                    vendaService.listarTodas();
                    break;
                case 2:
                    vendaService.ranking();
                    break;
                case 3:
                    System.out.print("Digite o sabor: ");
                    String sabor = scanner.nextLine();
                    int total = vendaService.consultarTotal(sabor);
                    System.out.println("Total vendido de " + sabor + ": " + total);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida.");
            }

        } while (op != 0);
    }

    // ===== AUXILIARES =====

    private static int lerInt(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                String linha = scanner.nextLine();
                return Integer.parseInt(linha.trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido.");
            }
        }
    }

    private static void cadastrarPedido(PedidoService pedidoService) {
        int numero = lerInt("Número do pedido: ");
        System.out.print("Nome do cliente: ");
        String cliente = scanner.nextLine();
        System.out.print("Sabor: ");
        String sabor = scanner.nextLine();
        System.out.print("Tamanho (P/M/G): ");
        String tamanho = scanner.nextLine().toUpperCase();
        System.out.print("Valor (ex: 39.90): ");
        double valor = Double.parseDouble(scanner.nextLine().replace(",", "."));
        int tempoPreparo = lerInt("Tempo estimado de preparo (min): ");

        Pedido p = new Pedido(numero, cliente, sabor, tamanho, valor, tempoPreparo);
        pedidoService.adicionar(p);
    }
}
