package exception;

class HotelUnavailable extends RuntimeException {
    public HotelUnavailable(String message) {
        super(message);
    }

}
