package br.com.taskmanager.service;

import br.com.taskmanager.model.Task;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class TaskService {

    // Atributo do tipo lista para armazenar cada tarefa criada
    List<Task> tasks = new ArrayList<>();

    // Atributo estatico do ID, é incrementado cada vez que uma tarefa nova é criada
    private static int nextId = 1;

    // Metodo para adicionar tarefas
    public void addTask(String description) {

        // Cria uma task nova
        tasks.add(new Task(nextId, description, false));

        // Incrementa o id para a proxima tarefa
        nextId++;

        // Obtem o objeto para chamar o metodo
        Task task = tasks.getLast(); // Obtem o ultimo objeto da lista

        System.out.println("Adding task: ID " + task.getId());

    }

    // Lista todas as tasks, exibindoa-s
    public void listTasks () {

        if (tasks.isEmpty()) {
            System.out.println("Nenhuma task cadastrada ainda.");
            return;
        }

        for (Task task : tasks) {
            System.out.println(task.toString());
        }
    }

    // Metodo para completar task
    public void completeTask(int id) {
        // Task task = tasks.get(id);

        for (Task task : tasks) {
            if (task.getId() == id) {
                // Verifica se a task ja está concluida
                if (task.getCompleted()) {
                    System.out.println("Task already completed, is not necessary make again.");
                } else {
                    task.setCompleted(true);
                    System.out.println("Completed task with ID " + id);
                }
                return;
            }
        }
    }

    // Metodo para remover task
    public void removeTask(int id) {
        // Cria uma lista iterator para remover durante a iteração com segurança
        Iterator<Task> iterator = tasks.iterator();

        // Obtem o indice do objeto com o determinado id do parametro
        while (iterator.hasNext())  {
            Task task = iterator.next();

            if (task.getId() == id) {
                iterator.remove();
                System.out.println("Removed task with ID " + id);
                return;
            }
        }

        System.out.println("Task with ID " + id + " not found.");
    }

}
