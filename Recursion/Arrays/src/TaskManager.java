import java.util.*;

//{userId, TaskId, Priority};
public class TaskManager {
    //TaskId, UserId
    Map<Integer, Integer> taskUserMap;
    //Queue Priority, TaskId
    PriorityQueue<Task> taskPriorityQueue;
    //Task Priority
    Map<Integer, Integer> taskPriorityMap;


    public TaskManager(List<List<Integer>> tasks) {
        taskUserMap = new HashMap<>();
        taskPriorityMap = new HashMap<>();
        taskPriorityQueue = new PriorityQueue<>();

        for (List<Integer> task : tasks) {
            add(task.get(0), task.get(1), task.get(2));
        }
    }

    public void add(int userId, int taskId, int priority) {
        taskPriorityQueue.offer(new Task(priority, taskId));
        taskPriorityMap.put(taskId, priority);
        taskUserMap.put(taskId, userId);
    }

    public void edit(int taskId, int newPriority) {
        taskPriorityQueue.offer(new Task(taskId, newPriority));
        taskPriorityMap.put(taskId, newPriority);
    }

    public void rmv(int taskId) {
        taskPriorityMap.put(taskId, -1);
    }

    public int execTop() {
        while (!taskPriorityQueue.isEmpty()) {
            Task task = taskPriorityQueue.poll();
            int currPriority = taskPriorityMap.getOrDefault(task.taskId, -1);

            if(task.priority == currPriority){
                taskPriorityMap.put(task.taskId, -1);
                return taskUserMap.get(task.taskId);
            }

        }
        return -1; // no valid tasks
    }

}
