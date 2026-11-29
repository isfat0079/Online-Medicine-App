package application;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

public class Employee_Controller 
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
  public void addMedicine(ActionEvent event) 
  {
	  try 
		{
			Parent root = FXMLLoader.load(getClass().getResource("Add_Medicine_Controller.fxml"));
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
	  public void addAccessory(ActionEvent event) 
	  {
		  try 
			{
				Parent root = FXMLLoader.load(getClass().getResource("Add_Accessory_Controller.fxml"));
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
	  
	  public void FindExpiredMedicine(ActionEvent event)
	  {
		  try 
			{
				Parent root = FXMLLoader.load(getClass().getResource("FindExpiredMed_Controller.fxml"));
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
	  
	  public void ViewOrderRequest(ActionEvent event)
	  {
		  try 
			{
				Parent root = FXMLLoader.load(getClass().getResource("ViewOrderRequest_Controller.fxml"));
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
		  public void acceptOrderRequest(ActionEvent event)
		  {
			  try 
				{
					Parent root = FXMLLoader.load(getClass().getResource("ViewOrderRequest_Controller.fxml"));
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
		  public void SearchItems(ActionEvent event)
		  {
			  try 
				{
					Parent root = FXMLLoader.load(getClass().getResource("SearchForItems_Controller.fxml"));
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
		 
		 
	 }


