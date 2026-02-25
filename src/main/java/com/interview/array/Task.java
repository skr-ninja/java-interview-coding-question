package com.interview.array;

import java.util.PriorityQueue;

public class Task implements Comparable<Task> {
    String taskName;
    int priority;

    public Task(String taskName, int priority) {
        this.taskName = taskName;
        this.priority = priority;

    }

    @Override
    public int compareTo(Task task) {
        return Integer.compare(priority, task.priority);
    }

    @Override
    public String toString() {
        return "Task{" +
                "taskName='" + taskName + '\'' +
                ", priority=" + priority +
                '}';
    }

    public static void main(String[] args) {

        Task task = new Task("Send Mail", 2);
        Task task1 = new Task("Deploy Code", 1);
        Task task2 = new Task("Writing Report", 3);
        Task task3 = new Task("BackupDb", 4);

        PriorityQueue<Task> priorityQueue = new PriorityQueue<>();
        priorityQueue.add(task);
        priorityQueue.add(task1);
        priorityQueue.add(task2);
        priorityQueue.add(task3);

        for (Task t : priorityQueue) {
            System.out.println("Executing task: " + t);
        }
    }
}
