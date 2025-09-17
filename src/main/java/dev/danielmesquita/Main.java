package dev.danielmesquita;

import dev.danielmesquita.models.MyArray;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
  public static void main(String[] args) {
    System.out.println("Testing MyArray implementation:\n");
    MyArray arr = new MyArray(2);
    arr.push("A");
    arr.push("B");
    arr.push("C"); // triggers resize
    System.out.println("After pushing A, B, C:");
    for (int i = 0; i < 3; i++) {
      System.out.println("Index " + i + ": " + arr.get(i));
    }
    arr.delete(1);
    System.out.println("\nAfter deleting index 1 (B):");
    for (int i = 0; i < 2; i++) {
      System.out.println("Index " + i + ": " + arr.get(i));
    }
    Object popped = arr.pop();
    System.out.println("\nAfter popping: " + popped);
    System.out.println("Remaining element at index 0: " + arr.get(0));
  }
}
