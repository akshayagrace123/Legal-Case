package legalcase.judge;

public class Hearing {

    private String caseId;
    private String date;

    public Hearing(String caseId,String date){

        this.caseId=caseId;
        this.date=date;
    }

    public void display(){

        System.out.println("Case: "+caseId);
        System.out.println("Hearing Date: "+date);
    }
}
