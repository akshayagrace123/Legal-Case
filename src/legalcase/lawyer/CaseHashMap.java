package legalcase.lawyer;

import java.util.HashMap;

public class CaseHashMap {

    HashMap<String,String> caseMap = new HashMap<>();

    public void addCase(String caseId,String caseName){

        caseMap.put(caseId,caseName);
    }

    public void getCase(String caseId){

        System.out.println(caseMap.get(caseId));
    }

    public void display(){

        System.out.println(caseMap);
    }
}
