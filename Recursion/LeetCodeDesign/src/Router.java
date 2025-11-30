import javax.xml.crypto.Data;
import java.util.*;

public class Router {
     ArrayDeque<String> queue;
     HashMap<String, DataPacket> map;
     HashMap<Integer, ArrayList<Integer>> des_time;
     int limit = Integer.MIN_VALUE;

    public Router(int memoryLimit) {
        limit = memoryLimit;
        queue = new ArrayDeque<>();
        map = new HashMap<>();
        des_time = new HashMap<>();
    }

    public boolean addPacket(int source, int destination, int timestamp) {
        String key = source +"#" + destination + "#" + timestamp;
        if (!map.isEmpty() && map.containsKey(key)){
            return false;
        }
        map.put(key, new DataPacket(source, destination, timestamp));
        if(map.size() > limit){
            forwardPacket();
            queue.addFirst(key);
            des_time.computeIfAbsent(destination, k-> new ArrayList<>()).add(timestamp);
        }
        return true;
    }

    public int[] forwardPacket() {
        if (queue.isEmpty()){
            return new int[]{};
        }
        String key = queue.removeLast();
        DataPacket pkt = map.get(key);
        int des  = pkt.dataPacket[1];
        int[] packet = new int[]{pkt.dataPacket[0], pkt.dataPacket[1], pkt.dataPacket[2]};
        des_time.remove(des);
        map.remove(key);
        return packet;
    }

    public int getCount(int destination, int startTime, int endTime) {
        List<Integer> list = des_time.get(destination);
        System.out.println(list);
        int count = 0;
        int start = 0;
        int end = list.size() - 1;
        while (start <= end){
            int mid = (start + end) / 2;
            int midElement = list.get(mid);
            if(midElement > startTime && midElement < endTime){
                count++;
            }
            if (midElement < startTime){
                start = mid + 1;
            }else {
                end = mid - 1;
            }
        }
        return count;
    }
}

/**
 * Your Router object will be instantiated and called as such:
 * Router obj = new Router(memoryLimit);
 * boolean param_1 = obj.addPacket(source,destination,timestamp);
 * int[] param_2 = obj.forwardPacket();
 * int param_3 = obj.getCount(destination,startTime,endTime);
 */