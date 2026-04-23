import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Criando uma lista de Números Inteiros (Integer)
        ListaDuplamenteEncadeada<Integer> lista = new ListaDuplamenteEncadeada<>();

        String opcao = "";

        while (!opcao.equalsIgnoreCase("s")) {
            System.out.println("\n=== LISTA DUPLAMENTE ENCADEADA ===");
            System.out.println("Escolha a opção:");
            System.out.println("1 -> Adicionar elemento");
            System.out.println("1.1 -> Adicionar elemento na posição específica");
            System.out.println("2 -> Excluir elemento na posição específica");
            System.out.println("3 -> Excluir elemento");
            System.out.println("4 -> Exibir o elemento Anterior (Antecessor)");
            System.out.println("5 -> Consultar a posição de um elemento");
            System.out.println("6 -> Consultar um elemento de uma posição");
            System.out.println("7 -> Consultar o tamanho da Lista");
            System.out.println("8 -> Exibir o primeiro elemento da Lista");
            System.out.println("9 -> Exibir o último elemento da Lista");
            System.out.println("10 -> Exibir o maior elemento da Lista");
            System.out.println("0 -> Exibir a Lista Completa");
            System.out.println("s -> Sair da Aplicação");
            System.out.print("Sua escolha: ");

            opcao = scanner.nextLine().trim();

            try {
                switch (opcao) {
                    case "1":
                        System.out.print("Digite o número a adicionar: ");
                        int valorAdicionar = Integer.parseInt(scanner.nextLine());
                        lista.adicionar(valorAdicionar);
                        System.out.println(">>> Elemento adicionado com sucesso!");
                        break;

                    case "1.1":
                        System.out.print("Digite a posição: ");
                        int posAdd = Integer.parseInt(scanner.nextLine());
                        System.out.print("Digite o número a adicionar: ");
                        int valorAddPos = Integer.parseInt(scanner.nextLine());
                        lista.adicionar(posAdd, valorAddPos);
                        System.out.println(">>> Elemento adicionado na posição!");
                        break;

                    case "2":
                        System.out.print("Digite a posição para excluir: ");
                        int posRemove = Integer.parseInt(scanner.nextLine());
                        Integer removidoPos = lista.removerPorPosicao(posRemove);
                        System.out.println(">>> Elemento " + removidoPos + " removido!");
                        break;

                    case "3":
                        System.out.print("Digite o número a excluir: ");
                        int valorRemover = Integer.parseInt(scanner.nextLine());
                        if (lista.removerPorElemento(valorRemover)) {
                            System.out.println(">>> Elemento removido!");
                        } else {
                            System.out.println(">>> Elemento não encontrado!");
                        }
                        break;

                    case "4":
                        System.out.print("Digite o elemento para saber o antecessor: ");
                        int elemAntecessor = Integer.parseInt(scanner.nextLine());
                        Integer antecessor = lista.exibirAnterior(elemAntecessor);
                        if (antecessor != null) {
                            System.out.println(">>> O antecessor é: " + antecessor);
                        } else {
                            System.out.println(">>> Não tem antecessor ou elemento não existe.");
                        }
                        break;

                    case "5":
                        System.out.print("Digite o elemento para saber a posição: ");
                        int elemPosicao = Integer.parseInt(scanner.nextLine());
                        int posEncontrada = lista.consultarPosicao(elemPosicao);
                        if (posEncontrada != -1) {
                            System.out.println(">>> O elemento está na posição: " + posEncontrada);
                        } else {
                            System.out.println(">>> Elemento não encontrado.");
                        }
                        break;

                    case "6":
                        System.out.print("Digite a posição que quer consultar: ");
                        int posConsultar = Integer.parseInt(scanner.nextLine());
                        Integer elemEncontrado = lista.consultarElemento(posConsultar);
                        System.out.println(">>> Elemento na posição: " + elemEncontrado);
                        break;

                    case "7":
                        System.out.println(">>> O tamanho da lista é: " + lista.getTamanho());
                        break;

                    case "8":
                        System.out.println(">>> Primeiro elemento: " + lista.getPrimeiro());
                        break;

                    case "9":
                        System.out.println(">>> Último elemento: " + lista.getUltimo());
                        break;

                    case "10":
                        System.out.println(">>> O MAIOR elemento da lista é: " + lista.getMaior());
                        break;

                    case "0":
                        System.out.println(">>> Lista Completa: " + lista.toString());
                        break;

                    case "s":
                    case "S":
                        System.out.println("Encerrando...");
                        break;

                    default:
                        System.out.println(">>> Opção inválida!");
                }
            } catch (Exception e) {
                // Caso digite algo errado (ex: letra onde devia ser número) ou posição errada
                System.out.println(">>> ERRO: Entrada inválida ou Posição não existe! Tente novamente.");
            }
        }
        scanner.close();
    }
}