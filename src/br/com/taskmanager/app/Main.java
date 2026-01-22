//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import br.com.taskmanager.service.TaskService;

void main() {

    System.out.println("Bem-vindo ao gerenciador de tasks.");
    boolean condicao = true;

    // Instância da classe gerenciadora das ações de task
    TaskService taskService = new TaskService();

    // Loop para criar o menu
    while (condicao) {

        System.out.print("Selecione uma opcao: ");
        System.out.println(String.format("1 - Criar tarefa\n2 - Listar tarefa\n3 - Concluir tarefa\n4 - Remover tarefa\n0 - Sair"));

        // instancia o scanner
        Scanner scanner = new Scanner(System.in);
        String opcao = scanner.nextLine();

        switch (opcao) {
            case "1" -> {
                System.out.print("Informe um resumo da descrição da tarefa: ");
                String description =  scanner.nextLine();
                taskService.addTask(description);
            }
            case "2" -> taskService.listTasks();
            case "3", "4" -> {
                System.out.println("Digite o ID da task: ");
                int id = Integer.parseInt(scanner.nextLine());

                if (opcao.equals("3")) {
                    taskService.completeTask(id);
                } else {
                    taskService.removeTask(id);
                }
            }
            case "0" -> condicao = false;
            default -> System.out.println("Opção invalida");
        }

    }

}
