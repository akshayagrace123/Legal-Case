package legalcase.lawyer;

public class Lawyer {

    private String lawyerId;
    private String name;

    public Lawyer(String lawyerId,String name){
        this.lawyerId=lawyerId;
        this.name=name;
    }

    public void display(){
        System.out.println("Lawyer ID: "+lawyerId);
        System.out.println("Lawyer Name: "+name);
    }
}