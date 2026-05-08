package com.java.TrainingSession.LinkedList;

// Creating A Singly Linked List Operations

public class SinglyLinkedList {

    private Node Head; // Head node pointer

    // Function To Insert New Node At Beginning
    public void InsertAtBeginning(int Data) {
        Node NewNode = new Node(Data); // Create new node
        NewNode.next = Head; // Link new node with old head
        Head = NewNode; // Move head to new node
    }

    // Function To Insert New Node At End
    public void InsertAtEnd(int Data) {
        Node NewNode = new Node(Data);

        // Check if list is empty
        if (Head == null) {
            Head = NewNode;
            return;
        }

        // Traverse to last node
        Node DummyNode = Head;

        while (DummyNode.next != null) {
            DummyNode = DummyNode.next;
        }

        // Insert at end
        DummyNode.next = NewNode;
    }

    // Function To Display Linked List
    public void DisplayList() {

        if (Head == null) {
            System.out.println("Linked List Empty");
            return;
        }

        Node DummyNode = Head;

        while (DummyNode != null) {
            System.out.print(DummyNode.data + " ---> ");
            DummyNode = DummyNode.next;
        }

        System.out.println("NULL");
    }

    // Function To Search Value
    public boolean Search(int Data) {

        if (Head == null) {
            System.out.println("Linked List Empty");
            return false;
        }

        Node DummyNode = Head;

        while (DummyNode != null) {

            if (DummyNode.data == Data) {
                return true;
            }

            DummyNode = DummyNode.next;
        }

        return false;
    }

    // Function To Insert Node At Any Position
    public void InsertAtPosition(int Data, int Position) {

        if (Position < 1) {
            System.out.println("Position Must Be Greater Than Or Equal To 1");
            return;
        }

        Node NewNode = new Node(Data);

        // Insert at first position
        if (Position == 1) {
            NewNode.next = Head;
            Head = NewNode;
            return;
        }

        Node DummyNode = Head;

        for (int i = 1; i < Position - 1 && DummyNode != null; ++i) {
            DummyNode = DummyNode.next;
        }

        if (DummyNode == null) {
            System.out.println("Position Out Of Range");
            return;
        }

        NewNode.next = DummyNode.next;
        DummyNode.next = NewNode;
    }

    // Function To Delete Node By Position
    public void DeleteAtPosition(int Position) {

        if (Head == null) {
            System.out.println("Linked List Empty");
            return;
        }

        if (Position < 1) {
            System.out.println("Position Must Be Greater Than Or Equal To 1");
            return;
        }

        // Delete first node
        if (Position == 1) {
            Head = Head.next;
            return;
        }

        Node DummyNode = Head;

        for (int i = 1; i < Position - 1 && DummyNode != null; ++i) {
            DummyNode = DummyNode.next;
        }

        if (DummyNode == null || DummyNode.next == null) {
            System.out.println("Position Out Of Range");
            return;
        }

        DummyNode.next = DummyNode.next.next;
    }

    // Function To Delete Node By Value
    public void DeleteByValue(int val) {

        if (Head == null) {
            System.out.println("Linked List Empty");
            return;
        }

        // Delete first node
        if (Head.data == val) {
            Head = Head.next;
            return;
        }

        Node DummyNode = Head;

        while (DummyNode.next != null && DummyNode.next.data != val) {
            DummyNode = DummyNode.next;
        }

        if (DummyNode.next == null) {
            System.out.println("Value Not Found");
            return;
        }

        DummyNode.next = DummyNode.next.next;
    }
}