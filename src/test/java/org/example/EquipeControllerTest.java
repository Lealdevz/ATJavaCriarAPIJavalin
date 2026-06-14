package org.example;

import com.google.gson.Gson;
import io.javalin.Javalin;
import io.javalin.testtools.JavalinTest;
import org.example.controllers.EquipeController;
import org.example.models.Equipe;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class EquipeControllerTest {

    Javalin app;
    Gson gson;

    @BeforeEach
    void setup() {
        EquipeController equipeController = new EquipeController();

        app = Javalin.create(config -> {
            equipeController.config(config);
        });

        gson = new Gson();
    }

    @Test
    void deveRetornar201CriarEquipe() {
        JavalinTest.test(app, (server, client) -> {
            Equipe equipe = new Equipe(
                    "Time teste",
                    "TST",
                    "Futebol",
                    "Adulto",
                    "Tecnico",
                    "Capitao",
                    20,
                    "testedata",
                    "ativo"
            );

            String json = gson.toJson(equipe);

            var responde = client.post("/equipes", json);

            Assertions.assertEquals(201, responde.code());
        });
    }

    @Test
    void deveRetornar200BuscarEquipe() {
        JavalinTest.test(app, (server, client) -> {
            Equipe equipe = new Equipe(
                    "Time teste",
                    "TST",
                    "Futebol",
                    "Adulto",
                    "Tecnico",
                    "Capitao",
                    20,
                    "testedata",
                    "ativo"
            );

            var postResponse = client.post("/equipes", gson.toJson(equipe));

            Assertions.assertEquals(201, postResponse.code());

            var getResponse = client.get("/equipes/4");

            Assertions.assertEquals(200, getResponse.code());
        });
    }
    @Test
    void deveRetornar200ListarEquipesNaoEstarVazio() {
        JavalinTest.test(app, (server, client) -> {
            Equipe equipe = new Equipe(
                    "Time teste",
                    "TST",
                    "Futebol",
                    "Adulto",
                    "Tecnico",
                    "Capitao",
                    20,
                    "testedata",
                    "ativo"
            );

            var postResponse = client.post("/equipes", gson.toJson(equipe));
            Assertions.assertEquals(201, postResponse.code());

            var getResponse = client.get("/equipes");
            String body = getResponse.body().string();
            Assertions.assertEquals(200, getResponse.code());
            Assertions.assertTrue(body.contains("TST"));
        });
    }

    @Test
    void deveRetornar200AtualizarEquipe() {
        JavalinTest.test(app, (server, client) -> {
            Equipe equipe = new Equipe(
                    "Time teste",
                    "TST",
                    "Futebol",
                    "Adulto",
                    "Tecnico",
                    "Capitao",
                    20,
                    "testedata",
                    "ativo"
            );

            var putResponse = client.put("/equipes/1", gson.toJson(equipe));
            String body = putResponse.body().string();

            Assertions.assertEquals(200, putResponse.code());
            Assertions.assertTrue(body.contains("\"nome\":\"Time teste\""));
        });
    }

    @Test
    void deveRetornar204RemoverEquipe() {
        JavalinTest.test(app, (server, client) -> {
            var deleteResponse = client.delete("/equipes/1");
            Assertions.assertEquals(204, deleteResponse.code());
            var getResponse = client.get("/equipes/1");
            Assertions.assertEquals(404, getResponse.code());
        });
    }
}
