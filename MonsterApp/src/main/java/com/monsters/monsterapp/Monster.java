package com.monsters.monsterapp;

import java.lang.Override;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;

public class Monster {

    //Fields
    protected String name = "Monster";
    protected int hp;
    protected int xp;
    protected String mType = "Horror Character";
    protected LocalDate bDay;


    //Constructors
    public Monster(String name, int hp, int xp,String mType,LocalDate day) {
        this.hp = hp;
        this.xp = xp;
        this.mType = mType;
        this.name = name;
        this.bDay = day;
    }

    //Get Weakness
    public String getWeak(){
        String curWeak ="";
        if(mType.equalsIgnoreCase("vampire")){
            curWeak += Weakness.SUN.getDescription();
            curWeak += ", "+ Weakness.DECAP.getDescription();
            curWeak += ", "+ Weakness.HOLY.getDescription();

        }else if(mType.equalsIgnoreCase("werewolf")){
            curWeak += Weakness.FIRE.getDescription();
            curWeak += ", " + Weakness.DECAP.getDescription();
            curWeak += ", " + Weakness.DEFEN.getDescription();
        }else if(mType.equalsIgnoreCase("zombie")){
            curWeak = "";
            curWeak += Weakness.FIRE.getDescription();
            curWeak += ", " + Weakness.ROT.getDescription();
        }
        return curWeak;
    }

    //More Getters
    public String getName() {
        return this.name;
    }

    public int getHp() {
        return this.hp;
    }

    public int getXp() {
        return this.xp;
    }

    public String getMtype(){return this.mType;}

    public String getHealth(){return String.valueOf(hp);}

    public String getAttackP(){return String.valueOf(xp);}

    //Converts Monster Birthday to MEDIUM FormatStyle to display in table
    public String getBDay(){
        DateTimeFormatter dtf = DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM);
        return dtf.format(this.bDay);
        }

    @Override
    public String toString(){
        return mType+ " {" + name + ", Health: " + hp + ", Attack Points: " + xp + "}";
    }
}