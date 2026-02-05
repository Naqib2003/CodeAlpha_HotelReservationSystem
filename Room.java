import java.io.Serializable;
abstract class Room implements Serializable {
  int roomNum;
  double pricePerNight;
  boolean isAvailable;
  String category;

  public Room(int roomNumber , double price , String categor){
    roomNum = roomNumber;
    pricePerNight = price;
    category = categor;
    isAvailable = true;
  }

  public void setAvailable(boolean available){
    isAvailable = available;
  }

  public boolean isAvailable(){
    return isAvailable;
  }

  public int getRoomNumber(){
    return roomNum;
  }

  public abstract String getRoomDetails();
}


class StandardRoom extends Room { //parent -> child

  public StandardRoom(int roomNumber){
    super(roomNumber, 50.0, "Standard");
  }

  @Override
  public String getRoomDetails(){
    return "Room " + roomNum + " [Standard] - $" + pricePerNight + "/night";
  }

}

class DeluxeRoom extends Room{
  boolean hasSeaView;

  public DeluxeRoom(int roomNumber ,  boolean hasSeaView){
    super(roomNumber, 120.0, "Deluxe");
    this.hasSeaView = hasSeaView;
  }

  @Override
  public String getRoomDetails(){
    String view = hasSeaView ? " (Sea View)" : "";
    return "Room " + roomNum + " [Deluxe]" + view + " -$" + pricePerNight + "/night";
  }
}