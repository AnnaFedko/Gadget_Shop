
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import java.util.ArrayList;
/**
 * Main JavaFX application class representing a Gadget Shop GUI. 
 * This class allows the user to:
 * - Add MP3 players and Mobile phones
 * - Display all gadgets stored in the shop
 * - Download/delete music on MP3 devices
 * - Make calls, add contacts, and top-up balance on mobiles
 * The class manages:
 * - A list of gadgets (ArrayList<Gadget>)
 * - All UI components (TextFields, Labels, Buttons, TextAreas)
 * - User interactions and validation
 */

public class Gadget_shop extends Application {
    /**
     * Stores all gadgets (both MP3 and Mobile objects).
     * Acts as the "database" of the shop.
     */

    // arraylist for store gadgets: MP3 and Mobile 
    private final ArrayList<Gadget> gadgets = new ArrayList<>();

    // MP3 INPUT FIELDS & LABELS
    //Text fields for MP3 input data 
    private final TextField modelField = new TextField();
    private final TextField priceField = new TextField();
    private final TextField weightField = new TextField();
    private final TextField sizeField = new TextField();
    private final TextField mp3_memoryField = new TextField();

    //Labels describing MP3 input fields 
    private final Label modelLabel = new Label("MP3 model:");
    private final Label priceLabel = new Label("MP3 Price(GBP):");
    private final Label weightLabel = new Label("MP3 weight:");
    private final Label sizeLabel = new Label("MP3 size:");
    private final Label mp3_memoryLabel = new Label("MP3 memory Mb:");

    //MOBILE INPUT FIELDS & LABELS
    //Text fields for Mobile input data
    private final TextField mobileModelField = new TextField();
    private final TextField mobilePriceField = new TextField();
    private final TextField mobileWeightField = new TextField();
    private final TextField mobileSizeField = new TextField();
    private final TextField creditField = new TextField(); 

    //Labels describing Mobile input fields
    private final Label mobileModelLabel = new Label("Mobile model:");
    private final Label mobilePriceLabel = new Label("Mobile Price(GBP):");
    private final Label mobileWeightLabel = new Label("Mobile weight:");
    private final Label mobileSizeLabel = new Label("Mobile size:");
    private final Label creditLabel = new Label("Mobile balance:");

    //OPERATION INPUT FIELDS
    //Field for gadget position to be able to download music 
    //Used to identify which gadget (by index) is being operated on
    private final TextField gadgetIndexField = new TextField();
    private final Label gadgetIndexLabel = new Label("MP3 Index in Shop");

    // Field for gadget position specifically for Deleting music
    //Used to identify which gadget (by index) is being operated on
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

    // Top-up fields and labels
    private final TextField topUpIndexField = new TextField();
    private final TextField amountField = new TextField();
    private final Label topUpIndexLabel = new Label("Mobile Index in Shop");
    private final Label amountLabel = new Label("Top-up amount");
    /**
     * Tracks which button/action is currently active.
     * This determines what the "Enter" button will do.
     * 
     * Values:
     * 0 = none
     * 1 = add MP3
     * 2 = add Mobile
     * 3 = download music
     * 4 = delete music
     * 5 = make call
     * 6 = add contacts
     * 7 = top-up
     */
    public int buttonMonitor = 0;//this button is created for tracking the active buttons for ENTER logic;

    private final TextArea logArea = new TextArea();// Left sidebar area (menu display / unused log area)
    private final TextArea logArea2 = new TextArea();// Main output area where results are displayed 

    /**
     * Main JavaFX start method.
     * Initializes UI components, layouts, and event handlers.
     */
    @Override
    public void start(Stage stage) {
        Pane root = new Pane();
        //TEXT AREAS (OUTPUT DISPLAY)

        // set the style for the menu bar area - Left sidebar
        logArea.setLayoutX(10);
        logArea.setLayoutY(10);
        logArea.setPrefWidth(150);
        logArea.setPrefHeight(580);
        logArea.setStyle("-fx-control-inner-background: #565051; "+"-fx-text-fill: #333333; "+"-fx-font-family: 'Consolas'; "+"-fx-border-color: #cccccc;");            

        // set the Header of the output area
        Label logHeader = new Label("Gadget Shop Window");
        logHeader.setLayoutX(455);
        logHeader.setLayoutY(295);
        logHeader.setStyle("-fx-font-weight: bold; -fx-font-size: 16px;");

        // set the style for the output area at the bottom field
        logArea2.setLayoutX(200);
        logArea2.setLayoutY(320);
        logArea2.setPrefWidth(700);
        logArea2.setPrefHeight(250);
        logArea2.setStyle("-fx-control-inner-background: #ffffff; "+"-fx-text-fill: #000000; "+"-fx-font-family: 'Consolas'; "+"-fx-border-color: #333333;");

        //Position for MP3 column/fields
        //model positions
        modelLabel.setLayoutX(200);
        modelLabel.setLayoutY(10);
        modelField.setLayoutX(200);
        modelField.setLayoutY(30);

        //price positions
        priceLabel.setLayoutX(200);
        priceLabel.setLayoutY(60);
        priceField.setLayoutX(200);
        priceField.setLayoutY(80);

        //weight positions
        weightLabel.setLayoutX(200);
        weightLabel.setLayoutY(110);
        weightField.setLayoutX(200);
        weightField.setLayoutY(130);

        //size positions
        sizeLabel.setLayoutX(200);
        sizeLabel.setLayoutY(160);
        sizeField.setLayoutX(200);
        sizeField.setLayoutY(180);

        //mp3_memory positions
        mp3_memoryLabel.setLayoutX(200);
        mp3_memoryLabel.setLayoutY(210);
        mp3_memoryField.setLayoutX(200);
        mp3_memoryField.setLayoutY(230);

        // Positions for Mobile column/fields
        //mobile model positions
        mobileModelLabel.setLayoutX(201);
        mobileModelLabel.setLayoutY(11);
        mobileModelField.setLayoutX(201);
        mobileModelField.setLayoutY(31);

        //mobile price positions
        mobilePriceLabel.setLayoutX(201);
        mobilePriceLabel.setLayoutY(61);
        mobilePriceField.setLayoutX(201);
        mobilePriceField.setLayoutY(81);

        //mobile weight positions
        mobileWeightLabel.setLayoutX(201);
        mobileWeightLabel.setLayoutY(111);
        mobileWeightField.setLayoutX(201);
        mobileWeightField.setLayoutY(131);

        //mobile size positions
        mobileSizeLabel.setLayoutX(201);
        mobileSizeLabel.setLayoutY(161);
        mobileSizeField.setLayoutX(201);
        mobileSizeField.setLayoutY(181);

        //mobile credit positions
        creditLabel.setLayoutX(201);
        creditLabel.setLayoutY(211);
        creditField.setLayoutX(201);
        creditField.setLayoutY(231);

        // positions for download music label and fields 
        //song name positions
        songNameLabel.setLayoutX(200);
        songNameLabel.setLayoutY(10);
        songNameField.setLayoutX(200);
        songNameField.setLayoutY(30);

        // song size positions
        songSizeLabel.setLayoutX(200);
        songSizeLabel.setLayoutY(60);
        songSizeField.setLayoutX(200);
        songSizeField.setLayoutY(80);

        // gadget index number positions
        gadgetIndexLabel.setLayoutX(200);
        gadgetIndexLabel.setLayoutY(110);
        gadgetIndexField.setLayoutX(200);
        gadgetIndexField.setLayoutY(130);

        // positions for delete music labels and fields 
        //song name positions
        songName2Label.setLayoutX(200);
        songName2Label.setLayoutY(10);
        songName2Field.setLayoutX(200);
        songName2Field.setLayoutY(30);

        //song size positions
        songSize2Label.setLayoutX(200);
        songSize2Label.setLayoutY(60);
        songSize2Field.setLayoutX(200);
        songSize2Field.setLayoutY(80);

        // gadget index number positions
        gadgetIndex2Label.setLayoutX(200);
        gadgetIndex2Label.setLayoutY(110);
        gadgetIndex2Field.setLayoutX(200);
        gadgetIndex2Field.setLayoutY(130);

        // positions for call labels and fields 
        // phone number positions
        phoneNumberLabel.setLayoutX(200);
        phoneNumberLabel.setLayoutY(10);
        phoneNumberField.setLayoutX(200);
        phoneNumberField.setLayoutY(30);

        // call duration positions
        durationLabel.setLayoutX(200);
        durationLabel.setLayoutY(60);
        durationField.setLayoutX(200);
        durationField.setLayoutY(80);

        //mobile index number positions
        mobileIndexLabel.setLayoutX(200); 
        mobileIndexLabel.setLayoutY(110);
        mobileIndexField.setLayoutX(200);
        mobileIndexField.setLayoutY(130);

        // positions for contact labels and fields
        //contact name positions
        contactNameLabel.setLayoutX(200); 
        contactNameLabel.setLayoutY(10);
        contactNameField.setLayoutX(200); 
        contactNameField.setLayoutY(30);

        // contact number positions
        contactNumberLabel.setLayoutX(200); 
        contactNumberLabel.setLayoutY(60);
        contactNumberField.setLayoutX(200); 
        contactNumberField.setLayoutY(80);

        // mobile index number positions
        mobileIndex2Label.setLayoutX(200); 
        mobileIndex2Label.setLayoutY(110);
        mobileIndex2Field.setLayoutX(200);
        mobileIndex2Field.setLayoutY(130);

        // positions for top-up fields 
        // amount positions
        amountLabel.setLayoutX(200);
        amountLabel.setLayoutY(10);
        amountField.setLayoutX(200);
        amountField.setLayoutY(30);

        //top-up index number positions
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

        // BUTTONS - MAIN CONTROLS
        // buttons positions and size (width)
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

        // set up restrictions on input fields: numeric, letter or decimal
        // for MP3
        //Letters
        setLetterField(modelField);
        // Decimal
        setDecimalField(priceField);
        // Numeric
        setNumericField(weightField);
        setNumericField(sizeField);
        setNumericField(mp3_memoryField);

        //for Mobile
        // Letters
        setLetterField(mobileModelField);
        // Decimal
        setDecimalField(mobilePriceField);
        // Numeric
        setNumericField(mobileWeightField);
        setNumericField(mobileSizeField);
        setNumericField(creditField);

        // for Call
        // Numeric
        setNumericField(phoneNumberField);
        setNumericField(durationField);
        setNumericField(mobileIndexField); // Mobile index for call

        //for contacts
        // Letters
        setLetterField(contactNameField);
        // Numeric
        setNumericField(contactNumberField);
        setNumericField(mobileIndex2Field); // Mobile index for contacts

        //for download
        // Numeric
        setNumericField(songSizeField);
        setNumericField(gadgetIndexField); // MP3 index for download
        // Song name can be free text (letters/numbers allowed)

        //for delete
        // Numeric
        setNumericField(songSize2Field);
        setNumericField(gadgetIndex2Field); // MP3 index for delete
        // Song name can be free text

        //for top-up balance
        // Numeric
        setNumericField(amountField);
        setNumericField(topUpIndexField); // Mobile index for top-up

        // call methods for styling buttons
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

        //* Displays MP3 input fields and sets mode to "Add MP3"
        addMP3Button.setOnAction(e -> //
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
        // Displays Mobile input fields and sets mode to "Add Mobile"
        addMobileButton.setOnAction(e -> {
                    //Check if the fields are hidden. Show Mobile fields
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
                            String fullDetails = currentGadget.display(); // display gadgets data
                            logArea2.appendText(fullDetails); // shows gadgets in the output area
                            logArea2.appendText(">> ------------------------ <<\n");
                        }
                        logArea2.appendText(">> END OF THE GADGET LIST <<\n");
                        logArea2.appendText(">> ------------------------ <<\n");
                    }
            });
        ClearButton.setOnAction(e -> {
                    clearFields(); // call method clearFields - clears all fields
                    // Clear log areas
                    logArea.clear();
                    logArea2.clear();
                    // set all fields back to initial state: invisible
                    setMP3Visible(false);
                    setMobileVisible(false);
                    setDownloadVisible(false);
                    setDeleteVisible(false);
                    setCallVisible(false);
                    setContactsVisible(false);
                    setTopUpVisible(false);
                    buttonMonitor = 0; // set button controller back to initial state = 0.
            });

        DownloadButton.setOnAction(e -> {
                    if (!songNameField.isVisible()) {
                        //show Download fields
                        setDownloadVisible(true); setMP3Visible(false); setMobileVisible(false); 
                        setDeleteVisible(false); setCallVisible(false); setContactsVisible(false);
                        setTopUpVisible(false);
                        buttonMonitor=3; // perform case 3 for Enter logic
                    }
            });

        DeleteButton.setOnAction(e -> {
                    if (!songName2Field.isVisible()) {
                        //show the Delete fields
                        setDeleteVisible(true); setMP3Visible(false); setMobileVisible(false); 
                        setDownloadVisible(false); setCallVisible(false); setContactsVisible(false);
                        setTopUpVisible(false);
                        buttonMonitor=4; // perform case 4 for Enter logic
                    }
            });

        CallButton.setOnAction(e -> {
                    if (!phoneNumberField.isVisible()) {
                        //Show Call fields
                        setCallVisible(true); setMP3Visible(false); setMobileVisible(false); 
                        setDownloadVisible(false); setDeleteVisible(false); setContactsVisible(false);
                        setTopUpVisible(false);
                        buttonMonitor=5; // perform case 5 for Enter logic
                    }
            });

        addContactsButton.setOnAction(e -> {
                    if (!contactNameField.isVisible()) {
                        // Show Contacts fields
                        setContactsVisible(true); setMP3Visible(false); setMobileVisible(false); 
                        setDownloadVisible(false); setDeleteVisible(false); setCallVisible(false);
                        setTopUpVisible(false);
                        buttonMonitor=6; // perform case 6 for Enter logic
                    }
            });

        topUpButton.setOnAction(e -> {
                    if (!amountField.isVisible()) {
                        //Show top-up balance fields
                        setTopUpVisible(true); setMP3Visible(false); setMobileVisible(false);
                        setDownloadVisible(false); setDeleteVisible(false); setCallVisible(false);
                        setContactsVisible(false);
                        buttonMonitor = 7;// perform case 7 for Enter logic
                    }

            });
        /**
         * ENTER BUTTON:
         * Executes the action depending on buttonMonitor value
         */
        enterButton.setOnAction(e -> {
                    if (buttonMonitor == 0) { // when action is not selected, initial state is 0
                        showError("Please select an action first!");
                        return;
                    }

                    ArrayList<String> errors = new ArrayList<>(); // list to store all errors

                    try {
                        switch (buttonMonitor) { // reads buttonMorinor value
                                // 1. Add MP3
                            case 1: // if buttonMonitor == 1, logic perform
                                // get user input of model and size and delete spaces in the begining and in the end of the field
                                String mp3Model = modelField.getText().trim(); 
                                String mp3Size = sizeField.getText().trim();
                                // initial values for price, weight and memory are 0
                                double mp3Price = 0;
                                int mp3Weight = 0;
                                int mp3Memory = 0;
                                // add errors to the Arraylist if fields are empty: checks all fiels individually
                                if (mp3Model.isEmpty()) errors.add("MP3 Model is empty"); 
                                if (priceField.getText().trim().isEmpty()) errors.add("MP3 Price is empty");
                                if (weightField.getText().trim().isEmpty()) errors.add("MP3 Weight is empty");
                                if (mp3Size.isEmpty()) errors.add("MP3 Size is empty");
                                if (mp3_memoryField.getText().trim().isEmpty()) errors.add("MP3 Memory is empty");
                                //reads user input for price, weight and memory fields; if input are not numerical - add errors to the list
                                try { mp3Price = Double.parseDouble(priceField.getText().trim()); } 
                                catch (NumberFormatException ex) { errors.add("MP3 Price must be a number"); }
                                try { mp3Weight = Integer.parseInt(weightField.getText().trim()); } 
                                catch (NumberFormatException ex) { errors.add("MP3 Weight must be a number"); }
                                try { mp3Memory = Integer.parseInt(mp3_memoryField.getText().trim()); } 
                                catch (NumberFormatException ex) { errors.add("MP3 Memory must be a number"); }
                                // show list of the errors if any exist 
                                if (!errors.isEmpty()) { showError(String.join("\n", errors)); return; }
                                // create a new MP3 
                                MP3 mp3 = new MP3(mp3Model, mp3Price, mp3Weight, mp3Size, mp3Memory);
                                gadgets.add(mp3); // add MP3 to the arraylist
                                logArea2.appendText("Added MP3: " + mp3 + "\n");// print result in the logArea2 (output area)
                                showSuccess("MP3 added successfully!");// success message apears. 
                                clearFields(); // call method to clear all user inputs from fields (created to avoid double clicking)
                                break; // end of the case 1.

                                // 2. Add Mobile
                                // repeats logic of case 1 (MP3) for adding Mobile object
                            case 2:
                                String mobileModel = mobileModelField.getText().trim();
                                String mobileSize = mobileSizeField.getText().trim();
                                double mobilePrice = 0;
                                int mobileWeight = 0;
                                int mobileCredit = 0;

                                if (mobileModel.isEmpty()) errors.add("Mobile Model is empty");
                                if (mobilePriceField.getText().trim().isEmpty()) errors.add("Mobile Price is empty");
                                if (mobileWeightField.getText().trim().isEmpty()) errors.add("Mobile Weight is empty");
                                if (mobileSize.isEmpty()) errors.add("Mobile Size is empty");
                                if (creditField.getText().trim().isEmpty()) errors.add("Mobile Credit is empty");

                                try { mobilePrice = Double.parseDouble(mobilePriceField.getText().trim()); } 
                                catch (NumberFormatException ex) { errors.add("Mobile Price must be a number"); }
                                try { mobileWeight = Integer.parseInt(mobileWeightField.getText().trim()); } 
                                catch (NumberFormatException ex) { errors.add("Mobile Weight must be a number"); }
                                try { mobileCredit = Integer.parseInt(creditField.getText().trim()); } 
                                catch (NumberFormatException ex) { errors.add("Mobile Credit must be a number"); }

                                if (!errors.isEmpty()) { showError(String.join("\n", errors)); return; }

                                Mobile mobile = new Mobile(mobileModel, mobilePrice, mobileWeight, mobileSize, mobileCredit);
                                gadgets.add(mobile);
                                logArea2.appendText("Added Mobile: " + mobile + "\n");
                                showSuccess("Mobile added successfully!");
                                clearFields();
                                break;

                                // 3. Download Music
                            case 3:
                                // get user inputs
                                String indexText = gadgetIndexField.getText().trim();
                                String songName = songNameField.getText().trim();
                                String sizeText = songSizeField.getText().trim();

                                // Check empty fields: if at least one field is emply - shows error
                                if (indexText.isEmpty() || songName.isEmpty() || sizeText.isEmpty()) {
                                    showError("Please fill all download fields!");
                                    return;
                                }

                                int dIndex; // variable for checking MP3 index
                                int dSize; // variable for checking MP3 size

                                // Validate index
                                try {
                                    dIndex = Integer.parseInt(indexText);
                                } catch (NumberFormatException ex) {
                                    showError("MP3 index must be a number!");
                                    return;
                                }

                                // Validate song size
                                try {
                                    dSize = Integer.parseInt(sizeText);
                                } catch (NumberFormatException ex) {
                                    showError("Song size must be a number!");
                                    return;
                                }

                                // Validate index range and type
                                // index must be greater then 0 and fits the gadget list size
                                //index must belong to MP3 object in the gadget arrayList 
                                if (dIndex < 0 || dIndex >= gadgets.size() || !(gadgets.get(dIndex) instanceof MP3)) {
                                    showError("Invalid MP3 Index"); // show error if any condition is true
                                    return;
                                }

                                // get index(position in the list) of MP3 to download music
                                MP3 dMP3 = (MP3) gadgets.get(dIndex);

                                // Perform download
                                String downloadResult = dMP3.downloadMusic(songName, dSize);
                                logArea2.appendText("> Downloaded to [" + dIndex + "]: " + downloadResult + "\n");

                                // Check result 
                                if (downloadResult.toLowerCase().contains("downloaded")) {
                                    showSuccess("Music downloaded successfully!");
                                } else {
                                    showError(downloadResult);
                                }
                                clearFields();
                                break;

                                // 4. Delete Music
                                //repeats logic of case 3 (Download music), but for deleting music
                            case 4:
                                String delIndexText = gadgetIndex2Field.getText().trim();
                                String delSongName = songName2Field.getText().trim();
                                String delSizeText = songSize2Field.getText().trim();

                                // Check empty fields
                                if (delIndexText.isEmpty() || delSongName.isEmpty() || delSizeText.isEmpty()) {
                                    showError("Please fill all delete fields!");
                                    return;
                                }

                                int delIndex;
                                int delSize;
                                // Validate index
                                try {
                                    delIndex = Integer.parseInt(delIndexText);
                                } catch (NumberFormatException ex) {
                                    showError("MP3 index must be a number!");
                                    return;
                                }
                                // Validate size
                                try {
                                    delSize = Integer.parseInt(delSizeText);
                                } catch (NumberFormatException ex) {
                                    showError("Song size must be a number!");
                                    return;
                                }
                                // Validate index range and type
                                if (delIndex < 0 || delIndex >= gadgets.size() || !(gadgets.get(delIndex) instanceof MP3)) {
                                    showError("Invalid MP3 Index");
                                    return;
                                }
                                MP3 delMP3 = (MP3) gadgets.get(delIndex);
                                // Perform delete
                                String deleteResult = delMP3.deleteMusic(delSongName, delSize);
                                logArea2.appendText("> Deleted from [" + delIndex + "]: " + deleteResult + "\n");

                                // Check result properly
                                if (deleteResult.toLowerCase().contains("deleted")) {
                                    showSuccess("Music deleted successfully!");
                                } else {
                                    showError(deleteResult);
                                }
                                clearFields();
                                break;

                                // 5. Make a Call
                            case 5:
                                // check user input; if any field is emply - show error
                                if (mobileIndexField.getText().trim().isEmpty() || 
                                phoneNumberField.getText().trim().isEmpty() || durationField.getText().trim().isEmpty()) {
                                    showError("Please fill all call fields!");
                                    return;
                                }
                                // variable callIndex - get value from user input
                                int callIndex = Integer.parseInt(mobileIndexField.getText().trim());
                                // check if index (position in gadget list) exists and belongs to Mobile object
                                if (callIndex < 0 || callIndex >= gadgets.size() || !(gadgets.get(callIndex) instanceof Mobile)) {
                                    showError("Invalid Mobile Index");
                                    return;
                                }
                                // perform call from Mobile
                                Mobile callMobile = (Mobile) gadgets.get(callIndex);
                                logArea2.appendText("> " + callMobile.makeCall(phoneNumberField.getText().trim(), 
                                Integer.parseInt(durationField.getText().trim())) + "\n");
                                clearFields(); // clear all fields from user input
                                break; // end of the case

                                // 6. Add Contacts
                                // perform the same logic as case 5 (Call)
                            case 6:
                                if (mobileIndex2Field.getText().trim().isEmpty() || contactNameField.getText().trim().isEmpty()
                                || contactNumberField.getText().trim().isEmpty()) 
                                {
                                    showError("Please fill all contact fields!");
                                    return;
                                }

                                int contactIndex = Integer.parseInt(mobileIndex2Field.getText().trim());

                                if (contactIndex < 0 || contactIndex >= gadgets.size() || !(gadgets.get(contactIndex) instanceof Mobile)) 
                                {
                                    showError("Invalid Mobile Index");
                                    return;
                                }

                                Mobile conMobile = (Mobile) gadgets.get(contactIndex);

                                String result = conMobile.addContact(
                                        contactNameField.getText().trim(), 
                                        contactNumberField.getText().trim());

                                logArea2.appendText("> " + result + "\n");

                                // Check result message
                                if (result.startsWith("Error")) 
                                {
                                    showError(result);
                                } 
                                else 
                                {
                                    showSuccess("Contact added!");
                                    logArea2.appendText("--- Contacts ---\n" + conMobile.getAllContacts() + "\n");
                                    clearFields();
                                }

                                break;

                                // 7. Top-up Balance
                            case 7:
                                if (topUpIndexField.getText().trim().isEmpty() || amountField.getText().trim().isEmpty()) 
                                {
                                    showError("Please fill all top-up fields!");
                                    return;
                                }

                                int topUpIndex = Integer.parseInt(topUpIndexField.getText().trim());

                                if (topUpIndex < 0 || topUpIndex >= gadgets.size() || !(gadgets.get(topUpIndex) instanceof Mobile)) 
                                {
                                    showError("Invalid Mobile Index");
                                    return;
                                }

                                Mobile topUpMobile = (Mobile) gadgets.get(topUpIndex);
                                int amount = Integer.parseInt(amountField.getText().trim());
                                String result2 = topUpMobile.topUpBalance(amount);
                                logArea2.appendText("> " + result2 + "\n");

                                //  Check if it's an error
                                if (result2.startsWith("Invalid")) 
                                {
                                    showError(result2);
                                } 
                                else 
                                {
                                    showSuccess("Top-up successful!");
                                    clearFields();
                                }

                                break;
                        }
                    } catch (NumberFormatException ex) {
                        showError("Please enter valid numbers in numeric fields!");
                    } catch (IndexOutOfBoundsException ex) {
                        showError("Index out of range!");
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
                    if (alert.showAndWait().get() == ButtonType.OK)
                    {

                        // If user clicks OK - close the application
                        Platform.exit();
                    }

                    // If Cancel is clicked - nothing happens and program continues
            });

        // final setup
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
    // clear all input fields in the application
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

    // Numbers only
    private void setNumericField(TextField field) {
        field.setTextFormatter(new TextFormatter<>(change -> {
                        if (change.getControlNewText().matches("\\d*")) {
                            return change;
                        }
                        return null; // reject invalid characters silently
                }));
    }

    // Letters only
    private void setLetterField(TextField field) {
        field.setTextFormatter(new TextFormatter<>(change -> {
                        if (change.getControlNewText().matches("[a-zA-Z ]*")) {
                            return change;
                        }
                        return null; // reject invalid characters silently
                }));
    }

    // Decimal numbers
    private void setDecimalField(TextField field) {
        field.setTextFormatter(new TextFormatter<>(change -> {
                        if (change.getControlNewText().matches("\\d*(\\.\\d*)?")) {
                            return change;
                        }
                        return null; // reject invalid characters silently
                }));
    }

    // METHODS FOR SETTING FIELDS AND LABEL VISIBLE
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
        mobileIndex2Label.setVisible(visible); mobileIndex2Field.setVisible(visible); 
    }

    private void setTopUpVisible(boolean visible) {
        amountLabel.setVisible(visible); amountField.setVisible(visible);
        topUpIndexLabel.setVisible(visible); topUpIndexField.setVisible(visible);
    }

    // methods for setting style to buttons when they on or off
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
        button.setStyle("-fx-background-color: #4DB6AC;-fx-text-fill: white;");
        button.setOnMousePressed(event -> 
                {button.setStyle("-fx-background-color: #00796B; -fx-text-fill: white;");});
        button.setOnMouseReleased(event -> 
                {button.setStyle("-fx-background-color: #4DB6AC; -fx-text-fill: white;"); });
        button.setOnMouseExited(event -> 
                {button.setStyle("-fx-background-color: #4DB6AC; -fx-text-fill: white;"); });
    }
    //Displays an error alert dialog with a given message.
    private void showError(String message) 
    {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Input Error");
        alert.setHeaderText(null); // 
        alert.setContentText(message);
        alert.showAndWait(); //This pauses the app until OK clicked
    }
    //Displays an error alert dialog with a given message.
    private void showSuccess(String message) 
    {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    //Main method – launches the JavaFX application.
    public static void main(String[] args) { launch(); }
}
