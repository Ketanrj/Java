public class Food implements Comparable<Food> {
    public int FoodRating;
    public String FoodName;

    public Food(int FoodRating, String FoodName){
        this.FoodRating = FoodRating;
        this.FoodName = FoodName;
    }

    @Override
    public int compareTo(Food other) {
        //If the ratings are same than compare based on food Name
        if(FoodRating == other.FoodRating){
            return FoodName.compareTo(other.FoodName);
        }

        return -1 * Integer.compare(FoodRating, other.FoodRating);
    }
}
