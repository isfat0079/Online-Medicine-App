package application;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;

public class Login_Controller
{
	@FXML
	TextField id_Tf;
	public void login(ActionEvent event)
	{
		String id=id_Tf.getText();
		if(id.equals("1234"))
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
			System.out.println("Logged in as employee");
		}
		else if((!id.equals("1234")))
		{
			try 
			{
				Parent root = FXMLLoader.load(getClass().getResource("Customer_Controller.fxml"));
				Scene scene = new Scene(root);
				Main.stage.setTitle("Customer Page");
				Main.stage.setScene(scene);
				Main.stage.show();
			} 
			catch(Exception e) 
			{
				e.printStackTrace();
			}
			System.out.println("Logged in as customer");
		}
	}
	
}
