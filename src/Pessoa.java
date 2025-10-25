import java.util.Scanner;

public class Pessoa {
    private String nome;
    private String cpf;
    private String fone;

    public Pessoa() {}

    public Pessoa(String nome, String cpf, String fone) {
        this.nome = nome;
        this.cpf = cpf;
        this.fone = fone;
    }

    public Pessoa gerar() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("  Digite o Nome: ");
        String nome = scanner.nextLine();
        System.out.print("  Digite o Cpf: ");
        String cpf = scanner.nextLine();
        System.out.print("  Digite o telefone: ");
        String fone = scanner.nextLine();

        return new Pessoa(nome, cpf, fone);
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getFone() { return fone; }
    public void setFone(String fone) { this.fone = fone; }
}
