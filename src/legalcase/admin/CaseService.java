package legalcase.admin;

public class CaseService {

    public void createCase(String id,String type){

        System.out.println("Case Created: "+id+" "+type);
    }

    public void closeCase(String id){

        System.out.println("Case Closed: "+id);
    }
}
