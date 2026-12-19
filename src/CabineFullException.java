public class CabineFullException extends Exception {
    private final int cabinNumber;

    public CabineFullException(int cabinNumber) {
        this.cabinNumber = cabinNumber;
    }

    @Override
    public String getMessage() {
        return "Каюта №" + cabinNumber + "переполнена";
    }
}
