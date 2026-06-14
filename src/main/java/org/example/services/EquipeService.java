package org.example.services;

import org.example.dao.EquipeDAO;
import org.example.mock.ImplEquipeDAO;
import org.example.models.Equipe;

import java.util.List;

public class EquipeService {
    private final EquipeDAO equipeDAO = new ImplEquipeDAO();

    public List<Equipe> getEquipes() {
        return equipeDAO.getEquipes();
    }

    public Equipe getEquipeById(int id) {
        return equipeDAO.getEquipeById(id);
    }

    public Equipe createEquipe(Equipe equipe) {
        return equipeDAO.createEquipe(equipe);
    }

    public Equipe updateEquipe(int id, Equipe equipe) {
        return equipeDAO.updateEquipe(id, equipe);
    }

    public Equipe remove(int id) {
        return equipeDAO.remove(id);
    }
}

