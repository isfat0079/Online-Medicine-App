package application;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import med.lib.InvalidIOrderException;
import med.lib.InvalidItemException;
import med.lib.Item;
import med.lib.Order;


public class ViewOrderRequest_Controller 
{
    private static final String ORDER_STATUS_COMPLETE = "Complete";

    @FXML
    TextField orderIdTf;  
    @FXML
    TextArea orderDetailsTa; 
    
    public void setOrderId(String orderId)
    {
        orderIdTf.setText(orderId);
    }

    public void viewOrderRequest(ActionEvent event) throws InvalidIOrderException
    {
        String orderId = orderIdTf.getText().trim();
        if (orderId.isEmpty()) 
        {
            orderDetailsTa.setText("Please enter a valid Order ID.\nEnsure the Order ID field is not empty.");
            return;
        }

        Order orderToView = Main.mp.findOrder(orderId);
        if (orderToView == null) 
        {
            orderDetailsTa.setText("Order not found.\n");
            return;
        }

        if (ORDER_STATUS_COMPLETE.equals(orderToView.getStatus())) 
        {
            orderDetailsTa.setText("This order has already been completed.\n");
            return;
        }

        orderDetailsTa.setText("Order Details:\n");
        orderDetailsTa.appendText("Order ID: " + orderToView.getOrderId() + "\n");
        orderDetailsTa.appendText("Item ID: " + orderToView.getItemId() + "\n");
        orderDetailsTa.appendText("Ordered By: " + orderToView.getOrderBy() + "\n");
        orderDetailsTa.appendText("Quantity: " + orderToView.getQuantity() + "\n");
        orderDetailsTa.appendText("Status: " + orderToView.getStatus() + "\n");
    }

   
    public void acceptOrderRequest(ActionEvent event) throws InvalidIOrderException, InvalidItemException 
    {
        String orderId = orderIdTf.getText().trim();

        if (orderId.isEmpty()) 
        {
            orderDetailsTa.setText("Please enter a valid Order ID.\nEnsure the Order ID field is not empty.");
            return;
        }

        Order orderToAccept = Main.mp.findOrder(orderId);
        if (orderToAccept == null) 
        {
            orderDetailsTa.setText("Order not found.\n");
            return;
        }
        if (ORDER_STATUS_COMPLETE.equals(orderToAccept.getStatus())) 
        {
            orderDetailsTa.setText("This order has already been completed.\n");
            return;
        }

        if (acceptOrderRequest(orderToAccept)) 
        {
            orderDetailsTa.setText("Order accepted successfully.\n");
        } 
        else 
        {
            orderDetailsTa.setText("Failed to accept the order. Check stock availability.\n");
        }
    }

    private boolean acceptOrderRequest(Order orderToAccept) throws InvalidItemException 
    {
        String itemId = orderToAccept.getItemId();
        Item item = Main.mp.findItem(itemId);
        
        if (item == null) 
        {
            System.out.println("Item with ID " + itemId + " not found.");
            return false;
        }
        
        if (item.decreaseQuantity(orderToAccept.getQuantity())) 
        {
            orderToAccept.complateOrder();
            System.out.println("Order " + orderToAccept.getOrderId() + " accepted successfully.");
            return true;
        } 
        else 
        {
            System.out.println("Insufficient stock for item ID " + itemId + ".");
            return false;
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
