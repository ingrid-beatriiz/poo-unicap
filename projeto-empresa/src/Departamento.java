// O "package src;" é opcional dependendo da configuração do projeto, mas é uma boa prática
package src;

public class Departamento {
    // Atributos da classe
    private int codigo;
    private String nome;

    // Construtor
    public Departamento(int codigo, String nome) {
        // Validações no construtor
        if (codigo < 0) {
            System.out.println("Erro: O código não pode ser menor que zero.");
        }
        if (nome == null || nome.trim().isEmpty()) {
            System.out.println("Erro: O nome não pode ser nulo ou vazio.");
        }
        this.codigo = codigo;
        this.nome = nome;
    }

    // Métodos de acesso (Getters e Setters)
    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        if (codigo >= 0) {
            this.codigo = codigo;
        } else {
            System.out.println("Erro: O código não pode ser menor que zero.");
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome != null && !nome.trim().isEmpty()) {
            this.nome = nome;
        } else {
            System.out.println("Erro: O nome não pode ser nulo ou vazio.");
        }
    }

    // Método toString
    @Override
    public String toString() {
        return "Departamento [codigo=" + codigo + ", nome=" + nome + "]";
    }
}