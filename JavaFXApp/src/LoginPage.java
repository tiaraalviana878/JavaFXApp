import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class LoginPage extends Application {
    @Override
    public void start(Stage stage) {
        Label title = new Label("Login Aplikasi Gudang");
        Label userLabel = new Label("Username");
        TextField username = new TextField();
        Label passLabel = new Label("Password");
        PasswordField password = new PasswordField();
        Button loginButton = new Button("Login");
        Label message = new Label();

        VBox vbox = new VBox(10, title, userLabel, username, passLabel, password, loginButton, message);
        vbox.setAlignment(Pos.CENTER);
        vbox.setPadding(new Insets(20));

        loginButton.setOnAction(e -> {
            String user = username.getText();
            String pass = password.getText();

            if (user.equals("admin") && pass.equals("123")) {
                message.setText("Login berhasil!");
                MenuUtama menu = new MenuUtama();
                try {
                    menu.start(new Stage());
                    stage.close();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            } else {
                message.setText("Login gagal!");
            }
        });

        Scene scene = new Scene(vbox, 300, 250);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        stage.setTitle("Login");
        stage.setScene(scene);
        stage.show();
    }
}
