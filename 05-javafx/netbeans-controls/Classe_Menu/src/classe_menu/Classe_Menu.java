/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package classe_menu;

import java.util.AbstractMap.SimpleEntry;
import java.util.Map.Entry;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.effect.DropShadow;
import javafx.scene.effect.Effect;
import javafx.scene.effect.Glow;
import javafx.scene.effect.SepiaTone;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 *
 * @author elisiogarcia
 */
public class Classe_Menu extends Application {
    
     final PageData[] pg = new PageData[]{
            new PageData("Maça"),
            new PageData("Manga"),
            new PageData("Uvas"),
            new PageData("Laranja")
        
        };
        
        final String[] vOp = new String[]{
            "Title",
            "Binomial name",
            "Picture",
            "Description"
        };
        
        final Entry<String, Effect>[] effects = new Entry[]{
            new SimpleEntry<>("Sepia Tone", new SepiaTone()),
            new SimpleEntry<>("Sepia Tone", new Glow()),
            new SimpleEntry<>("Sepia Tone", new DropShadow()),


        };
        
        final Label name = new Label();
        final Label binName = new Label();
        final Label desc = new Label();
        
        
    
    @Override
    public void start(Stage primaryStage) {
        
        MenuBar menuBar = new MenuBar();
        
        Menu mFile = new Menu("Arquivos");
        
        Menu mEdit = new Menu("Editar");
        
        Menu mView = new Menu("View");
        
        menuBar.getMenus().addAll(mFile,mEdit,mView);
        
        VBox vb = new VBox();
        vb.getChildren().add(menuBar);
        
        Scene scene = new Scene(vb, 300, 250);
       
        
        primaryStage.setTitle("Menu Simples!");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
    private class PageData{
        public String name;
        public String desc;
        public String binNames;

        public PageData(String name) {
            this.name = name;
        }
          
          
        
        
    }
    
}
