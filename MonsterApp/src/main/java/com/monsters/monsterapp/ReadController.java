
package com.monsters.monsterapp;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.beans.property.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.ArrayList;

import com.monsters.monsterapp.AppState.*;

import static java.time.Month.OCTOBER;

public class ReadController {

    private Stage readStage;
    private Scene readScene;
    private Parent readRoot;
    boolean pageSwitch = false;
    boolean initalLoad = true;

    public void createPage(ActionEvent event) throws IOException{
        readRoot = FXMLLoader.load(getClass().getResource("/com/monsters/monsterapp/MCreate.fxml"));
        readStage = (Stage)((Node)event.getSource()).getScene().getWindow();
        readScene = new Scene(readRoot);
        readStage.setScene(readScene);
        readStage.show();
        pageSwitch = true;
    }

    @FXML
    private Button pageChangeB, loadB, displayB;

    @FXML
    private TableView<Monster> displayArea;

    @FXML
    private TableColumn<Monster, String> nameCol;

    @FXML
    private TableColumn<Monster, String> hpCol;

    @FXML
    private TableColumn<Monster, String> xpCol;

    @FXML
    private TableColumn<Monster, String> dobCol;

    @FXML
    private TableColumn<Monster, String> weakCol;

    @FXML
    private TableColumn<Monster, String> mTypeCol;


//    //Preset Monsters
    private void getMonsters(){
        if(initalLoad) {
            //First date format (year num,Month.MonthENUM,day num)  Second(year num,month,day num)
            LocalDate mBirthday = LocalDate.of(1971, Month.OCTOBER, 31);
            Monster v1 = new Monster("Count Chocula", 120, 30, "Vampire", mBirthday);
            mBirthday = LocalDate.of(1431, 5, 3);
            Monster v2 = new Monster("Dracula", 100, 50, "Vampire", mBirthday);
            addToList(v1);
            addToList(v2);

            mBirthday = LocalDate.of(1998, Month.JUNE, 6);
            Monster w1 = new Monster("Scott McCall", 30, 40, "Werewolf", mBirthday);
            mBirthday = LocalDate.of(1764, Month.JANUARY, 1);
            Monster w2 = new Monster("Beast of Gevaudan", 50, 100, "Werewolf", mBirthday);
            addToList(w1);
            addToList(w2);

            mBirthday = LocalDate.of(1985, Month.APRIL, 17);
            Monster z1 = new Monster("Hanz Gruber", 20, 15, "Zombie", mBirthday);
            mBirthday = LocalDate.of(2025, Month.NOVEMBER, 25);
            Monster z2 = new Monster("Zom B'Clown", 10, 15, "Zombie", mBirthday);
            addToList(z1);
            addToList(z2);
            initalLoad = false;
        }
    }

    public void addToList(Monster monster){
        if(!AppState.monsterSaves.contains(monster)){
            AppState.monsterSaves.add(monster);
        }
    }


    @FXML
    public void initialize(){
        nameCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getName()));
        mTypeCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getMtype()));
        hpCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getHealth()));
        xpCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getAttackP()));
        dobCol.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getBDay()));
        weakCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getWeak()));
    }

    //PROBLEM HERE? Repeat display on repeat press of display button
    @FXML
    private void displayType(){
        displayArea.getItems().setAll(AppState.monsterSaves);
    }

    @FXML
    private void loadMonsters(){
        getMonsters();
    }
}