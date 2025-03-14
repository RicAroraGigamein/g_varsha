import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HashMapMovieRecommendation {

    // {userId->{movieId->rating}}
    private Map<Integer,Map<Integer,Integer>> userRatings;

    // {movieId->list of ratings}
    private Map<Integer, List<Integer>> movieRating;

    public HashMapMovieRecommendation(){
        this.userRatings=new HashMap<>();
        this.movieRating= new HashMap<>();
    }

    public void addRating(int userId, int movieId, int rating){
        if (rating<1 || rating >5) {
            System.out.println("invalid rating");
            return;
        }
        userRatings.putIfAbsent(userId, new HashMap<>());
        userRatings.get(userId).put(movieId,rating);

        movieRating.putIfAbsent(movieId,new ArrayList<>());

        movieRating.get(movieId).remove((Integer) rating);
        movieRating.get(movieId).add(rating);

    }
    public void displayRatings(){
        System.out.println("User Ratings");
        for(Map.Entry<Integer,Map<Integer,Integer>> entry:userRatings.entrySet()){
            System.out.println("User"+entry.getKey()+"->"+entry.getValue());
        }
        System.out.println("Movies Ratings");
        for(Map.Entry<Integer,List<Integer>> entry:movieRating.entrySet()){
            System.out.println("Movie"+entry.getKey()+"->"+entry.getValue());
        }

    }

    public static void main(String[] args) {
        HashMapMovieRecommendation system=new HashMapMovieRecommendation();
        system.addRating(101, 1, 5);
        system.addRating(101, 2, 4);
        system.addRating(102, 1, 4);
        system.addRating(103, 2, 3);
        system.displayRatings();

        
    }
}
