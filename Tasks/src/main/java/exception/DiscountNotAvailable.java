package exception;

class DiscountNotAvailable extends Throwable {
    public DiscountNotAvailable(String m){
        super(m);
    }
}
