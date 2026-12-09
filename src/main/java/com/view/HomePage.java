package com.view;

/*import javafx.application.Application;
import javafx.stage.Stage;

public class HomePage extends Application {

    @Override
    public void start(Stage arg0) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'start'");
    }
    
}*/
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class HomePage extends Application {

    public Stage primaryStage;

    private final String green = "#08784F";
    private final String darkGreen = "#06452F";
    private final String background = "#F5FAF1";

    @Override
    public void start(Stage myStage) throws Exception {

        primaryStage = myStage;

        VBox page = new VBox(0);
        page.setStyle("-fx-background-color: " + background + ";");

        page.getChildren().addAll(
                createNavbar(),
                createHero(),
                createRoles(),
                createFeatures(),
                createWorkflow(),
                createFooter()
        );

        ScrollPane scroll = new ScrollPane(page);
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setStyle("-fx-background: " + background + ";");

        Scene sc = new Scene(scroll, 1200, 800);

        primaryStage.setScene(sc);
        primaryStage.setTitle("KrushiNext");
        primaryStage.setMinWidth(950);
        primaryStage.setMinHeight(650);
        primaryStage.setMaximized(true);
        primaryStage.show();
    }

    // NAVBAR

    private HBox createNavbar() {

        HBox nav = new HBox(20);
        nav.setAlignment(Pos.CENTER);
        nav.setPadding(new Insets(12, 30, 12, 30));
        nav.setStyle("-fx-background-color: white;");

        Image logo = new Image("assets\\image logo.jpeg", 50, 50, true, true);

        ImageView iv = new ImageView(logo);
        iv.setFitHeight(50);
        iv.setFitWidth(50);

        Text name = new Text("KrushiNext");
        name.setFont(Font.font("System", FontWeight.BOLD, 27));
        name.setFill(Color.web(darkGreen));

        Text tagline = new Text("Smart Farming, Better Future.");
        tagline.setFont(Font.font("System", 12));
        tagline.setFill(Color.web(green));

        VBox brand = new VBox(2, name, tagline);
        brand.setAlignment(Pos.CENTER_LEFT);

        HBox logoBox = new HBox(8, iv, brand);
        logoBox.setAlignment(Pos.CENTER_LEFT);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox links = new HBox(15);
        links.setAlignment(Pos.CENTER);

        Button home = greenButton("Home");
        Button about = greenButton("About Us");
        Button features = greenButton("Features");
        Button contact = greenButton("Contact Us");
        Button login = greenButton("Login");

        home.setOnAction(e -> {
            if (nav.getScene() != null &&
                    nav.getScene().getRoot() instanceof ScrollPane sp) {
                sp.setVvalue(0);
            }
        });

        about.setOnAction(e -> showMessage(
                "About Us",
                "KrushiNext is your smart partner in modern agriculture."
        ));

        features.setOnAction(e -> showMessage(
                "Features",
                "Explore crops, get expert guidance and connect with buyers."
        ));

        contact.setOnAction(e -> showMessage(
                "Contact Us",
                "Contact details will be added soon."
        ));

        login.setOnAction(e -> showMessage(
                "Login",
                "The login page will be added later."
        ));

        links.getChildren().addAll(home, about, features, contact);

        nav.getChildren().addAll(logoBox, spacer, links, login);

        return nav;
    }

    // HERO SECTION

    private HBox createHero() {

        HBox hero = new HBox(25);
        hero.setAlignment(Pos.CENTER);
        hero.setPadding(new Insets(30, 40, 30, 40));
        hero.setStyle(
                "-fx-background-color: linear-gradient(to right, "
                + "#F5F8E9, #DCEFD2);"
        );

        VBox left = new VBox(14);
        left.setAlignment(Pos.CENTER_LEFT);
        left.setPrefWidth(560);
        HBox.setHgrow(left, Priority.ALWAYS);

        Label welcome = new Label("🌱 Welcome to");
        welcome.setFont(Font.font("System", FontWeight.BOLD, 20));
        welcome.setTextFill(Color.web(darkGreen));

        Label title = new Label("KrushiNext");
        title.setFont(Font.font("System", FontWeight.EXTRA_BOLD, 48));
        title.setTextFill(Color.web(green));

        Label subtitle = new Label(
                "Your Smart Partner in Modern Agriculture"
        );
        subtitle.setFont(Font.font("System", FontWeight.BOLD, 18));
        subtitle.setTextFill(Color.web(darkGreen));
        subtitle.setWrapText(true);

        Label description = new Label(
                "Discover the right crops for your land, connect with "
                + "agricultural experts, track crop growth, and find "
                + "buyers — all in one platform."
        );
        description.setFont(Font.font(15));
        description.setWrapText(true);
        description.setMaxWidth(500);

        Button explore = greenButton("Explore Crops  →");
        Button started = outlineButton("Get Started  →");

        explore.setOnAction(e -> showMessage(
                "Explore Crops",
                "Crop discovery will be available here."
        ));

        started.setOnAction(e -> showMessage(
                "Get Started",
                "Choose your role below to continue."
        ));

        HBox actions = new HBox(12, explore, started);
        actions.setAlignment(Pos.CENTER_LEFT);

        left.getChildren().addAll(
                welcome, title, subtitle, description, actions
        );

        // Farmer image
        StackPane imagePanel = new StackPane();
        imagePanel.setMinSize(300, 260);
        imagePanel.setPrefSize(550, 300);
        imagePanel.setStyle(
                "-fx-background-color: #D6EACB;"
                + "-fx-background-radius: 15;"
        );
        HBox.setHgrow(imagePanel, Priority.ALWAYS);

        try {
            Image farmer = new Image("assets\\farmer - Copy.jpeg");
            ImageView farmerView = new ImageView(farmer);

            farmerView.setFitWidth(500);
            farmerView.setFitHeight(290);
            farmerView.setPreserveRatio(false);
            farmerView.setSmooth(true);

            imagePanel.getChildren().add(farmerView);

        } catch (Exception ex) {
            Label placeholder = new Label("🌾 👨‍🌾 🌱");
            placeholder.setFont(Font.font(55));
            imagePanel.getChildren().add(placeholder);
        }

        hero.getChildren().addAll(left, imagePanel);

        return hero;
    }

    // ROLE CARDS

    private VBox createRoles() {

        VBox section = new VBox(12);
        section.setAlignment(Pos.CENTER);
        section.setPadding(new Insets(25, 40, 25, 40));

       /*  section.getChildren().add(
                sectionTitle("🌿 Choose Your Role 🌿")
        );*/
         Label roleTitle = sectionTitle("🌿 Choose Your Role 🌿");
         roleTitle.setStyle("-fx-text-fill:#2E7D32;"+"-fx-font-size:26px;"+"-fx-font-weight:bold;r ");
         section.getChildren().add(roleTitle);

        Label subtitle = new Label(
                "Log in to access your personalized dashboard"
        );
        subtitle.setTextFill(Color.web("#667C6D"));

        HBox cards = new HBox(18);
        cards.setAlignment(Pos.CENTER);

        cards.getChildren().addAll(
                roleCard(
                        "admin.jpeg", "Admin",
                        "Manage users, crops and platform activities.",
                        "#E6F5E3"
                ),
                roleCard(
                        "farmer.jpeg", "Farmer",
                        "Discover suitable crops and get expert guidance.",
                        "#E2F3FC"
                ),
                roleCard(
                        "nursery.jpeg", "Nursery / Buyer",
                        "Supply plants and seeds, and connect with buyers.",
                        "#FFF0DE"
                )
        );

        section.getChildren().addAll(subtitle, cards);
        return section;
    }

    private VBox roleCard(
            String imageName, String title,
            String description, String color) {

        VBox card = new VBox(10);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(18));
        card.setMinHeight(180);
        card.setStyle(
                "-fx-background-color: " + color + ";"
                + "-fx-background-radius: 14;"
                + "-fx-border-color: #D7E9D5;"
                + "-fx-border-radius: 14;"
        );

        HBox.setHgrow(card, Priority.ALWAYS);
        card.setPrefWidth(360);

        Image image = new Image(
    getClass().getResourceAsStream("/assets/" + imageName)
);

        ImageView roleImage = new ImageView(image);
        roleImage.setFitWidth(100);
        roleImage.setFitHeight(100);
        roleImage.setPreserveRatio(true);

        Label heading = new Label(title);
        heading.setFont(Font.font("System", FontWeight.BOLD, 20));
        heading.setStyle("-fx-text-fill: #2E7D32; -fx-font-weight: bold;");

        Label detail = new Label(description);
        detail.setWrapText(true);
        detail.setMaxWidth(270);
        detail.setAlignment(Pos.CENTER);
        detail.setStyle("-fx-text-fill: #388E3C;");

        Button login = greenButton("Login  →");
        login.setMaxWidth(160);

       /*  login.setOnAction(e -> showMessage(
                title + " Login",
                "The " + title + " login screen will be added later."
        ));*/
        /*login.setOnAction(e -> {
         new FarmerAccessPage().show(primaryStage);
        });*/

        login.setOnAction(e -> {
        if (title.equals("Farmer")) {
         new FarmerAccessPage().show(primaryStage);
         } else {
                showMessage(title + " Login", "This login page will be added later.");
         }
});
        card.getChildren().addAll(roleImage, heading, detail, login);

        return card;
    }

    // FEATURES

    private VBox createFeatures() {

        VBox section = new VBox(18);
        section.setAlignment(Pos.CENTER);
        section.setPadding(new Insets(20, 40, 25, 40));

        section.getChildren().add(
                sectionTitle("🌿 Our Key Features 🌿")
        );

        String[][] data = {
                {"🌱", "Smart Crop Discovery",
                        "Find suitable crops for your land."},
                {"🌦️", "Crop Information",
                        "View seasons, climate and cultivation methods."},
                {"👨‍🌾", "Expert Guidance",
                        "Connect with agricultural experts."},
                {"🪴", "Nursery Connection",
                        "Find plants, seeds and farming supplies."},
                {"🤝", "Direct Buyers",
                        "Connect with potential buyers."},
                {"📈", "Growth Monitoring",
                        "Track crop progress and expert visits."}
        };

        GridPane grid = new GridPane();
        grid.setHgap(14);
        grid.setVgap(14);
        grid.setAlignment(Pos.CENTER);

        for (int i = 0; i < data.length; i++) {
            VBox card = featureCard(
                    data[i][0], data[i][1], data[i][2]
            );
            grid.add(card, i % 3, i / 3);
            GridPane.setHgrow(card, Priority.ALWAYS);
        }

        for (int i = 0; i < 3; i++) {
            ColumnConstraints column = new ColumnConstraints();
            column.setPercentWidth(33.33);
            column.setHgrow(Priority.ALWAYS);
            grid.getColumnConstraints().add(column);
        }

        section.getChildren().add(grid);
        return section;
    }

    private VBox featureCard(
            String icon, String title, String description) {

        VBox card = new VBox(9);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(18));
        card.setMinHeight(150);
        card.setStyle(
                "-fx-background-color: white;"
                + "-fx-background-radius: 12;"
                + "-fx-border-color: #E3EDE0;"
                + "-fx-border-radius: 12;"
        );

        Label symbol = new Label(icon);
        symbol.setFont(Font.font(32));

        Label heading = new Label(title);
        heading.setFont(Font.font("System", FontWeight.BOLD, 14));
        heading.setTextFill(Color.web(darkGreen));
        heading.setWrapText(true);

        Label detail = new Label(description);
        detail.setWrapText(true);
        detail.setMaxWidth(230);
        detail.setAlignment(Pos.CENTER);

        card.getChildren().addAll(symbol, heading, detail);

        return card;
    }

    // WORKFLOW

    private VBox createWorkflow() {

        VBox section = new VBox(16);
        section.setAlignment(Pos.CENTER);
        section.setPadding(new Insets(15, 40, 30, 40));

        section.getChildren().add(
                sectionTitle("How KrushiNext Works")
        );

        HBox steps = new HBox(18);
        steps.setAlignment(Pos.CENTER);
        steps.setPadding(new Insets(22));
        steps.setStyle(
                "-fx-background-color: #E8F5E2;"
                + "-fx-background-radius: 14;"
        );

        steps.getChildren().addAll(
                workflowStep("1", "🌱",
                        "Enter Land &", "Soil Details"),
                workflowStep("2", "🌿",
                        "Discover", "Suitable Crops"),
                workflowStep("3", "👨‍🌾",
                        "Get Expert Guidance", "& Monitor Growth"),
                workflowStep("4", "🚜",
                        "Sell Crops", "to Buyers")
        );

        section.getChildren().add(steps);
        return section;
    }

    private VBox workflowStep(
            String number, String icon,
            String line1, String line2) {

        VBox step = new VBox(8);
        step.setAlignment(Pos.CENTER);
        step.setPadding(new Insets(8));
        HBox.setHgrow(step, Priority.ALWAYS);

        Label num = new Label(number);
        num.setStyle(
                "-fx-background-color: " + green + ";"
                + "-fx-text-fill: white;"
                + "-fx-background-radius: 50%;"
                + "-fx-padding: 6 11;"
                + "-fx-font-weight: bold;"
        );

        Label symbol = new Label(icon);
        symbol.setFont(Font.font(26));

        Label first = new Label(line1);
        first.setFont(Font.font("System", FontWeight.BOLD, 13));
        first.setWrapText(true);

        Label second = new Label(line2);
        second.setWrapText(true);

        step.getChildren().addAll(num, symbol, first, second);

        return step;
    }

    // FOOTER

    private HBox createFooter() {

        HBox footer = new HBox(25);
        footer.setAlignment(Pos.CENTER);
        footer.setPadding(new Insets(22, 35, 22, 35));
        footer.setStyle("-fx-background-color: " + darkGreen + ";");

        VBox branding = new VBox(4);

        Label name = new Label("🌿 KrushiNext");
        name.setFont(Font.font("System", FontWeight.BOLD, 22));
        name.setTextFill(Color.WHITE);

        Label tagline = new Label("Smart Farming, Better Future.");
        tagline.setTextFill(Color.web("#D5E9D8"));

        branding.getChildren().addAll(name, tagline);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label team = new Label("Developed by Team AgroPlus");
        team.setTextFill(Color.WHITE);

        Label college = new Label("TSSM BSCOER, Nahre");
        college.setTextFill(Color.WHITE);

        footer.getChildren().addAll(branding, spacer, team, college);

        return footer;
    }

    // REUSABLE COMPONENTS

    private Label sectionTitle(String text) {

        Label label = new Label(text);
        label.setFont(Font.font("System", FontWeight.BOLD, 23));
        label.setTextFill(Color.web(darkGreen));

        return label;
    }

    private Button greenButton(String text) {

        Button button = new Button(text);
        button.setStyle(
                "-fx-background-color: " + green + ";"
                + "-fx-text-fill: white;"
                + "-fx-font-weight: bold;"
                + "-fx-padding: 11 20;"
                + "-fx-background-radius: 24;"
                + "-fx-cursor: hand;"
        );

        return button;
    }

    private Button outlineButton(String text) {

        Button button = new Button(text);
        button.setStyle(
                "-fx-background-color: white;"
                + "-fx-text-fill: " + green + ";"
                + "-fx-border-color: " + green + ";"
                + "-fx-border-radius: 24;"
                + "-fx-background-radius: 24;"
                + "-fx-padding: 11 20;"
                + "-fx-cursor: hand;"
        );

        return button;
    }

    private void showMessage(String title, String message) {

        javafx.scene.control.Alert alert =
                new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
