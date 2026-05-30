package se.bytebase;

import se.bytebase.editors.Editor;

// Goal: Refactor to use the Observer pattern
public class Main {
  public static void main(String[] args) {
    Editor editor = new Editor();
    editor.openFile("rapport.docx");
    editor.saveFile();
  }
}
