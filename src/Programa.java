import java.io.IOException;
import java.util.Scanner;

public class Programa {


    public static String arqCurso = "Cursos.txt";
    public static String arqAluno = "CursoAluno.txt";

    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);
        Curso curso = new Curso();

        int opcao = 0;

        while (opcao != 5) {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1 - Cadastrar Curso");
            System.out.println("2 - Matricular Aluno");
            System.out.println("3 - Listar Todos os Cursos");
            System.out.println("4 - Listar Curso e Alunos");
            System.out.println("5 - Sair");
            System.out.print("Opcao: ");

            String entrada = scanner.nextLine();

            if (entrada.isEmpty()) {
                System.out.println("Opcao invalida Tente novamente.");
                continue;
            }

            opcao = Integer.parseInt(entrada);

            switch (opcao) {
                case 1:
                    boolean sucesso = curso.cadCurso(arqCurso);
                    if (sucesso) {
                        System.out.println("Curso cadastrado com sucesso!");
                    } else {
                        System.out.println("Falha ao cadastrar curso.");
                    }
                    break;

                case 2:
                    curso.matricularAl(arqCurso, arqAluno);
                    break;

                case 3:
                    curso.listarCursos(arqCurso);
                    break;

                case 4:
                    curso.listarCurso_Al(arqCurso, arqAluno);
                    break;

                case 5:
                    System.out.println("Saindo do programa");
                    break;

                default:
                    System.out.println("Opcao invalida Tente novamente.");
                    break;
            }
        }

        scanner.close();
    }
}
