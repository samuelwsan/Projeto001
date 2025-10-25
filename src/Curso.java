import java.io.*;
import java.util.*;

public class Curso {
    private int codCurso;
    private String nomeCurso;
    private String modalidade;
    private String turno;
    private List<Aluno> alunos = new ArrayList<>();

    public Curso() {}


    public boolean cadCurso(String arqCurso) throws IOException {
        Scanner sc = new Scanner(System.in);
        Curso c = new Curso();

        System.out.print("Código do curso: ");
        c.codCurso = Integer.parseInt(sc.nextLine());

        System.out.print("Nome do curso: ");
        c.nomeCurso = sc.nextLine();

        System.out.print("Modalidade: ");
        c.modalidade = sc.nextLine();

        System.out.print("Turno: ");
        c.turno = sc.nextLine();


        BufferedWriter bw = new BufferedWriter(new FileWriter(arqCurso, true));
        bw.write(c.codCurso + ";" + c.nomeCurso + ";" + c.modalidade + ";" + c.turno);
        bw.newLine();
        bw.close();

        return true;
    }


    public void matricularAl(String arqCurso, String arqAluno) throws IOException {
        Scanner sc = new Scanner(System.in);

        List<Curso> cursos = lerCursos(arqCurso);
        if (cursos.isEmpty()) {
            System.out.println("Nenhum curso cadastrado!");
            return;
        }

        System.out.println("Escolha o codigo do curso para matricular alunos:");
        for (Curso c : cursos) {
            System.out.println(c.codCurso + " - " + c.nomeCurso);
        }

        int codEscolhido = Integer.parseInt(sc.nextLine());
        Curso cursoSelecionado = null;

        for (Curso c : cursos) {
            if (c.codCurso == codEscolhido) {
                cursoSelecionado = c;
                break;
            }
        }

        if (cursoSelecionado == null) {
            System.out.println("Curso nao encontrado!");
            return;
        }

        String opcao = "s";
        while (opcao.equalsIgnoreCase("s")) {
            Aluno a = new Aluno();
            a = a.cadastrar(cursoSelecionado);
            cursoSelecionado.alunos.add(a);

            System.out.print("Deseja cadastrar outro aluno nesse curso? (s/n): ");
            opcao = sc.nextLine();
        }

        gravarAlunos(cursoSelecionado, arqAluno);
        System.out.println("Alunos matriculados com sucesso!");
    }


    private void gravarAlunos(Curso c, String arqAluno) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(arqAluno, true));

        for (Aluno a : c.alunos) {
            bw.write(c.codCurso + ";"
                    + a.getMatricula()
                    + a.getPessoaFisica().getNome() + ";"  // Usando o getter para acessar o nome
                    + a.getPessoaFisica().getCpf() + ";"    // Usando o getter para acessar o CPF
                    + a.getPessoaFisica().getFone());       // Usando o getter para acessar o telefone
            bw.newLine();
        }

        bw.close();
    }




    public void listarCursos(String arqCurso) throws IOException {
        List<Curso> cursos = lerCursos(arqCurso);

        if (cursos.isEmpty()) {
            System.out.println("Nenhum curso cadastrado!");
            return;
        }

        System.out.println("\n--- LISTA DE CURSOS ---");
        for (Curso c : cursos) {
            System.out.println("Código: " + c.codCurso);
            System.out.println("Nome: " + c.nomeCurso);
            System.out.println("Modalidade: " + c.modalidade);
            System.out.println("Turno: " + c.turno);
            System.out.println("--------------------------");
        }
    }


    public void listarCurso_Al(String arqCurso, String arqAluno) throws IOException {
        List<Curso> cursos = lerCursos(arqCurso);

        if (cursos.isEmpty()) {
            System.out.println("Nenhum curso cadastrado!");
            return;
        }

        System.out.println("\n--- CURSOS E ALUNOS ---");
        for (Curso c : cursos) {
            System.out.println("Curso: " + c.nomeCurso + " (" + c.codCurso + ")");
            System.out.println("Modalidade: " + c.modalidade);
            System.out.println("Turno: " + c.turno);
            System.out.println("Alunos:");
            listarAlunosCurso(c, arqAluno);
            System.out.println("-----------------------------------");
        }
    }


    private List<Curso> lerCursos(String arqCurso) throws IOException {
        List<Curso> cursos = new ArrayList<>();

        FileReader fr = new FileReader(arqCurso);
        BufferedReader br = new BufferedReader(fr);

        String linha = br.readLine();
        while (linha != null) {
            String[] dados = linha.split(";");
            Curso c = new Curso();
            c.codCurso = Integer.parseInt(dados[0]);
            c.nomeCurso = dados[1];
            c.modalidade = dados[2];
            c.turno = dados[3];
            cursos.add(c);
            linha = br.readLine();
        }

        br.close();
        fr.close();

        return cursos;
    }


    private void listarAlunosCurso(Curso curso, String arqAluno) throws IOException {
        FileReader fr = new FileReader(arqAluno);
        BufferedReader br = new BufferedReader(fr);

        String linha = br.readLine();
        boolean encontrou = false;

        while (linha != null) {
            String[] dados = linha.split(";");
            int codC = Integer.parseInt(dados[0]);
            if (codC == curso.codCurso) {
                encontrou = true;
                System.out.println("Matrícula: " + dados[1]);
                System.out.println("Nome: " + dados[2]);
                System.out.println("CPF: " + dados[3]);
                System.out.println("Telefone: " + dados[4]);
                System.out.println();
            }
            linha = br.readLine();
        }

        if (!encontrou) {
            System.out.println("Nenhum aluno matriculado.");
        }

        br.close();
        fr.close();
    }
}
