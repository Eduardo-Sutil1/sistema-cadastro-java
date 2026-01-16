# Sistema de Cadastro em Java

Este é um projeto de estudo em Java, desenvolvido para praticar **Programação Orientada a Objetos (POO)**, **encapsulamento**, **getters e setters**, e criação de classes e objetos.

O objetivo principal é entender como objetos são criados, como controlar o acesso a dados internos e como organizar um projeto Java simples.

---

### Classes

#### Pessoa.java
- Representa um usuário no sistema de cadastro.
- **Atributos privados**: `nome`, `cpf`, `endereco` (encapsulamento)
- **Construtor**: inicializa `nome` e `cpf`.
- **Getters e Setters**:
    - `getNome()`, `getCpf()`, `getEndereco()` → retornam os valores dos atributos
    - `setEndereco(String endereco)` → permite alterar o endereço com validação
- **getDados()**: método que retorna uma String com todas as informações do usuário (pode ser substituído por `toString()` em versões futuras).

> **Encapsulamento**: os atributos são privados para proteger o estado do objeto.  
> Os getters e setters permitem **controlar a entrada e saída de dados**, garantindo que o objeto permaneça consistente.

#### SistemaCadastro.java
- Classe principal (`main`) para testar a criação e uso da classe `Pessoa`.
- Passos:
    1. Criar objeto `Pessoa` com `nome` e `cpf`.
    2. Definir o `endereco` usando o setter.
    3. Imprimir os dados do usuário usando `getDados()`.

---

## Conceitos estudados

- **Programação Orientada a Objetos (POO)**
    - Criação de objetos e classes
    - Organização do código em pacotes (`package cadastro.sistema`)
- **Encapsulamento**
    - Atributos privados
    - Controle do acesso aos dados via getters e setters
- **Validação de dados**
    - Verificação de CPF (11 dígitos)
    - Verificação de nome e endereço (não vazio)
- **Fluxo do programa**
    - Execução do `main` → criação de objeto → set de atributos → exibição de dados

---