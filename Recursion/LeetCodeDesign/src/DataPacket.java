import java.util.Arrays;

public class DataPacket {
    Integer[] dataPacket = new Integer[3];

    DataPacket(int source, int destination, int timestamp){
        dataPacket[0] = source;
        dataPacket[1] = destination;
        dataPacket[2] = timestamp;
    }


}
