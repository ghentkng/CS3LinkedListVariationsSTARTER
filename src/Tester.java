public class Tester {
        
    //Provided by Damon Muller
        //Makes up all of the tests for the assignment

        /*
        This test attempts to perform the following operations:
        add "Isaiah" at index 0
        add "Nathan" at index 0
        add "Oakley" at index 2
        add "Sterling" at index 1
        add "Jaden" at index 10 (invalid operation)
        */

        //TODO FUTURE: replace with junit tests. assert should only be used for things that should never happen, not for testing. Testing should be done with junit tests.

        public static void testAddingElems(ParentLL list) {

                System.out.println("\n\n" + "Test " +list.getClass().getName() +" adding elements. "
                + "\n\tTest summary: add Isaiah at 0, add Nathan at 0, add Oakley at 2,"
                + "\n\t|\tadd Sterling at 1, add Jaden at 10 (invalid operation). "
                + "\n\t|\tFinal list should be: Nathan, Sterling, Isaiah, Oakley."
                + "\n\tIf assertions are enabled but none appear, the test passed.");

                list.add(0, "Isaiah"); // add to empty
                list.add(0, "Nathan"); // add to front
                list.add(2, "Oakley"); // add to end
                list.add(1, "Sterling"); // add to middle
        
                //Test .next()s (all lists)
                assert list.head.data.equals("Nathan") : (list.getClass().getName() + " did not properly initialize Nathan to be the first element in adding elements via the add method");
                assert list.head.next.data.equals("Sterling") : (list.getClass().getName() + " did not properly initialize Sterling to be the second element in adding elements via the add method");
                assert list.head.next.next.data.equals("Isaiah") : (list.getClass().getName() + " did not properly initialize Isaiah to be the third element in adding elements via the add method");
                assert list.head.next.next.next.data.equals("Oakley") : (list.getClass().getName() + " did not properly initialize Oakley to be the fourth element in adding elements via the add method");
                
                if(!(list.getClass().getName().contains("C"))){
                        assert list.head.next.next.next.next == null : (list.getClass().getName() + " did not properly initialize Oakley to have null as the next value in adding elements via the add method");
                }

                //Test .prev()s (doubly and cdoubly linked lists only)
                if (list.getClass().getName().contains("DoublyLL")){
            
                        assert list.head.next.prev.data.equals("Nathan") : (list.getClass().getName() + " did not properly initialize Nathan to be the element previous to Sterling in printing elements via the add method");
                        assert list.head.next.next.prev.data.equals("Sterling") : (list.getClass().getName() + " did not properly initialize Sterling to be the element previous to Isaiah in printing elements via the add method");
                        assert list.head.next.next.next.prev.data.equals("Isaiah") : (list.getClass().getName() + " did not properly initialize Isaiah to be the element previous to Oakley in printing elements via the add method");
               
                        if(list.getClass().getName().equals("DoublyLL")){
                            assert list.head.prev == null : (list.getClass().getName() + " did not properly initialize the element previous to Head to be null in printing elements via the add method");
                            
                        }
                        else{
                            assert list.head.prev.data.equals("Oakley") : (list.getClass().getName() + " did not properly initialize the element previous to Head to be Oakley in printing elements via the add method");

                        }
                    }

                //Test length (all lists)
                assert list.length == 4 : (list.getClass().getName() + " is not initialized to the right size in adding elements via the add method");

                //Test invalid add (non circular lists only)
                if(!(list.getClass().getName().contains("C"))){
                    assert testAddingElemsInvalidHelper(list) == true : (list.getClass().getName() + " should have failed when add method attempted to add Jaden at index 10, but it did not fail.");
                }
        
                list.clear();
        }

        //Special test for invalid adds
        public static boolean testAddingElemsInvalidHelper(ParentLL list){
            try{
                list.add(10, "Jaden");// invalid add (IOOB)
                return false;
            } catch (Exception e){
                return true;
            }
        }
/*
        This test attempts to perform the following operations:
        add "Landon" at index 0
        add "Damon" at index 1
        add "Bishop" at index 2
        add "Isaiah" at index 3
        print the LL in order
*/
        public static void testPrintingElems(ParentLL list) {

                System.out.println("\n\n" + "Test " +list.getClass().getName()
                        + " printing elements.");

                //Adding elements to the list
                list.add(0, "Landon");
                list.add(1, "Damon");
                list.add(2, "Bishop");
                list.add(3, "Isaiah");

                System.out.println("\tActual output:");
                System.out.print("\t| ");
                list.printAll();

                System.out.println("\tExpected output:");
                System.out.println("\t| Landon, Damon, Bishop, Isaiah");

                list.clear();
        }

/*
        This test attempts to perform the following operations:
        add "Nathan" at index 0
        add "Oakley" at index 1
        add "Sterling" at index 2
        add "Jaden" at index 3
        print the LL in reverse order
*/
        public static void testReversePrintingElems(ParentLL list) {

                if(list.getClass().getName().contains("SinglyLL")){
                        return;
                }
                
                System.out.println("\n\nTest " + list.getClass().getName()
                        + " reverse printing elements.");

                //Adding elements to the list
                list.add(0, "Nathan");
                list.add(1, "Oakley");
                list.add(2, "Sterling");
                list.add(3, "Jaden");

                System.out.println("\tActual output:");
                System.out.print("\t| ");
                list.revPrintAll();

                System.out.println("\tExpected output:");
                 Class<?> runtimeClass = list.getClass();
                try {
                        runtimeClass.getDeclaredMethod("revPrintAll");
                                        System.out.println("\t| Jaden, Sterling, Oakley, Nathan");
                } catch (NoSuchMethodException e) {
                        System.out.println("\t| " + runtimeClass.getName() + " does not have the ability to access in reverse.");
                }

                list.clear();
               // System.out.println("\n\t*This test utilizes add(). If it failed, the issue could be in 'revprint()' or 'add()'.");

        }
/*
        This test attempts to perform the following operations:
        remove from an empty list (invalid operation)
        add "Landon" at index 0
        remove the element at 0 (Landon)
        add "Damon" at index 0
        add "Bishop" at index 1
        add "Isaiah" at index 2
        add "Nathan" at index 3
        remove the element at 3 (Nathan)
        remove the element at 1 (Bishop)
*/
        public static void testRemovingElems(ParentLL list) {

                System.out.println("\n\n" + "Test " +list.getClass().getName() +" removing elements. "
                + "\n\tTest summary: attempt to remove at 0 (invalid operation), add Landon at 0,"
                + "\n\t|\tremove at 0 (Landon), add Damon at 0, add Bishop at 1, add Isaiah at 2, "
                + "\n\t|\tadd Nathan at 3, remove at 3 (Nathan), remove at 1 (Bishop). "
                + "\n\t|\tFinal list should be: Damon, Isaiah."
                + "\n\tIf assertions are enabled but none appear, the test passed.");
                
                assert testRemovingElemsInvalidHelper1(list) == true : (list.getClass().getName() + " should have failed when remove method attempted to remove an element from an empty list, but it did not fail.");
               
                list.add(0, "Landon");
                list.remove(0); // remove from 1-element list

                assert list.length == 0 : (list.getClass().getName() + " does not properly remove an element when the list size is 1");

                list.add(0, "Damon");
                list.add(1, "Bishop");
                list.add(2, "Isaiah");
                list.add(3, "Nathan");

                list.remove(3); // remove from end
                list.remove(1); // remove from middle

                assert list.length == 2 : (list.getClass().getName() + " did not properly remove two elements from a populated list in remove elements via the remove method and leave the list with a size of two elements");

                assert list.head.next.data.equals("Isaiah") : (list.getClass().getName() + " did not properly set Isaiah to be the element after Damon in remove elements via the remove method");
                
                if(list.getClass().getName().contains("C")){
                        assert list.head.next.next.data.equals("Damon") : (list.getClass().getName() + " did not properly set Damon to be the element previous to Isaiah in remove elements via the remove method after removing Bishop and then removing Nathan");
                        if (list.getClass().getName().contains("DoublyLL")) {
                            assert list.head.prev.data.equals(list.head.next.data) : (list.getClass().getName() + " did not properly set Isaiah to be the element previous to Damon in remove elements via the remove method after removing Bishop and then removing Nathan");
                        }
                }

                if (list.getClass().getName().equals("DoublyLL")) {
                    assert list.head.next.prev.data.equals(list.head.data) : (list.getClass().getName() + " did not properly set Damon to be the element previous to Isaiah in remove elements via the remove method after removing Bishop and then removing Nathan");
                }

                list.clear();
        }

        //Special test for invalid remove on empty list
        public static boolean testRemovingElemsInvalidHelper1(ParentLL list){
            try{
                list.remove(0);// invalid remove
                return false;
            } catch (Exception e){
                return true;
            }
        }

}
