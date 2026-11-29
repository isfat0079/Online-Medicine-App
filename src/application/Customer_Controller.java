package application;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

public class Customer_Controller 
{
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
	public void requestOrder(ActionEvent event)
	  {
		  try 
			{
				Parent root = FXMLLoader.load(getClass().getResource("RequestAnOrder_Controller.fxml"));
				Scene scene = new Scene(root);
				Main.stage.setTitle("Customer page");
				Main.stage.setScene(scene);
				Main.stage.show();
			} 
			catch(Exception e) 
			{
				e.printStackTrace();
			}
      }
	public void findItems(ActionEvent event)
	  {
		  try 
			{
				Parent root = FXMLLoader.load(getClass().getResource("Search_items_customer.fxml"));
				Scene scene = new Scene(root);
				Main.stage.setTitle("Customer Page");
				Main.stage.setScene(scene);
				Main.stage.show();
			} 
			catch(Exception e) 
			{
				e.printStackTrace();
			}
     }
	public void PayBill(ActionEvent event)
	  {
		  try 
			{
				Parent root = FXMLLoader.load(getClass().getResource("PayBill_Controller.fxml"));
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
	public void ViewOrderDetails(ActionEvent event)
	  {
		  try 
			{
				Parent root = FXMLLoader.load(getClass().getResource("ViewOrderDetails_Controller.fxml"));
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
	
