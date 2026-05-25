package se.bytebase.listeners;

public interface EventListener {
  void update(String eventType, String fileName);
}
