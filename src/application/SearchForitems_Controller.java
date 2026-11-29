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

public class SearchForitems_Controller
{

    @FXML
    TextField nameTf;
    @FXML
    TextField manufacturerTf;
    @FXML
    TextField doseTf;
    @FXML
    TextField unitTf;
    @FXML
    TextField unitPriceTf;
    @FXML
    TextField expirationDateTf;
    @FXML
    TextField AccessoryNameTf;
    @FXML
    TextField AccessoryManufacturerTf;
    @FXML
    TextField AccessoryunitPriceTf;
    @FXML
    TextField AccessorymodelNoTf;
    @FXML
    TextField name1Tf;
    @FXML
    TextField manufacturer1Tf;
    @FXML
    TextArea viewMedicinesTa;
    @FXML
    TextArea viewAccessoryTa;
    @FXML
    TextArea viewBothTa;

   
    public void findMedicines(ActionEvent event) 
    {
        String name = nameTf.getText().toLowerCase().trim();
        String manufacturer = manufacturerTf.getText().toLowerCase().trim();
        double unitPrice = Double.parseDouble(unitPriceTf.getText().trim());
        double dose = Double.parseDouble(doseTf.getText().trim());
        String unit = unitTf.getText().toLowerCase().trim();
        String expirationDate = expirationDateTf.getText().toLowerCase().trim();
        StringBuilder searchResults = new StringBuilder();
        searchResults.append(" ****** Search Results for Medicines ******\n\n");
        ArrayList<Medicine> medicines = Main.mp.findItems(name, manufacturer, dose, unit, unitPrice, expirationDate);
        if (medicines.isEmpty()) 
        {
            searchResults.append("No matching medicines found.\n");
        } 
        else 
        {
            for (Medicine medicine : medicines) 
            {
                searchResults.append("• Medicine: ").append(medicine.getName()).append("\n");
                searchResults.append("  - Manufacturer: ").append(medicine.getManufacturer()).append("\n");
                searchResults.append("  - Id: ").append(medicine.getId()).append("\n");
                searchResults.append("  - Expiration Date: ").append(medicine.getExpirationDate()).append("\n");
                searchResults.append("  - Dose: ").append(medicine.getDose()).append(" mg\n");
                searchResults.append("  - Unit: ").append(medicine.getUnit()).append("\n");
                searchResults.append("  - Unit Price: $").append(String.format("%.2f", medicine.getUnitPrice())).append("\n");
                searchResults.append("  - Quantity: ").append(medicine.getQuantity()).append("\n\n");
        }
        viewMedicinesTa.setText(searchResults.toString());
       } 
    }
    
    public void findAccessories(ActionEvent event) 
    {
        String accessoryName = AccessoryNameTf.getText().toLowerCase().trim();
        String accessoryManufacturer = AccessoryManufacturerTf.getText().toLowerCase().trim();
        String accessoryModelNo = AccessorymodelNoTf.getText().toLowerCase().trim();
        double accessoryUnitPrice = Double.parseDouble(AccessoryunitPriceTf.getText().trim());
        StringBuilder searchResults = new StringBuilder();
        searchResults.append(" ***** Search Results for Accessories ******\n\n");
        ArrayList<MedicalAccessory> accessories = Main.mp.findItems(accessoryName, accessoryManufacturer, accessoryModelNo, accessoryUnitPrice);
        if (accessories.isEmpty()) 
        {
            searchResults.append("No matching accessories found.\n");
        } 
        else 
        {
            for (MedicalAccessory accessory : accessories) 
            {
            	searchResults.append("• Accessory: ").append(accessory.getName()).append("\n");
            	searchResults.append("  -  Manufacturer     : " ).append(accessory.getManufacturer()).append("\n");
            	searchResults.append("  -  Id               : " ).append (accessory.getId()).append("\n");
            	searchResults.append("  -  Model No         : " ).append (accessory.getModelNo()).append("\n");
            	searchResults.append("  -  Unit Price       : " ).append (accessory.getUnitPrice()).append("\n");
            	searchResults.append("  -  Quantity         : " ).append (accessory.getQuantity()).append("\n");
            }
        }
        viewAccessoryTa.setText(searchResults.toString());
    }
    
    public void findBoth(ActionEvent event) 
    {
        String name = name1Tf.getText().toLowerCase().trim();
        String manufacturer = manufacturer1Tf.getText().toLowerCase().trim();
        StringBuilder searchResults = new StringBuilder();
        searchResults.append("***Search Results for Both Medicines and Accessories***\n\n");

        ArrayList<Item> items = Main.mp.findItems(name, manufacturer);
        if (items.isEmpty()) 
        {
            searchResults.append("No matching items found.\n");
        }
        else
        {
        	for (Item item : items) 
        	{
        	    searchResults.append("• Item: ").append(item.getName()).append("\n");
        	    searchResults.append("  - Manufacturer: ").append(item.getManufacturer()).append("\n");
        	    searchResults.append("  - Id: ").append(item.getId()).append("\n");
        	    searchResults.append("  - Unit Price: $").append(String.format("%.2f", item.getUnitPrice())).append("\n");
        	    searchResults.append("  - Quantity: ").append(item.getQuantity()).append("\n");
        	    if (item instanceof Medicine) 
        	    {
        	        Medicine medicine = (Medicine) item;
        	        searchResults.append("  - Expiration Date: ").append(medicine.getExpirationDate()).append("\n");
        	        searchResults.append("  - Dose: ").append(medicine.getDose()).append(" mg\n");
        	        searchResults.append("  - Unit: ").append(medicine.getUnit()).append("\n");
        	    }
        	    else if (item instanceof MedicalAccessory) 
        	    {
        	        MedicalAccessory accessory = (MedicalAccessory) item;
        	        searchResults.append("  - Model No: ").append(accessory.getModelNo()).append("\n");
        	    }
        	    searchResults.append("\n");
        	}

        viewBothTa.setText(searchResults.toString());
    }
    }
    public void back(ActionEvent event)
    {
        try 
        {
            Parent root = FXMLLoader.load(getClass().getResource("Employee_Controller.fxml"));
            Scene scene = new Scene(root);
            Main.stage.setTitle("Employee Page");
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
