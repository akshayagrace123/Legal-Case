package legalcase.admin;

import java.util.LinkedList;
import java.util.Queue;

public class CaseQueue {

    Queue<String> queue = new LinkedList<>();

    public void addCase(String caseId){

        queue.add(caseId);
    }

    public void processCase(){

        System.out.println("Processing: "+queue.poll());
    }

    public void showQueue(){

        System.out.println(queue);
    }
}