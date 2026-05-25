package se.bytebase;

import se.bytebase.editors.Editor;
import se.bytebase.listeners.EmailNotificationListener;
import se.bytebase.listeners.LoggingListener;

public class Main {
  public static void main(String[] args) {
    Editor editor = new Editor();

    // Prenumerera på händelser
    editor.events.subscribe("open", new LoggingListener("log.txt"));
    editor.events.subscribe("save", new EmailNotificationListener("victor@bytebase.se"));
    editor.events.subscribe("save", new LoggingListener("log.txt"));

    editor.openFile("rapport.docx");
    editor.saveFile();
  }
}
