package se.bytebase;

import se.bytebase.editors.Editor;

// TODO: Editor is tightly coupled to LoggingListener and EmailNotificationListener.
// Create an EventManager that handles subscribe/unsubscribe/notify.
// Editor should only publish events, not know which listeners exist.
// Subscriptions should happen in Main instead.
// BONUS: Create your own EventListener implementation and subscribe it.
public class Main {
  public static void main(String[] args) {
    Editor editor = new Editor();
    editor.openFile("rapport.docx");
    editor.saveFile();
  }
}
