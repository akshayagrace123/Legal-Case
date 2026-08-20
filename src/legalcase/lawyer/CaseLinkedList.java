package legalcase.lawyer;

import java.util.LinkedList;

public class CaseLinkedList {

    LinkedList<String> history = new LinkedList<>();

    public void addHistory(String event){

        history.add(event);
    }

    public void showHistory(){

        for(String h:history)
        System.out.println(h);
    }
}