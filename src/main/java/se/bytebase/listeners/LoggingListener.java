package se.bytebase.listeners;

public class LoggingListener implements EventListener {
  private String logFile;

  public LoggingListener(String logFile) {
    this.logFile = logFile;
  }

  @Override
  public void update(String eventType, String fileName) {
    System.out.println("Logg [" + logFile + "]: " + eventType + " - " + fileName);
  }
}
