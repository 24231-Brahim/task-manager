package model;

public class WorkTask extends Task implements Urgent{

	public WorkTask(int id, String title, int priority) {
		super(id, title, priority);
		// TODO Auto-generated constructor stub
	}

	 @Override
	    public void display() {
	        System.out.println("[Work] " + title +
	                " | Priority: " + priority +
	                " | Completed: " + completed);
	    }

	    @Override
	    public void handleUrgency() {
	        System.out.println("Urgent processing for task: " + title);
	    }

}
