/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recuperatorio2doparcialAgustinIglesias;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;

public class GestionAtraccionesController implements Initializable{
    @FXML
    private TextField txtId;
    
    @FXML
    private TextField txtNombre;
    
    @Override
    public void initialize(URL url, ResourceBundle rb){
        
    }
    
    public void guardarAtraccion(){
        try{
        String Id = txtId.getText();
        String Nombre = txtNombre.getText();
        
        validarCampos(Id,Nombre);
        
        mostrarAlerta("Exito", "atraccion guardada correctamente.", Alert.AlertType.INFORMATION);
    }catch(DatoInvalidoException e){
        mostrarAlerta("Error de validacion", e.getMessage(), Alert.AlertType.ERROR);
    }
    }
    
    private void validarCampos(String Id, String Nombre)throws DatoInvalidoException{
        if(Id.isEmpty() || Nombre.isEmpty()){
            throw new DatoInvalidoException("Tanto el Id como el Nombre son obligatorios.");
        }
    }
    
    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo){
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
