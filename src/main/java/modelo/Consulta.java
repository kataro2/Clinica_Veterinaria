package modelo;

import java.time.LocalDate;

/**
 * Entidade que representa a operação principal do sistema:
 * liga um {@link Animal} a um {@link Veterinario} em uma data.
 */
public class Consulta {

    private int id;
    private LocalDate data;
    private String motivo;
    private double valor;
    private Animal animal;
    private Veterinario veterinario;

    public Consulta() {
    }

    public Consulta(LocalDate data, String motivo, double valor, Animal animal, Veterinario veterinario) {
        this.data = data;
        this.motivo = motivo;
        this.valor = valor;
        this.animal = animal;
        this.veterinario = veterinario;
    }

    public Consulta(int id, LocalDate data, String motivo, double valor, Animal animal, Veterinario veterinario) {
        this.id = id;
        this.data = data;
        this.motivo = motivo;
        this.valor = valor;
        this.animal = animal;
        this.veterinario = veterinario;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public Animal getAnimal() {
        return animal;
    }

    public void setAnimal(Animal animal) {
        this.animal = animal;
    }

    public Veterinario getVeterinario() {
        return veterinario;
    }

    public void setVeterinario(Veterinario veterinario) {
        this.veterinario = veterinario;
    }

    @Override
    public String toString() {
        return "Consulta " + (data != null ? data : "") + " - "
                + (animal != null ? animal.getNome() : "");
    }
}
