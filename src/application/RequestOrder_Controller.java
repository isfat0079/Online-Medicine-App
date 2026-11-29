package application;

import javax.swing.JOptionPane;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import med.lib.DataHandler;

public class RequestOrder_Controller
{
    @FXML
    private TextField medIdTf;        
    @FXML
    private TextField customerContactTf;  
    @FXML
    private TextField orderQuantityTf;  

    public void requestOrder(ActionEvent event) 
    {
        try 
        {
            String medId = medIdTf.getText().trim();
            String customerContact = customerContactTf.getText().trim();
            int orderQuantity = Integer.parseInt(orderQuantityTf.getText().trim());

            if (medId.isEmpty() || customerContact.isEmpty() || orderQuantity <= 0) 
            {
                JOptionPane.showMessageDialog(null, "Please fill in all fields correctly.");
                return;
            }

            String orderId = Main.mp.orderItem(medId, customerContact, orderQuantity);
            DataHandler.saveData(Main.mp);
            JOptionPane.showMessageDialog(null, "Order placed successfully. Order ID: " + orderId);
            clearOrderFields();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ViewOrderRequest.fxml"));
            Parent root = loader.load();
            ViewOrderRequest_Controller controller = loader.getController();
            controller.setOrderId(orderId); 
            Main.stage.setScene(new Scene(root));
            Main.stage.show();
        }
        catch (NumberFormatException ex)
        {
            JOptionPane.showMessageDialog(null, "Invalid quantity. Please enter a valid number.");
        } 
        catch (Exception ex)
        {
            JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
    public void back(ActionEvent event) 
    {
        try {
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

    // Logout method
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

    // Clear order fields
    private void clearOrderFields()
    {
        medIdTf.clear();
        customerContactTf.clear();
        orderQuantityTf.clear();
    }
}
