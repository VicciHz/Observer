package se.bytebase.editors;

import se.bytebase.publishers.EventManager;

public class Editor {
  public EventManager events;
  private String currentFile;

  public Editor() {
    this.events = new EventManager("open", "save");
  }

  public void openFile(String path) {
    this.currentFile = path;
    events.notify("open", path);
  }

  public void saveFile() {
    events.notify("save", currentFile);
  }
}
