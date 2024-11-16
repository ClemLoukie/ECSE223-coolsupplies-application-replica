package ca.mcgill.ecse.coolsupplies.javafx.fxml;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javafx.application.Application;
import javafx.event.Event;
import javafx.event.EventType;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import ca.mcgill.ecse.coolsupplies.application.CoolSuppliesApplication;

public class CoolSuppliesFxmlView extends Application {

    public static final EventType<Event> REFRESH_EVENT = new EventType<>("REFRESH");
    private static CoolSuppliesFxmlView instance;
    private List<Node> refreshableNodes = new ArrayList<>();

    @Override
    public void start(Stage primaryStage) {
        instance = this;
        try {
            // Load the main FXML layout file
            var root = (Pane) FXMLLoader.load(getClass().getResource("/ca/mcgill/ecse/coolsupplies/javafx/fxml/pages/MainPage.fxml"));



            // Set up the main scene with the loaded layout
            var scene = new Scene(root);
            primaryStage.setScene(scene);
            primaryStage.setMinWidth(800);
            primaryStage.setMinHeight(600);
            primaryStage.setTitle("CoolSupplies");
            primaryStage.show();

            // Initial refresh to ensure components are updated on startup
            refresh();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Register a single node for receiving refresh events
    public void registerRefreshEvent(Node node) {
        refreshableNodes.add(node);
    }

    // Register multiple nodes for receiving refresh events
    public void registerRefreshEvent(Node... nodes) {
        for (var node: nodes) {
            refreshableNodes.add(node);
        }
    }

    // Remove a node from receiving refresh events
    public void removeRefreshableNode(Node node) {
        refreshableNodes.remove(node);
    }

    // Fire the refresh event to all registered nodes
    public void refresh() {
        for (Node node : refreshableNodes) {
            node.fireEvent(new Event(REFRESH_EVENT));
        }
    }

    // Singleton pattern to get the instance of this view manager
    public static CoolSuppliesFxmlView getInstance() {
        return instance;
    }
}

