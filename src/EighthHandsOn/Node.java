package EighthHandsOn;

public class Node {
    Node next;

    @Override
    protected void finalize() throws Throwable {
        System.out.println("Node object distroyed");
    }

    static void main(String[] args) {
        Node node01 = new Node();
        Node node02 = new Node();
        Node node03 = new Node();
        Node node04 = new Node();

        node01.next = node02;
        node02.next = node03;
        node03.next = node04;
        node04.next = null;

//      System.out.println("---------------");
        node01 = null;
        node02 = null;
        node03 = null;

        System.gc();
    }
}
