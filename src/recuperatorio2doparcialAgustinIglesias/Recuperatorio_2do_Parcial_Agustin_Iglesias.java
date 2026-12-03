/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package recuperatorio2doparcialAgustinIglesias;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Recuperatorio_2do_Parcial_Agustin_Iglesias extends Application{
    @Override
    public void start (Stage stage)throws Exception{
        Parent root = FXMLLoader.load(getClass().getResource("GestionAtracciones.fxml"));
        Scene scene = new Scene(root);
        stage.setTitle("Gestion de Atracciones");
        stage.setScene(scene);
        stage.show();
    }

public static void main(String[]args){
        launch(args);
    }
    
}
