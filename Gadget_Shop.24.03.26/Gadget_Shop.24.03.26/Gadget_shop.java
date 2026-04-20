
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import java.util.ArrayList;

public class Gadget_shop extends Application {

    // arraylist for store gadgets MP3 and Mobile 
    private final ArrayList<Gadget> gadgets = new ArrayList<>();

    // MP3 fields - 1st column
    private final TextField modelField = new TextField();
    private final TextField priceField = new TextField();
    private final TextField weightField = new TextField();
    private final TextField sizeField = new TextField();
    private final TextField mp3_memoryField = new TextField();

    // MP3 Labels - 1st column
    private final Label modelLabel = new Label("MP3 model:");
    private final Label priceLabel = new Label("MP3 Price(GBP):");
    private final Label weightLabel = new Label("MP3 weight:");
    private final Label sizeLabel = new Label("MP3 size:");
    private final Label mp3_memoryLabel = new Label("MP3 memory Mb:");

    //Mobile fields - 2nd column: uses the same positions as MP3 class column
    private final TextField mobileModelField = new TextField();
    private final TextField mobilePriceField = new TextField();
    private final TextField mobileWeightField = new TextField();
    private final TextField mobileSizeField = new TextField();
    private final TextField creditField = new TextField(); 

    // Mobile Labels - 2nd column: uses the same positions as MP3 class column
    private final Label mobileModelLabel = new Label("Mobile model:");
    private final Label mobilePriceLabel = new Label("Mobile Price(GBP):");
    private final Label mobileWeightLabel = new Label("Mobile weight:");
    private final Label mobileSizeLabel = new Label("Mobile size:");
    private final Label creditLabel = new Label("Mobile balance:");

    //Field for gadget position to be able to download music 
    private final TextField gadgetIndexField = new TextField();
    private final Label gadgetIndexLabel = new Label("MP3 Index in Shop");

    // Field for gadget position specifically for Deleting
    private final TextField gadgetIndex2Field = new TextField();
    private final Label gadgetIndex2Label = new Label("MP3 Index in Shop");

    //download music fields and labels
    private final TextField songNameField = new TextField();
    private final TextField songSizeField = new TextField();
    private final Label songNameLabel = new Label("Song name");
    private final Label songSizeLabel = new Label("Song Size");

    //delete music fields and labels
    private final TextField songName2Field = new TextField();
    private final TextField songSize2Field = new TextField();
    private final Label songName2Label = new Label("Song name");
    private final Label songSize2Label = new Label("Song Size");

    // Field for gadget position specifically for Making a Call
    private final TextField mobileIndexField = new TextField();
    private final Label mobileIndexLabel = new Label("Mobile Index in Shop");

    //make a call fields and labels
    private final TextField phoneNumberField = new TextField();
    private final TextField durationField = new TextField();
    private final Label phoneNumberLabel = new Label("Phone number");
    private final Label durationLabel = new Label("Call duration");
    private final Label mobileIndex2Label = new Label ("Mobile Index in Shop");
    private final TextField mobileIndex2Field = new TextField();

    //Contact fields and labels
    private final TextField contactNameField = new TextField();
    private final TextField contactNumberField = new TextField();
    private final Label contactNameLabel = new Label("Contact Name");
    private final Label contactNumberLabel = new Label("Contact Number");

    // Top-up fields
    private final TextField topUpIndexField = new TextField();
    private final TextField amountField = new TextField();
    private final Label topUpIndexLabel = new Label("Mobile Index in Shop");
    private final Label amountLabel = new Label("Top-up amount");

    public int buttonMonitor = 0;//this button is created for tracking the active buttons;

    private final TextArea logArea = new TextArea();// menu bar - left sidebar
    private final TextArea logArea2 = new TextArea();// for text outputs  - bottom area

    @Override
    public void start(Stage stage) {
        Pane root = new Pane();

        // set the style for the menu bar area
        logArea.setLayoutX(10);
        logArea.setLayoutY(10);
        logArea.setPrefWidth(150);
        logArea.setPrefHeight(580);
        logArea.setStyle("-fx-control-inner-background: #565051; "+"-fx-text-fill: #333333; "+"-fx-font-family: 'Consolas'; "+"-fx-border-color: #cccccc;");            

        // set the style for the text area at the bottom field
        Label logHeader = new Label("Gadget Shop Window");
        logHeader.setLayoutX(455);
        logHeader.setLayoutY(295);
        logHeader.setStyle("-fx-font-weight: bold; -fx-font-size: 16px;");

        logArea2.setLayoutX(200);
        logArea2.setLayoutY(320);
        logArea2.setPrefWidth(700);
        logArea2.setPrefHeight(250);
        logArea2.setStyle("-fx-control-inner-background: #ffffff; "+"-fx-text-fill: #000000; "+"-fx-font-family: 'Consolas'; "+"-fx-border-color: #333333;");

        //Position for MP3 column/fields
        //Label modelLabel = new Label("MP3 model:"); 
        modelLabel.setLayoutX(200);
        modelLabel.setLayoutY(10);
        modelField.setLayoutX(200);
        modelField.setLayoutY(30);

        //Label priceLabel = new Label("MP3 Price(GBP):");
        priceLabel.setLayoutX(200);
        priceLabel.setLayoutY(60);
        priceField.setLayoutX(200);
        priceField.setLayoutY(80);

        //Label weightLabel = new Label("MP3 weight:");
        weightLabel.setLayoutX(200);
        weightLabel.setLayoutY(110);
        weightField.setLayoutX(200);
        weightField.setLayoutY(130);

        //Label sizeLabel = new Label("MP3 size:");
        sizeLabel.setLayoutX(200);
        sizeLabel.setLayoutY(160);
        sizeField.setLayoutX(200);
        sizeField.setLayoutY(180);

        //Label mp3_memoryLabel = new Label("MP3 memory:");
        mp3_memoryLabel.setLayoutX(200);
        mp3_memoryLabel.setLayoutY(210);
        mp3_memoryField.setLayoutX(200);
        mp3_memoryField.setLayoutY(230);

        // Positions for Mobile column/fields
        //Label mobileModelLabel = new Label("Mobile model:");
        mobileModelLabel.setLayoutX(200);
        mobileModelLabel.setLayoutY(10);
        mobileModelField.setLayoutX(200);
        mobileModelField.setLayoutY(30);

        //Label mobilePriceLabel = new Label("Mobile Price(GBP):");
        mobilePriceLabel.setLayoutX(200);
        mobilePriceLabel.setLayoutY(60);
        mobilePriceField.setLayoutX(200);
        mobilePriceField.setLayoutY(80);

        //Label mobileWeightLabel = new Label("Mobile weight:");
        mobileWeightLabel.setLayoutX(200);
        mobileWeightLabel.setLayoutY(110);
        mobileWeightField.setLayoutX(200);
        mobileWeightField.setLayoutY(130);

        //Label mobileSizeLabel = new Label("Mobile size:");
        mobileSizeLabel.setLayoutX(200);
        mobileSizeLabel.setLayoutY(160);
        mobileSizeField.setLayoutX(200);
        mobileSizeField.setLayoutY(180);

        //Label creditLabel = new Label("Mobile credit:");
        creditLabel.setLayoutX(200);
        creditLabel.setLayoutY(210);
        creditField.setLayoutX(200);
        creditField.setLayoutY(230);

        // positions for download music label and fields 
        songNameLabel.setLayoutX(200);
        songNameLabel.setLayoutY(10);
        songNameField.setLayoutX(200);
        songNameField.setLayoutY(30);

        songSizeLabel.setLayoutX(200);
        songSizeLabel.setLayoutY(60);
        songSizeField.setLayoutX(200);
        songSizeField.setLayoutY(80);

        gadgetIndexLabel.setLayoutX(200);
        gadgetIndexLabel.setLayoutY(110);
        gadgetIndexField.setLayoutX(200);
        gadgetIndexField.setLayoutY(130);

        // positions for delete music labels and fields 
        songName2Label.setLayoutX(200);
        songName2Label.setLayoutY(10);
        songName2Field.setLayoutX(200);
        songName2Field.setLayoutY(30);

        songSize2Label.setLayoutX(200);
        songSize2Label.setLayoutY(60);
        songSize2Field.setLayoutX(200);
        songSize2Field.setLayoutY(80);

        gadgetIndex2Label.setLayoutX(200);
        gadgetIndex2Label.setLayoutY(110);
        gadgetIndex2Field.setLayoutX(200);
        gadgetIndex2Field.setLayoutY(130);

        // positions for call labels and fields 
        phoneNumberLabel.setLayoutX(200);
        phoneNumberLabel.setLayoutY(10);
        phoneNumberField.setLayoutX(200);
        phoneNumberField.setLayoutY(30);

        durationLabel.setLayoutX(200);
        durationLabel.setLayoutY(60);
        durationField.setLayoutX(200);
        durationField.setLayoutY(80);

        // Moving the Index field to the right (X=400) on the same row as Duration
        mobileIndexLabel.setLayoutX(200); 
        mobileIndexLabel.setLayoutY(110);
        mobileIndexField.setLayoutX(200);
        mobileIndexField.setLayoutY(130);

        // positions for contact labels and fields
        contactNameLabel.setLayoutX(200); 
        contactNameLabel.setLayoutY(10);
        contactNameField.setLayoutX(200); 
        contactNameField.setLayoutY(30);

        contactNumberLabel.setLayoutX(200); 
        contactNumberLabel.setLayoutY(60);
        contactNumberField.setLayoutX(200); 
        contactNumberField.setLayoutY(80);

        mobileIndex2Label.setLayoutX(200); 
        mobileIndex2Label.setLayoutY(110);
        mobileIndex2Field.setLayoutX(200);
        mobileIndex2Field.setLayoutY(130);

        //  positions for top-up fields (same layout as call)
        amountLabel.setLayoutX(200);
        amountLabel.setLayoutY(10);
        amountField.setLayoutX(200);
        amountField.setLayoutY(30);

        topUpIndexLabel.setLayoutX(200);
        topUpIndexLabel.setLayoutY(60);
        topUpIndexField.setLayoutX(200);
        topUpIndexField.setLayoutY(80);

        //Initiall state - all fields are hidden
        setMP3Visible(false);
        setMobileVisible(false);
        setDownloadVisible(false);
        setDeleteVisible(false);
        setCallVisible(false);
        setContactsVisible(false);
        setTopUpVisible(false);

        Button addMP3Button = new Button("Add MP3");
        addMP3Button.setLayoutX(20);
        addMP3Button.setLayoutY(30);
        addMP3Button.setPrefWidth(120);

        Button addMobileButton = new Button("Add Mobile");
        addMobileButton.setLayoutX(20);
        addMobileButton.setLayoutY(180);
        addMobileButton.setPrefWidth(120);

        Button Display_allButton = new Button("Display all gadgets");
        Display_allButton.setLayoutX(20);
        Display_allButton.setLayoutY(380);
        Display_allButton.setPrefWidth(120);

        Button ClearButton = new Button("Clear");
        ClearButton.setLayoutX(20);
        ClearButton.setLayoutY(430);
        ClearButton.setPrefWidth(120);

        Button DownloadButton = new Button("Download music");
        DownloadButton.setLayoutX(20);
        DownloadButton.setLayoutY(80);
        DownloadButton.setPrefWidth(120);

        Button DeleteButton = new Button("Delete music");
        DeleteButton.setLayoutX(20);
        DeleteButton.setLayoutY(130);
        DeleteButton.setPrefWidth(120);

        Button CallButton = new Button("Make a call");
        CallButton.setLayoutX(20);
        CallButton.setLayoutY(230);
        CallButton.setPrefWidth(120);

        Button addContactsButton = new Button("Contacts");
        addContactsButton.setLayoutX(20);
        addContactsButton.setLayoutY(330);
        addContactsButton.setPrefWidth(120);

        //Top-up button
        Button topUpButton = new Button("Top-up balance");
        topUpButton.setLayoutX(20);
        topUpButton.setLayoutY(280);
        topUpButton.setPrefWidth(120);

        Button enterButton = new Button("Enter");
        enterButton.setLayoutX(200);
        enterButton.setLayoutY(292);
        enterButton.setPrefWidth(150);

        // Exit button to close the application
        Button exitButton = new Button("Exit");
        exitButton.setLayoutX(20);
        exitButton.setLayoutY(480);
        exitButton.setPrefWidth(120);

        makeButtonCoreStylable(addMP3Button);
        makeButtonCoreStylable(addMobileButton);
        makeButtonCoreStylable(Display_allButton);
        makeButtonCoreStylable(ClearButton);
        makeButtonStylable(DownloadButton);
        makeButtonStylable(DeleteButton);
        makeButtonStylable(CallButton);
        makeButtonStylable(addContactsButton);
        makeButtonStylable(topUpButton);
        makeButtonCoreStylable(enterButton);
        makeButtonCoreStylable(exitButton);

        addMP3Button.setOnAction(e -> 
                {
                    if (!modelField.isVisible()) {
                        setMP3Visible(true);
                        setMobileVisible(false);
                        setDownloadVisible(false);
                        setDeleteVisible(false);
                        setCallVisible(false);
                        setContactsVisible(false);
                        setTopUpVisible(false);
                        buttonMonitor = 1;
                    } 
            });

        addMobileButton.setOnAction(e -> {
                    //Check if the fields are hidden. If they are, just show them.
                    if (!mobileModelField.isVisible()) {
                        setMobileVisible(true);
                        setMP3Visible(false);
                        setDownloadVisible(false);
                        setDeleteVisible(false);
                        setCallVisible(false);
                        setContactsVisible(false);
                        setTopUpVisible(false);
                        buttonMonitor = 2;
                    } 

            });

        Display_allButton.setOnAction(e -> {

                    // Check if the list is empty first
                    if (gadgets.isEmpty()) {
                        logArea2.appendText("There are no items in the shop.\n");
                    } else {
                        logArea2.clear(); // Clear the old text to avoid confusion
                        logArea2.appendText(">> --- Available Gadgets --- <<\n");

                        //Loop through every gadget in the ArrayList
                        for (int i = 0; i < gadgets.size(); i++) {
                            // Get the current gadget from the list
                            Gadget currentGadget = gadgets.get(i);
                            logArea2.appendText("Gadget Warehouse Number: " + i + "\n");
                            String fullDetails = currentGadget.display(); 
                            logArea2.appendText(fullDetails); 
                            logArea2.appendText(">> ------------------------ <<\n");
                        }
                        logArea2.appendText(">> END OF THE GADGET LIST <<\n");
                        logArea2.appendText(">> ------------------------ <<\n");
                    }
            });
        ClearButton.setOnAction(e -> {
                    clearFields();
                    // Clear log areas
                    logArea.clear();
                    logArea2.clear();
                    setMP3Visible(false);
                    setMobileVisible(false);
                    setDownloadVisible(false);
                    setDeleteVisible(false);
                    setCallVisible(false);
                    setContactsVisible(false);
                    setTopUpVisible(false);
            });

        DownloadButton.setOnAction(e -> {
                    if (!songNameField.isVisible()) {
                        // First click: show fields
                        setDownloadVisible(true); setMP3Visible(false); setMobileVisible(false); 
                        setDeleteVisible(false); setCallVisible(false); setContactsVisible(false);
                        setTopUpVisible(false);
                        buttonMonitor=3;
                    }
            });

        DeleteButton.setOnAction(e -> {
                    if (!songName2Field.isVisible()) {
                        // First click: show the Delete fields
                        setDeleteVisible(true); setMP3Visible(false); setMobileVisible(false); 
                        setDownloadVisible(false); setCallVisible(false); setContactsVisible(false);
                        setTopUpVisible(false);
                        buttonMonitor=4;  
                    }
            });

        CallButton.setOnAction(e -> {
                    if (!phoneNumberField.isVisible()) {
                        // First click: Show the fields
                        setCallVisible(true); setMP3Visible(false); setMobileVisible(false); 
                        setDownloadVisible(false); setDeleteVisible(false); setContactsVisible(false);
                        setTopUpVisible(false);
                        buttonMonitor=5;  
                    }
            });

        addContactsButton.setOnAction(e -> {
                    if (!contactNameField.isVisible()) {
                        // First click: Show fields and hide others
                        setContactsVisible(true); 
                        setMP3Visible(false); 
                        setMobileVisible(false); 
                        setDownloadVisible(false); 
                        setDeleteVisible(false); 
                        setCallVisible(false);
                        setTopUpVisible(false);
                        buttonMonitor=6;
                    }
            });

        topUpButton.setOnAction(e -> {
                    if (!amountField.isVisible()) {
                        setTopUpVisible(true);
                        setMP3Visible(false);
                        setMobileVisible(false);
                        setDownloadVisible(false);
                        setDeleteVisible(false);
                        setCallVisible(false);
                        setContactsVisible(false);
                        buttonMonitor = 7;
                    }
            });

        enterButton.setOnAction(e -> { 
                    switch (buttonMonitor){
                        case 1:
                            if (areFieldsEmpty(modelField, priceField, mp3_memoryField, weightField, sizeField)) {
                                showError("Please fill all MP3 fields!");
                                return;
                            }
                            try {
                                MP3 c = new MP3(modelField.getText(),Double.parseDouble(priceField.getText()),Integer.parseInt(weightField.getText()),sizeField.getText(),Integer.parseInt(mp3_memoryField.getText().trim()));
                                gadgets.add(c);
                                logArea2.appendText("Added MP3: " + c + System.lineSeparator());
                                showSuccess("MP3 added successfully!");
                                clearFields();
                            }
                            catch (Exception ex) {
                                logArea2.appendText("> Error: Invalid input for MP3!\n");
                            }
                            break;
                        case 2:
                            if (areFieldsEmpty(mobileModelField, mobilePriceField, mobileWeightField, mobileSizeField, creditField)) {
                                showError("Please fill all Mobile fields!");
                                return;
                            }
                            try {
                                Mobile b = new Mobile(mobileModelField.getText(),Double.parseDouble(mobilePriceField.getText()),Integer.parseInt(mobileWeightField.getText()),mobileSizeField.getText(),Integer.parseInt(creditField.getText().trim()));
                                gadgets.add(b);
                                clearFields();
                                // text prints to the logArea
                                logArea2.appendText("Added Mobile: " + b + System.lineSeparator());
                                showSuccess("Mobile added successfully!");

                            } catch (NumberFormatException ex) {
                                // This catches empty fields or letters where numbers should be
                                logArea2.appendText("> Error: Invalid input for Mobile.\n");
                            }
                            break;
                        case 3:
                            if (areFieldsEmpty(gadgetIndexField, songNameField, songSizeField)) {
                                showError("Please fill all Download fields!");
                                return;
                            }

                            // Second click: execute download logic
                            try {
                                int index = Integer.parseInt(gadgetIndexField.getText().trim());
                                String songName = songNameField.getText();
                                int songSize = Integer.parseInt(songSizeField.getText().trim());

                                //  Check if index is within the ArrayList bounds
                                if (index >= 0 && index < gadgets.size()) {
                                    Gadget selectedGadget = gadgets.get(index);

                                    // Check if the gadget is an MP3 using 'instanceof'
                                    if (selectedGadget instanceof MP3) {
                                        MP3 myMP3 = (MP3) selectedGadget; // Cast it to MP3 to access download methods

                                        // Call the logic from my MP3 class
                                        String result = myMP3.downloadMusic(songName, songSize);

                                        logArea2.appendText("> Song downloaded to [" + index + "]: " + result + "\n");
                                        showSuccess("Music downloaded successfully!");
                                        clearFields();
                                    } else {
                                        logArea2.appendText("> Error: Gadget at index " + index + " is not an MP3!\n");
                                    }
                                } else {
                                    logArea2.appendText("> Error: Invalid Index. Only 0 to " + (gadgets.size()-1) + " gadgets available.\n");
                                }
                            } catch (NumberFormatException ex) {
                                showError("Please enter valid numbers");
                                //logArea2.appendText("> Error: Index and Size must be numbers!\n");
                            }
                            break;
                        case 4:
                            if (areFieldsEmpty(gadgetIndex2Field, songName2Field, songSize2Field)) {
                                showError("Please fill all Delete fields!");
                                return;
                            }
                            // Second click: execute the deletion
                            try {
                                int index = Integer.parseInt(gadgetIndex2Field.getText().trim());
                                String songName = songName2Field.getText();
                                int songSize = Integer.parseInt(songSize2Field.getText().trim());

                                //Check if the index is valid for our gadget list
                                if (index >= 0 && index < gadgets.size()) {
                                    Gadget selectedGadget = gadgets.get(index);

                                    // Check: Is it an MP3?
                                    if (selectedGadget instanceof MP3) {
                                        MP3 myMP3 = (MP3) selectedGadget; // Cast Gadget to MP3

                                        // Call deleteMusic method from the MP3 class
                                        String result = myMP3.deleteMusic(songName, songSize);
                                        showSuccess("Music deleted successfully!");
                                        logArea2.appendText("> Deleted from [" + index + "]: " + result + "\n");
                                        clearFields();
                                    } else {
                                        logArea2.appendText("> Error: Gadget at index " + index + " is a Mobile, not an MP3!\n");
                                    }
                                } else {
                                    logArea2.appendText("> Error: No gadget found at index " + index + ".\n");
                                }
                            } catch (NumberFormatException ex) {
                                showError("Please enter valid numbers and name for the Index, Size and Song!");
                                //logArea2.appendText("> Error: Please enter numbers for Index and Size.\n");
                            }
                            break;
                        case 5:
                            if (areFieldsEmpty(mobileIndexField, phoneNumberField, durationField)) {
                                showError("Please fill all Call fields!");
                                return;
                            }
                            // Second click: Execute the call logic
                            try {
                                int index = Integer.parseInt(mobileIndexField.getText().trim());
                                String number = phoneNumberField.getText();
                                int duration = Integer.parseInt(durationField.getText().trim());

                                // Check if index is valid
                                if (index < 0 || index >= gadgets.size()) {
                                    showError("No gadget exists at index " + index + ".");
                                    return;
                                }

                                Gadget selectedGadget = gadgets.get(index);
                                //Check if the gadget is actually a Mobile
                                if (selectedGadget instanceof Mobile) {
                                    Mobile myMobile = (Mobile) selectedGadget; // Cast Gadget to Mobile
                                    // Call the makeCall method from the Mobile class
                                    String callStatus = myMobile.makeCall(number, duration); 
                                    // This shows "Call successful" OR "Call failed/low balance" in the window
                                    logArea2.appendText("> " + callStatus + "\n");
                                    //logArea2.appendText("> Outgoing call from Mobile [" + index + "] to " + number + "\n"+"Remaining balance "+credit+"n");
                                    clearFields();
                                    //contactNameField.clear(); contactNumberField.clear();mobileIndexField.clear();gadgetIndex2Field.clear();
                                } else {
                                    showError("The gadget at index " + index + " is an MP3 player. It cannot make calls!");
                                }
                            } catch (NumberFormatException ex) {
                                showError("Invalid input! Index and Duration must be whole numbers.");
                            }
                            break;
                        case 6:
                            if (areFieldsEmpty(mobileIndex2Field, contactNameField, contactNumberField)) {
                                showError("Please fill all Contact fields!");
                                return;
                            }
                            // Second click: Execute logic
                            try {
                                int index = Integer.parseInt(mobileIndex2Field.getText().trim());
                                String name = contactNameField.getText().trim();
                                String number = contactNumberField.getText().trim();
                                // Check if index is valid
                                if (index >= 0 && index < gadgets.size()) {
                                    Gadget selectedGadget = gadgets.get(index);

                                    if (selectedGadget instanceof Mobile) {
                                        Mobile myMobile = (Mobile) selectedGadget;

                                        // Add contact to the specific mobile instance
                                        String result = myMobile.addContact(name, number);
                                        showSuccess("Contact added successfully!");
                                        logArea2.appendText("> " + result + "\n");
                                        logArea2.appendText("--- Contacts for " + myMobile.getModel() + " ---\n");
                                        logArea2.appendText(myMobile.getAllContacts() + "\n");
                                        clearFields();
                                    } else {
                                        showError("Gadget at index " + index + " is not a Mobile!");
                                    }
                                } else {
                                    showError("Invalid Index. Range: 0 to " + (gadgets.size() - 1));
                                }
                            } catch (NumberFormatException ex) {
                                showError("Please enter a valid number for the Mobile Index.");
                            }
                            break;

                        case 7:
                            if (areFieldsEmpty(topUpIndexField, amountField)) {
                                showError("Please fill all Top-up fields!");
                                return;
                            }

                            try {
                                int index = Integer.parseInt(topUpIndexField.getText().trim());
                                int amount = Integer.parseInt(amountField.getText().trim());

                                if (index < 0 || index >= gadgets.size()) {
                                    showError("Invalid index.");
                                    return;
                                }

                                Gadget selectedGadget = gadgets.get(index);

                                if (selectedGadget instanceof Mobile) {
                                    Mobile myMobile = (Mobile) selectedGadget;
                                    String result = myMobile.topUpBalance(amount);
                                    //showSuccess("Balance topped up successfully!");
                                    logArea2.appendText("> Balance topped up for Mobile [" + index + "]\n");
                                    logArea2.appendText("> New balance: " + amount + " min.\n");
                                    showSuccess(result);
                                    clearFields();
                                } else {
                                    showError("Selected gadget is not a Mobile!");
                                }

                            } catch (NumberFormatException ex) {
                                showError("Invalid input! Enter numbers only.");
                            }
                            break;

                    }
            });

        // Exit button action
        exitButton.setOnAction(e -> {

                    // Create a confirmation dialog
                    Alert alert = new Alert(Alert.AlertType.CONFIRMATION);

                    // Title of the dialog window
                    alert.setTitle("Exit Application");

                    // Main message shown to the user
                    alert.setHeaderText("Are you sure you want to exit the Gadget Shop?");

                    // Additional explanation text
                    alert.setContentText("Click OK to exit or Cancel to continue using the program.");

                    // showAndWait() displays the dialog and pauses program execution
                    // until the user clicks a button
                    if (alert.showAndWait().get() == ButtonType.OK) {

                        // If user clicks OK → close the application
                        Platform.exit();
                    }

                    // If Cancel is clicked → nothing happens and program continues
            });

        root.getChildren().addAll(
            logArea,
            logArea2,
            addMP3Button,
            addMobileButton,
            Display_allButton,
            ClearButton,
            DownloadButton,
            DeleteButton,
            CallButton,
            addContactsButton,
            topUpButton,
            modelLabel, 
            modelField, 
            priceLabel, 
            priceField, 
            mp3_memoryLabel, 
            mp3_memoryField, 
            weightLabel, 
            weightField, 
            sizeLabel, 
            sizeField,
            mobileModelLabel,
            mobileModelField,
            mobilePriceLabel,
            mobilePriceField,
            creditLabel,
            creditField,
            mobileWeightLabel,
            mobileWeightField,
            mobileSizeLabel,
            mobileSizeField,
            songNameLabel,
            songNameField,
            songSizeLabel,
            songSizeField,
            songName2Label,
            songName2Field,
            songSize2Label,
            songSize2Field,
            phoneNumberLabel,
            phoneNumberField,
            durationLabel,
            durationField,
            contactNameLabel,
            contactNameField,
            contactNumberLabel,
            contactNumberField,
            gadgetIndexLabel,
            gadgetIndexField,
            gadgetIndex2Label,
            gadgetIndex2Field,
            mobileIndexLabel,
            mobileIndexField,
            mobileIndex2Label,
            mobileIndex2Field,
            amountLabel,
            amountField,
            topUpIndexLabel,
            topUpIndexField,
            logHeader,
            enterButton,
            exitButton
        );

        stage.setScene(new Scene(root, 1000, 600));
        stage.setTitle("Gadget_shop by Anna");
        stage.show();
    }

    private void clearFields()
    { 
        // Clear MP3 fields
        modelField.clear();
        priceField.clear();
        mp3_memoryField.clear();
        weightField.clear();
        sizeField.clear();

        // Clear mobile fields
        mobileModelField.clear();
        mobilePriceField.clear();
        creditField.clear();
        mobileWeightField.clear();
        mobileSizeField.clear();

        // Clear call fields
        phoneNumberField.clear();
        durationField.clear();

        // Clear contacts fields
        contactNameField.clear();
        contactNumberField.clear();

        // Clear index fields
        mobileIndexField.clear();
        mobileIndex2Field.clear();
        gadgetIndexField.clear();
        gadgetIndex2Field.clear();

        //clear download and delete name song fields
        songNameField.clear();
        songSizeField.clear();
        songName2Field.clear();
        songSize2Field.clear();

        // clear top-up fields
        topUpIndexField.clear();
        amountField.clear();

    }
    // Checks if any field in the array is empty
    private boolean areFieldsEmpty(TextField... fields) {//TextField... fields in the method signature — that’s Java varargs.
        for (TextField field : fields) {
            if (field.getText().trim().isEmpty()) {
                return true; // at least one field is empty
            }
        }
        return false; // all fields have text
    }

    private void setMP3Visible(boolean visible)
    {
        modelLabel.setVisible(visible); modelField.setVisible(visible);
        priceLabel.setVisible(visible); priceField.setVisible(visible);
        mp3_memoryLabel.setVisible(visible); mp3_memoryField.setVisible(visible);
        weightLabel.setVisible(visible); weightField.setVisible(visible);
        sizeLabel.setVisible(visible); sizeField.setVisible(visible);
    }

    private void setMobileVisible(boolean visible) 
    {
        mobileModelLabel.setVisible(visible); mobileModelField.setVisible(visible);
        mobilePriceLabel.setVisible(visible); mobilePriceField.setVisible(visible);
        creditLabel.setVisible(visible); creditField.setVisible(visible);
        mobileWeightLabel.setVisible(visible); mobileWeightField.setVisible(visible);
        mobileSizeLabel.setVisible(visible); mobileSizeField.setVisible(visible);
    }

    private void setDownloadVisible(boolean visible) {
        songNameLabel.setVisible(visible); songNameField.setVisible(visible);
        songSizeLabel.setVisible(visible); songSizeField.setVisible(visible);
        gadgetIndexLabel.setVisible(visible); gadgetIndexField.setVisible(visible);
    }

    private void setDeleteVisible(boolean visible) {
        songName2Label.setVisible(visible); songName2Field.setVisible(visible);
        songSize2Label.setVisible(visible); songSize2Field.setVisible(visible);
        gadgetIndex2Label.setVisible(visible); gadgetIndex2Field.setVisible(visible);
    }

    private void setCallVisible(boolean visible) {
        phoneNumberLabel.setVisible(visible); phoneNumberField.setVisible(visible);
        durationLabel.setVisible(visible); durationField.setVisible(visible);
        mobileIndexLabel.setVisible(visible); mobileIndexField.setVisible(visible);
    }

    private void setContactsVisible(boolean visible) {
        contactNameLabel.setVisible(visible); contactNameField.setVisible(visible);
        contactNumberLabel.setVisible(visible); contactNumberField.setVisible(visible);
        mobileIndex2Label.setVisible(visible); mobileIndex2Field.setVisible(visible); // Reuse the mobile index fields for consistency
    }

    private void setTopUpVisible(boolean visible) {
        amountLabel.setVisible(visible); amountField.setVisible(visible);
        topUpIndexLabel.setVisible(visible); topUpIndexField.setVisible(visible);
    }

    // method for setting style to buttons when they on or off
    private void makeButtonStylable(Button button)
    {
        button.setStyle("-fx-background-color: #e0e0e0;-fx-text-fill: black;");
        button.setOnMousePressed(event -> 
                {button.setStyle("-fx-background-color: #00008B; -fx-text-fill: white;");});
        button.setOnMouseReleased(event -> 
                {button.setStyle("-fx-background-color: #e0e0e0; -fx-text-fill: black;"); });
        button.setOnMouseExited(event -> 
                {button.setStyle("-fx-background-color: #e0e0e0; -fx-text-fill: black;"); });
    }

    private void makeButtonCoreStylable(Button button)
    {
        button.setStyle("-fx-background-color: #0d47a1;-fx-text-fill: black;");
        button.setOnMousePressed(event -> 
                {button.setStyle("-fx-background-color: #00008B; -fx-text-fill: white;");});
        button.setOnMouseReleased(event -> 
                {button.setStyle("-fx-background-color: #e0e0e0; -fx-text-fill: black;"); });
        button.setOnMouseExited(event -> 
                {button.setStyle("-fx-background-color: #e0e0e0; -fx-text-fill: black;"); });
    }

    private void showError(String message) 
    {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Input Error");
        alert.setHeaderText(null); // 
        alert.setContentText(message);
        alert.showAndWait(); //This pauses the app until OK clicked
    }

    private void showSuccess(String message) 
    {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) { launch(); }
}
