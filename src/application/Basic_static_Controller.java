package application;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

import med.lib.Item;
import med.lib.MedicalAccessory;
import med.lib.Medicine;
import med.lib.Order;


public class Basic_static_Controller //all will be static here and we will be accessed everything from here

{
  // Static streams for reading and writing objects
  public static ObjectInputStream ois;
  public static ObjectOutputStream ous;
  // Static list to store medicines
  public static ArrayList<Medicine> medicines = new ArrayList<>();
  public static ArrayList<MedicalAccessory>accessories=new ArrayList<>();
  public static ArrayList<Order>orders=new ArrayList<>();
  public static ArrayList<Item> searchResults = new ArrayList<>();
  public static ArrayList<Medicine>searchMedicines=new ArrayList<>();
  public static ArrayList<Item> items = new ArrayList<>();
}
  