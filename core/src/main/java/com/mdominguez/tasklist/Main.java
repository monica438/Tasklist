package com.mdominguez.tasklist;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class Main extends ApplicationAdapter {
    private Stage stage;
    private Skin skin;
    private FitViewport viewport;

    private TextField textField;
    private Table taskContainer;
    private ScrollPane scrollPane;
    private int taskCount = 0;

    @Override
    public void create() {
        viewport = new FitViewport(800, 480);
        stage = new Stage(viewport);
        skin = new Skin(Gdx.files.internal("uiskin.json"));

        Gdx.input.setInputProcessor(stage);

        // Layout
        Table root = new Table();
        root.setFillParent(true);
        root.pad(20);
        stage.addActor(root);

        // Títol
        Label title = new Label("Task List", skin, "default");
        root.add(title).padBottom(15).row();

        // TextField (on entrem l'input) i botó d'afegir
        textField = new TextField("", skin);
        textField.setMessageText("Escriu una tasca...");

        TextButton addButton = new TextButton("Afegir", skin);
        addButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                addTask();
            }
        });

        Table inputRow = new Table();
        inputRow.add(textField).width(550).padRight(10);
        inputRow.add(addButton).width(150);
        root.add(inputRow).padBottom(20).row();

        // Contenidor de tasques
        taskContainer = new Table();
        taskContainer.top().left();
        taskContainer.pad(10);

        // Permetem scroll vertical si hi ha massa tasques per veure-les totes
        scrollPane = new ScrollPane(taskContainer, skin);
        scrollPane.setFadeScrollBars(false);
        scrollPane.setScrollingDisabled(true, false);

        root.add(scrollPane).expand().fill();
    }

    private void addTask() {
        String text = textField.getText().trim();
        if (text.isEmpty()) return;

        taskCount++;

        // Cada tasca en una nova línia amb un número
        Label taskLabel = new Label(taskCount + ". " + text, skin);
        taskLabel.setWrap(true);

        taskContainer.add(taskLabel)
            .left()
            .padBottom(8)
            .width(740)
            .row();

        textField.setText("");
        stage.setKeyboardFocus(textField);

        // Es fa scroll cap avall en afegir tasca per veure la nova tasca afegida
        scrollPane.layout();
        scrollPane.setScrollPercentY(1f);
    }

    @Override
    public void render() {
        Gdx.gl.glClearColor(0.15f, 0.15f, 0.15f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        stage.act(Gdx.graphics.getDeltaTime());
        stage.draw();
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    @Override
    public void dispose() {
        stage.dispose();
        skin.dispose();
    }
}
