package views;

import java.util.Scanner;
import java.util.List;
import models.Person;

public class View {
    private Scanner scanner;
    public View() {
        scanner = new Scanner(System.in);
    }
    public int showMenu() {
        System.out.println("1. Ingresar personas");
        System.out.println("2. Añadir persona");
        System.out.println("3. Mostrar personas");
        System.out.println("4. Seleccionar método de ordenamiento y ordenar");
        System.out.println("5. Buscar persona");
        System.out.println("6. Salir");
        System.out.print("Opción: ");
        String line = scanner.nextLine();
        try {
            return Integer.parseInt(line);
        } catch (Exception e) {
            return -1;
        }
    }
    public Person inputPerson() {
        System.out.print("Nombre: ");
        String name = scanner.nextLine();
        System.out.print("Edad: ");
        int age = 0;
        try {
            age = Integer.parseInt(scanner.nextLine());
        } catch (Exception e) {
            age = 0;
        }
        return new Person(name, age);
    }
    public int selectSortingMethod() {
        System.out.println("1. sortByNameWithBubble (nombre asc)");
        System.out.println("2. sortByNameWithSelectionDes (nombre desc)");
        System.out.println("3. sortByAgeWithInsertion (edad asc)");
        System.out.println("4. sortByNameWithInsertion (nombre asc)");
        System.out.print("Seleccione método: ");
        String line = scanner.nextLine();
        try {
            return Integer.parseInt(line);
        } catch (Exception e) {
            return -1;
        }
    }
    public int selectSearchCriterion() {
        System.out.println("1. Buscar por edad");
        System.out.println("2. Buscar por nombre");
        System.out.print("Seleccione criterio: ");
        String line = scanner.nextLine();
        try {
            return Integer.parseInt(line);
        } catch (Exception e) {
            return -1;
        }
    }
    public void displayPersons(List<Person> persons) {
        if (persons.isEmpty()) {
            System.out.println("Lista vacía");
            return;
        }
        for (Person p : persons) {
            System.out.println(p.toString());
        }
    }
    public void displaySearchResult(Person p) {
        if (p == null) {
            System.out.println("No encontrado");
        } else {
            System.out.println("Encontrado: " + p.toString());
        }
    }
    public int inputAge() {
        System.out.print("Edad a buscar: ");
        String line = scanner.nextLine();
        try {
            return Integer.parseInt(line);
        } catch (Exception e) {
            return -1;
        }
    }
    public String inputName() {
        System.out.print("Nombre a buscar: ");
        return scanner.nextLine();
    }
}