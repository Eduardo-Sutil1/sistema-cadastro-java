package cadastro.sistema;

public class SistemaCadastro {
    public static void main(String[] args) {
        try {
            Pessoa eduardo = new Pessoa("12345678911", "Dudu");

            eduardo.setEndereco("Rua das Palmeiras");

            System.out.println(eduardo.getDados());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
