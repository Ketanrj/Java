import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

class FoodRatings {
    Map<String, Integer>  Food_Rating;
    Map<String, PriorityQueue<Food>> Cuisine_FoodPQ;
    Map<String, String> Food_Cuisine;

    public FoodRatings(String[] foods, String[] cuisines, int[] ratings) {
        Food_Rating = new HashMap<>();  // food → rating
        Food_Cuisine = new HashMap<>(); // food → cuisine
        Cuisine_FoodPQ = new HashMap<>(); // cuisine → priority queue of foods

        for (int i = 0; i < foods.length; i++) {
            String food = foods[i];
            String cuisine = cuisines[i];
            int rating = ratings[i];

            Food_Rating.put(food, rating);
            Food_Cuisine.put(food, cuisine);
            Cuisine_FoodPQ
                    .computeIfAbsent(cuisine, k -> new PriorityQueue<>())
                    .add(new Food(rating, food));
        }


    }

    public void changeRating(String food, int newRating) {
        Food_Rating.put(food, newRating);
        String cuisine = Food_Cuisine.get(food);
        Cuisine_FoodPQ.get(cuisine).add(new Food(newRating, food));
    }

    public String highestRated(String cuisine) {
        PriorityQueue<Food> pq = Cuisine_FoodPQ.get(cuisine);

        // Clean up outdated entries
        while (!pq.isEmpty()) {
            Food top = pq.peek();
            // Compare with the latest rating in map
            if (top.FoodRating != Food_Rating.get(top.FoodName)) {
                pq.poll(); // remove outdated
            } else {
                return top.FoodName; // valid highest-rated food
            }
        }
        return null; // should not happen if inputs are valid
    }

}
