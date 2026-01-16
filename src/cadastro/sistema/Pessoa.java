package cadastro.sistema;

public class Pessoa {
    private String nome;
    private String cpf;
    private String endereco;

    public Pessoa (String cpf, String nome) {

        if (nome == null || nome.isEmpty()) {
            throw new IllegalArgumentException("Nome inválido");
        }

        if (cpf == null || cpf.length() != 11) {
            throw new IllegalArgumentException("CPF inválido!");
        }

        this.cpf = cpf;
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getDados() {
        String enderecoExibicao = (endereco != null) ? endereco : "Endereço não informado";
        return nome + " - " + cpf + "\n" + enderecoExibicao;
    }

    public void setEndereco(String endereco) {

        if (endereco == null || endereco.isEmpty()) {
            throw new IllegalArgumentException("Endereço inválido!");
        }

        this.endereco = endereco;
    }
}
