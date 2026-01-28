package lab1exc2;

//Hiji Hajiyeva
//COMP254 Lab1 Exercise 2
//Singly Linked List with swapNodes method
public class SinglyLinkedList<E> {

 // Node class for singly linked list
 static class Node<E> {
     E data;
     Node<E> next;

     Node(E data) { 
         this.data = data; 
     }
 }

 Node<E> head; // First node of the list

 // Add element at the end and return the new node
 public Node<E> addLast(E data) {
     Node<E> newNode = new Node<>(data);
     if (head == null) head = newNode; // empty list
     else {
         Node<E> curr = head;
         while (curr.next != null) curr = curr.next;
         curr.next = newNode;
     }
     return newNode; // return reference for swapNodes test
 }

 // Swap two nodes given their references (not just data)
 public void swapNodes(Node<E> node1, Node<E> node2) {
     if (node1 == node2) return; // no need to swap same node

     Node<E> prev1 = null, prev2 = null, curr = head;

     // Find previous nodes of node1 and node2
     while (curr != null && (prev1 == null || prev2 == null)) {
         if (curr.next == node1) prev1 = curr;
         if (curr.next == node2) prev2 = curr;
         curr = curr.next;
     }

     // Update head if necessary
     if (node1 == head) head = node2;
     else if (node2 == head) head = node1;

     // Update previous nodes to point to the swapped nodes
     if (prev1 != null) prev1.next = node2;
     if (prev2 != null) prev2.next = node1;

     // Swap next pointers
     Node<E> temp = node1.next;
     node1.next = node2.next;
     node2.next = temp;
 }

 // Print all elements of the list
 public void print() {
     Node<E> curr = head;
     while (curr != null) {
         System.out.print(curr.data + " ");
         curr = curr.next;
     }
     System.out.println();
 }

 // Main method to test swapNodes
 public static void main(String[] args) {
     SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
     Node<Integer> n1 = list.addLast(1);
     Node<Integer> n2 = list.addLast(2);
     Node<Integer> n3 = list.addLast(3);

     // Swap first and last nodes
     list.swapNodes(n1, n3);

     // Print updated list
     list.print(); // Expected output: 3 2 1
 }
}