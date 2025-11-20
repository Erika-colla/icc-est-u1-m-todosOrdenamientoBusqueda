package controllers;

import models.Person;

public class SortingMethods {
    public static Person[] sortByNameWithBubble(Person[] arr) {
        if (arr == null) return arr;
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j].getName().compareToIgnoreCase(arr[j + 1].getName()) > 0) {
                    Person tmp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = tmp;
                }
            }
        }
        return arr;
    }
    public static Person[] sortByNameWithSelectionDes(Person[] arr) {
        if (arr == null) return arr;
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int idx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j].getName().compareToIgnoreCase(arr[idx].getName()) > 0) {
                    idx = j;
                }
            }
            if (idx != i) {
                Person tmp = arr[i];
                arr[i] = arr[idx];
                arr[idx] = tmp;
            }
        }
        return arr;
    }
    public static Person[] sortByAgeWithInsertion(Person[] arr) {
        if (arr == null) return arr;
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            Person key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j].getAge() > key.getAge()) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
        return arr;
    }
    public static Person[] sortByNameWithInsertion(Person[] arr) {
        if (arr == null) return arr;
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            Person key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j].getName().compareToIgnoreCase(key.getName()) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
        return arr;
    }
}