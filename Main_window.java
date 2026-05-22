package test;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.Glow;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.io.File;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.Random;


public class Main_window extends Application {

	public void Chapter1Code(Stage stage) {
		Pane layout = new Pane();

		List<Compound> reactions = DatabaseLoader.loadReactions();

		Image img = new Image(getClass().getResourceAsStream("chp1.jpg"));
		BackgroundImage bImg = new BackgroundImage(img,
				BackgroundRepeat.NO_REPEAT,
				BackgroundRepeat.NO_REPEAT,
				BackgroundPosition.CENTER,
				new BackgroundSize(1.0, 1.0, true, true, false, true));
		layout.setBackground(new Background(bImg));

		ComboBox<String> chem1Box = new ComboBox<>();
		ComboBox<String> chem2Box = new ComboBox<>();
		chem1Box.setEditable(true);
		chem2Box.setEditable(true);
		for (Compound r : reactions) {
			if (!chem1Box.getItems().contains(r.elementA)) chem1Box.getItems().add(r.elementA);
			if (!chem1Box.getItems().contains(r.elementB)) chem1Box.getItems().add(r.elementB);
			if (!chem2Box.getItems().contains(r.elementA)) chem2Box.getItems().add(r.elementA);
			if (!chem2Box.getItems().contains(r.elementB)) chem2Box.getItems().add(r.elementB);
		}

		// ── "Enter the Moles" label centred between the two spinners ────────────
		Text chemdisplayquantity = new Text(0, 0, "Enter the Moles");
		chemdisplayquantity.setFill(Color.WHITE);
		chemdisplayquantity.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
		// spinners are at translateX 200 and 450, so centre label at ~355
		chemdisplayquantity.setX(340);
		chemdisplayquantity.setY(195); // just above the spinners (translateY=200)

		Spinner<Integer> chem1quantity = new Spinner<>();
		chem1quantity.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 10, 0));
		chem1quantity.setTranslateX(200);
		chem1quantity.setTranslateY(200);
		chem1quantity.setPromptText("Moles");
		chem1quantity.setEditable(true);

		Spinner<Integer> chem2quantity = new Spinner<>();
		chem2quantity.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 10, 0));
		chem2quantity.setTranslateX(450);
		chem2quantity.setTranslateY(200);
		chem2quantity.setEditable(true);

		chem1Box.setLayoutX(200); chem1Box.setLayoutY(120);
		chem1Box.setPromptText("Select Element 1");
		chem2Box.setLayoutX(450); chem2Box.setLayoutY(120);
		chem2Box.setPromptText("Select Element 2");

		// ── Result display centred under the beaker area ─────────────────────────
		Text resultDisplay = new Text(0, 0, "Press Submit when you think you are done");
		resultDisplay.setFill(Color.WHITE);
		resultDisplay.setFont(Font.font("Segoe UI", 18));
		resultDisplay.setX(270);
		resultDisplay.setY(310);

		String[][] compounds = {
				{"Water",            "H",  "O",  "2", "1"},
				{"Salt",             "Na", "Cl", "1", "1"},
				{"Carbon Dioxide",   "C",  "O",  "1", "2"},
				{"Ammonia",          "N",  "H",  "1", "3"},
				{"Methane",          "C",  "H",  "1", "4"},
				{"Iron Oxide",       "Fe", "O",  "2", "3"},
				{"Calcium Oxide",    "Ca", "O",  "1", "1"},
				{"Hydrogen Sulfide", "H",  "S",  "2", "1"},
				{"Sodium Oxide",     "Na", "O",  "2", "1"},
				{"Magnesium Oxide",  "Mg", "O",  "1", "1"},
				{"Potassium Oxide",  "K",  "O",  "2", "1"},
				{"Copper Oxide",     "Cu", "O",  "1", "1"},
				{"Zinc Oxide",       "Zn", "O",  "1", "1"},
				//	{"Lithium Fluoride", "Li", "F",  "1", "1"},
				{"Calcium Chloride", "Ca", "Cl", "1", "2"},
				{"Aluminum Oxide",   "Al", "O",  "2", "3"},
				{"Silicon Dioxide",  "Si", "O",  "1", "2"},
				{"Carbon Monoxide",  "C",  "O",  "1", "1"},
				{"Phosphorus Oxide", "P",  "O",  "2", "5"},
				{"Sulfur Dioxide",   "S",  "O",  "1", "2"},
				{"Nitrogen Oxide",   "N",  "O",  "1", "1"},
				//	{"Barium Oxide",     "Ba", "O",  "1", "1"},
				{"Silver Chloride",  "Ag", "Cl", "1", "1"},
				//	{"Lead Oxide",       "Pb", "O",  "1", "1"},
				//	{"Tin Oxide",        "Sn", "O",  "1", "2"}
		};

		String[] chosen    = compounds[new Random().nextInt(compounds.length)];
		String targetName  = chosen[0];
		String targetElem1 = chosen[1];
		String targetElem2 = chosen[2];
		int    targetMol1  = Integer.parseInt(chosen[3]);
		int    targetMol2  = Integer.parseInt(chosen[4]);

		// ── Title centred at top ─────────────────────────────────────────────────
		Text chemicalselecttitle = new Text(0, 0, "Try to make: " + targetName);
		chemicalselecttitle.setFill(Color.YELLOW);
		chemicalselecttitle.setFont(Font.font("Arial", FontWeight.BOLD, 24));
		chemicalselecttitle.setEffect(new DropShadow(10, Color.web("#FFE000")));
		chemicalselecttitle.setX(300);
		chemicalselecttitle.setY(70);

		// ── Submit button centred between the two combo boxes ────────────────────
		Button mixBtn = new Button("SUBMIT");
		mixBtn.setLayoutX(365); mixBtn.setLayoutY(260);
		mixBtn.setPrefWidth(120);
		mixBtn.setStyle(
				"-fx-background-color: linear-gradient(to bottom, #1a2a4a, #0d1a30);" +
						"-fx-background-radius: 6px;" +
						"-fx-border-color: #00FFCC;" +
						"-fx-border-width: 1.5px;" +
						"-fx-border-radius: 6px;" +
						"-fx-text-fill: #00FFCC;" +
						"-fx-font-weight: bold;" +
						"-fx-font-size: 14px;" +
						"-fx-cursor: hand;" +
						"-fx-effect: dropshadow(gaussian, rgba(0,255,204,0.5), 12, 0.4, 0, 0);"
		);

		Button back = new Button("← Back to Menu");
		back.setLayoutX(20); back.setLayoutY(20);
		back.setStyle(
				"-fx-background-color: linear-gradient(to right, #2c3e50, #1a252f);" +
						"-fx-background-radius: 6px;" +
						"-fx-border-color: rgba(255,255,255,0.3);" +
						"-fx-border-width: 1px;" +
						"-fx-border-radius: 6px;" +
						"-fx-text-fill: white;" +
						"-fx-font-weight: bold;" +
						"-fx-font-size: 12px;" +
						"-fx-cursor: hand;"
		);
		back.setOnAction(event -> StButtonPressed(stage));

		// ── video folder (same as Chapter 2 & 3) ────────────────────────────────
		String videoFolder = "D:\\Programming\\Ecclipse\\Test\\src\\test\\";

		// ── Shared submit logic ───────────────────────────────────────────────────
		Runnable submitAction = () -> {
			String choice1 = chem1Box.getValue();
			String choice2 = chem2Box.getValue();

			if (choice1 != null && choice2 != null) {

				// commit typed spinner value before reading
				chem1quantity.commitValue();
				chem2quantity.commitValue();
				int q1 = chem1quantity.getValue();
				int q2 = chem2quantity.getValue();

				double maxCap = 1.0;
				int totalQuantity = 100;
				//	RB.setLiquidColor(Color.ANTIQUEWHITE, totalQuantity / maxCap);

				Chemical a = new Chemical(choice1, q1, 0);
				Chemical b = new Chemical(choice2, q2, 0);
				//	animateFill(RB, Color.ANTIQUEWHITE, totalQuantity / maxCap);
				Chemical result = a.chemicalmix(b, reactions);
				resultDisplay.setText("Reaction Product: " + result.chemicalname);

				// ── win/lose check ───────────────────────────────────────────────
				boolean normalOrder = choice1.trim().equalsIgnoreCase(targetElem1.trim())
						&& choice2.trim().equalsIgnoreCase(targetElem2.trim())
						&& q1 == targetMol1
						&& q2 == targetMol2;

				boolean reversedOrder = choice1.trim().equalsIgnoreCase(targetElem2.trim())
						&& choice2.trim().equalsIgnoreCase(targetElem1.trim())
						&& q1 == targetMol2
						&& q2 == targetMol1;

				boolean correct = normalOrder || reversedOrder;

				System.out.println("correct=" + correct);
				System.out.println("choice1='" + choice1 + "' q1=" + q1);
				System.out.println("choice2='" + choice2 + "' q2=" + q2);
				System.out.println("target1='" + targetElem1 + "' mol1=" + targetMol1);
				System.out.println("target2='" + targetElem2 + "' mol2=" + targetMol2);

				// ── same approach as Chapter 2 & 3 ──────────────────────────────
				java.io.File videoFile = correct
						? new java.io.File(videoFolder + "Win.mp4")
						: new java.io.File(videoFolder + "You lose .mp4");

				System.out.println("Playing: " + videoFile.getAbsolutePath());
				System.out.println("File exists: " + videoFile.exists());

				if (!videoFile.exists()) {
					System.err.println("FILE NOT FOUND: " + videoFile.getAbsolutePath());
					StButtonPressed(stage);
					return;
				}

				javafx.scene.media.MediaPlayer mp =
						new javafx.scene.media.MediaPlayer(
								new javafx.scene.media.Media(videoFile.toURI().toString()));
				javafx.scene.media.MediaView mv = new javafx.scene.media.MediaView(mp);
				mv.setFitWidth(1300);
				mv.setFitHeight(850);
				mv.setPreserveRatio(false);
				stage.setScene(new Scene(new Pane(mv), 1300, 850));
				mp.play();
				mp.setOnEndOfMedia(() ->
						javafx.application.Platform.runLater(() -> StButtonPressed(stage))
				);

			} else {
				resultDisplay.setText("Please Select the chemicals");
			}
		};

		mixBtn.setOnAction(event -> submitAction.run());

		layout.getChildren().addAll(
				chem1Box, chem2Box, mixBtn,
				chem1quantity, chemdisplayquantity, chem2quantity, back, chemicalselecttitle, resultDisplay
		);

		Scene scene = new Scene(layout, 1300, 850);

		// ── Enter key triggers submit ─────────────────────────────────────────────
		scene.setOnKeyPressed(ke -> {
			if (ke.getCode() == javafx.scene.input.KeyCode.ENTER) {
				submitAction.run();
			}
		});


		stage.setScene(scene);
	}

	public void animateFill(RealBeaker beaker, Color color, double targetLevel) {
		javafx.animation.Timeline timeline = new javafx.animation.Timeline();
		for (int i = 0; i <= 100; i++) {
			double currentStep = i / 100.0;
			double fillValue = currentStep * targetLevel;
			javafx.animation.KeyFrame frame = new javafx.animation.KeyFrame(
					javafx.util.Duration.millis(i * 20),
					e -> beaker.setLiquidColor(color, fillValue)
			);
			timeline.getKeyFrames().add(frame);
		}
		timeline.play();
	}

	//Atomic Filling Begin
	public void Chapter2Code(Stage stage) {
		Pane layout = new Pane();
		// ── counts wrapped in a one-element array so the Runnable can mutate it ──
		// counts[0]=Protons, counts[1]=Neutrons, counts[2]=Electrons
		int[] counts = {0, 0, 0};

		List<Atom> atoms = Arrays.asList(
				new Atom("Hydrogen", 1, 0, 1),
				new Atom("Helium", 2, 2, 2),
				new Atom("Lithium", 3, 4, 3),
				new Atom("Beryllium", 4, 5, 4),
				new Atom("Boron", 5, 6, 5),
				new Atom("Carbon", 6, 6, 6),
				new Atom("Nitrogen", 7, 7, 7),
				new Atom("Oxygen", 8, 8, 8),
				new Atom("Fluorine", 9, 10, 9),
				new Atom("Neon", 10, 10, 10),
				new Atom("Sodium", 11, 12, 11),
				new Atom("Magnesium", 12, 12, 12),
				new Atom("Aluminum", 13, 14, 13),
				new Atom("Silicon", 14, 14, 14),
				new Atom("Phosphorus", 15, 16, 15),
				new Atom("Sulfur", 16, 16, 16),
				new Atom("Chlorine", 17, 18, 17),
				new Atom("Argon", 18, 22, 18),
				new Atom("Potassium", 19, 20, 19),
				new Atom("Calcium", 20, 20, 20)
		);
		Atom targetAtom = atoms.get(new Random().nextInt(atoms.size()));

		// atom.jpg is a dark space/blue background — use bright contrasting colors
		Image img = new Image(getClass().getResourceAsStream("/test/atom.jpg"));
		BackgroundImage bImg = new BackgroundImage(img,
				BackgroundRepeat.NO_REPEAT,
				BackgroundRepeat.NO_REPEAT,
				BackgroundPosition.CENTER,
				new BackgroundSize(1.0, 1.0, true, true, false, true));
		layout.setBackground(new Background(bImg));

		// ── resultText: bright cyan on dark background, visible at all times ─────
		Text resultText = new Text(400, 170, "Press Submit to See The Result");
		resultText.setFill(Color.web("#00FFCC"));
		resultText.setFont(Font.font("Arial", FontWeight.BOLD, 24));
		resultText.setEffect(new DropShadow(10, Color.web("#00FFCC")));

		// ── display title: bright yellow on dark background ───────────────────────
		Text display = new Text(350, 100, "BUILD THE ATOMIC STRUCTURE OF " + targetAtom.name);
		display.setFill(Color.YELLOW);
		display.setFont(Font.font("Arial", FontWeight.BOLD, 24));
		display.setEffect(new DropShadow(10, Color.web("#FFE000")));

		// ── counter: white on dark background ────────────────────────────────────
		Text current = new Text(370, 270, "Protons: " + counts[0] +
				" | Neutrons: " + counts[1] +
				" | Electrons: " + counts[2]);
		current.setFill(Color.WHITE);
		current.setFont(Font.font("Arial", FontWeight.BOLD, 24));
		current.setEffect(new DropShadow(10, Color.web("#FFE000")));

		// Nucleus Area
		Circle circle1 = new Circle(10);
		circle1.setCenterX(660); circle1.setCenterY(485);
		circle1.setStroke(Color.WHITE); circle1.setFill(Color.TRANSPARENT);

		Circle circle2 = new Circle(60);
		circle2.setCenterX(660); circle2.setCenterY(485);
		circle2.setStroke(Color.WHITE); circle2.setFill(Color.TRANSPARENT);

		Circle circle3 = new Circle(100);
		circle3.setCenterX(660); circle3.setCenterY(485);
		circle3.setStroke(Color.WHITE); circle3.setFill(Color.TRANSPARENT);

		Circle circle4 = new Circle(150);
		circle4.setCenterX(660); circle4.setCenterY(485);
		circle4.setStroke(Color.WHITE); circle4.setFill(Color.TRANSPARENT);

		Button proton = new Button("⬤  Proton");
		proton.setLayoutX(470); proton.setLayoutY(650);
		proton.setPrefWidth(110);
		proton.setStyle(
				"-fx-background-color: linear-gradient(to bottom, #e74c3c, #96281b);" +
						"-fx-text-fill: white;" +
						"-fx-font-weight: bold;" +
						"-fx-font-size: 13px;" +
						"-fx-background-radius: 8px;" +
						"-fx-border-color: #ff6b6b;" +
						"-fx-border-width: 1.5px;" +
						"-fx-border-radius: 8px;" +
						"-fx-effect: dropshadow(gaussian, rgba(231,76,60,0.8), 10, 0.4, 0, 0);"
		);
		proton.setOnAction(e -> {
			counts[0]++;
			updateLabels(counts, current);
			drawParticle(layout, Color.YELLOW, counts[0]);
		});

		Button electron = new Button("⬤  Electron");
		electron.setLayoutX(620); electron.setLayoutY(650);
		electron.setPrefWidth(110);
		electron.setStyle(
				"-fx-background-color: linear-gradient(to bottom, #2980b9, #1a5276);" +
						"-fx-text-fill: white;" +
						"-fx-font-weight: bold;" +
						"-fx-font-size: 13px;" +
						"-fx-background-radius: 8px;" +
						"-fx-border-color: #5dade2;" +
						"-fx-border-width: 1.5px;" +
						"-fx-border-radius: 8px;" +
						"-fx-effect: dropshadow(gaussian, rgba(41,128,185,0.8), 10, 0.4, 0, 0);"
		);
		electron.setOnAction(e -> {
			counts[2]++;
			updateLabels(counts, current);
			drawParticle(layout, Color.RED, counts[2]);
		});

		Button neutron = new Button("⬤  Neutron");
		neutron.setLayoutX(770); neutron.setLayoutY(650);
		neutron.setPrefWidth(110);
		neutron.setStyle(
				"-fx-background-color: linear-gradient(to bottom, #606c70, #424b4e);" +
						"-fx-text-fill: white;" +
						"-fx-font-weight: bold;" +
						"-fx-font-size: 13px;" +
						"-fx-background-radius: 8px;" +
						"-fx-border-color: #95a5a6;" +
						"-fx-border-width: 1.5px;" +
						"-fx-border-radius: 8px;" +
						"-fx-effect: dropshadow(gaussian, rgba(149,165,166,0.8), 10, 0.4, 0, 0);"
		);
		neutron.setOnAction(e -> {
			counts[1]++;
			updateLabels(counts, current);
			drawParticle(layout, Color.LIGHTGREY, counts[1]);
		});

		Button back = new Button("← Back to Menu");
		back.setLayoutX(20); back.setLayoutY(20);
		back.setStyle("-fx-background-color: #34495e; -fx-text-fill: white; -fx-font-weight: bold;");
		back.setOnAction(e -> StButtonPressed(stage));

		Button submit = new Button("Submit");
		submit.setLayoutX(620); submit.setLayoutY(720);
		submit.setPrefWidth(100);

		// exact folder where your mp4 files live
		String videoFolder = "D:\\Programming\\Ecclipse\\Test\\src\\test\\";

		proton.setFocusTraversable(false);
		electron.setFocusTraversable(false);
		neutron.setFocusTraversable(false);

		// ── Submit logic — Runnable so both button and Enter key share same path ──
		// targetAtom is effectively final (assigned once from atoms.get(...))
		// counts[] is an int array — array reference is effectively final, elements are mutable
		Runnable submitAction = () -> {
			if (counts[0] == targetAtom.p && counts[1] == targetAtom.n && counts[2] == targetAtom.e) {
				resultText.setText("CORRECT! You built " + targetAtom.name + "!");
				resultText.setFill(Color.LIMEGREEN);
				resultText.setEffect(new DropShadow(10, Color.LIMEGREEN));
				RealBeaker RB = new RealBeaker(100, 100);
				RB.setLayoutX(250); RB.setLayoutY(450);
				animateFill(RB, Color.GOLD, 0.8);
				layout.getChildren().add(RB);

				// ── play Win.mp4 ─────────────────────────────────────────────────
				PauseTransition winDelay = new PauseTransition(Duration.seconds(1.5));
				winDelay.setOnFinished(ev -> {
					java.io.File videoFile = new java.io.File(videoFolder + "Win.mp4");
					if (!videoFile.exists()) {
						System.err.println("Win video not found: " + videoFile.getAbsolutePath());
						StButtonPressed(stage);
						return;
					}
					javafx.scene.media.MediaPlayer mp =
							new javafx.scene.media.MediaPlayer(
									new javafx.scene.media.Media(videoFile.toURI().toString()));
					javafx.scene.media.MediaView mv = new javafx.scene.media.MediaView(mp);
					mv.setFitWidth(1300); mv.setFitHeight(850); mv.setPreserveRatio(false);
					stage.setScene(new Scene(new Pane(mv), 1300, 850));
					mp.play();
					mp.setOnEndOfMedia(() ->
							javafx.application.Platform.runLater(() -> StButtonPressed(stage))
					);
				});
				winDelay.play();

			} else {
				resultText.setText("WRONG! Check your atomic math and try again.");
				resultText.setFill(Color.web("#FF4444"));
				resultText.setEffect(new DropShadow(10, Color.RED));

				// ── play You lose .mp4 ───────────────────────────────────────────
				java.io.File videoFile = new java.io.File(videoFolder + "You lose .mp4");
				if (!videoFile.exists()) {
					System.err.println("Lose video not found: " + videoFile.getAbsolutePath());
					// fallback: just reset after 2 seconds
					PauseTransition pause = new PauseTransition(Duration.seconds(2));
					pause.setOnFinished(event -> {
						resultText.setText("Press Submit to See The Result");
						resultText.setFill(Color.web("#00FFCC"));
						resultText.setEffect(new DropShadow(10, Color.web("#00FFCC")));
						display.setText("Try to make the " + targetAtom.name);
						counts[0] = 0; counts[1] = 0; counts[2] = 0;
						updateLabels(counts, current);
						layout.getChildren().removeIf(node ->
								node instanceof Circle && ((Circle) node).getRadius() == 5);
					});
					pause.play();
					return;
				}
				javafx.scene.media.MediaPlayer mp =
						new javafx.scene.media.MediaPlayer(
								new javafx.scene.media.Media(videoFile.toURI().toString()));
				javafx.scene.media.MediaView mv = new javafx.scene.media.MediaView(mp);
				mv.setFitWidth(1300); mv.setFitHeight(850); mv.setPreserveRatio(false);
				stage.setScene(new Scene(new Pane(mv), 1300, 850));
				mp.play();
				mp.setOnEndOfMedia(() ->
						javafx.application.Platform.runLater(() -> StButtonPressed(stage))
				);
			}
		};

		// ── Wire button AND Enter key to the same Runnable ────────────────────────
		submit.setOnAction(e -> submitAction.run());

		layout.getChildren().addAll(proton, electron, neutron, submit, display,
				resultText, circle1, circle2, circle3, circle4, current, back);

		Scene scene = new Scene(layout, 1300, 850);

		// ── Enter key triggers submit ─────────────────────────────────────────────
		scene.setOnKeyPressed(ke -> {
			if (ke.getCode() == javafx.scene.input.KeyCode.ENTER) {
				submitAction.run();
			}
		});

		stage.setScene(scene);
	}

	private void updateLabels(int[] counts, Text current) {
		current.setText("Protons: " + counts[0] +
				" | Neutrons: " + counts[1] +
				" | Electrons: " + counts[2]);
		current.setFill(Color.WHITE);
	}

	private void drawParticle(Pane layout, Color color, int x) {
		Circle particle = new Circle(5);
		particle.setFill(color);

		if (color == Color.RED) {
			// RED = Electron → placed on orbit rings
			if (x <= 2) {
				double angle = Math.random() * 2 * Math.PI;
				particle.setCenterX(660 + Math.cos(angle) * 60);
				particle.setCenterY(485 + Math.sin(angle) * 60);
			} else if (x > 2 && x <= 10) {
				double angle = Math.random() * 2 * Math.PI;
				particle.setCenterX(660 + Math.cos(angle) * 100);
				particle.setCenterY(485 + Math.sin(angle) * 100);
			} else {
				double angle = Math.random() * 2 * Math.PI;
				particle.setCenterX(660 + Math.cos(angle) * 150);
				particle.setCenterY(485 + Math.sin(angle) * 150);
			}
		} else {
			// YELLOW (Proton) and LIGHTGREY (Neutron) → clustered in nucleus
			particle.setCenterX(660 + (Math.random() * 20 - 10));
			particle.setCenterY(485 + (Math.random() * 20 - 10));
		}

		layout.getChildren().add(particle);
	}

	public void StButtonPressed(Stage stage) {
		Pane StScene = new Pane();

		// Create the Scene first so we can attach the CSS to it
		Scene projectScene = new Scene(StScene, 1300, 850);

		try {
			// Load CSS into the Scene, not the Pane
			projectScene.getStylesheets().add(getClass().getResource("stylechp.css").toExternalForm());
		} catch (Exception e) {
			System.out.println("CSS File not found!");
		}

		Label welcome = new Label("CONTENTS TO BE COVERED");

// Styling: White text, thin modern font, and wide letter spacing
		welcome.setStyle(
				"-fx-text-fill: black; " +
						"-fx-font-size: 32px; " +
						"-fx-font-family: 'Segoe UI'; " + // Or 'Orbitron' if you've loaded it
						"-fx-letter-spacing: 6px; " +           // Spaced out for a premium look
						"-fx-font-weight: bold; " +
						"-fx-opacity: 0.9;"
		);

// Add a "Digital Glow" effect
		Glow titleGlow = new Glow(0.5);
		DropShadow titleShadow = new DropShadow(15, Color.web("#00FFCC")); // Cyan glow
		titleGlow.setInput(titleShadow);
		welcome.setEffect(titleGlow);

// Positioning
		welcome.setLayoutX(220);
		welcome.setLayoutY(100);

		StScene.getChildren().add(welcome);

		// Fixed image path (removed extra backslashes)
		Image img = new Image(getClass().getResourceAsStream("/test/stbuttonpressedimage.png"));
		BackgroundImage bImg = new BackgroundImage(img,
				BackgroundRepeat.NO_REPEAT,
				BackgroundRepeat.NO_REPEAT,
				BackgroundPosition.CENTER,
				new BackgroundSize(1.0, 1.0, true, true, false, true));
		StScene.setBackground(new Background(bImg));

		// --- CHAPTER 1 ---
		Button Chp1 = new Button("CHAPTER 1");
		Chp1.setLayoutX(300); Chp1.setLayoutY(200);
		Chp1.setPrefSize(220, 45); // Adjusted size for better look
		Chp1.getStyleClass().add("beautful-buttom"); // Applied your name
		Chp1.setOnAction(event -> Chapter1Code(stage));

		// --- CHAPTER 2 ---
		Button Chp2 = new Button("CHAPTER 2");
		Chp2.setLayoutX(300); Chp2.setLayoutY(300);
		Chp2.setPrefSize(220, 45);
		Chp2.getStyleClass().add("beautful-buttom"); // Applied your name
		Chp2.setOnAction(event -> Chapter2Code(stage));

		// --- CHAPTER 3 ---
		Button Chp3 = new Button("CHAPTER 3");
		Chp3.setLayoutX(300); Chp3.setLayoutY(400);
		Chp3.setPrefSize(220, 45);
		Chp3.getStyleClass().add("beautful-buttom"); // Applied your name
		Chp3.setOnAction(event -> Chapter3Code(stage));

		//Back button
		Button back= new Button("BACK");
		back.setLayoutX(300); back.setLayoutY(500);
		back.setPrefSize(220, 45);
		back.getStyleClass().add("beautful-buttom"); // Applied your name
		back.setOnAction(event -> showMainContent(stage));

		StScene.getChildren().addAll(Chp1, Chp2, Chp3,back);
		stage.setScene(projectScene);
	}

	// This method handles the second window
	private void showMainContent(Stage stage) {
		Pane root = new Pane();

		// 1. Create the Scene first so we can attach the CSS
		Scene mainScene = new Scene(root, 1300, 850, Color.WHITE);

		// 2. Load the CSS file (Ensure style.css is in the same folder as this Java file)
		try {
// Remove the leading slash since they are in the same folder
			mainScene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
		} catch (Exception e) {
			System.out.println("erro");
		}

		// 3. Setup Background Image
		Image img = new Image(getClass().getResourceAsStream("/test/2ndtimage.jpg"));
		BackgroundImage bImg = new BackgroundImage(img,
				BackgroundRepeat.NO_REPEAT,
				BackgroundRepeat.NO_REPEAT,
				BackgroundPosition.CENTER,
				new BackgroundSize(1.0, 1.0, true, true, false, true));
		root.setBackground(new Background(bImg));

		// 4. Create and Style the "START" Button
		Button stbutton = new Button("START");
		stbutton.setLayoutX(390);
		stbutton.setLayoutY(100);
		stbutton.setPrefSize(200, 50); // Made it slightly taller for the "beautiful" look
		stbutton.setCache(true);
		stbutton.setCacheHint(javafx.scene.CacheHint.SPEED);
		// APPLY THE CSS CLASS HERE
		stbutton.getStyleClass().add("beautiful-button");

		stbutton.setOnAction(e -> {
			System.out.println("Starting the project...");
			StButtonPressed(stage);
		});

		// 5. Setup other buttons (apply same style class if desired)
		Button endbutton = new Button("ABOUT");
		endbutton.setLayoutX(390);
		endbutton.setLayoutY(200);
		endbutton.setPrefSize(200, 30);
		endbutton.getStyleClass().add("beautiful-button"); // Styled same as Start
		endbutton.setOnAction(event->aboutWindow(stage));
		Button exitbutton = new Button("EXIT");
		exitbutton.setLayoutX(390);
		exitbutton.setLayoutY(300);
		exitbutton.setPrefSize(200, 30);
		exitbutton.getStyleClass().add("beautiful-button"); // Styled same as Start

		exitbutton.setOnAction(event -> stage.close());

		// 6. Finalize and Show
		root.getChildren().addAll(stbutton, endbutton, exitbutton);
		root.requestFocus();
		stage.setTitle("Chemistry Projects");
		stage.setScene(mainScene);
		stage.show();
	}

	public void Chapter3Code(Stage stage) {
		Pane layout = new Pane();
		Image img = new Image(getClass().getResourceAsStream("pht.png"));
		BackgroundImage bImg = new BackgroundImage(img,
				BackgroundRepeat.NO_REPEAT,
				BackgroundRepeat.NO_REPEAT,
				BackgroundPosition.CENTER,
				new BackgroundSize(1.0, 1.0, true, true, false, true));
		layout.setBackground(new Background(bImg));

		// ── currentPH wrapped in array so Runnable can read/compare it ───────────
		final double[] currentPH = {7.0};
		Random rand = new Random();
		// targetPH also wrapped in array so Runnable captures the array (effectively final)
		final double[] targetPHHolder = { rand.nextInt(13) + 0.5 };
		final int[] hintsLeft = {3}; // hint counter

		RealBeaker solution = new RealBeaker(100, 100);
		solution.setLayoutX(400); solution.setLayoutY(200);
		solution.setLiquidColor(Color.LIGHTGREEN, 50);

		// pht.png is a dark/teal lab background — yellow stands out well
		Text goalText = new Text(200, 50, "GOAL: Reach pH " + targetPHHolder[0]);
		goalText.setFill(Color.YELLOW);
		goalText.setFont(Font.font("Arial", FontWeight.BOLD, 24));
		goalText.setEffect(new DropShadow(10, Color.web("#FFE000")));

		// ── instruction text: bright cyan on dark background ─────────────────────
		Text text = new Text(160, 150, "Press Submit when you think you achieved it");
		text.setFill(Color.web("#00FFCC"));
		text.setFont(Font.font("Verdana", FontWeight.BOLD, 22));
		text.setEffect(new DropShadow(8, Color.web("#00FFCC")));

		// hint display text — shows pH briefly when hint clicked
		Text hintDisplay = new Text(660, 430, "");
		hintDisplay.setFill(Color.web("#a569bd"));
		hintDisplay.setFont(Font.font("Verdana", FontWeight.BOLD, 20));

		// hint counter label shown on the button
		Button hintBtn = new Button("💡 Hints Left: 3");
		hintBtn.setLayoutX(700); hintBtn.setLayoutY(500);
		hintBtn.setPrefWidth(160);
		hintBtn.setStyle(
				"-fx-background-color: linear-gradient(to bottom, #7d3c98, #5b2c6f);" +
						"-fx-background-radius: 8px;" +
						"-fx-border-color: #a569bd;" +
						"-fx-border-width: 1.5px;" +
						"-fx-border-radius: 8px;" +
						"-fx-text-fill: white;" +
						"-fx-font-weight: bold;" +
						"-fx-font-size: 13px;" +
						"-fx-cursor: hand;" +
						"-fx-effect: dropshadow(gaussian, rgba(165,105,189,0.7), 12, 0.4, 0, 0);"
		);
		hintBtn.setOnAction(e -> {
			if (hintsLeft[0] > 0) {
				hintsLeft[0]--;
				hintDisplay.setText("Current pH: " + String.format("%.1f", currentPH[0]));
				hintBtn.setText("💡 Hints Left: " + hintsLeft[0]);
				if (hintsLeft[0] == 0) {
					hintBtn.setStyle(
							"-fx-background-color: linear-gradient(to bottom, #4a235a, #2c1040);" +
									"-fx-background-radius: 8px;" +
									"-fx-border-color: #6c3483;" +
									"-fx-border-width: 1.5px;" +
									"-fx-border-radius: 8px;" +
									"-fx-text-fill: rgba(255,255,255,0.4);" +
									"-fx-font-weight: bold;" +
									"-fx-font-size: 13px;" +
									"-fx-cursor: default;" +
									"-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 4, 0.1, 0, 0);"
					);
					hintBtn.setDisable(true);
				}
				// auto-hide hint text after 3 seconds
				PauseTransition hideHint = new PauseTransition(Duration.seconds(3));
				hideHint.setOnFinished(ev -> hintDisplay.setText(""));
				hideHint.play();
			}
		});

		// ── Acid buttons (red tones) ─────────────────────────────────────────────
		Button addAcid = new Button("🍋 Lemon Juice  ");
		addAcid.setLayoutX(220); addAcid.setLayoutY(390);
		addAcid.setPrefWidth(210);
		addAcid.setStyle(
				"-fx-background-color: linear-gradient(to bottom, #c0392b, #8e1a0e);" +
						"-fx-background-radius: 8px;" +
						"-fx-border-color: #ff4444;" +
						"-fx-border-width: 1.5px;" +
						"-fx-border-radius: 8px;" +
						"-fx-text-fill: white;" +
						"-fx-font-weight: bold;" +
						"-fx-font-size: 13px;" +
						"-fx-cursor: hand;" +
						"-fx-effect: dropshadow(gaussian, rgba(255,50,50,0.6), 12, 0.4, 0, 0);"
		);
		addAcid.setOnAction(e -> {
			if (currentPH[0] > 0) currentPH[0] -= 1.0;
			updatePhUI(currentPH[0], solution);
		});

		Button addmildAcid = new Button("🍷 Vinegar ");
		addmildAcid.setLayoutX(220); addmildAcid.setLayoutY(450);
		addmildAcid.setPrefWidth(210);
		addmildAcid.setStyle(
				"-fx-background-color: linear-gradient(to bottom, #922b21, #641707);" +
						"-fx-background-radius: 8px;" +
						"-fx-border-color: #cd6155;" +
						"-fx-border-width: 1.5px;" +
						"-fx-border-radius: 8px;" +
						"-fx-text-fill: white;" +
						"-fx-font-weight: bold;" +
						"-fx-font-size: 13px;" +
						"-fx-cursor: hand;" +
						"-fx-effect: dropshadow(gaussian, rgba(192,57,43,0.6), 12, 0.4, 0, 0);"
		);
		addmildAcid.setOnAction(e -> {
			if (currentPH[0] > 0) currentPH[0] -= 0.5;
			updatePhUI(currentPH[0], solution);
		});

		// ── Base buttons (blue tones) ────────────────────────────────────────────
		Button addBase = new Button("🧼 Soap ");
		addBase.setLayoutX(460); addBase.setLayoutY(390);
		addBase.setPrefWidth(210);
		addBase.setStyle(
				"-fx-background-color: linear-gradient(to bottom, #1a5276, #0d3349);" +
						"-fx-background-radius: 8px;" +
						"-fx-border-color: #3498db;" +
						"-fx-border-width: 1.5px;" +
						"-fx-border-radius: 8px;" +
						"-fx-text-fill: white;" +
						"-fx-font-weight: bold;" +
						"-fx-font-size: 13px;" +
						"-fx-cursor: hand;" +
						"-fx-effect: dropshadow(gaussian, rgba(52,152,219,0.6), 12, 0.4, 0, 0);"
		);
		addBase.setOnAction(e -> {
			if (currentPH[0] < 14) currentPH[0] += 1.0;
			updatePhUI(currentPH[0], solution);
		});

		Button addmildBase = new Button("🧪 Liquid Ammonia  ");
		addmildBase.setLayoutX(460); addmildBase.setLayoutY(450);
		addmildBase.setPrefWidth(210);
		addmildBase.setStyle(
				"-fx-background-color: linear-gradient(to bottom, #154360, #0a2740);" +
						"-fx-background-radius: 8px;" +
						"-fx-border-color: #2e86c1;" +
						"-fx-border-width: 1.5px;" +
						"-fx-border-radius: 8px;" +
						"-fx-text-fill: white;" +
						"-fx-font-weight: bold;" +
						"-fx-font-size: 13px;" +
						"-fx-cursor: hand;" +
						"-fx-effect: dropshadow(gaussian, rgba(46,134,193,0.6), 12, 0.4, 0, 0);"
		);
		addmildBase.setOnAction(e -> {
			if (currentPH[0] < 14) currentPH[0] += 0.5;
			updatePhUI(currentPH[0], solution);
		});

		// ── Back button ──────────────────────────────────────────────────────────
		Button back = new Button("← Back to Menu");
		back.setLayoutX(20); back.setLayoutY(20);
		back.setStyle(
				"-fx-background-color: linear-gradient(to right, #08315a, #051f3a);" +
						"-fx-background-radius: 6px;" +
						"-fx-border-color: rgba(255,255,255,0.3);" +
						"-fx-border-width: 1px;" +
						"-fx-border-radius: 6px;" +
						"-fx-text-fill: white;" +
						"-fx-font-weight: bold;" +
						"-fx-font-size: 12px;" +
						"-fx-cursor: hand;"
		);
		back.setOnAction(event -> StButtonPressed(stage));

		// ── Submit button ────────────────────────────────────────────────────────
		Button submit = new Button("SUBMIT");
		submit.setLayoutX(400); submit.setLayoutY(530);
		submit.setPrefWidth(120);
		submit.setStyle(
				"-fx-background-color: linear-gradient(to bottom, #1a2a4a, #0d1a30);" +
						"-fx-background-radius: 6px;" +
						"-fx-border-color: #00FFCC;" +
						"-fx-border-width: 1.5px;" +
						"-fx-border-radius: 6px;" +
						"-fx-text-fill: #00FFCC;" +
						"-fx-font-weight: bold;" +
						"-fx-font-size: 14px;" +
						"-fx-cursor: hand;" +
						"-fx-effect: dropshadow(gaussian, rgba(0,255,204,0.5), 12, 0.4, 0, 0);"
		);

		String videoFolder = "D:\\Programming\\Ecclipse\\Test\\src\\test\\";



		// ── Submit logic — Runnable so both button and Enter key share same path ──
		// currentPH and targetPHHolder are double[] arrays — references are effectively final
		Runnable submitAction = () -> {
			if (currentPH[0] == targetPHHolder[0]) {
				text.setText("WELL DONE! You nailed it!");
				text.setFill(Color.LIMEGREEN);
				text.setEffect(new DropShadow(10, Color.LIMEGREEN));

				java.io.File videoFile = new java.io.File(videoFolder + "Win.mp4");
				if (!videoFile.exists()) {
					System.err.println("Win video not found: " + videoFile.getAbsolutePath());
					StButtonPressed(stage);
					return;
				}
				javafx.scene.media.MediaPlayer mp =
						new javafx.scene.media.MediaPlayer(
								new javafx.scene.media.Media(videoFile.toURI().toString()));
				javafx.scene.media.MediaView mv = new javafx.scene.media.MediaView(mp);
				mv.setFitWidth(1300); mv.setFitHeight(850); mv.setPreserveRatio(false);
				stage.setScene(new Scene(new Pane(mv), 1300, 850));
				mp.play();
				mp.setOnEndOfMedia(() ->
						javafx.application.Platform.runLater(() -> StButtonPressed(stage))
				);

			} else {
				text.setText("WRONG! Try to reach pH " + targetPHHolder[0]);
				text.setFill(Color.web("#FF4444"));
				text.setEffect(new DropShadow(10, Color.RED));

				java.io.File videoFile = new java.io.File(videoFolder + "You lose .mp4");
				if (!videoFile.exists()) {
					System.err.println("Lose video not found: " + videoFile.getAbsolutePath());
					PauseTransition pause = new PauseTransition(Duration.seconds(2));
					pause.setOnFinished(event -> {
						text.setText("Press Submit when you think you achieved it");
						text.setFill(Color.web("#00FFCC"));
						text.setEffect(new DropShadow(8, Color.web("#00FFCC")));
						currentPH[0] = 7;
						updatePhUI(currentPH[0], solution);
					});
					pause.play();
					return;
				}
				javafx.scene.media.MediaPlayer mp =
						new javafx.scene.media.MediaPlayer(
								new javafx.scene.media.Media(videoFile.toURI().toString()));
				javafx.scene.media.MediaView mv = new javafx.scene.media.MediaView(mp);
				mv.setFitWidth(1300); mv.setFitHeight(850); mv.setPreserveRatio(false);
				stage.setScene(new Scene(new Pane(mv), 1300, 850));

				mp.play();
				mp.setOnEndOfMedia(() ->
						javafx.application.Platform.runLater(() -> StButtonPressed(stage))
				);
			}
		};

		// ── Wire button AND Enter key to the same Runnable ────────────────────────
		submit.setOnAction(e -> submitAction.run());

		layout.getChildren().addAll(
				solution, goalText, addAcid, addBase,
				back, addmildAcid, addmildBase,
				hintBtn, hintDisplay, text, submit
		);

		addBase.setFocusTraversable(false);
		addAcid.setFocusTraversable(false);
		addmildAcid.setFocusTraversable(false);
		addmildBase.setFocusTraversable(false);
		hintBtn.setFocusTraversable(false);

		Scene scene = new Scene(layout, 1300, 850);

		// ── Enter key triggers submit ─────────────────────────────────────────────
		scene.setOnKeyPressed(ke -> {
			if (ke.getCode() == javafx.scene.input.KeyCode.ENTER) {
				submitAction.run();
			}
		});

		stage.setScene(scene);
	}

	private void updatePhUI(double ph, RealBeaker liquid) {
		Color beakerColor;
		if      (ph <= 0)  beakerColor = Color.web("#FFD700");
		else if (ph <= 1)  beakerColor = Color.web("#FFA500");
		else if (ph <= 2)  beakerColor = Color.web("#FF7F00");
		else if (ph <= 3)  beakerColor = Color.web("#FF4500");
		else if (ph <= 4)  beakerColor = Color.web("#FF2200");
		else if (ph <= 5)  beakerColor = Color.web("#CC0000");
		else if (ph <= 6)  beakerColor = Color.web("#AA3300");
		else if (ph <= 7)  beakerColor = Color.web("#66BB33");
		else if (ph <= 8)  beakerColor = Color.web("#009966");
		else if (ph <= 9)  beakerColor = Color.web("#007799");
		else if (ph <= 10) beakerColor = Color.web("#005588");
		else if (ph <= 11) beakerColor = Color.web("#003399");
		else if (ph <= 12) beakerColor = Color.web("#220099");
		else if (ph <= 13) beakerColor = Color.web("#440077");
		else               beakerColor = Color.web("#330055");
		liquid.setLiquidColor(beakerColor, 100);
	}

	public void start(Stage stage) {
		// ── Taskbar / window icon ─────────────────────────────────────────────────
		stage.getIcons().add(new Image(getClass().getResourceAsStream("icon.png")));

		// 1. Music Setup
		String musicPath = "test/lab_music.mp3";
		Media hit = new Media(new File(musicPath).toURI().toString());
		MediaPlayer mediaPlayer = new MediaPlayer(hit);
		mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
		mediaPlayer.setVolume(0.1);
		//mediaPlayer.setVolume();
		mediaPlayer.play();

		// 2. Background Setup
		Image img = new Image(getClass().getResourceAsStream("/test/titlepage.jpg"));
		ImageView backgroundView = new ImageView(img);
		backgroundView.setFitWidth(1300);
		backgroundView.setFitHeight(850);
		backgroundView.setPreserveRatio(false);

		// 3. Title with Effects
		Text title = new Text("THE ATOMIC LAB");
		title.setFont(Font.font("Arial", FontWeight.BOLD, 60));
		title.setFill(Color.WHITE);


		// 4. Unique Name Stack (Center)
		Label devLabel = new Label("MUHAMMAD AZEEM");
		devLabel.setStyle("-fx-text-fill: white; -fx-font-size: 24px; -fx-font-weight: bold; -fx-letter-spacing: 4px;");
		devLabel.setTranslateY(24);




		Rectangle divider = new Rectangle(200, 1.5);
		divider.setFill(Color.web("#00FFCC"));// Neon Cyan
		divider.setTranslateY(30);
		divider.setEffect(new Glow(1.0));

		Label profLabel = new Label("PROFESSOR. JAUDAT MAMOON");
		profLabel.setStyle("-fx-text-fill: rgba(255, 255, 255, 0.7); -fx-font-size: 24px; -fx-font-style: bold;");
		VBox namesStack = new VBox(8, devLabel, divider, profLabel);
		profLabel.setTranslateY(50);
		//namesStack.setTranslateY();
		namesStack.setAlignment(Pos.CENTER);

		// Group Title and Names together for the center of the screen
		VBox titleGroup = new VBox(15, title, namesStack);
		titleGroup.setAlignment(Pos.CENTER);
		// 5. Progress Bar & Percentage (Bottom)
		Label percentLabel = new Label("0%");
		percentLabel.setStyle("-fx-text-fill: white; -fx-font-size: 22px; -fx-font-weight: bold;");

		ProgressBar pb = new ProgressBar(0);
		pb.setPrefWidth(700);
		pb.setPrefHeight(15);
		pb.getStyleClass().add("neon-bar");

		VBox bottomInfo = new VBox(12, percentLabel, pb);
		bottomInfo.setAlignment(Pos.BOTTOM_CENTER);
		bottomInfo.setPadding(new Insets(0, 0, 80, 0)); // Lifted slightly from bottom

		// 6. Final Scene Assembly
		StackPane root = new StackPane(backgroundView, titleGroup, bottomInfo);
		Scene splashScene = new Scene(root, 1300, 850);

		// Load CSS
		var css = getClass().getResource("/test/bar.css");
		if (css != null) {
			splashScene.getStylesheets().add(css.toExternalForm());
		}

		stage.setScene(splashScene);
		stage.setTitle("Welcome");
		stage.show();

		// 7. Animations
		Timeline progressTimeline = new Timeline(
				new KeyFrame(Duration.ZERO, new KeyValue(pb.progressProperty(), 0)),
				new KeyFrame(Duration.seconds(5), new KeyValue(pb.progressProperty(), 1))
		);

		pb.progressProperty().addListener((obs, oldVal, newVal) -> {
			int percentage = (int) (newVal.doubleValue() * 100);
			percentLabel.setText(percentage + "%");
		});

		progressTimeline.play();

		PauseTransition delay = new PauseTransition(Duration.seconds(5.5)); // Added 0.5s buffer
		delay.setOnFinished(event -> showMainContent(stage));
		delay.play();
	}

	public void aboutWindow(Stage aboutStage) {
		aboutStage.setTitle("About the Game");

		// Main container with dark theme styling
		VBox layout = new VBox(20);
		layout.setPadding(new Insets(30));
		layout.setAlignment(Pos.TOP_LEFT);
		// Deep dark background
		Image img = new Image(getClass().getResourceAsStream("ABOUT.jpg"));
		BackgroundImage bImg = new BackgroundImage(img,
				BackgroundRepeat.NO_REPEAT,
				BackgroundRepeat.NO_REPEAT,
				BackgroundPosition.CENTER,
				new BackgroundSize(1.0, 1.0, true, true, false, true));
		layout.setBackground(new Background(bImg));
		// Text Styles
		String nameStyle = "-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #00d4ff;";
		//String profStyle = "-fx-font-size: 16px; -fx-font-style: italic; -fx-text-fill: #bbbbbb;";
		String headingStyle = "-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #ffffff; -fx-underline: true;";
		String bodyStyle = "-fx-font-size: 14px; -fx-text-fill: #e0e0e0; -fx-line-spacing: 5px;";
		String chapterHeader = "-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #ff9d00;";

		// 1. Creator & Professor Info
		Label creatorName = new Label("Creator: Muhammad Azeem ud din Babar");
		creatorName.setStyle(nameStyle);

		Label professorName = new Label("Supervised by: Professor Jaudat Mamoon");
		professorName.setStyle(nameStyle);

		// 2. Game Title & Philosophy
		Label gameHeading = new Label("Project: Catalyst - The Ultimate Learning Odyssey");
		gameHeading.setStyle(headingStyle);

		Label philosophy = new Label(
				"This game is designed to help people attain knowledge while having fun. " +
						"It presents the art that learning is not just from books; it can be attained via gameplay. " +
						"This project serves as a live example proving that games are not a wastage of time—" +
						"they are powerful environments for deep learning and scientific discovery."
		);
		philosophy.setStyle(bodyStyle);
		philosophy.setWrapText(true);
		philosophy.setMaxWidth(1300);
		// 3. Game Contents
		Label contentsHeader = new Label("Game Chapters");
		contentsHeader.setStyle(headingStyle);

		// Chapter 1
		Label ch1Title = new Label("Chapter 1: Molecular Synthesis");
		ch1Title.setStyle(chapterHeader);
		Label ch1Desc = new Label(
				"Players receive a chemical formula and must calculate the exact moles of compounds needed. " +
						"Select your chemicals and press 'Mix' to see the reaction come to life."
		);
		ch1Desc.setStyle(bodyStyle);
		ch1Desc.setWrapText(true);

		// Chapter 2
		Label ch2Title = new Label("Chapter 2: The Quantum Realm");
		ch2Title.setStyle(chapterHeader);
		Label ch2Desc = new Label(
				"Dive into atomic structures. You are given an atom and must determine the exact number of " +
						"protons, neutrons, and electrons, while mastering the random filling of quantum states."
		);
		ch2Desc.setStyle(bodyStyle);
		ch2Desc.setWrapText(true);

		// Final Level
		Label finalTitle = new Label("Final Level: The pH Precision Lab");
		finalTitle.setStyle(chapterHeader);
		Label finalDesc = new Label(
				"The most tricky challenge: You are given a solution with a specific pH and a target goal. " +
						"Mix various products to raise or lower the pH. Achieve the target and submit your results!"
		);
		finalDesc.setStyle(bodyStyle);
		finalDesc.setWrapText(true);

		Button back= new Button("BACK");
		VBox.setMargin(back,new Insets(40,0,0,500));
		back.setPrefSize(220, 45);//
		back.setOnAction(event -> showMainContent(aboutStage));
		back.setStyle(
				"-fx-background-color: linear-gradient(to bottom, #7d3c98, #5b2c6f);" +
						"-fx-background-radius: 8px;" +
						"-fx-border-color: #a569bd;" +
						"-fx-border-width: 1.5px;" +
						"-fx-border-radius: 8px;" +
						"-fx-text-fill: white;" +
						"-fx-font-weight: bold;" +
						"-fx-font-size: 13px;" +
						"-fx-cursor: hand;" +
						"-fx-effect: dropshadow(gaussian, rgba(165,105,189,0.7), 12, 0.4, 0, 0);"
		);

		// Assembly
		layout.getChildren().addAll(
				creatorName, professorName, new Separator(),
				gameHeading, philosophy, new Separator(),
				contentsHeader,
				ch1Title, ch1Desc,
				ch2Title, ch2Desc,
				finalTitle, finalDesc,back
		);

		Scene scene = new Scene(layout, 1300, 850);
		aboutStage.setScene(scene);
		aboutStage.show();
	}

	public static void main(String[] args) {
		launch(args);
	}
}