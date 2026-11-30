package controlador;

import java.util.List;
import modelo.Animal;
import persistencia.AnimalDAO;

/**
 * Controlador da entidade Animal.
 */
public class AnimalController {

    private final AnimalDAO animalDAO = new AnimalDAO();

    public void salvar(Animal animal) {
        validar(animal);
        if (animal.getId() == 0) {
            animalDAO.inserir(animal);
        } else {
            animalDAO.atualizar(animal);
        }
    }

    public void remover(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Selecione um animal para remover.");
        }
        animalDAO.remover(id);
    }

    public Animal buscar(int id) {
        return animalDAO.buscar(id);
    }

    public List<Animal> listarTodos() {
        return animalDAO.listarTodos();
    }

    private void validar(Animal animal) {
        if (animal == null) {
            throw new IllegalArgumentException("Animal não informado.");
        }
        if (animal.getNome() == null || animal.getNome().isBlank()) {
            throw new IllegalArgumentException("O nome do animal é obrigatório.");
        }
        if (animal.getEspecie() == null || animal.getEspecie().isBlank()) {
            throw new IllegalArgumentException("A espécie é obrigatória.");
        }
        if (animal.getTutor() == null) {
            throw new IllegalArgumentException("Selecione o tutor responsável.");
        }
    }
}
