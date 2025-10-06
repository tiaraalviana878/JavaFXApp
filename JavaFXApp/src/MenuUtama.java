import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MenuUtama extends Application {
    @Override
    public void start(Stage stage) {
        Label title = new Label("Menu Utama");
        Button btnBarang = new Button("Manajemen Barang");
        Button btnSupplier = new Button("Manajemen Supplier");
        Button btnCustomer = new Button("Manajemen Customer");

        VBox vbox = new VBox(15, title, btnBarang, btnSupplier, btnCustomer);
        vbox.setAlignment(Pos.CENTER);
        vbox.setPadding(new Insets(20));

        btnBarang.setOnAction(e -> {
            ManajemenBarang barang = new ManajemenBarang();
            try {
                barang.start(new Stage());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        Scene scene = new Scene(vbox, 300, 250);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        stage.setTitle("Menu Utama");
        stage.setScene(scene);
        stage.show();
    }
}
