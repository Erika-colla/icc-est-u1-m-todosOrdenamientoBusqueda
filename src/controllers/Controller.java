package controllers;

import java.util.ArrayList;
import java.util.List;
import models.Person;
import views.View;

public class Controller {
    private View view;
    private List<Person> persons;
    public Controller(View view) {
        this.view = view;
        this.persons = new ArrayList<>();
    }
    public void start() {
        while (true) {
            int option = view.showMenu();
            if (option == 1) {
                inputPersons();
            } else if (option == 2) {
                addPerson();
            } else if (option == 3) {
                view.displayPersons(persons);
            } else if (option == 4) {
                int method = view.selectSortingMethod();
                sortPersons(method);
            } else if (option == 5) {
                searchPerson();
            } else if (option == 6) {
                break;
            } else {
                System.out.println("Opción inválida");
            }
        }
    }
    public void inputPersons() {
        persons.clear();
        System.out.print("Cantidad de personas: ");
        String line = System.console() != null ? System.console().readLine() : null;
        int n = 0;
        try {
            if (line == null) {
                java.util.Scanner sc = new java.util.Scanner(System.in);
                n = Integer.parseInt(sc.nextLine());
            } else {
                n = Integer.parseInt(line);
            }
        } catch (Exception e) {
            n = 0;
        }
        for (int i = 0; i < n; i++) {
            Person p = view.inputPerson();
            persons.add(p);
        }
    }
    public void addPerson() {
        Person p = view.inputPerson();
        persons.add(p);
    }
    public void sortPersons(int method) {
        Person[] arr = persons.toArray(new Person[0]);
        switch (method) {
            case 1:
                arr = SortingMethods.sortByNameWithBubble(arr);
                break;
            case 2:
                arr = SortingMethods.sortByNameWithSelectionDes(arr);
                break;
            case 3:
                arr = SortingMethods.sortByAgeWithInsertion(arr);
                break;
            case 4:
                arr = SortingMethods.sortByNameWithInsertion(arr);
                break;
            default:
                System.out.println("Método inválido");
                return;
        }
        persons.clear();
        for (Person p : arr) persons.add(p);
        System.out.println("Ordenamiento realizado");
    }
    public void searchPerson() {
        int criterion = view.selectSearchCriterion();
        if (criterion == 1) {
            int age = view.inputAge();
            Person[] arr = persons.toArray(new Person[0]);
            if (!SearchMethods.isSortedByAge(arr)) {
                arr = SortingMethods.sortByAgeWithInsertion(arr);
                persons.clear();
                for (Person p : arr) persons.add(p);
            }
            Person res = SearchMethods.binarySearchByAge(arr, age);
            view.displaySearchResult(res);
        } else if (criterion == 2) {
            String name = view.inputName();
            Person[] arr = persons.toArray(new Person[0]);
            if (!SearchMethods.isSortedByName(arr)) {
                arr = SortingMethods.sortByNameWithInsertion(arr);
                persons.clear();
                for (Person p : arr) persons.add(p);
            }
            Person res = SearchMethods.binarySearchByName(arr, name);
            view.displaySearchResult(res);
        } else {
            System.out.println("Criterio inválido");
        }
    }
}