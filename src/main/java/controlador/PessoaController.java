package controlador;

import java.util.List;
import modelo.Pessoa;
import persistencia.PessoaDAO;

/**
 * Controlador das pessoas (Tutor e Veterinario).
 * A visão conversa SOMENTE com esta classe; ela nunca acessa o banco direto.
 */
public class PessoaController {

    private final PessoaDAO pessoaDAO = new PessoaDAO();

    public void salvar(Pessoa pessoa) {
        validar(pessoa);
        if (pessoa.getId() == 0) {
            pessoaDAO.inserir(pessoa);
        } else {
            pessoaDAO.atualizar(pessoa);
        }
    }

    public void remover(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Selecione uma pessoa para remover.");
        }
        pessoaDAO.remover(id);
    }

    public Pessoa buscar(int id) {
        return pessoaDAO.buscar(id);
    }

    public List<Pessoa> listarTodas() {
        return pessoaDAO.listarTodos();
    }

    public List<Pessoa> listarTutores() {
        return pessoaDAO.listarPorTipo("TUTOR");
    }

    public List<Pessoa> listarVeterinarios() {
        return pessoaDAO.listarPorTipo("VETERINARIO");
    }

    private void validar(Pessoa pessoa) {
        if (pessoa == null) {
            throw new IllegalArgumentException("Pessoa não informada.");
        }
        if (pessoa.getNome() == null || pessoa.getNome().isBlank()) {
            throw new IllegalArgumentException("O nome é obrigatório.");
        }
        if (pessoa.getCpf() == null || pessoa.getCpf().isBlank()) {
            throw new IllegalArgumentException("O CPF é obrigatório.");
        }
    }
}
