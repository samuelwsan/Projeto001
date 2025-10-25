import java.util.Scanner;

public class Aluno {


    private Curso curso; //
    private String matricula; //
    private Pessoa pessoaFisica; //

    public Aluno() {
    }

    public Aluno(Curso curso, String matricula, Pessoa pessoaFisica) {
        this.curso = curso;
        this.matricula = matricula;
        this.pessoaFisica = pessoaFisica;
    }


    public static Aluno cadastrar(Curso curso) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a Matrícula do Aluno: ");
        String matricula = scanner.nextLine();


        System.out.println("--- Dados Pessoais do Aluno ---");
        Pessoa novaPessoa = new Pessoa().gerar();

        return new Aluno(curso, matricula, novaPessoa);
    }


    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public Pessoa getPessoaFisica() {
        return pessoaFisica;
    }

    public void setPessoaFisica(Pessoa pessoaFisica) {
        this.pessoaFisica = pessoaFisica;
    }
}