package exception;

class OrderNotAvailable extends RuntimeException {
    public OrderNotAvailable(String msg) {
        super(msg);

    }
}
