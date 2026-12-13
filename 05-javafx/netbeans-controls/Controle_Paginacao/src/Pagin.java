
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Pagination;
import javafx.scene.control.TextArea;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author elisiogarcia
 */
public class Pagin  extends Application{

    private Pagination pg;
    final String[] textPages = new String[]{
        "The apple is the pomaceous fruit of the apple tree, species Malus "
        + "domestica in the rose family (Rosaceae). It is one of the most "
        + "widely cultivated tree fruits, and the most widely known of "
        + "the many members of genus Malus that are used by humans. "
        + "The tree originated in Western Asia, where its wild ancestor, "
        + "the Alma, is still found today."   
    };
    
    public static void main(String[] args) {
        launch(args);
    }
    
    public int itemsPerPage(){
        return 1;
    }
    
    public VBox createPage(int pageIndex){
        VBox box = new VBox(5);
        int page = pageIndex * itemsPerPage();
        for (int i = page; i < page + itemsPerPage(); i++) {
            TextArea text = new TextArea(textPages[i]);
            text.setWrapText(true);
            box.getChildren().add(text);
        }
        return box;
    }
    
    
    @Override
    public void start(Stage stage) {
        pg = new Pagination(28, 0);
        pg.setStyle("-fx-border-color:red;");
        pg.setPageFactory((Integer pageIndex) -> {
            if (pageIndex >= textPages.length) {
                return null;
            }else {
                return createPage(pageIndex);
            }
        });
        
        AnchorPane ap = new AnchorPane();
        AnchorPane.setTopAnchor(pg, 10.0);
        AnchorPane.setRightAnchor(pg, 10.0);
        AnchorPane.setBottomAnchor(pg, 10.0);
        AnchorPane.setLeftAnchor(pg, 10.0);
        ap.getChildren().addAll(pg);
        
        Scene scene = new Scene(ap, 400, 250);
        stage.setScene(scene);
        stage.setTitle("Paginacao Simples");
        stage.show();
    }
    
    
    
}
