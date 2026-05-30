package se.bytebase.editors;

import se.bytebase.listeners.EmailNotificationListener;
import se.bytebase.listeners.LoggingListener;

public class Editor {
  private LoggingListener logger;
  private EmailNotificationListener emailNotifier;
  private String currentFile;

  public Editor() {
    this.logger = new LoggingListener("log.txt");
    this.emailNotifier = new EmailNotificationListener("admin@bytebase.se");
  }

  public void openFile(String path) {
    this.currentFile = path;
    logger.update("open", path);
    emailNotifier.update("open", path);
  }

  public void saveFile() {
    logger.update("save", currentFile);
    emailNotifier.update("save", currentFile);
  }
}
