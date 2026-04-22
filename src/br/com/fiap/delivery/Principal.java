package br.com.fiap.delivery;

import br.com.fiap.delivery.model.Caminhao;
import br.com.fiap.delivery.model.Moto;
import br.com.fiap.delivery.model.Pacote;
import br.com.fiap.delivery.model.Rota;
import br.com.fiap.delivery.model.Veiculo;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Veiculo> veiculos = new ArrayList<>();
        List<Pacote> pacotes = new ArrayList<>();
        int opcao = 0;

        System.out.println("Bem-vindo ao FiapDelivery!");

        while (opcao != 5) {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1. Cadastrar Caminhão");
            System.out.println("2. Cadastrar Moto");
            System.out.println("3. Cadastrar Pacote");
            System.out.println("4. Criar Rota e Iniciar Entrega");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Placa do Caminhão: ");
                    String placaC = scanner.nextLine();
                    System.out.print("Capacidade (kg): ");
                    double capC = scanner.nextDouble();
                    System.out.print("Quantidade de Eixos: ");
                    int eixos = scanner.nextInt();
                    veiculos.add(new Caminhao(placaC, capC, eixos));
                    System.out.println("✅ Caminhão cadastrado com sucesso!");
                    break;

                case 2:
                    System.out.print("Placa da Moto: ");
                    String placaM = scanner.nextLine();
                    System.out.print("Capacidade (kg): ");
                    double capM = scanner.nextDouble();
                    System.out.print("Possui Baú? (true/false): ");
                    boolean bau = scanner.nextBoolean();
                    veiculos.add(new Moto(placaM, capM, bau));
                    System.out.println("✅ Moto cadastrada com sucesso!");
                    break;

                case 3:
                    System.out.print("Código do Pacote: ");
                    String cod = scanner.nextLine();
                    System.out.print("Peso (kg): ");
                    double peso = scanner.nextDouble();
                    scanner.nextLine(); // Limpar buffer do teclado
                    System.out.print("Status: ");
                    String status = scanner.nextLine();
                    pacotes.add(new Pacote(cod, peso, status));
                    System.out.println("📦 Pacote cadastrado com sucesso!");
                    break;

                case 4:
                    if (veiculos.isEmpty() || pacotes.isEmpty()) {
                        System.out.println("⚠️ Erro: Você precisa cadastrar pelo menos 1 veículo e 1 pacote primeiro!");
                    } else {
                        Veiculo vSelecionado = veiculos.get(veiculos.size() - 1);
                        Pacote pSelecionado = pacotes.get(pacotes.size() - 1);

                        Rota rota = new Rota(pSelecionado, vSelecionado);
                        System.out.println("\n>>> INICIANDO ROTA <<<");
                        rota.iniciarEntrega();

                        pSelecionado.atualizarStatus("Em Trânsito");
                        System.out.println("Status do pacote " + pSelecionado.getCodigo() +
                                " atualizado para: " + pSelecionado.getStatus());
                    }
                    break;

                case 5:
                    System.out.println("Encerrando o sistema FiapDelivery. Até logo! 👋");
                    break;

                default:
                    System.out.println("❌ Opção inválida! Tente novamente.");
            }
        }

        scanner.close();
    }
}