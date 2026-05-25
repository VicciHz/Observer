package se.bytebase.listeners;

public class EmailNotificationListener implements EventListener {
  private String email;

  public EmailNotificationListener(String email) {
    this.email = email;
  }

  @Override
  public void update(String eventType, String fileName) {
    System.out.println("E-post till " + email + ": händelse '" + eventType + "' på fil " + fileName);
  }
}
