package com.example.tasktrackingapp.anotherSingleton;

public class Singletone2 {
    private static Singletone2 instance;
    private Singletone2() {}
    public static Singletone2 getInstance() {
        if (instance == null) {
            instance = new Singletone2();
        }
        return instance;
    }
}
