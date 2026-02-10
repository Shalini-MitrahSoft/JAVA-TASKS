import java.util.ArrayList;
import java.util.Collections;

class Movie implements Comparable<Movie>{
    private String name;
    private int rating;


    public Movie(String name, int rating){
       this.name = name;
       this.rating = rating;
   }
   public int compareTo(Movie m){
       return this.rating - m.rating;
   }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }
}

public class Interface {
    public static void main(String[] args){
        ArrayList<Movie> l = new ArrayList<>();
        l.add(new Movie("Three Movie" , 9));
        l.add(new Movie("With Love" , 8));
        Collections.sort(l);
        for(Movie m :l){
            System.out.println(m.getName() + " " + m.getRating());

        }


    }
}
