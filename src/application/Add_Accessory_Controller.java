package application;
import java.io.FileNotFoundException;
import java.io.IOException;

import javax.swing.JOptionPane;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import med.lib.DataHandler;
import med.lib.Item;
import med.lib.MedicalAccessory;

public class Add_Accessory_Controller
{
	    @FXML
	    TextField nameTf;
	    @FXML
	     TextField manufacturerTf;
	    @FXML
	    TextField modelNoTf;
	    @FXML
	    TextField unitPriceTf;
	    @FXML
	    TextField quantityTf;
	    @FXML
	    TextArea viewMedicalAccessoryTa;
	    
	    private String itemId;
	    public void addAccessory(ActionEvent e) throws FileNotFoundException, IOException, ClassNotFoundException
	    {
	        String name = nameTf.getText().trim();
	        String manufacturer = manufacturerTf.getText().trim();
	        String modelNo = modelNoTf.getText().trim();
	        double unitPrice = Double.parseDouble(unitPriceTf.getText().trim());
	        int quantity = Integer.parseInt(quantityTf.getText().trim());
	        itemId=Main.mp.addItem(name, manufacturer, modelNo, unitPrice, quantity);
	        DataHandler.saveData(Main.mp);   
	    }
	    
	    public void viewAccessory(ActionEvent e) throws IOException, ClassNotFoundException 
	    {
	        try 
	        {
	            viewMedicalAccessoryTa.clear();
	            StringBuilder accessoriesList = new StringBuilder();
	            accessoriesList.append("                         ****************************************\n");
	            accessoriesList.append("                                       Medical Accessories       \n");
	            accessoriesList .append("                        ****************************************\n\n");
	            for (Item item : Main.mp.getItems()) 
	            {
	                if (item instanceof MedicalAccessory) 
	                {
	                    MedicalAccessory accessory = (MedicalAccessory) item;
	                    accessoriesList.append("• Accessory: ").append(accessory.getName()).append("\n");
	                    accessoriesList.append("  -  Manufacturer     : " ).append(accessory.getManufacturer()).append("\n");
	                    accessoriesList.append("  -  Id               : " ).append (accessory.getId()).append("\n");
	                    accessoriesList.append("  -  Model No         : " ).append (accessory.getModelNo()).append("\n");;
	                    accessoriesList.append("  -  Unit Price       : " ).append (accessory.getUnitPrice()).append("\n");
	                    accessoriesList.append("  -  Quantity         : " ).append (accessory.getQuantity()).append("\n");
	                    accessoriesList.append("\n");
	                }
	            }
	            if (accessoriesList.length() == 0) 
	            {
	                accessoriesList.append("No accessories found.\n");
	            }
	            viewMedicalAccessoryTa.setText(accessoriesList.toString());

	        } 
	        catch (Exception ex) 
	        {
	            JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage());
	            ex.printStackTrace();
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
				catch(Exception e) 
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
				catch(Exception e) 
				{
					e.printStackTrace();
				}
		  }
	}


