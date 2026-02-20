package mutithreading;

public class Kitchen {
    public static void main(String[] args) {
        // Create chefs (threads) for different tasks
        Chef chef1 = new Chef("Cutting Vegetables");
        Chef chef2 = new Chef("Cooking Curry");
        Chef chef3 = new Chef("Serving Food");

        // Start the threads
        chef1.start();
        chef2.start();
        chef3.start();

        System.out.println("Main thread is free to do billing!");
    }
}