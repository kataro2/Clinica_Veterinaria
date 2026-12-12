package modelo;

/**
 * Entidade Animal da clínica. Cada animal pertence a um {@link Tutor}.
 */
public class Animal {

    private int id;
    private String nome;
    private String especie;
    private String raca;
    private int idade;
    private double peso;
    private Tutor tutor;

    public Animal() {
    }

    public Animal(String nome, String especie, String raca, int idade, double peso, Tutor tutor) {
        this.nome = nome;
        this.especie = especie;
        this.raca = raca;
        this.idade = idade;
        this.peso = peso;
        this.tutor = tutor;
    }

    public Animal(int id, String nome, String especie, String raca, int idade, double peso, Tutor tutor) {
        this.id = id;
        this.nome = nome;
        this.especie = especie;
        this.raca = raca;
        this.idade = idade;
        this.peso = peso;
        this.tutor = tutor;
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

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public Tutor getTutor() {
        return tutor;
    }

    public void setTutor(Tutor tutor) {
        this.tutor = tutor;
    }

    public String exibirResumo() {
        String nomeTutor = (tutor != null) ? tutor.getNome() : "-";
        return nome + " (" + especie + ") - Tutor: " + nomeTutor;
    }

    /** Facilita a exibição no JComboBox. */
    @Override
    public String toString() {
        return nome + " (" + especie + ")";
    }
}
