public class numWaterBottles {
    public static void main(String[] args) {
        System.out.println(numWaterBottles1(9,3));

    }

    public static int numWaterBottles1(int numBottles, int numExchange) {
        int count = numBottles;
        while(numBottles > 0){
            numBottles = numBottles - numExchange;
            count++;
        }
        return count;
    }
}
