class MyException extends Exception {
    private String message;   // to store the string message

    public MyException(String message) {
        this.message = message;
    }

    public void printMessage() {
        System.out.println("Exception Message: " + message);
    }
}

public class CustomExceptionDemo {
    public static void main(String[] args) {
        try {
            throw new MyException("This is my custom exception message!");
        }
        catch (MyException e) {
            e.printMessage();
        }
    }
}
