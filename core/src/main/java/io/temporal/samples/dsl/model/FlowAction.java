package io.temporal.samples.dsl.model;

public class FlowAction {
  private String name;
  private String type;
  private String compensateBy;
  private int retries;
  private int startToCloseSec;
  private int next;
  private String condition;

  public FlowAction() {}

  public FlowAction(
      String name, String type, String compensateBy, int retries, int startToCloseSec, int next) {
    this.name = name;
    this.type = type;
    this.compensateBy = compensateBy;
    this.retries = retries;
    this.startToCloseSec = startToCloseSec;
    this.next = next;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getType() {
    return type;
  }

  public void setType(String type) {
    this.type = type;
  }

  public String getCompensateBy() {
    return compensateBy;
  }

  public void setCompensateBy(String compensateBy) {
    this.compensateBy = compensateBy;
  }

  public int getRetries() {
    return retries;
  }

  public void setRetries(int retries) {
    this.retries = retries;
  }

  public int getStartToCloseSec() {
    return startToCloseSec;
  }

  public void setStartToCloseSec(int startToCloseSec) {
    this.startToCloseSec = startToCloseSec;
  }

  public int getNext() {
    return next;
  }

  public void setNext(int next) {
    this.next = next;
  }

  public String getCondition() {
    return condition;
  }

  public void setCondition(String condition) {
    this.condition = condition;
  }
}
