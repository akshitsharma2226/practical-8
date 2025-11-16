class CheckArgumentException extends Exception {
    public CheckArgumentException(String message) {
        super(message);
    }
}

public class CheckArgumentExceptionDemo {
    public static void main(String[] args) {
        try {
            if (args.length < 5) {
                throw new CheckArgumentException("Error: Please enter at least 5 integer arguments!");
            }

            int sum = 0;

            for (int i = 0; i < 5; i++) {
                int num = Integer.parseInt(args[i]);
                sum += num;
            }

            System.out.println("Sum of the 5 numbers = " + sum);
        }
        catch (CheckArgumentException e) {
            System.out.println(e.getMessage());
        }
        catch (NumberFormatException e) {
            System.out.println("Error: Please enter only integer values!");
        }
    }
}
