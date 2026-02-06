package model;

public class PersonalTask extends Task{

	public PersonalTask(int id, String title, int priority) {
		super(id, title, priority);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void display() {
		// TODO Auto-generated method stub
		System.out.println("[Personal] " + title +
                " | Priority: " + priority +
                " | Completed: " + completed);
	}

}
