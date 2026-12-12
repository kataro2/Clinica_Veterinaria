package modelo;

/**
 * Subclasse de {@link Pessoa} que representa o tutor (dono) de um animal.
 */
public class Tutor extends Pessoa {

    private String endereco;

    public Tutor() {
        super();
    }

    public Tutor(String nome, String cpf, String telefone, String endereco) {
        super(nome, cpf, telefone);
        this.endereco = endereco;
    }

    public Tutor(int id, String nome, String cpf, String telefone, String endereco) {
        super(id, nome, cpf, telefone);
        this.endereco = endereco;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    /** @Override: o Tutor informa o seu tipo. */
    @Override
    public String getTipo() {
        return "TUTOR";
    }

    /** @Override: versão específica do Tutor, usada de forma polimórfica. */
    @Override
    public String exibirResumo() {
        return "Tutor: " + getNome()
                + " | CPF: " + getCpf()
                + " | Telefone: " + getTelefone()
                + " | Endereço: " + endereco;
    }
}
