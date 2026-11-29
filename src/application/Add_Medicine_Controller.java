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
import med.lib.Medicine;

public class Add_Medicine_Controller 
{

    @FXML
    TextField nameTf;
    @FXML
    TextField manufacturerTf;
    @FXML
    TextField expirationdateTf;
    @FXML
     TextField unitTf;
    @FXML
    TextField unitPriceTf;
    @FXML
    TextField doseTf;
    @FXML
    TextField quantityTf;
    @FXML
    TextArea viewMedicinesTa;
    private String itemId;
    public void addMedicine(ActionEvent e) throws FileNotFoundException, IOException, ClassNotFoundException
    {
        String name = nameTf.getText().trim();
        String manufacturer = manufacturerTf.getText().trim();
        String expirationDateInput = expirationdateTf.getText().trim();
        String unit =unitTf.getText().trim();
        double unitPrice = Double.parseDouble(unitPriceTf.getText().trim());
        double dose = Double.parseDouble(doseTf.getText().trim());
        int quantity = Integer.parseInt(quantityTf.getText().trim());
        itemId=Main.mp.addItem(name, manufacturer, dose, unit, unitPrice, quantity, expirationDateInput);
        DataHandler.saveData(Main.mp);  
    }
    
    public void viewMedicine(ActionEvent e) throws IOException, ClassNotFoundException 
    {
        try 
        {
            viewMedicinesTa.clear();
            StringBuilder medicinesList = new StringBuilder();
            
            medicinesList.append("                             ****************************************\n");
            medicinesList.append("                                               MEDICINES              \n");
            medicinesList.append("                             ****************************************\n\n");
            
            for (Item item : Main.mp.getItems()) 
            {
                if (item instanceof Medicine) 
                {
                    Medicine medicine = (Medicine) item;
                    medicinesList.append("• Medicine: ").append(medicine.getName()).append("\n");
                    medicinesList.append("  - Manufacturer: ").append(medicine.getManufacturer()).append("\n");
                    medicinesList.append("  - Id: ").append(medicine.getId()).append("\n");
                    medicinesList.append("  - Expiration Date: ").append(medicine.getExpirationDate()).append("\n");
                    medicinesList.append("  - Dose: ").append(medicine.getDose()).append(" mg\n");
                    medicinesList.append("  - Unit: ").append(medicine.getUnit()).append("\n");
                    medicinesList.append("  - Unit Price: $").append(String.format("%.2f", medicine.getUnitPrice())).append("\n");
                    medicinesList.append("  - Quantity: ").append(medicine.getQuantity()).append("\n\n");
                }
            }
            if (medicinesList.length() == 0) 
            {
            	medicinesList.append("No medicines found.\n");
            }
            viewMedicinesTa.setText(medicinesList.toString());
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
