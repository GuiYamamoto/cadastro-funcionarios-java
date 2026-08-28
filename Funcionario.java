package entities;

public class Funcionario {

    private String nome;
    private int idade;
    private String email;
    private double salario;
    private int codigo;

    public Funcionario(String nome, int idade, String email, double salario, int codigo) {
        this.nome = nome;
        this.idade = idade;
        this.email = email;
        this.salario = salario;
        this.codigo = codigo;
    }

    public String getNome() {
        return this.nome;
    }

    public int getIdade() {
        return this.idade;
    }

    public String getEmail() {
        return this.email;
    }

    public double getSalario() {
        return this.salario;
    }

    public int getCodigo() {
        return this.codigo;

    }

}
