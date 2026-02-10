//class Theatres {
//    int movies;
//    String movieName;
//
//    public Theatres(int movies, String movieName) {
//        this.movies = movies;
//        this.movieName = movieName;
//    }
//
//    @Override
//    public boolean equals(Object obj) {
//        if (this == obj) return true;
//        if (obj == null || getClass() != obj.getClass()) return false;
//
//        Theatres other = (Theatres) obj;
//
//        return this.movies == other.movies &&
//                this.movieName.equals(other.movieName);
//
//    }
//
//
//    public static void main(String[] args) {
//        Theatres t1 = new Theatres(150, "shal");
//        Theatres t2 = new Theatres(150, "shal");
//        System.out.println(t1 == t2);
//        System.out.println(t1.equals(t2));
//    }
//
//}


class Book{

    String title;

    Book(String title) {
        this.title = title;
    }

    @Override
    public boolean equals(Object obj){

        Book b = (Book) obj;
        return this.title.equals(b.title);
    }

    public static void main(String[] args) {
        Book b1 = new Book("Java");
        Book b2 = new Book("Java");

        System.out.println(b1.equals(b2));
    }
}