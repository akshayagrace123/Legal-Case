package legalcase.lawyer;

import java.util.ArrayList;

public class CaseRegistration {

    ArrayList<String> cases = new ArrayList<>();

    public void registerCase(String id,String name){

        String c = id + " - " + name;
        cases.add(c);

        System.out.println("Case Registered: "+c);
    }

    public void showCases(){

        for(String c:cases)
        System.out.println(c);
    }
}