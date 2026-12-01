
import java.util.*;

class Scheduler {

    // =====================================
    // 1. FCFS (First Come First Serve)
    // =====================================

    static void FCFS(ArrayList<Process> processes) {

        ArrayList<Process> list = new ArrayList<>(processes);

        list.sort(Comparator.comparingInt(p -> p.arrivalTime));

        int currentTime = 0;
        int totalWaiting = 0;
        int totalTurnaround = 0;

        System.out.println("\n===== FCFS Scheduling =====");
        System.out.println("Process\tWaiting Time\tTurnaround Time");

        for (Process p : list) {

            if (currentTime < p.arrivalTime) {
                currentTime = p.arrivalTime;
            }

            int waitingTime = currentTime - p.arrivalTime;

            currentTime += p.burstTime;

            int turnaroundTime = currentTime - p.arrivalTime;

            totalWaiting += waitingTime;
            totalTurnaround += turnaroundTime;

            System.out.println("P" + p.pid + "\t"
                    + waitingTime + "\t\t" + turnaroundTime);
        }

        System.out.println("Average Waiting Time: "
                + (double) totalWaiting / list.size());

        System.out.println("Average Turnaround Time: "
                + (double) totalTurnaround / list.size());
    }


    // =====================================
    // 2. ROUND ROBIN SCHEDULING
    // =====================================

    static void RoundRobin(ArrayList<Process> processes, int quantum) {

        if (quantum <= 0) {
            System.out.println("Time quantum must be positive.");
            return;
        }

        ArrayList<Process> list = new ArrayList<>(processes);

        list.sort(Comparator.comparingInt(p -> p.arrivalTime));

        int n = list.size();

        int remaining[] = new int[n];
        int completion[] = new int[n];

        for (int i = 0; i < n; i++) {
            remaining[i] = list.get(i).burstTime;
        }

        Queue<Integer> readyQueue = new LinkedList<>();

        int currentTime = 0;
        int completed = 0;
        int nextProcess = 0;

        while (completed < n) {

            // Add all processes that have arrived
            while (nextProcess < n &&
                   list.get(nextProcess).arrivalTime <= currentTime) {

                readyQueue.add(nextProcess);
                nextProcess++;
            }

            // If queue is empty, move time forward
            if (readyQueue.isEmpty()) {
                currentTime = list.get(nextProcess).arrivalTime;
                continue;
            }

            int index = readyQueue.poll();

            int executionTime = Math.min(quantum, remaining[index]);

            currentTime += executionTime;

            remaining[index] -= executionTime;

            // Add newly arrived processes
            while (nextProcess < n &&
                   list.get(nextProcess).arrivalTime <= currentTime) {

                readyQueue.add(nextProcess);
                nextProcess++;
            }

            if (remaining[index] > 0) {

                readyQueue.add(index);

            } else {

                completion[index] = currentTime;
                completed++;
            }
        }

        int totalWaiting = 0;
        int totalTurnaround = 0;

        System.out.println("\n===== Round Robin Scheduling =====");
        System.out.println("Process\tWaiting Time\tTurnaround Time");

        for (int i = 0; i < n; i++) {

            Process p = list.get(i);

            int turnaround = completion[i] - p.arrivalTime;
            int waiting = turnaround - p.burstTime;

            totalWaiting += waiting;
            totalTurnaround += turnaround;

            System.out.println("P" + p.pid + "\t"
                    + waiting + "\t\t" + turnaround);
        }

        System.out.println("Average Waiting Time: "
                + (double) totalWaiting / n);

        System.out.println("Average Turnaround Time: "
                + (double) totalTurnaround / n);
    }


    // =====================================
    // 3. PRIORITY SCHEDULING
    // Non-preemptive
    // Smaller number = Higher priority
    // =====================================

    static void PriorityScheduling(ArrayList<Process> processes) {

        int n = processes.size();

        boolean done[] = new boolean[n];

        int currentTime = 0;
        int completed = 0;

        int totalWaiting = 0;
        int totalTurnaround = 0;

        System.out.println("\n===== Priority Scheduling =====");
        System.out.println("Process\tWaiting Time\tTurnaround Time");

        while (completed < n) {

            int index = -1;

            // Find highest-priority arrived process
            for (int i = 0; i < n; i++) {

                Process p = processes.get(i);

                if (!done[i] && p.arrivalTime <= currentTime) {

                    if (index == -1 ||
                        p.priority < processes.get(index).priority ||
                        (p.priority == processes.get(index).priority &&
                         p.arrivalTime < processes.get(index).arrivalTime)) {

                        index = i;
                    }
                }
            }

            // If no process has arrived
            if (index == -1) {
                currentTime++;
                continue;
            }

            Process p = processes.get(index);

            int waitingTime = currentTime - p.arrivalTime;

            currentTime += p.burstTime;

            int turnaroundTime = currentTime - p.arrivalTime;

            totalWaiting += waitingTime;
            totalTurnaround += turnaroundTime;

            done[index] = true;
            completed++;

            System.out.println("P" + p.pid + "\t"
                    + waitingTime + "\t\t" + turnaroundTime);
        }

        System.out.println("Average Waiting Time: "
                + (double) totalWaiting / n);

        System.out.println("Average Turnaround Time: "
                + (double) totalTurnaround / n);
    }
}
