package controllers;

import models.Person;

public class SearchMethods {
    public static Person binarySearchByAge(Person[] arr, int target) {
        if (arr == null) return null;
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            int age = arr[mid].getAge();
            if (age == target) {
                while (mid - 1 >= 0 && arr[mid - 1].getAge() == target) mid--;
                return arr[mid];
            } else if (age < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return null;
    }
    public static Person binarySearchByName(Person[] arr, String target) {
        if (arr == null) return null;
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            String name = arr[mid].getName();
            int cmp = name.compareToIgnoreCase(target);
            if (cmp == 0) {
                while (mid - 1 >= 0 && arr[mid - 1].getName().equalsIgnoreCase(target)) mid--;
                return arr[mid];
            } else if (cmp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return null;
    }
    public static boolean isSortedByAge(Person[] arr) {
        if (arr == null) return true;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1].getAge() > arr[i].getAge()) return false;
        }
        return true;
    }
    public static boolean isSortedByName(Person[] arr) {
        if (arr == null) return true;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1].getName().compareToIgnoreCase(arr[i].getName()) > 0) return false;
        }
        return true;
    }
}