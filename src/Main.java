public class Main {
    public static void main(String[] args) {

        //1. Look at the ParentLL class. You will not write anything in this class, but you will be using it as a parent class for the other four classes.
        //2. Complete the methods in the other 4 LL classes.
        //3. Check your code, either with your own tests or the provided Tester class (thanks, Damon!)
        //      If you choose to use the Test class, ensure that you have assertions enabled.
        //      Debug instead of running your code

        SinglyLL sll = new SinglyLL();
        // Tester.testPrintingElems(sll);
        // Tester.testAddingElems(sll);
        // Tester.testRemovingElems(sll);
        // Tester.testReversePrintingElems(sll);

        DoublyLL dll = new DoublyLL();
        // Tester.testPrintingElems(dll);
        // Tester.testReversePrintingElems(dll);
        // Tester.testAddingElems(dll);
        // Tester.testRemovingElems(dll);

        CSinglyLL csll = new CSinglyLL();
        // Tester.testPrintingElems(csll);
        // Tester.testAddingElems(csll);
        // Tester.testRemovingElems(csll);
        // Tester.testReversePrintingElems(csll);

        CDoublyLL cdll = new CDoublyLL();
        // Tester.testPrintingElems(cdll);
        // Tester.testAddingElems(cdll);
        // Tester.testRemovingElems(cdll);
        // Tester.testReversePrintingElems(cdll);

    }
}