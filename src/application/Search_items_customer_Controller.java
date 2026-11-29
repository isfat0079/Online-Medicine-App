package application;

import java.util.ArrayList;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import med.lib.Item;
import med.lib.MedicalAccessory;
import med.lib.Medicine;

 
public class Search_items_customer_Controller
 {
	@FXML
    TextField nameTf;
    @FXML
    TextField manufacturerTf;
    @FXML
    TextArea viewItemsTa;
    
    public void findItems(ActionEvent event)
    {  
        String name = nameTf.getText().toLowerCase().trim();  
        String manufacturer = manufacturerTf.getText().toLowerCase().trim();  
        StringBuilder searchResults = new StringBuilder("                       *** Search Results ***\n\n");  
      
        ArrayList<Item> items = Main.mp.findItems(name,manufacturer);  
      
        if (items.isEmpty()) 
        {  
            searchResults.append("No matching items found.\n");  
        } 
        else 
        {  
            for (Item item : items) 
            {  
                searchResults.append("• Item: ").append(item.getName()).append("\n") ; 
                searchResults.append("  - Manufacturer: ").append(item.getManufacturer()).append("\n") ; 
                searchResults.append("  - Id: ").append(item.getId()).append("\n") ; 
                searchResults.append("  - Unit Price: $").append(String.format("%.2f", item.getUnitPrice())).append("\n") ; 
                searchResults.append("  - Quantity: ").append(item.getQuantity()).append("\n");  

                if (item instanceof Medicine) 
                {  
                    Medicine medicine = (Medicine) item;  
                    searchResults.append("  - Expiration Date: ").append(medicine.getExpirationDate()).append("\n")  
                                 .append("  - Dose: ").append(medicine.getDose()).append(" mg\n")  
                                 .append("  - Unit: ").append(medicine.getUnit()).append("\n");  
                } 
                else if (item instanceof MedicalAccessory) 
                {  
                    MedicalAccessory accessory = (MedicalAccessory) item;  
                    searchResults.append("  - Model No: ").append(accessory.getModelNo()).append("\n");  
                }  
                searchResults.append("\n");  
            }  
        }  
      
        viewItemsTa.setText(searchResults.toString());  
    }
    public void back(ActionEvent event)
    {
        try 
        {
            Parent root = FXMLLoader.load(getClass().getResource("Customer_Controller.fxml"));
            Scene scene = new Scene(root);
            Main.stage.setTitle("Customer Page");
            Main.stage.setScene(scene);
            Main.stage.show();
        } 
        catch (Exception e) 
        {
            e.printStackTrace();
        }
    }

  
    public void logout(ActionEvent event) 
    {
        try 
        {
            Parent root = FXMLLoader.load(getClass().getResource("Login.fxml"));
            Scene scene = new Scene(root);
            Main.stage.setTitle("Login Page");
            Main.stage.setScene(scene);
            Main.stage.show();
        } 
        catch (Exception e) 
        {
            e.printStackTrace();
        }
    }
}
