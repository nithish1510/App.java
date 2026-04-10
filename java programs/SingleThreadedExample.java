public class SingleThreadedExample {

public static void main(String[] args) {

System.out.println("Task 1 started");

// simulate some work

try {

Thread.sleep(2000);

} catch (InterruptedException e) {

Thread.currentThread().interrupt();

}

System.out.println("Task 1 completed");

System.out.println("Task 2 started");

// simulate some work

// simulate some work

try {

Thread.sleep(2000);

} catch (InterruptedException e) {

Thread.currentThread().interrupt();

}

System.out.println("Task 2 completed");

}

}