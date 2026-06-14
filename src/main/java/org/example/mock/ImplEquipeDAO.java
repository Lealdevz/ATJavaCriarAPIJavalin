package org.example.mock;

import org.example.dao.EquipeDAO;
import org.example.models.Equipe;

import java.util.ArrayList;
import java.util.List;

public class ImplEquipeDAO implements EquipeDAO {
    private final List<Equipe> equipes;

    public ImplEquipeDAO() {
        equipes = new ArrayList<Equipe>();

        equipes.add(new Equipe(1, "Fluminense", "FLU", "Futebol", "Masc Adulto", "Zubeldia", "Martinelli", 11, "21/07/1902", "Ativo"));
        equipes.add(new Equipe(2, "Flamengo basquete", "FLA", "Basquete", "Masc Adulto", "Gustavo De Conti", "Bruno Caboclo", 12,  "15/11/1911", "Ativo"));
        equipes.add(new Equipe(3, "Fluminense Volei", "FLU", "Volei", "Fem Adulto", "Facundo Morando", "Lara Nobre", 14, "21/07/1902", "Ativo"));
    }

    @Override
    public List<Equipe> getEquipes() {
        return equipes;
    }

    @Override
    public Equipe getEquipeById(int id) {
        List<Equipe> equipeResultado = equipes
                .stream()
                .filter(equipe -> equipe.getId() == id)
                .toList();

        if (equipeResultado.isEmpty()) {
            return null;
        }
        return equipeResultado.getFirst();
    }

    @Override
    public Equipe createEquipe(Equipe equipe) {
        int lastId = equipes.getLast().getId();
        equipe.setId(lastId + 1);
        equipes.add(equipe);

        return equipe;
    }

    @Override
    public Equipe updateEquipe(int id, Equipe equipe) {
        for (int i = 0; i < equipes.size(); i++) {
            if (equipes.get(i).getId() == id) {
                equipe.setId(id);
                equipes.set(i, equipe);
                return equipes.get(i);
            }
        }
        return null;
    }

    @Override
    public Equipe remove(int id) {
        Equipe equipe = getEquipeById(id);

        if (equipe == null) {
            return null;
        }

        equipes.remove(equipe);
        return equipe;
    }
}
