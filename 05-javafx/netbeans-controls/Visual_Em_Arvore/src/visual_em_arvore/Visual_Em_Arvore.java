/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package visual_em_arvore;

import javafx.application.Application;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn.CellDataFeatures;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeTableColumn;
import javafx.scene.control.TreeTableView;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 *
 * @author elisiogarcia
 */
public class Visual_Em_Arvore extends Application {
    
    @Override
    public void start(Stage stage) {
       stage.setTitle("Visualizaçao em Arvore");
       final Scene scene = new Scene(new Group(),200,400);
       Group sceneroot = (Group)scene.getRoot();
       
       final TreeItem<String> childNode1 = new TreeItem<>("Child Node 1");
       final TreeItem<String> childNode2 = new TreeItem<>("Child Node 2");
       final TreeItem<String> childNode3 = new TreeItem<>("Child Node 3");

       final TreeItem<String> root = new TreeItem<>("Root node");
       root.setExpanded(true);
       root.getChildren().setAll(childNode1,childNode2,childNode3);
       
        TreeTableColumn<String, String> colunm = new TreeTableColumn<>("Colunas");
        colunm.setPrefWidth(150);
          
         
        final TreeTableView<String> treeTableView = new TreeTableView<>(root);
        treeTableView.getColumns().add(colunm);
        treeTableView.setPrefWidth(152);
        treeTableView.setShowRoot(true);             
        sceneroot.getChildren().add(treeTableView);
        stage.setScene(scene);
        stage.show();       
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Application.launch(args);
    }
    
}
