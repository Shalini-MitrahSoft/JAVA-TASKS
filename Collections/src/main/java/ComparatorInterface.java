import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;


class Movies{
    private String name;
    private int year;
    private int ratings;

    public Movies(String name, int year, int ratings ){
        this.name = name;
        this.year = year;
        this.ratings = ratings;
    }

    public String getName() {
        return name;
    }
    public int getYear() {
        return year;
    }
    public int getRatings() {
        return ratings;
    }


}
class Rating implements Comparator<Movies>{
    public int compare(Movies m1, Movies m2){
        return Double.compare(m2.getRatings(), m1.getRatings());

    }
}




public class ComparatorInterface {
    public static void main(String[] args){
        List<Movies> r= new ArrayList<>();
        r.add(new Movies("Dhool" , 2000,8));
        r.add(new Movies("Three" , 2015, 9));

        Collections.sort(r, new Rating());
        for(Movies m1: r){
            System.out.println(m1.getRatings() + " " + m1.getName() + " " + m1.getYear());

        }

    }
}
