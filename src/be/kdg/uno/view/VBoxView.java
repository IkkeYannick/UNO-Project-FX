package be.kdg.uno.view;

import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class VBoxView extends VBox {
    private Image logo;
    private ImageView imgView;

    public VBoxView() throws FileNotFoundException {
        initializeNodes();
    }

    public void initializeNodes() throws FileNotFoundException {
        logo = new Image(new FileInputStream("C:\\Users\\Gebruiker\\OneDrive - Karel de Grote Hogeschool\\Desktop\\Kdg Jaar 1\\JavaFX\\UNoprojectFX_Done\\UNOprojectFX V15\\Resources\\logouno_zonder_rood.png"));
        this.imgView= new ImageView(logo);
        this.setAlignment(Pos.CENTER);
    }

    public ImageView getImgView() {
        return imgView;
    }
}
