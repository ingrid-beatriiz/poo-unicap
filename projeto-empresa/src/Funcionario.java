package src;

public class Funcionario {
    // Atributos da classe
    private int matricula;
    private String nome;
    private Departamento depto;

    // Construtor
    public Funcionario(int matricula, String nome, Departamento depto) {
        if (matricula < 0) {
            System.out.println("Erro: A matrícula não pode ser menor que zero.");
        }
        if (nome == null || nome.trim().isEmpty()) {
            System.out.println("Erro: O nome do funcionário não pode ser nulo ou vazio.");
        }
        if (depto == null) {
            System.out.println("Erro: O departamento não pode ser nulo.");
        }
        this.matricula = matricula;
        this.nome = nome;
        this.depto = depto;
    }

    // Métodos de acesso (Getters e Setters)
    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        if (matricula >= 0) {
            this.matricula = matricula;
        } else {
            System.out.println("Erro: A matrícula não pode ser menor que zero.");
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome != null && !nome.trim().isEmpty()) {
            this.nome = nome;
        } else {
            System.out.println("Erro: O nome do funcionário não pode ser nulo ou vazio.");
        }
    }

    public Departamento getDepto() {
        return depto;
    }

    public void setDepto(Departamento depto) {
        if (depto != null) {
            this.depto = depto;
        } else {
            System.out.println("Erro: O departamento não pode ser nulo.");
        }
    }

    // Método toString
    @Override
    public String toString() {
        return "Funcionario [matricula=" + matricula + ", nome=" + nome + ", depto=" + depto.toString() + "]";
    }
}