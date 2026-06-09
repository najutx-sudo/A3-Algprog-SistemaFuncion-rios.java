import java.util.Scanner;

public class SistemaFuncionarios {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ALTERAÇÃO: Capacidade dos vetores reduzida para 15 posições
        String[] nomes = new String[15];
        String[] cargos = new String[15];
        String[] obras = new String[15]; 
        double[] salarios = new double[15];
        int quantidade = 0;
        int opcao = 0;

        while (opcao != 6) {

            System.out.println("\n===== MENU =====");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar Todos");
            System.out.println("3 - Buscar por Nome");
            System.out.println("4 - Folha salarial");
            System.out.println("5 - Listar por Obra"); 
            System.out.println("6 - Sair");

            System.out.print("Escolha: ");
            
            if (sc.hasNextInt()) {
                opcao = sc.nextInt();
                sc.nextLine(); 
            } else {
                System.out.println("\n[ERRO] Opção inválida! Digite apenas o NÚMERO da opção.");
                sc.nextLine(); 
                opcao = 0;     
                continue;      
            }

            if (opcao == 1) {
                // ALTERAÇÃO: Validação de limite alterada para 15
                if (quantidade >= 15) {
                    System.out.println("Erro: Limite de 15 funcionários atingido!");
                } else {
                    System.out.print("Nome: ");
                    nomes[quantidade] = sc.nextLine();

                    System.out.println("\nSelecione o Cargo:");
                    System.out.println("1  - Engenheiro Sênior (R$ 12.000,00)");
                    System.out.println("2  - Engenheiro Júnior (R$ 5.500,00)");
                    System.out.println("3  - Arquiteto(a) (R$ 6.000,00)");
                    System.out.println("4  - Técnico em edificações (R$ 3.500,00)");
                    System.out.println("5  - Estagiário(a) (R$ 1.200,00)");
                    System.out.println("6  - Comprador (R$ 3.200,00)");
                    System.out.println("7  - Operador de máquinas (R$ 4.000,00)");
                    System.out.println("8  - Armador (R$ 3.000,00)");
                    System.out.println("9  - Pintor (R$ 2.800,00)");
                    System.out.println("10 - Gesseiro (R$ 3.000,00)");
                    System.out.println("11 - Pedreiro (R$ 3.000,00)");
                    System.out.println("12 - Ajudante de Obras (R$ 2.200,00)");
                    System.out.print("Escolha o cargo: ");
                    
                    int escolhaCargo = 0;
                    if (sc.hasNextInt()) {
                        escolhaCargo = sc.nextInt();
                        sc.nextLine();
                    } else {
                        System.out.println("\n[ERRO] Entrada inválida! Cadastro cancelado.");
                        sc.nextLine();
                        continue;
                    }

                    if (escolhaCargo == 1) { cargos[quantidade] = "Engenheiro Sênior"; salarios[quantidade] = 12000.00; }
                    else if (escolhaCargo == 2) { cargos[quantidade] = "Engenheiro Júnior"; salarios[quantidade] = 5500.00; }
                    else if (escolhaCargo == 3) { cargos[quantidade] = "Arquiteto(a)"; salarios[quantidade] = 6000.00; }
                    else if (escolhaCargo == 4) { cargos[quantidade] = "Técnico em edificações"; salarios[quantidade] = 3500.00; }
                    else if (escolhaCargo == 5) { cargos[quantidade] = "Estagiário(a)"; salarios[quantidade] = 1200.00; }
                    else if (escolhaCargo == 6) { cargos[quantidade] = "Comprador"; salarios[quantidade] = 3200.00; }
                    else if (escolhaCargo == 7) { cargos[quantidade] = "Operador de máquinas"; salarios[quantidade] = 4000.00; }
                    else if (escolhaCargo == 8) { cargos[quantidade] = "Armador"; salarios[quantidade] = 3000.00; }
                    else if (escolhaCargo == 9) { cargos[quantidade] = "Pintor"; salarios[quantidade] = 2800.00; }
                    else if (escolhaCargo == 10) { cargos[quantidade] = "Gesseiro"; salarios[quantidade] = 3000.00; }
                    else if (escolhaCargo == 11) { cargos[quantidade] = "Pedreiro"; salarios[quantidade] = 3000.00; }
                    else if (escolhaCargo == 12) { cargos[quantidade] = "Ajudante de Obras"; salarios[quantidade] = 2200.00; }
                    else { cargos[quantidade] = "Ajudante de Obras"; salarios[quantidade] = 2200.00; }

                    System.out.println("\nSelecione a Obra/Local de Trabalho:");
                    System.out.println("1 - Edifício Aurora");
                    System.out.println("2 - Ponte do Vale");
                    System.out.println("3 - Complexo Logístico");
                    System.out.println("4 - Hospital Central");
                    System.out.println("5 - Loteamento Horizonte");
                    System.out.print("Escolha a obra: ");

                    int escolhaObra = 0;
                    if (sc.hasNextInt()) {
                        escolhaObra = sc.nextInt();
                        sc.nextLine(); 
                    } else {
                        System.out.println("\n[ERRO] Entrada inválida! Cadastro cancelado.");
                        sc.nextLine();
                        continue;
                    }

                    if (escolhaObra == 1) { obras[quantidade] = "EDIFICIO AURORA"; }
                    else if (escolhaObra == 2) { obras[quantidade] = "PONTE DO VALE"; }
                    else if (escolhaObra == 3) { obras[quantidade] = "COMPLEXO LOGISTICO"; }
                    else if (escolhaObra == 4) { obras[quantidade] = "HOSPITAL CENTRAL"; }
                    else if (escolhaObra == 5) { obras[quantidade] = "LOTEAMENTO HORIZONTE"; }
                    else { obras[quantidade] = "EDIFICIO AURORA"; }

                    quantidade++;
                    System.out.println("Funcionário cadastrado com sucesso!");
                }
            }

            else if (opcao == 2) {
                if (quantidade == 0) {
                    System.out.println("Nenhum funcionário cadastrado.");
                } else {
                    for (int i = 0; i < quantidade; i++) {
                        System.out.println("\nFuncionário " + (i + 1));
                        System.out.println("Nome: " + nomes[i] + " | Cargo: " + cargos[i]);
                        System.out.println("Salário: R$ " + salarios[i] + " | Obra: " + obras[i]);
                    }
                }
            }

            else if (opcao == 3) {
                System.out.print("Digite o nome para busca: ");
                String busca = sc.nextLine();
                boolean encontrou = false;
                for (int i = 0; i < quantidade; i++) {
                    if (nomes[i].equalsIgnoreCase(busca)) {
                        System.out.println("Encontrado: " + nomes[i] + " (" + cargos[i] + ") na obra " + obras[i]);
                        encontrou = true;
                    }
                }
                if (!encontrou) System.out.println("Funcionário não encontrado.");
            }

            else if (opcao == 4) {
                double soma = 0;
                for (int i = 0; i < quantidade; i++) soma += salarios[i];
                System.out.println("Folha salarial total da Prime Engenharia: R$ " + soma);
            }

            else if (opcao == 5) {
                if (quantidade == 0) {
                    System.out.println("Sistema vazio.");
                } else {
                    System.out.println("\nFiltrar por Obra:");
                    System.out.println("1 - Edifício Aurora | 2 - Ponte do Vale | 3 - Complexo Logístico");
                    System.out.println("4 - Hospital Central | 5 - Loteamento Horizonte");
                    System.out.print("Escolha a opção: ");

                    int escolhaBusca = 0;
                    if (sc.hasNextInt()) {
                        escolhaBusca = sc.nextInt();
                        sc.nextLine();
                    } else {
                        System.out.println("[ERRO] Entrada inválida.");
                        sc.nextLine();
                        continue;
                    }

                    String buscaObra = "";
                    if (escolhaBusca == 1) buscaObra = "EDIFICIO AURORA";
                    else if (escolhaBusca == 2) buscaObra = "PONTE DO VALE";
                    else if (escolhaBusca == 3) buscaObra = "COMPLEXO LOGISTICO";
                    else if (escolhaBusca == 4) buscaObra = "HOSPITAL CENTRAL";
                    else if (escolhaBusca == 5) buscaObra = "LOTEAMENTO HORIZONTE";

                    System.out.println("\n--- Relatório de Alocação: " + buscaObra + " ---");
                    boolean encontrouNaObra = false;
                    for (int i = 0; i < quantidade; i++) {
                        if (obras[i].equals(buscaObra)) {
                            System.out.println("- " + nomes[i] + " (" + cargos[i] + ")");
                            encontrouNaObra = true;
                        }
                    }
                    if (!encontrouNaObra) System.out.println("Nenhum funcionário alocado aqui.");
                }
            }
        }
        System.out.println("Sistema Prime encerrado.");
        sc.close();
    }
}