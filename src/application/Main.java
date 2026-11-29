package application;
	
import java.io.FileNotFoundException;
import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import med.lib.DataHandler;
import med.lib.MedPharma;



public class Main extends Application 
{
	static Stage stage;
	public static MedPharma mp = new MedPharma("ABCD");
	@Override
	public void start(Stage primaryStage) 
	{
		stage=primaryStage;
		try 
		{
			Parent root = FXMLLoader.load(getClass().getResource("Login.fxml"));
			Scene scene = new Scene(root);
			stage.setTitle("Login Page");
			stage.setScene(scene);
			stage.show();
		} 
		catch(Exception e) 
		{
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) throws FileNotFoundException, IOException 
	{
		try
		{
			mp = DataHandler.loadData();
		} 
		catch (FileNotFoundException e) 
		{
			DataHandler.saveData(mp);
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		launch(args);
	}
}
