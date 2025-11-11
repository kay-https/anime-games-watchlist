package br.com.watchlist.view;

import br.com.watchlist.model.Midia;
import br.com.watchlist.model.Status;
import br.com.watchlist.model.TipoMidia;
import br.com.watchlist.repository.MidiaFileRepository;
import br.com.watchlist.service.MidiaService;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        MidiaService service = new MidiaService(new MidiaFileRepository());

        int opcao;
        do {
            mostrarMenu();
            opcao = lerInt("Escolha uma opção: ");

            switch (opcao) {
                case 1:
                    cadastrarMidia(service);
                    break;
                case 2:
                    listarTodas(service);
                    break;
                case 3:
                    filtrarPorStatus(service);
                    break;
                case 4:
                    editarMidia(service);
                    break;
                case 5:
                    removerMidia(service);
                    break;
                case 0:
                    System.out.println("Saindo... Até mais!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    private static void mostrarMenu() {
        System.out.println("\n===== ANIME & GAMES WATCHLIST =====");
        System.out.println("1 - Cadastrar mídia");
        System.out.println("2 - Listar todas");
        System.out.println("3 - Filtrar por status");
        System.out.println("4 - Editar mídia");
        System.out.println("5 - Remover mídia");
        System.out.println("0 - Sair");
    }
    private static void cadastrarMidia(MidiaService service) {
        System.out.println("\n--- Cadastro de Mídia ---");
        String nome = lerString("Nome: ");
        TipoMidia tipo = lerTipoMidia();
        Integer nota = lerNotaOpcional();
        Status status = lerStatus();
        String comentario = lerStringOpcional("Comentário (pode deixar vazio): ");

        Midia midia = service.cadastrar(nome, tipo, nota, status, comentario);
        System.out.println("Mídia cadastrada com ID: " + midia.getId());
    }

    private static void listarTodas(MidiaService service) {
        System.out.println("\n--- Lista de Todas as Mídias ---");
        List<Midia> todas = service.listarTodasOrdenadasPorNome();
        if (todas.isEmpty()) {
            System.out.println("Nenhuma mídia cadastrada.");
            return;
        }
        todas.forEach(System.out::println);
    }

    private static void filtrarPorStatus(MidiaService service) {
        System.out.println("\n--- Filtrar por Status ---");
        Status status = lerStatus();
        List<Midia> filtradas = service.filtrarPorStatus(status);
        if (filtradas.isEmpty()) {
            System.out.println("Nenhuma mídia com status: " + status.getDescricao());
            return;
        }
        filtradas.forEach(System.out::println);
    }

    private static void editarMidia(MidiaService service) {
        System.out.println("\n--- Editar Mídia ---");
        Long id = lerLong("Informe o ID da mídia: ");

        Optional<Midia> opt = service.buscarPorId(id);
        if (!opt.isPresent()) {
            System.out.println("Mídia não encontrada.");
            return;
        }

        Midia atual = opt.get();
        System.out.println("Mídia atual:");
        System.out.println(atual);

        String nome = lerString("Novo nome (" + atual.getNome() + "): ");
        TipoMidia tipo = lerTipoMidia();
        Integer nota = lerNotaOpcional();
        Status status = lerStatus();
        String comentario = lerStringOpcional("Novo comentário: ");

        boolean sucesso = service.editar(id, nome, tipo, nota, status, comentario);
        if (sucesso) {
            System.out.println("Mídia atualizada com sucesso.");
        } else {
            System.out.println("Erro ao atualizar mídia.");
        }
    }

    private static void removerMidia(MidiaService service) {
        System.out.println("\n--- Remover Mídia ---");
        Long id = lerLong("Informe o ID da mídia: ");
        boolean sucesso = service.remover(id);
        if (sucesso) {
            System.out.println("Mídia removida com sucesso.");
        } else {
            System.out.println("Mídia não encontrada.");
        }
    }
    private static int lerInt(String mensagem) {
        System.out.print(mensagem);
        while (!scanner.hasNextInt()) {
            System.out.print("Valor inválido. " + mensagem);
            scanner.next();
        }
        int valor = scanner.nextInt();
        scanner.nextLine(); // consumir quebra de linha
        return valor;
    }

    private static long lerLong(String mensagem) {
        System.out.print(mensagem);
        while (!scanner.hasNextLong()) {
            System.out.print("Valor inválido. " + mensagem);
            scanner.next();
        }
        long valor = scanner.nextLong();
        scanner.nextLine();
        return valor;
    }

    private static String lerString(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine();
    }

    private static String lerStringOpcional(String mensagem) {
        System.out.print(mensagem);
        String texto = scanner.nextLine();
        return texto.trim().isEmpty() ? null : texto;
    }

    private static Integer lerNotaOpcional() {
        System.out.print("Nota (0 a 10, ou vazio pra não informar): ");
        String linha = scanner.nextLine();
        if (linha.trim().isEmpty()) {
            return null;
        }
        try {
            int nota = Integer.parseInt(linha);
            if (nota < 0 || nota > 10) {
                System.out.println("Nota fora do intervalo. Será ignorada.");
                return null;
            }
            return nota;
        } catch (NumberFormatException e) {
            System.out.println("Nota inválida. Será ignorada.");
            return null;
        }
    }

    private static TipoMidia lerTipoMidia() {
        System.out.println("Tipo de mídia:");
        System.out.println("1 - Anime");
        System.out.println("2 - Jogo");
        System.out.println("3 - Série");
        int opcao;
        do {
            opcao = lerInt("Escolha: ");
            switch (opcao) {
                case 1:
                    return TipoMidia.ANIME;
                case 2:
                    return TipoMidia.JOGO;
                case 3:
                    return TipoMidia.SERIE;
                default:
                    System.out.println("Opção inválida, tente de novo.");
            }
        } while (true);
    }

    private static Status lerStatus() {
        System.out.println("Status:");
        System.out.println("1 - Planejo ver");
        System.out.println("2 - Vendo");
        System.out.println("3 - Dropado");
        System.out.println("4 - Finalizado");
        int opcao;
        do {
            opcao = lerInt("Escolha: ");
            switch (opcao) {
                case 1:
                    return Status.PLANEJO_VER;
                case 2:
                    return Status.VENDO;
                case 3:
                    return Status.DROPADO;
                case 4:
                    return Status.FINALIZADO;
                default:
                    System.out.println("Opção inválida, tente de novo.");
            }
        } while (true);
    }
}
