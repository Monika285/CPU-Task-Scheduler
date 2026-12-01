
class Process {

    int pid;
    int burstTime;
    int arrivalTime;
    int priority;

    Process(int pid, int burstTime, int arrivalTime, int priority) {

        this.pid = pid;
        this.burstTime = burstTime;
        this.arrivalTime = arrivalTime;
        this.priority = priority;
    }
}
