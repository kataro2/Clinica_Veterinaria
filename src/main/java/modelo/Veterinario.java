package modelo;

/**
 * Subclasse de {@link Pessoa} que representa o médico veterinário.
 */
public class Veterinario extends Pessoa {

    private String crmv;
    private String especialidade;

    public Veterinario() {
        super();
    }

    public Veterinario(String nome, String cpf, String telefone, String crmv, String especialidade) {
        super(nome, cpf, telefone);
        this.crmv = crmv;
        this.especialidade = especialidade;
    }

    public Veterinario(int id, String nome, String cpf, String telefone, String crmv, String especialidade) {
        super(id, nome, cpf, telefone);
        this.crmv = crmv;
        this.especialidade = especialidade;
    }

    public String getCrmv() {
        return crmv;
    }

    public void setCrmv(String crmv) {
        this.crmv = crmv;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    /** @Override: o Veterinário informa o seu tipo. */
    @Override
    public String getTipo() {
        return "VETERINARIO";
    }

    /** @Override: versão específica do Veterinário, usada de forma polimórfica. */
    @Override
    public String exibirResumo() {
        return "Veterinário: " + getNome()
                + " | CRMV: " + crmv
                + " | Especialidade: " + especialidade;
    }

    /** Facilita a exibição no JComboBox (nome + CRMV). */
    @Override
    public String toString() {
        return getNome() + " (CRMV: " + crmv + ")";
    }
}
