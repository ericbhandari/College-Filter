import java.util.ArrayList;
import java.util.Scanner;

public class DPTester {

  public static void main(String[] args) throws Exception {
    DataProcessor d = new DataProcessor();

    Scanner tester = new Scanner(System.in);
    int testNum = tester.nextInt();

    if (testNum == 0) { //this is not a test case!!!
                        //type 0 to see the results from printData
      d.printData();
    }

    else if (testNum == 1) { //exclusiveLow test
      ArrayList<String> names = d.exclusiveLowTest();
      printList(names);
    }

    else if (testNum == 2) { //costDifference
      System.out.println(d.costDifference());
    }

    else if (testNum == 3) { //findSize
      int uOfMpop = d.findSize("University of Michigan-Ann Arbor");
      int uOfMDpop = d.findSize("University of Maryland-College Park");
      int fakeU = d.findSize("Free University of VA");
      int andrewsU = d.findSize("Andrews University");
      int andrewC = d.findSize("Andrew College");
      int angeloState = d.findSize("Angelo State University");
      int stillNotU = d.findSize("University");
      System.out.println(uOfMpop + " " + uOfMDpop + " " + fakeU + " " + andrewsU + " " + andrewC + " " + angeloState + " " + stillNotU);
    }

    else if (testNum == 4) { //midSize
      ArrayList<String> names = d.midSize();
      printList(names);
    }
    
    System.out.println("end of main");
  }

  //for testing purposes only
  private static void printList(ArrayList<String> l) {
    for (String elem : l) {
      System.out.println(elem);
    }
  }
}