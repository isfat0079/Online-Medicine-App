package application;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import med.lib.InvalidIOrderException;
import med.lib.Order;

  public class ViewOrderDetails_Controller
  
  {
	    @FXML
	    TextField orderIdTf; 
	    @FXML
	    TextArea orderDetailsTa;
  public void viewOrderDetails(ActionEvent event) throws InvalidIOrderException 
	    {
	    
	     String orderId = orderIdTf.getText().trim();

	        if (orderId == null || orderId.isEmpty()) 
	        {
	            orderDetailsTa.setText("Order ID is not provided. Please enter a valid Order ID.");
	            return;
	        }
      try
      {
        Order orderToView = Main.mp.findOrder(orderId); 

        if (orderToView == null) 
        {
            orderDetailsTa.setText("Order not found.\nPlease check the Order ID and try again.");
            return;
        }

        StringBuilder orderDetails = new StringBuilder();
        orderDetails.append("                          ****Order Details****\n\n");
        orderDetails.append("Order By: ").append(orderToView.getOrderBy()).append("\n");
        orderDetails.append("Order ID: ").append(orderToView.getOrderId()).append("\n");
        orderDetails.append("Item ID: ").append(orderToView.getItemId()).append("\n");
        orderDetails.append("Quantity: ").append(orderToView.getQuantity()).append("\n");
        orderDetails.append("Status: ").append(orderToView.getStatus()).append("\n");
        orderDetails.append("Order Date: ").append(orderToView.getOrderDate()).append("\n");
        orderDetails.append("Delivery Date: ").append(orderToView.getDeliveryDate()).append("\n");
        orderDetailsTa.setText(orderDetails.toString());
      }
      catch(InvalidIOrderException e)
      {
    	  orderDetailsTa.setText("Invalid order details. Please try again with a valid Order ID.");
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
