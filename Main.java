
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Process> processes = new ArrayList<>();

        System.out.println("===== CPU TASK SCHEDULER =====");

        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Number of processes must be positive.");
            sc.close();
            return;
        }

        // Taking process details
        for (int i = 1; i <= n; i++) {

            System.out.println("\nEnter details for P" + i);

            System.out.print("Burst Time: ");
            int bt = sc.nextInt();

            System.out.print("Arrival Time: ");
            int at = sc.nextInt();

            System.out.print("Priority: ");
            int priority = sc.nextInt();

            if (bt <= 0 || at < 0 || priority <= 0) {
                System.out.println("Invalid input!");
                sc.close();
                return;
            }

            processes.add(new Process(i, bt, at, priority));
        }

        // Scheduling menu
        System.out.println("\n===== SELECT SCHEDULING ALGORITHM =====");
        System.out.println("1. FCFS Scheduling");
        System.out.println("2. Round Robin Scheduling");
        System.out.println("3. Priority Scheduling");

        System.out.print("\nEnter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                Scheduler.FCFS(processes);
                break;

            case 2:
                System.out.print("Enter Time Quantum: ");
                int quantum = sc.nextInt();

                Scheduler.RoundRobin(processes, quantum);
                break;

            case 3:
                Scheduler.PriorityScheduling(processes);
                break;

            default:
                System.out.println("Invalid choice!");
        }

        sc.close();
    }
}
