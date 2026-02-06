package datastructure;

import model.Task;
import model.Urgent;

public class TaskLinkedList {
	private Node head;
	
	public TaskLinkedList() {
		head= null;
	}
	
	public void add(Task task) {
		Node newNode = new Node(task);
		
		if (head == null) {
			head = newNode;
			return;
		}
		
		Node current = head;
		while(current != null) {
			current.data.display();
			current = current.next;
		}
		
	}
	
	public void displayUrgentTasks() {
		Node current = head;
		while(current != null) {
			if (current.data instanceof Urgent) {
				((Urgent) current.data).handleUrgency();
			}
			current = current.next;
		}
	}
	

}
