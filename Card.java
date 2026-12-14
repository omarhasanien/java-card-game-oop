package edu.zuj.oop.week8.lecture1;

public class Card {
private int number;
private String type;

    public Card() {
    }

    public Card(int number, String tayp) {
        this.number = number;
        this.type = tayp;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
    
    public int getValue(){
      int value=0;
      if(type.equals("D")){
            value=10;}
        
      if(type.equals("K") && number==13){
            value=75;}
        
      if(number==12){
            value=25;}
       
      return value;
    }


    @Override
    public String toString() {
        return "Cards{" + "number=" + number + ", tayp=" + type + '}';
    }
    
}
