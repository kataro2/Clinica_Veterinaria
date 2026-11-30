package modelo;

/**
 * Superclasse da hierarquia de pessoas da clínica veterinária.
 * As subclasses {@link Tutor} e {@link Veterinario} herdam desta classe.
 *
 * Demonstra ENCAPSULAMENTO: todos os atributos são privados e acessados
 * apenas por getters e setters.
 */
public abstract class Pessoa {

    private int id;
    private String nome;
    private String cpf;
    private String telefone;

    public Pessoa() {
    }

    public Pessoa(String nome, String cpf, String telefone) {
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
    }

    public Pessoa(int id, String nome, String cpf, String telefone) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    /**
     * Método abstrato: cada subclasse informa o seu próprio tipo.
     * O valor retornado é gravado na coluna "tipo" da tabela pessoa.
     */
    public abstract String getTipo();

    /**
     * Método sobrescrito pelas subclasses (com @Override) e chamado de
     * forma POLIMÓRFICA quando percorremos uma List&lt;Pessoa&gt;.
     */
    public String exibirResumo() {
        return getTipo() + ": " + nome + " | CPF: " + cpf;
    }

    /** Usado automaticamente pelos componentes Swing (ex.: JComboBox/JTable). */
    @Override
    public String toString() {
        return nome;
    }
}
