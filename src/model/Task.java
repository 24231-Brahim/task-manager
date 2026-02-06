package model;

public abstract class Task {
	protected int id;
	protected String title;
	protected int priority;
	protected boolean completed;
	
	public Task(int id, String title, int priority) {
		this.id = id;
		this.title = title;
		this.priority = priority;
		this.completed = false;
	}

	public int getId() {
		return id;
	}

	public String getTitle() {
		return title;
	}

	public int getPriority() {
		return priority;
	}

	public boolean isCompleted() {
		return completed;
	}

	public void complete() {
		completed = true;
	}
	
	public abstract void display();
	

}
