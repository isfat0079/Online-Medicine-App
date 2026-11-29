package application;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import med.lib.Item;
import med.lib.Order;

public class PayBill_Controller 
{
    @FXML
    TextField orderIdTf; 
    @FXML
    TextArea billDetailsTa; 

    public void payBill(ActionEvent event) 
    {
        try {
            
            String orderId = orderIdTf.getText().trim();

            if (orderId.isEmpty()) 
            {
                billDetailsTa.setText("Please enter a valid Order ID.");
                return;
            }

            Order order = Main.mp.findOrder(orderId);
            if (order == null) 
            {
                billDetailsTa.setText("Order not found. Please check the Order ID.");
                return;
            }
            Item item = Main.mp.findItem(order.getItemId());
            if (item == null) 
            {
                billDetailsTa.setText("Item not found for the Order. Please check the Item ID.");
                return;
            }

         
            double totalBill = Main.mp.payBill(orderId);

            StringBuilder billDetails = new StringBuilder();
            billDetails.append("***** Bill Details *****\n\n")
                       .append("Order ID: ").append(order.getOrderId()).append("\n")
                       .append("Customer: ").append(order.getOrderBy()).append("\n")
                       .append("Item Name: ").append(item.getName()).append("\n")
                       .append("Quantity: ").append(order.getQuantity()).append("\n")
                       .append("Unit Price: $").append(String.format("%.2f", item.getUnitPrice())).append("\n")
                       .append("Total Bill: $").append(String.format("%.2f", totalBill)).append("\n")
                       .append("\nStatus: Payment Successful");

            billDetailsTa.setText(billDetails.toString());
        } 
        catch (Exception e)
        {
            billDetailsTa.setText("An error occurred while processing the bill. Please try again.");
            e.printStackTrace();
        }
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
