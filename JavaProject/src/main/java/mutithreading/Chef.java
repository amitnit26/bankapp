package mutithreading;

class Chef extends Thread {
    private String task;

    public Chef(String task) {
        this.task = task;
    }

    @Override
    public void run() {
        System.out.println(task + " started by " + Thread.currentThread().getName());
        try {
            Thread.sleep(2000); // simulate time taken to do task
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(task + " finished by " + Thread.currentThread().getName());
    }
}


