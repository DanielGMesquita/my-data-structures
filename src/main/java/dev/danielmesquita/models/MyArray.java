package dev.danielmesquita.models;

public class MyArray {
  private int length;
  private Object[] elements;

  public MyArray(int length) {
    this.length = 0;
    this.elements = new Object[length];
  }

  public void push(Object element) {
    if (this.length == this.elements.length) {
      resize();
    }
    this.elements[this.length] = element;
    this.length++;
  }

  private void resize() {
    Object[] newElements = new Object[this.elements.length * 2];
    for (int i = 0; i < this.elements.length; i++) {
      newElements[i] = this.elements[i];
    }
    this.elements = newElements;
  }

  public Object pop() {
    if (this.length == 0) {
      return null;
    }
    Object element = this.elements[this.length - 1];
    this.elements[this.length - 1] = null;
    this.length--;
    return element;
  }

  public void delete(int index) {
    if (index < 0 || index >= this.length) {
      return;
    }
    for (int i = index; i < this.length -1; i++) {
      this.elements[i] = this.elements[i + 1];
    }
    this.elements[this.length - 1] = null;
    this.length--;
  }

  public Object get(int index) {
    if (index < 0 || index >= this.length) {
      return null;
    }
    return this.elements[index];
  }
}
