package legalcase.judge;

import java.util.PriorityQueue;

class Case {

    String caseId;
    String priority;
    int priorityValue;

    Case(String caseId, String priority) {

        this.caseId = caseId;
        this.priority = priority;

        if(priority.equalsIgnoreCase("High"))
            priorityValue = 1;
        else if(priority.equalsIgnoreCase("Medium"))
            priorityValue = 2;
        else
            priorityValue = 3;
    }
}

public class CasePriorityQueue {

    PriorityQueue<Case> pq = new PriorityQueue<>(
        (a,b) -> a.priorityValue - b.priorityValue
    );

    public void addCase(String id, String priority){

        pq.add(new Case(id, priority));
    }

    public void showNextCase(){

        if(pq.isEmpty()){
            System.out.println("No priority cases available.");
            return;
        }

        Case c = pq.poll();
        System.out.println("Next Case: " + c.caseId + " | Priority: " + c.priority);
    }
}