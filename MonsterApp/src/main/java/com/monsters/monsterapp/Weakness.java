package com.monsters.monsterapp;

public enum Weakness {

    FIRE("Fire"),
    SUN("Sunlight"),
    HOLY("Holy Water"),
    SILVER("Silver"),
    ROT("Rot"),
    DECAP("Decapitation"),
    DEFEN("Defenestration");



    private final String text;

    Weakness(String text){
        this.text = text;
    }

    //Returns text from Weakness.
    public String getDescription(){
        return text;
    }

}
