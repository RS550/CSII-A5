package com.monsters.monsterapp;


import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.util.converter.LocalDateStringConverter;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.Date;

public class CreateController {
    public ArrayList<Monster> newMonsters = new ArrayList<>();

    private Stage createStage;
    private Scene createScene;
    private Parent createRoot;
    public int hpSliderValue = 0;
    public int xpSliderValue = 0;
    public String dateValue="";

    public void readPage(ActionEvent event) throws IOException {
        createRoot = FXMLLoader.load(getClass().getResource("/com/monsters/monsterapp/MRead.fxml"));
        createStage = (Stage)((Node)event.getSource()).getScene().getWindow();
        createScene = new Scene(createRoot);
        createStage.setScene(createScene);
        createStage.show();
    }

    public void getDate(ActionEvent event){
        LocalDate curDate = datePicked.getValue();
        dateValue = curDate.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM));
    }

    @FXML
    private Button createB, backB, saveB;

    @FXML
    private RadioButton vampRB, wolfRB, zombieRB;

    @FXML
    private ToggleGroup monsterGroup;

    @FXML
    private TextField nameBox;

    @FXML
    private Slider hpSlider;

    @FXML
    private Slider xpSlider;

    @FXML
    private DatePicker datePicked;

    @FXML
    public void initialize(){
        //Monster Type Toggles
        monsterGroup = new ToggleGroup();
        vampRB.setToggleGroup(monsterGroup);
        wolfRB.setToggleGroup(monsterGroup);
        zombieRB.setToggleGroup(monsterGroup);
        monsterGroup.selectToggle(vampRB);

        //Sliders Waits for change on slider, stores value
        hpSlider.valueProperty().addListener(new ChangeListener<Number>() {
            @Override
            public void changed(ObservableValue<? extends Number> observableValue, Number number, Number t1) {
                hpSliderValue = (int)hpSlider.getValue();
            }
        });

        xpSlider.valueProperty().addListener(new ChangeListener<Number>() {
            @Override
            public void changed(ObservableValue<? extends Number> observableValue, Number number, Number t1) {
                xpSliderValue = (int)xpSlider.getValue();
            }
        });
    }

    @FXML
    private void saveMonsters(){
        boolean skip = AppState.monsterSaves.containsAll(newMonsters);
        if(!skip){
            for (Monster newMonster : newMonsters) {
                if (!AppState.monsterSaves.contains(newMonster)) {
                    AppState.monsterSaves.add(newMonster);
                }
            }
        }
    }

    @FXML
    private void createMonster(){
        String name = nameBox.getText();
        int hp = hpSliderValue;
        int xp = xpSliderValue;

        if(vampRB.isSelected()){
            Monster vampire = new Monster(name, hp, xp, "Vampire",datePicked.getValue());
            newMonsters.add(vampire);
        }

        else if(wolfRB.isSelected()){
            Monster werewolf = new Monster(name, hp,xp,"Werewolf",datePicked.getValue());
            newMonsters.add(werewolf);
        }

        else if(zombieRB.isSelected()){
            Monster zombie = new Monster(name, hp, xp,"Zombie",datePicked.getValue());
            newMonsters.add(zombie);
        }

        System.out.println(newMonsters.getLast().getBDay());
    }

}

