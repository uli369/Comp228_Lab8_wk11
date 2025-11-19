package com.ua.week11;

public class DriverClass {
    public static void main(String[] args) {
        InventoryMgmt manager = new InventoryMgmt();

        Runnable addTask = () -> {
            for (int i = 0; i < 5; i++) {
                manager.addStock("P01", 10);
                System.out.println(Thread.currentThread().getName() + " added 10 units");
            }
        };

        Runnable removeTask = () -> {
            for (int i = 0; i < 5; i++) {
                boolean success = manager.removeStock("P01", 5);
                if (success) {
                    System.out.println(Thread.currentThread().getName() + " removed 5 units");
                } else {
                    System.out.println(Thread.currentThread().getName() + " could not remove stock");
                }
            }
        };

        Runnable checkTask = () -> {
            for (int i = 0; i < 5; i++) {
                int current = manager.getStock("P01");
                System.out.println(Thread.currentThread().getName() + " checked stock: " + current);
            }
        };

        new Thread(addTask, "Add-Thread").start();
        new Thread(removeTask, "Remove-Thread").start();
        new Thread(checkTask, "Check-Thread").start();
    }
}
