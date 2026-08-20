package legalcase.admin;

public class CourtCircularQueue {

    String[] courts;
    int front=0;
    int rear=0;
    int size;
    int capacity;

    public CourtCircularQueue(int capacity){

        this.capacity=capacity;
        courts=new String[capacity];
    }

    public void allocateCourt(String court){

        if(size==capacity){

            System.out.println("Full");
            return;
        }

        courts[rear]=court;
        rear=(rear+1)%capacity;
        size++;
    }

    public void showCourts(){

        for(int i=0;i<size;i++){

            System.out.println(courts[(front+i)%capacity]);
        }
    }
}