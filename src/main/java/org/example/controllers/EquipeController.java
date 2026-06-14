package org.example.controllers;

import io.javalin.config.JavalinConfig;
import org.example.services.EquipeService;
import org.example.models.Equipe;
import io.javalin.http.Context;

import java.util.List;

import static io.javalin.apibuilder.ApiBuilder.*;
public class EquipeController {
    private final EquipeService equipeService;

    public EquipeController() {
        this.equipeService = new EquipeService();
    }

    public EquipeController(EquipeService equipeService) {
        this.equipeService = equipeService;
    }

    public void config(JavalinConfig config) {
        String resource = "/equipes";

        config.routes.apiBuilder(() -> {
            path(resource, () -> {
                get(this::getEquipes);
                post(this::createEquipe);

                path("/{id}", () -> {
                    get(this::getEquipeById);
                    put(this::updateEquipe);
                    delete(this::removeEquipe);
                });
            });
        });
    }

    public void getEquipes(Context context) {
        List<Equipe> equipes = equipeService.getEquipes();
        context.status(200).json(equipes);
    }

    public void getEquipeById(Context context) {
        try {
            int id = context.pathParamAsClass("id", Integer.class).get();
            Equipe equipe = equipeService.getEquipeById(id);

            if (equipe == null) {
                context.status(404);
                return;
            }

            context.status(200).json(equipe);
        } catch (Exception error) {
            context.status(400).result(error.getMessage());
        }
    }

    public void createEquipe(Context context) {
        try {
            Equipe equipe = context.bodyAsClass(Equipe.class);
            Equipe equipeCriada = equipeService.createEquipe(equipe);

            context.status(201).json(equipeCriada);
        } catch (Exception error) {
            context.status(400).result(error.getMessage());
        }
    }

    public void updateEquipe(Context context) {
        try {
            int id = context.pathParamAsClass("id", Integer.class).get();
            Equipe equipe = context.bodyAsClass(Equipe.class);

            Equipe equipeAtualizada = equipeService.updateEquipe(id, equipe);

            if (equipeAtualizada == null) {
                context.status(404);
                return;
            }

            context.status(200).json(equipeAtualizada);
        } catch (Exception error) {
            context.status(400).result(error.getMessage());
        }
    }

    public void removeEquipe(Context context) {
        try {
            int id = context.pathParamAsClass("id", Integer.class).get();
            Equipe equipeRemovida = equipeService.remove(id);

            if (equipeRemovida == null) {
                context.status(404);
                return;
            }

            context.status(204);
        } catch (Exception error) {
            context.status(400).result(error.getMessage());
        }
    }
}


