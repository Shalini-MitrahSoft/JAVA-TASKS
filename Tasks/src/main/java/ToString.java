class Theatre{
    int movies = 3;
    double price = 2;

    @Override
    public String toString(){
        return movies + "\n" +price;
    }
}



public class ToString {
    public static void main(String[] args){
        Theatre t = new Theatre();

//        System.out.println(t.movies);
//        System.out.println(t.price);
        System.out.println(t);
    }
}
