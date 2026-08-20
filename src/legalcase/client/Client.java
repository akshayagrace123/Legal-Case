package legalcase.client;

public class Client {

    private String clientId;
    private String name;

    public Client(String clientId,String name){
        this.clientId=clientId;
        this.name=name;
    }

    public void display(){
        System.out.println("Client ID: "+clientId);
        System.out.println("Name: "+name);
    }
}