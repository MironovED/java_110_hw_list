import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class ToDoList {
    private String[] taskList = {
            "Выход из программы",
            "Добавить дело",
            "Показать дела",
            "Удалить дело по номеру",
            "Удалить дело по названию",
            "Удалить по ключевому слову"
    };
    private List<String> toDoList = new ArrayList<>();

    public void toDoList() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Выберите операцию:");
            System.out.println();
            for (int i = 0; i < taskList.length; i++) {
                System.out.println(i + ". " + taskList[i]);
            }
            System.out.print("Ваш выбор: ");
            String input = scanner.nextLine();
            int operation = Integer.parseInt(input);
            System.out.println();
            if (operation == 0) {
                break;
            }

            switch (operation) {
                case 1:
                    addTask(scanner);
                    break;
                case 2:
                    showToDoList();
                    break;
                case 3:
                    removeByIndex(scanner);
                    break;
                case 4:
                    removeByName(scanner);
                    break;
                case 5:
                    removeByKeyword(scanner);
                    break;
            }
        }
    }

    private void showToDoList() {
        System.out.println("Ваш список дел:");
        int i = 1;
        for (String task : toDoList) {
            System.out.println(i + ". " + task);
            i++;
        }
        System.out.println();
    }

    private void addTask(Scanner scanner) {
        System.out.print("Введите название задачи: ");
        String add = scanner.nextLine();
        toDoList.add(add);
        System.out.println("Добавлено!");
        showToDoList();
    }

    private void removeByIndex(Scanner scanner) {
        System.out.print("Введите номер для удаления: ");
        int removeByIndex = Integer.parseInt(scanner.nextLine());
        toDoList.remove(removeByIndex - 1);
        System.out.println("Удалено!");
        showToDoList();
    }

    private void removeByName(Scanner scanner) {
        System.out.print("Введите задачу для удаления: ");
        String removeByName = scanner.nextLine();
        for (String nameTask : toDoList) {
            if (nameTask.contains(removeByName)) {
                toDoList.remove(nameTask);
                System.out.println("Удалено!");
                showToDoList();
                return;
            }
        }
    }

    private void removeByKeyword(Scanner scanner) {
        System.out.print("Введите ключевое слово для удаления: ");
        String removeByKeyword = scanner.nextLine();
        Iterator<String> iterator = toDoList.iterator();
        while (iterator.hasNext()) {
            String item = iterator.next();
            if (item.contains(removeByKeyword)) {
                iterator.remove();
            }
        }
        System.out.println("Удалено!");
        showToDoList();
    }
}

