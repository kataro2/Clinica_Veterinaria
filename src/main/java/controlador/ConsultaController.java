package controlador;

import java.util.List;
import modelo.Consulta;
import persistencia.ConsultaDAO;

/**
 * Controlador da operação Consulta (liga Animal + Veterinario).
 */
public class ConsultaController {

    private final ConsultaDAO consultaDAO = new ConsultaDAO();

    public void salvar(Consulta consulta) {
        validar(consulta);
        consultaDAO.inserir(consulta);
    }

    public void remover(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Selecione uma consulta para remover.");
        }
        consultaDAO.remover(id);
    }

    public Consulta buscar(int id) {
        return consultaDAO.buscar(id);
    }

    public List<Consulta> listarTodas() {
        return consultaDAO.listarTodos();
    }

    private void validar(Consulta consulta) {
        if (consulta == null) {
            throw new IllegalArgumentException("Consulta não informada.");
        }
        if (consulta.getData() == null) {
            throw new IllegalArgumentException("A data da consulta é obrigatória.");
        }
        if (consulta.getAnimal() == null) {
            throw new IllegalArgumentException("Selecione o animal da consulta.");
        }
        if (consulta.getVeterinario() == null) {
            throw new IllegalArgumentException("Selecione o veterinário responsável.");
        }
    }
}
