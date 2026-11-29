package application;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import med.lib.Medicine;

public class FindExpiredMedicine_Controller 
{

    @FXML
    TextArea viewExpiredMedicinesTa;

    public void findExpiredMedicine(ActionEvent e) throws FileNotFoundException, IOException, ClassNotFoundException
    {
        try 
        {
            ArrayList<Medicine> expiredMedicines = Main.mp.findExpiredMeds();
            
            if (expiredMedicines.isEmpty()) 
            {
                viewExpiredMedicinesTa.setText("No expired medicines found.");
            } 
            
            else 
             {
                
                if (!expiredMedicines.isEmpty())
                {
                   
                    StringBuilder sb = new StringBuilder("                        ******* Expired Medicines *******  \n\n");
                    for (Medicine medicine : expiredMedicines) 
                    {
                    	sb.append("• Medicine: ").append(medicine.getName()).append("\n");
                        sb.append("  - Manufacturer: ").append(medicine.getManufacturer()).append("\n");
                        sb.append("  - Id: ").append(medicine.getId()).append("\n");
                        sb.append("  - Expiration Date: ").append(medicine.getExpirationDate()).append("\n");
                        sb.append("  - Dose: ").append(medicine.getDose()).append(" mg\n");
                        sb.append("  - Unit: ").append(medicine.getUnit()).append("\n");
                        sb.append("  - Unit Price: $").append(String.format("%.2f", medicine.getUnitPrice())).append("\n");
                        sb.append("  - Quantity: ").append(medicine.getQuantity()).append("\n\n");
                    }

                    viewExpiredMedicinesTa.setText(sb.toString());
                }
            }
        }
        catch (Exception ex) 
        {
            ex.printStackTrace();
            viewExpiredMedicinesTa.setText("An error occurred while fetching expired medicines.");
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
}
