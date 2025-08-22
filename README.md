# poo-unicap
Repositório dedicado para a disciplina de POO em Java (2025.2)

# Sistema de Gerenciamento de Funcionários e Departamentos

Este projeto em Java demonstra a criação de classes para gerenciar informações de **Funcionários** e **Departamentos**, aplicando conceitos de **Programação Orientada a Objetos (POO)** como encapsulamento, construtores e métodos de acesso (getters e setters).

---

## Estrutura do Projeto

O projeto é composto por três classes principais:

1.  **`Departamento.java`**: Define a estrutura de um departamento com código e nome.
    * **Atributos**: `codigo` (int) e `nome` (String).
    * **Validações**: Garante que o código não seja negativo e que o nome não seja nulo ou vazio.
    * **Métodos**: Inclui getters e setters, um construtor e um método `toString()` para exibir os dados do departamento.

2.  **`Funcionario.java`**: Define a estrutura de um funcionário com matrícula, nome e a referência a um objeto `Departamento`.
    * **Atributos**: `matricula` (int), `nome` (String) e `depto` (do tipo `Departamento`).
    * **Validações**: Garante que a matrícula não seja negativa, o nome não seja nulo/vazio e que o departamento não seja nulo.
    * **Métodos**: Inclui getters e setters, um construtor e um método `toString()` que exibe os dados do funcionário, incluindo os do departamento associado.

3.  **`Main.java`**: É a classe principal que executa a aplicação.
    * **Função**: Coleta dados do usuário (via `Scanner`) para criar um objeto `Departamento` e um objeto `Funcionario`.
    * **Execução**: Imprime todos os dados do funcionário criado no final.

---

## Como Executar

Para executar este projeto, certifique-se de ter o **Java Development Kit (JDK)** e a **Extensão Java para VS Code** instalados.

1.  Abra o projeto no VS Code.
2.  Navegue até o arquivo `src/Main.java`.
3.  Clique com o botão direito no código e selecione **"Run Java"**.
4.  O terminal do VS Code solicitará que você insira os dados do departamento e do funcionário.

---

## Requisitos

* JDK 8 ou superior
* Visual Studio Code com a extensão "Extension Pack for Java"
