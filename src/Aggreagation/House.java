package Aggreagation;

public class House {
Room r;
    House(){
         r=new Room();
    }
    void display(){
        System.out.println("Room Name:"+r.roomName);
    }
}
class Room{
    String roomName="niru";
}
