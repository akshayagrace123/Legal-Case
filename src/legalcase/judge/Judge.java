package legalcase.judge;

public class Judge {

    private String judgeId;
    private String name;

    public Judge(String judgeId,String name){

        this.judgeId=judgeId;
        this.name=name;
    }

    public void display(){

        System.out.println("Judge ID: "+judgeId);
        System.out.println("Judge Name: "+name);
    }
}