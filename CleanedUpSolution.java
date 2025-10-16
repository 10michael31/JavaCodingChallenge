
import java.io.*;
import java.util.*;

/*
This was my original solution I ran out of time for; the only Change i added was that i fixed the add to previous value if entry exists already functionality




What i was working on towards the end of the recording was a serialization approach to attempt to deal with parsing issues; essentially i was going to put the key in the same string and just split them like i did for the entry/value pair; but realizing this would take too much time I was attempting to erase and backtrack when time expired
 */

class DataBaseImplementation {

  public static HashMap db=new HashMap<>();
  public static void main(String[] args) {


    addTodbIncreaseValueifExists("Employee","John",20);
    get("Employee", "John");
    addTodbIncreaseValueifExists("Employee","John",20);
    addTodbIncreaseValueifExists("Contractor","Helen",4);
     get("Contractor", "Helen");
    get("Employee", "John");
    addTodbIncreaseValueifExists("Employee","Mary",20);
    get("Employee", "Mary");
    remove("Employee", "Mary");
    get("Employee", "Mary");
 

    
    
  }




  public static Optional addTodbIncreaseValueifExists(String key, String entry, int value){

    int valueWithPreviousAdded=0;
      if(db.containsKey(key)&&db.get(key).toString().split("/")[0].equals(entry)){

       valueWithPreviousAdded= Integer.parseInt(db.get(key).toString().split("/")[1])+value;
        db.put(key, entry+"/"+valueWithPreviousAdded);
        System.out.println("Added "+valueWithPreviousAdded);
        return Optional.of(valueWithPreviousAdded);
      }
      else{
        db.put(key, entry+"/"+value);
          System.out.println("Added "+value);
        return Optional.of(value);
      }
  }

   public static Optional get(String key, String entry){
      if(db.containsKey(key)&&db.get(key).toString().split("/")[0].equals(entry)){
        System.out.println(key+" : "+entry+" : "+Integer.parseInt(db.get(key).toString().split("/")[1]));
        return Optional.of(Integer.parseInt(db.get(key).toString().split("/")[1]));
      }
      else {
      System.out.println("Target not in database");
    return Optional.empty();
      }
  }

   public static Boolean remove(String key, String entry){
  if(db.containsKey(key)&&db.get(key).toString().split("/")[0].equals(entry)){
     db.remove(key);
     System.out.println(key+"  "+ entry+"  Removed......");
        return true;
      }
      else 
    return false;

  }
}