package application;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.scene.image.WritableImage;
import javax.imageio.ImageIO;
import javafx.embed.swing.SwingFXUtils;

import java.io.*;
import java.util.*;

public class Queens extends Application {

	private GridPane chessboard;
	private Label statusLabel;
	private Label stepLabel;
	private Label timeLabel;

	private int N;
	private char[][] zones;
	private Label[][] cells;

	private long steps = 0;
	private long startTime;
	private long lastUpdateTime = 0;

	@Override
	public void start(Stage stage) {

		chessboard = new GridPane();
		chessboard.setAlignment(Pos.CENTER);

		statusLabel = new Label("Load .txt config file");
		stepLabel = new Label("Steps: 0");
		timeLabel = new Label("Time: 0 ms");

		Button loadButton = new Button("Load .txt");
		loadButton.setOnAction(e -> loadBoard(stage));
		
		Button saveButton = new Button("Save as image");
		saveButton.setOnAction(e -> saveImage(stage));
		
		VBox root = new VBox(10, statusLabel, chessboard, stepLabel, timeLabel, loadButton, saveButton);
		root.setAlignment(Pos.CENTER);
	
		Scene scene = new Scene(root, 400, 600);
		stage.setTitle("13524121 - Billy Ontoseno Irawan");
		stage.setScene(scene);
		stage.show();
	}

	private void loadBoard(Stage stage) {
		FileChooser chooser = new FileChooser();
		chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
		File file = chooser.showOpenDialog(stage);

		if (file == null)
			return;

		try {
			List<String> rows = new ArrayList<>();

			BufferedReader br = new BufferedReader(
			        new InputStreamReader(new FileInputStream(file), "UTF-8")
			);

			String line;
			while ((line = br.readLine()) != null) {
			    if (line.length() == 0) continue;
			    rows.add(line);
			}
			br.close();

			if (!validInput(rows)) {
				statusLabel.setText("Invalid config");
				return;
			}

			N = rows.size();
			zones = new char[N][N];

			for (int i = 0; i < N; i++) {
				zones[i] = rows.get(i).toCharArray();
	        }

			createBoardUI();
			statusLabel.setText("Board loaded");
			countTime();

		} catch (Exception ex) {
			statusLabel.setText("Error reading file.");
		}
	}

	private boolean validInput(List<String> rows) {

	    int N = rows.size();
	    if (N == 0)
	    	return false;

	    for (String row : rows) {
	        if (row.length() != N)
	        	return false;

	        for (char c : row.toCharArray()) {
	            if (!Character.isLetter(c))
	            	return false;
	        }
	    }
	    return true;
	}
	private void createBoardUI() {
		chessboard.getChildren().clear();
		cells = new Label[N][N];

		Map<Character, Color> colorMap = new HashMap<>();
		Random rand = new Random();

		for (int r = 0; r < N; r++) {
			for (int c = 0; c < N; c++) {

				Label cell = new Label("");
				cell.setMinSize(40, 40);
				cell.setAlignment(Pos.CENTER);
				cell.setStyle("-fx-border-color: black;");

				char zone = zones[r][c];

				if (!colorMap.containsKey(zone)) {
					colorMap.put(zone, Color.color(rand.nextDouble(), rand.nextDouble(), rand.nextDouble()));
				}

				cell.setBackground(new Background(new BackgroundFill(colorMap.get(zone), null, null)));

				cells[r][c] = cell;
				chessboard.add(cell, c, r);
			}
		}
	}

	private void countTime() {
		new Thread(() -> {

			int[] board = new int[N];
			startTime = System.currentTimeMillis();
			lastUpdateTime = startTime;
			steps = 0;
			
			boolean found = solve(board, 0);

			if (!found) {
			    long totalTime = System.currentTimeMillis() - startTime;

			    Platform.runLater(() -> {
			        statusLabel.setText("No solution found");
			        timeLabel.setText("Time: " + totalTime + " ms");
			        stepLabel.setText("Steps: " + steps);
			    });
			}
		}).start();
	}

	private boolean solve(int[] board, int row) {

	    if (row == N) {
	        steps++;

	        long now = System.currentTimeMillis();
	        if (now - lastUpdateTime >= 100) {
	            lastUpdateTime = now;

	            int[] snapshot = board.clone();
	            Platform.runLater(() -> {
	                printBoard(snapshot);
	                stepLabel.setText("Steps: " + steps);
	            });
	        }

	        if (validSolve(board)) {

	            long totalTime = System.currentTimeMillis() - startTime;

	            int[] snapshot = board.clone();
	            Platform.runLater(() -> {
	                printBoard(snapshot);
	                statusLabel.setText("Solution found!");
					stepLabel.setText("Steps: " + steps);
	                timeLabel.setText("Time: " + totalTime + " ms");
					
	                saveTxt(board, totalTime);
	            });

	            return true;
	        }

	        return false;
	    }

	    for (int col = 0; col < N; col++) {
	        board[row] = col;

	        if (solve(board, row + 1)) {
	            return true; 
	        }
	    }

	    return false;
	}

	private boolean validSolve(int[] board) {

		for (int i = 0; i < N; i++) {
			for (int j = i + 1; j < N; j++) {
				
				// same column
				if (board[i] == board[j])
					return false;

	            // 8 tiles around the queen
				if (Math.abs(i - j) <= 1 && Math.abs(board[i] - board[j]) <= 1)
				    return false;

	            // same zone
	            if (zones[i][board[i]] == zones[j][board[j]])	   
	            	return false;
	        }
	    }
		return true;
	}

	private void printBoard(int[] board) {
		for (int r = 0; r < N; r++) {
			for (int c = 0; c < N; c++) {
				cells[r][c].setText("");
				if (board[r] == c) {
					cells[r][c].setText("Q");
				}
			}
		}
	}
	
	private void saveImage(Stage stage) {
		
		WritableImage image = chessboard.snapshot(null, null);

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Board Image");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PNG Files", "*.png"));

        fileChooser.setInitialFileName("solution.png");

        File file = fileChooser.showSaveDialog(stage);

        if (file != null) {
            try {
				ImageIO.write(SwingFXUtils.fromFXImage(image, null), "png", file);
			} catch (IOException e) {
				e.printStackTrace();
			}
        }
	}
	
	private void saveTxt(int[] board, long totalTime) {

	    try (PrintWriter writer = new PrintWriter("solution.txt")) {

	        for (int row = 0; row < N; row++) {
	            for (int col = 0; col < N; col++) {
	                if (board[row] == col) {
	                    writer.print("#");
	                } else {
	                    writer.print(zones[row][col]);
	                }
	            }
	            writer.println();
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	public static void main(String[] args) {
		launch();
	}
}
