import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class ManajemenBarang extends Application {

    private final ObservableList<Barang> data = FXCollections.observableArrayList();
    private TableView<Barang> table;
    private TextField namaField;
    private TextField jumlahField;
    private Barang selectedBarang;

    @Override
    public void start(Stage stage) {
        Label title = new Label("Manajemen Barang");
        namaField = new TextField();
        namaField.setPromptText("Nama Barang");
        jumlahField = new TextField();
        jumlahField.setPromptText("Jumlah");
        Button tambahBtn = new Button("Tambah");

        HBox inputBox = new HBox(10, namaField, jumlahField, tambahBtn);
        inputBox.setAlignment(Pos.CENTER);

        table = new TableView<>();
        TableColumn<Barang, String> colNama = new TableColumn<>("Nama");
        colNama.setCellValueFactory(new PropertyValueFactory<>("nama"));

        TableColumn<Barang, Integer> colJumlah = new TableColumn<>("Jumlah");
        colJumlah.setCellValueFactory(new PropertyValueFactory<>("jumlah"));

        table.getColumns().addAll(colNama, colJumlah);
        table.setItems(data);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        Button editBtn = new Button("Edit");
        Button hapusBtn = new Button("Hapus");
        HBox btnBox = new HBox(10, editBtn, hapusBtn);
        btnBox.setAlignment(Pos.CENTER);

        VBox layout = new VBox(10, title, inputBox, table, btnBox);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);

        tambahBtn.setOnAction(e -> tambahBarang());
        editBtn.setOnAction(e -> editBarang());
        hapusBtn.setOnAction(e -> hapusBarang());

        Scene scene = new Scene(layout, 400, 400);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        stage.setTitle("Manajemen Barang");
        stage.setScene(scene);
        stage.show();
    }

    private void tambahBarang() {
        String nama = namaField.getText();
        String jumlahText = jumlahField.getText();

        if (nama.isEmpty() || jumlahText.isEmpty()) {
            alert("Error", "Semua field harus diisi!");
            return;
        }

        try {
            int jumlah = Integer.parseInt(jumlahText);
            if (selectedBarang != null) {
                selectedBarang.setNama(nama);
                selectedBarang.setJumlah(jumlah);
                table.refresh();
                selectedBarang = null;
            } else {
                data.add(new Barang(nama, jumlah));
            }
            namaField.clear();
            jumlahField.clear();
        } catch (NumberFormatException e) {
            alert("Error", "Jumlah harus berupa angka!");
        }
    }

    private void editBarang() {
        selectedBarang = table.getSelectionModel().getSelectedItem();
        if (selectedBarang != null) {
            namaField.setText(selectedBarang.getNama());
            jumlahField.setText(String.valueOf(selectedBarang.getJumlah()));
        } else {
            alert("Peringatan", "Pilih data terlebih dahulu!");
        }
    }

    private void hapusBarang() {
        Barang barang = table.getSelectionModel().getSelectedItem();
        if (barang != null) {
            data.remove(barang);
        } else {
            alert("Peringatan", "Pilih data terlebih dahulu!");
        }
    }

    private void alert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    public static class Barang {
        private String nama;
        private int jumlah;

        public Barang(String nama, int jumlah) {
            this.nama = nama;
            this.jumlah = jumlah;
        }

        public String getNama() { return nama; }
        public void setNama(String nama) { this.nama = nama; }
        public int getJumlah() { return jumlah; }
        public void setJumlah(int jumlah) { this.jumlah = jumlah; }
    }
}
