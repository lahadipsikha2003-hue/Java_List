package com.java.TrainingSession.LinkedList;

public class Mains {
	
	public static void main(String[] args) {
		//TODO Auto-generated method stub
		SinglyLinkedList List = new SinglyLinkedList();
		List.InsertAtEnd(20);
		List.InsertAtEnd(30);
		List.InsertAtEnd(130);
		List.InsertAtEnd(200);
		List.InsertAtEnd(3000);
		List.InsertAtBeginning(10);
		List.DeleteByValue(130);
		List.DisplayList();
	}

}
