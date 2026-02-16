//Basic Linked List example from lecture

				//node class
public class node {
	int value;
	node next;

	node (int v) {
		value = v;
		next = null;
	}
}

				//List class
public class list {
	node head;
	
	public list () {
		head = null;
	}

	public void insertFront (node n) {	//using node parameter
		n.next = head;
		head = n;
	}

	public void insertFront (int value) {	//using value parameter
		node n = new node(value);
		n.next = head;
		head = n;
	}

	public void displayList() {		//ex: from powerpoint
		node temp = head;
		while (temp != null) {
			System.out.println(temp.value);
			temp = temp.next;
		}
	}
}

				//main class or testing class
public class mytest {
	public static void main(String[] args) {
		
		node n1 = new node(100);
		node n2 = new node(200);
	
		list myList = new list();
		myList.insertFront(n1);
		myList.insertFront(n2);
		myList.insertFront(300);
		myList.displayList();
	}
}
/*displays as
300
200
100*/
