package multithreading;
class Chef extends Thread {

    public void run() {

        for (int i = 1; i <= 5; i++) {

            System.out.println("Chef is preparing Order " + i);

            try {
                Thread.sleep(1000);   
            }
            catch (InterruptedException e) {
                System.out.println(e);
            }
        }

        System.out.println("Chef finished all orders.");
    }
}

public class Restaurant {

    public static void main(String[] args) {

        Chef chef = new Chef();
        chef.start();
        for (int i = 1; i <= 5; i++) {

            System.out.println("Waiter is serving Customer " + i);

            try {
                Thread.sleep(1000);
            }
            catch (InterruptedException e) {
                System.out.println(e);
            }
        }

        System.out.println("Restaurant work completed.");
        
    }
}