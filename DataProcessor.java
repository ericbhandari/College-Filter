import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.net.URL;
import java.util.Scanner;
import java.util.ArrayList;

class DataProcessor {
  private double[][] data; // average values for data for all regions
  // class constants
  private final static int MID_ATLANTIC = 0;
  private final static int MIDWEST = 1;
  private final static int NEW_ENGLAND = 2;
  private final static int SOUTH = 3;
  private final static int WEST = 4;
  

public DataProcessor() throws Exception {
    data = new double [5][4];
    
    int numMidAtlantic=0;
    int numMidWest=0;
    int numNewEngland=0;
    int numSouth=0;
    int numWest=0;
    
    
    Scanner in = openData();
    while (in.hasNextLine()){
        String line = in.nextLine();
        Scanner lineScanner = new Scanner (line).useDelimiter(",");
        while (lineScanner.hasNext()){
            lineScanner.next();
            String region = lineScanner.next();
            String acceptRate = lineScanner.next();
            if (acceptRate.equals("NULL"))         
                acceptRate="0";
            String SATAvg = lineScanner.next();
            if (SATAvg.equals("NULL"))
                SATAvg="0";
            String costAvg = lineScanner.next();
            if (costAvg.equals("NULL"))         
                costAvg="0";
            String underGrads = lineScanner.next();
            if (underGrads.equals("NULL"))
                underGrads="0";
            
            switch (region) {
                case "Mid Atlantic":
                    data[MID_ATLANTIC][0] += Double.parseDouble(acceptRate);
                    data[MID_ATLANTIC][1] += Double.parseDouble(SATAvg);
                    data[MID_ATLANTIC][2] += Double.parseDouble(costAvg);
                    data[MID_ATLANTIC][3] += Double.parseDouble(underGrads);
                    numMidAtlantic++;
                    break;
                
                case "Midwest":
                    data[MIDWEST][0] += Double.parseDouble(acceptRate);
                    data[MIDWEST][1] += Double.parseDouble(SATAvg);
                    data[MIDWEST][2] += Double.parseDouble(costAvg);
                    data[MIDWEST][3] += Double.parseDouble(underGrads);
                    numMidWest++;
                    break;
                
                case "New England":
                    data[NEW_ENGLAND][0] += Double.parseDouble(acceptRate);
                    data[NEW_ENGLAND][1] += Double.parseDouble(SATAvg);
                    data[NEW_ENGLAND][2] += Double.parseDouble(costAvg);
                    data[NEW_ENGLAND][3] += Double.parseDouble(underGrads);
                    numNewEngland++;
                    break;

                case "South":
                    data[SOUTH][0] += Double.parseDouble(acceptRate);
                    data[SOUTH][1] += Double.parseDouble(SATAvg);
                    data[SOUTH][2] += Double.parseDouble(costAvg);
                    data[SOUTH][3] += Double.parseDouble(underGrads);
                    numSouth++;
                    break;

                case "West":
                    data[WEST][0] += Double.parseDouble(acceptRate);
                    data[WEST][1] += Double.parseDouble(SATAvg);
                    data[WEST][2] += Double.parseDouble(costAvg);
                    data[WEST][3] += Double.parseDouble(underGrads);
                    numWest++;
                    break;
            }
        }
                
    }
        data[0][0] /= numMidAtlantic;
        data[0][1] /= 182;
        data[0][2] /= numMidAtlantic;
        data[0][3] /= numMidAtlantic;
        
        data[1][0] /= numMidWest;
        data[1][1] /= 277;
        data[1][2] /= numMidWest;
        data[1][3] /= numMidWest;
        
        data[2][0] /= numNewEngland;
        data[2][1] /= 73;
        data[2][2] /= numNewEngland;
        data[2][3] /= numNewEngland;
        
        data[3][0] /= numSouth;
        data[3][1] /= 327;
        data[3][2] /= numSouth;
        data[3][3] /= numSouth;
        
        data[4][0] /= numWest;
        data[4][1] /= 90;
        data[4][2] /= numWest;
        data[4][3] /= numWest;
}
  

  public void printData() {
    String[] regions = {"Mid Atlantic", "Midwest", "New England", "South", "West"};
    
    System.out.printf("%-20s %-20s %-20s %-20s %-20s%n", 
                      "Region", "Accept Rate", "SAT Avg", "Avg Cost", "Undergrad Population");

    for (int i = 0; i < regions.length; i++) {
        System.out.printf("%-20s %-20.2f %-20.2f %-20.2f %-20d%n", 
                          regions[i], data[i][0], data[i][1], data[i][2], (int)data[i][3]);
    }
}
  // returns arrayList of String names of any school with SAT average score and acceptance rates below region average
  public ArrayList<String> exclusiveLowTest() throws Exception {
    ArrayList<String> badCollege = new ArrayList<String>();
    Scanner in = openData();
    
    while (in.hasNextLine()){
        String line = in.nextLine();
        Scanner lineScanner = new Scanner (line);
        lineScanner.useDelimiter(",");
        
        String name = lineScanner.next();
        String region =lineScanner.next();
        double acceptRate = lineScanner.nextDouble();
        String SATAvg = lineScanner.next();
        
        int SAT;
        
        if (SATAvg.equals("NULL"))
                SAT=-1;
                
        else{
            SAT=Integer.parseInt(SATAvg);
        }
        
        int regionIndex=-1;
        switch (region){
            case "Mid Atlantic":
                regionIndex =MID_ATLANTIC;
                break;
              
            case "Midwest":
                regionIndex=MIDWEST;
                break;
               
            case "New England":
                regionIndex=NEW_ENGLAND;
                break;
            
            case "South":
                regionIndex=SOUTH;
                break;
               
            case "West":
                regionIndex=WEST;
                break;
               
        }
        if (regionIndex!=-1 && SAT !=-1 && SAT < data[regionIndex][1] && acceptRate < data[regionIndex][0]){
            badCollege.add(name);
        }
        
    }
    

    return badCollege;
}

    // helper to open college_data.txt from several likely locations so the program
    // continues to work if the data file is moved relative to the working dir
    private Scanner openData() throws Exception {
        // 1) try classpath resource (works if bundled in jar or resources folder)
        InputStream is = DataProcessor.class.getResourceAsStream("/college_data.txt");
        if (is != null) return new Scanner(is);

        // 2) try current working directory
        Path p = Paths.get(System.getProperty("user.dir")).resolve("college_data.txt");
        if (Files.exists(p)) return new Scanner(p.toFile());

        // 3) try directory where the class/jar is located
        URL loc = DataProcessor.class.getProtectionDomain().getCodeSource().getLocation();
        Path locPath = Paths.get(loc.toURI());
        Path dir = Files.isDirectory(locPath) ? locPath : locPath.getParent();
        p = dir.resolve("college_data.txt");
        if (Files.exists(p)) return new Scanner(p.toFile());

        throw new FileNotFoundException("college_data.txt not found. Searched classpath, "
                + System.getProperty("user.dir") + ", and " + dir.toString());
    }
  // returns String describing difference between regional max and min averge cost of attendance 
  public String costDifference() {
    double maxCost=Double.MIN_VALUE;
    double minCost=Double.MAX_VALUE;
    
    String highestRegion="";
    String lowestRegion="";
    String regionName="";
    
    for (int i=0;i<data.length;i++){
        if (i==0){
            regionName="Mid Atlantic";
        }
        else if (i==1){
            regionName="Midewst";
        }
        else if (i==2){
            regionName="New England";
        }
        else if (i==3){
            regionName="South";
        }
        else{
            regionName="West";
        }

        if(data[i][2]>maxCost){
            maxCost= data[i][2];
            highestRegion=regionName;
        }
        
        if(data[i][2]<minCost){
            minCost= data[i][2];
            lowestRegion=regionName;
        }
    }
    double difference = maxCost-minCost;
    return lowestRegion+" had the lowest average cost and " + highestRegion+ " had the highest average cost. The difference was $" +difference;
  }

  //returns an int representing the number of undergraduates attend the school with the name passed into the method
  //returns -1 if no school in database has a name matching the argument
  public int findSize(String name) throws Exception {
    File f = new File("college_data.txt");
    Scanner in = new Scanner(f).useDelimiter(",");
    
    while (in.hasNextLine()){
        String line = in.nextLine();
        Scanner lineScan = new Scanner(line);
        lineScan.useDelimiter(",");
        String college = lineScan.next();
        
        if (college.equals(name)){
            lineScan.next();
            lineScan.next();
            lineScan.next();
            lineScan.next();
            String enrollment = lineScan.next();
            lineScan.close();
            if (enrollment.equals("NULL")){
                in.close();
                return -1;
            }
            in.close();
            return Integer.parseInt(enrollment);
        }
        lineScan.close();
    }
    in.close();
    return -1;
  }
  // returns arrayList of String names of Mid Atlantic schools that have more undergraduates than UVA and less than Virginia Tech
  public ArrayList<String> midSize() throws Exception {
    ArrayList<String> between = new ArrayList<>();
    int uva = findSize("University of Virginia-Main Campus");
    int vt = findSize("Virginia Polytechnic Institute and State University");
    
    if (uva==-1||vt==-1)
        return between;
    
    File f = new File("college_data.txt");
    Scanner in = new Scanner(f);
    
    
    while (in.hasNextLine()){
        String line = in.nextLine();
        Scanner lineScan = new Scanner(line);
        lineScan.useDelimiter(",");
        
        String college = lineScan.next();
        String region= lineScan.next();
        lineScan.next();
        lineScan.next();
        lineScan.next();
        String enrollment = lineScan.next();
        
        if (!enrollment.equals("NULL") && region.equals("Mid Atlantic")){
            if (Integer.parseInt(enrollment)>uva && Integer.parseInt(enrollment)<vt) {
            between.add(college);
            }
        }   
            
    }
  in.close();
  return between;
  }

public void printToFile() throws Exception {
      PrintWriter p = new PrintWriter("Test");
      p.printf("%-20%s-20%s-20%s-20%s\n", "Region", "Accept Rt", "SAT Avg", "AVG Cost", "UG Pop");
      String[] regions = {"Mid Atlantic", "Midwest", "New England", "South", "West"};
      
      for (int i=0; i<data.length;i++){
          p.printf("%-20s", data[i]);
          p.printf("%-20.3f", data[i][0]);
          p.printf("%-20.2f", data[i][1]);
          p.printf("%-20.2f", "$" + String.format("%.2f", data[i][2]));
          p.printf("%-20f\n", data[i][3]);
      }
        }
 
}

    // helper to open college_data.txt from several likely locations so the program
    // continues to work if the data file is moved relative to the working dir
    private Scanner openData() throws Exception {
        // 1) try classpath resource (works if bundled in jar or resources folder)
        InputStream is = DataProcessor.class.getResourceAsStream("/college_data.txt");
        if (is != null) return new Scanner(is);

        // 2) try current working directory
        Path p = Paths.get(System.getProperty("user.dir")).resolve("college_data.txt");
        if (Files.exists(p)) return new Scanner(p.toFile());

        // 3) try directory where the class/jar is located
        URL loc = DataProcessor.class.getProtectionDomain().getCodeSource().getLocation();
        Path locPath = Paths.get(loc.toURI());
        Path dir = Files.isDirectory(locPath) ? locPath : locPath.getParent();
        p = dir.resolve("college_data.txt");
        if (Files.exists(p)) return new Scanner(p.toFile());

        throw new FileNotFoundException("college_data.txt not found. Searched classpath, "
                + System.getProperty("user.dir") + ", and " + dir.toString());
    }