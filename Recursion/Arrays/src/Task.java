public class Task implements Comparable<Task> {
    int priority;
    int taskId;

    public Task(int priority, int taskId){
        this.priority = priority;
        this.taskId = taskId;
    }

    @Override
    public int compareTo(Task other) {
        if(this.priority == other.priority){
            return Integer.compare(other.taskId, taskId);
        }
        return Integer.compare(this.priority, other.priority);
    }

}
