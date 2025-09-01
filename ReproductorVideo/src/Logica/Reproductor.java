/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import java.awt.BorderLayout;
import java.io.File;
import javafx.embed.swing.JFXPanel;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.media.MediaPlayer;
import javax.swing.JPanel;
import javafx.scene.media.Media;
import javafx.scene.media.MediaException;
import javafx.scene.media.MediaView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;






/**
 *
 * @author nicolas
 */
public class Reproductor  extends Application{
    private JFXPanel jfxpanel;
    private JPanel jpanel;
    private MediaPlayer mediaplayer;
    private Media media;
    private MediaView mediaview;
    private Scene escena;
    private File file;
    private String ruta;

    public Reproductor() {
        this.jfxpanel= new JFXPanel();
      
    }

    
    
    
    public void setJpanel(JPanel jpanel) {
        this.jpanel = jpanel;
    }

    public MediaPlayer getMediaplayer() {
        return mediaplayer;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

public void reproducir(){
  try {
         this.getMediaplayer().play();
        
        
    } catch (MediaException e) {
        
        System.out.println("ERROR:"+ e.getMessage());
    }

}


public void pause(){

      try {
         this.getMediaplayer().pause();
        
        
    } catch (MediaException e) {
        
        System.out.println("ERROR:"+ e.getMessage());
    }
    
    
}


public void parar(){
    try {
         this.getMediaplayer().stop();
        
        
    } catch (MediaException e) {
        
        System.out.println("ERROR:"+ e.getMessage());
    }


}


public void setVolumen(Double Valor){

    try {
        this.getMediaplayer().setVolume(Valor);
    
                
                
                } catch (MediaException e) {
        System.out.println("ERROR : "+ e.getMessage());
    
    
    }

}

public void MostrarVideo(){
  try {
       int x= this.jpanel.getHeight();
       int y= this.jpanel.getWidth();
       
       this.file= new File(this.ruta);
       
       this.media = new Media(this.file.toURI().toASCIIString());

       
       this.mediaplayer = new MediaPlayer(this.media);
       
       this.mediaview= new MediaView(this.mediaplayer);
       
       this.mediaview.setFitHeight(x);
       this.mediaview.setFitWidth(y);
       
       
       this.escena= new Scene(new Group(this.mediaview));
       
       this.jfxpanel.setSize(this.jpanel.getSize());
       
       this.jfxpanel.setScene(this.escena);
       
       this.getMediaplayer().setCycleCount(MediaPlayer.INDEFINITE);
       
       this.jpanel.setLayout(new BorderLayout());
       this.jpanel.add(this.jfxpanel,BorderLayout.CENTER);
       
    } catch (MediaException e) {
    e.printStackTrace();
    }



}

    @Override
    public void start(Stage stage) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }














}
