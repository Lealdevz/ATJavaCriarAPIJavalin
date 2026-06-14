package org.example;

import io.javalin.Javalin;
import org.example.controllers.EquipeController;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        EquipeController equipeController = new EquipeController();

        Javalin app = Javalin.create(config -> {
            equipeController.config(config);
        }).start(7000);
    }
}
