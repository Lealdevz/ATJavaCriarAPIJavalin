package org.example.dao;

import org.example.models.Equipe;

import java.util.List;

public interface EquipeDAO {
    List<Equipe> getEquipes();
    Equipe getEquipeById(int id);
    Equipe createEquipe(Equipe equipe);
    Equipe updateEquipe(int id, Equipe equipe);
    Equipe remove(int id);
}
