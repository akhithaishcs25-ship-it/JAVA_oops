
import java.util.Scanner;
import java.util.InputMismatchException;

class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String msg) {
        super(msg);
    }
}

class Reservation {
    boolean[] seats = new boolean[6];

    void reserve(int seatNo) throws SeatAlreadyBookedException {
        if (seatNo < 1 || seatNo > 5) {
            throw new IllegalArgumentException("Invalid seat number! Choose 1 to 5.");
        }
        if (seats[seatNo]) {
            throw new SeatAlreadyBookedException("Seat " + seatNo + " is already booked!");
        }
        seats[seatNo] = true;
        System.out.println("Seat " + seatNo + " booked successfully.");
    }
}

public class code05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();

        for (int i = 1; i <= 4; i++) {
            try {
                System.out.print("Enter seat number (1-5): ");
                int seatNo = sc.nextInt();
                r.reserve(seatNo);

            } catch (SeatAlreadyBookedException e) {
                System.out.println("Error: " + e.getMessage());

            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());

            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a number only!");
                sc.next();

            } finally {
                System.out.println("Transaction completed.\n");
            }
        }
        sc.close();
    }
}
