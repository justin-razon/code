/* Name: Justin Anthony Razon 
   Course: CNT 4714 - Spring 2025 
   Assignment title: Project 1 – An Event-driven Enterprise Simulation
   Date: Friday, January 31st, 2025
 */

 import javax.swing.*;
 import java.awt.*;
 import java.awt.event.*;
 import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;
 
 public class Project1GUI_JustinR extends JFrame {
	 // class constants
	 private static final int WIDTH = 700; // pixels
	 private static final int HEIGHT = 200; // pixels
	 private File inventoryFile = new File("inventory.csv");
	 private FileReader fileReader = null; 
	 private BufferedReader bufferedReader = null;
 
	 private JLabel blankLabel, controlsLabel, idLabel, detailsLabel, qtyLabel, cartLabel, emptyLabel;
	 private JButton blankButton, searchb, addb, deleteb, checkoutb, emptyb, exitb;
	 private JTextField idTextField, qtyTextField, cartTextField, detailsTextField;
	 private JTextField[] midFields;

	 private String[] detailsTextData;
	 private String[][] shoppingCartData = new String[5][5];
 
	 // reference variables
	 private SearchButtonHandler searchbHandler;
	 private AddButtonHandler addbHandler;
	 private DeleteButtonHandler deletebHandler;
	 private CheckoutButtonHandler checkoutbHandler;
	 private EmptyButtonHandler emptybHandler;
	 private ExitButtonHandler exitbHandler;
	 /*
	  * JButton searchb = new JButton("Search For Item #"); JButton addb = new
	  * JButton("Add Item #"); JButton deleteb = new
	  * JButton("Delete Last Item in Cart"); JButton checkoutb = new
	  * JButton("Checkout"); JButton emptyb = new
	  * JButton("Empty Cart - Start New Order"); JButton exitb = new
	  * JButton("Exit - Close App");
	  */
	 
	 // define array for holding item in cart
 
	 // define additional
	 static int itemCount = 0;
 
	 // constructor for GUI
	 public Project1GUI_JustinR() {
 
		 // currentIndex = 0;
 
		 // configure GUI
		 setTitle("Nile.com - Spring 2025");
		 setSize(WIDTH, HEIGHT); // size of window
 
		 // JLabel objects
		 blankButton = new JButton("  ");
		 blankLabel = new JLabel(" ", SwingConstants.RIGHT);
 
		 idLabel = new JLabel("Enter item ID for Item #" + (itemCount + 1) + ":");
		 idLabel.setHorizontalAlignment(SwingConstants.RIGHT);
 
		 qtyLabel = new JLabel("Enter quantity for Item #" + (itemCount + 1) + ":");
		 qtyLabel.setHorizontalAlignment(SwingConstants.RIGHT);
 
		 detailsLabel = new JLabel("Details for Item #" + (itemCount + 1) + ":");
		 detailsLabel.setHorizontalAlignment(SwingConstants.RIGHT);
 
		 cartLabel = new JLabel("Current Subtotal for " + itemCount + " items(s):");
		 cartLabel.setHorizontalAlignment(SwingConstants.RIGHT);
 
		 emptyLabel = new JLabel("Your Shopping Cart is Empty");
		 emptyLabel.setHorizontalAlignment(SwingConstants.CENTER);
 
		 controlsLabel = new JLabel("User Controls");
 
		 // buttons and register handlers
		 searchb = new JButton("Search For Item #" + (itemCount + 1));
		 searchbHandler = new SearchButtonHandler();
		 searchb.addActionListener(searchbHandler);
 
		 addb = new JButton("Add Item #" + (itemCount + 1));
		 addbHandler = new AddButtonHandler();
		 addb.addActionListener(addbHandler);
 
		 deleteb = new JButton("Delete Last Item From Cart");
		 deletebHandler = new DeleteButtonHandler();
		 deleteb.addActionListener(deletebHandler);
		 
 
		 checkoutb = new JButton("Check Out");
		 checkoutbHandler = new CheckoutButtonHandler();
		 checkoutb.addActionListener(checkoutbHandler);
		 
 
		 emptyb = new JButton("Empty Cart (Start New Order)");
		 emptybHandler = new EmptyButtonHandler();
		 emptyb.addActionListener(emptybHandler);
 
		 exitb = new JButton("Exit (Close App)");
		 exitbHandler = new ExitButtonHandler();
		 exitb.addActionListener(exitbHandler);
 
		 // button settings, fields
		 searchb.setEnabled(true); // disable confirm until calculation complete
		 deleteb.setEnabled(false);
		 exitb.setEnabled(true);
		 checkoutb.setEnabled(false);
		 addb.setEnabled(false);

 
		 blankButton.setBackground(Color.DARK_GRAY);
		 blankButton.setVisible(false);
 
		 // container to hold everything
		 Container c = getContentPane();
 
		 // grid layout for size
		 GridLayout grid6by2 = new GridLayout(7, 2, 8, 4);
		 GridLayout grid7by2 = new GridLayout(5, 2, 8, 4);
 
		 // 3 panels - act like the dividers
		 JPanel topPanel = new JPanel();
		 JPanel midPanel = new JPanel();
		 JPanel botPanel = new JPanel();
 
		 // size/layouts for panels
		 topPanel.setLayout(grid7by2);
		 midPanel.setLayout(grid6by2);
		 botPanel.setLayout(grid7by2);
 
		 // adding panel to container using BorderLayout
		 c.add(topPanel, BorderLayout.NORTH);
		 c.add(midPanel, BorderLayout.CENTER);
		 c.add(botPanel, BorderLayout.SOUTH);
 
		 // style panels for color
		 Color vanilla = new Color(249, 229, 188); // vanilla
		 Color babyblue = new Color(137, 207, 240); // baby blue
		 topPanel.setBackground(vanilla);
		 midPanel.setBackground(babyblue);
		 botPanel.setBackground(vanilla);
 
		 centerFrame(WIDTH, HEIGHT);
 
		 // text fields
		 idTextField = new JTextField(20); //id
		 qtyTextField = new JTextField(20); //quantity
 
		 cartTextField = new JTextField(20);
		 cartTextField.setEditable(false); // can't edit
		 detailsTextField = new JTextField(20);
		 detailsTextField.setEditable(false); // can't edit
 
		 // add labels to panel (top)
		 topPanel.add(idLabel);
		 topPanel.add(idTextField);
		 topPanel.add(qtyLabel);
		 topPanel.add(qtyTextField);
		 topPanel.add(detailsLabel);
		 topPanel.add(detailsTextField);
		 topPanel.add(cartLabel);
		 topPanel.add(cartTextField);
 
		 // mid
		 midPanel.add(emptyLabel);
		 midFields = new JTextField[5];
		 for (int i = 0; i < midFields.length; i++) {
			 midFields[i] = new JTextField();
			 midFields[i].setEditable(false);
			 midPanel.add(midFields[i]);
		 }
 
		 /*
		  * //BOTTOM PANEL
		  */
		 botPanel.add(controlsLabel);
		 controlsLabel.setHorizontalAlignment(JLabel.CENTER);
		 botPanel.add(blankButton);
 
		 botPanel.add(searchb);
		 botPanel.add(addb);
		 botPanel.add(deleteb);
		 botPanel.add(checkoutb);
		 botPanel.add(emptyb);
		 botPanel.add(exitb);
	 }// end constructor
 
	 // methods
	 public void centerFrame(int fwidth, int fheight) {
		 // toolkit object
		 Toolkit aTool = Toolkit.getDefaultToolkit();
 
		 Dimension screen = aTool.getScreenSize();
 
		 int xPositionFrame = (screen.width - fwidth) / 2;
		 int yPositionFrame = (screen.height - fheight) / 2;
 
		 setBounds(xPositionFrame, yPositionFrame, fwidth, fheight);
	 }

	 private void updateLabels() {
		// Update labels based on new itemCount
		idLabel.setText("Enter item ID for Item #" + (itemCount + 1) + ":");
		qtyLabel.setText("Enter quantity for Item #" + (itemCount + 1) + ":");
		detailsLabel.setText("Details for Item #" + (itemCount + 1) + ":");
		cartLabel.setText("Current Subtotal for " + itemCount + " items(s):");

		// Update buttons
		searchb.setText("Search For Item #" + (itemCount + 1));
		addb.setText("Add Item #" + (itemCount + 1));
	 }

	 private String[] findItem(String itemId) {
		try {
			fileReader = new FileReader(inventoryFile);
			bufferedReader = new BufferedReader(fileReader);
			String line = null;
			String[] itemDetails = null;
			while ((line = bufferedReader.readLine()) != null) {
				itemDetails = line.split(",");
				if (itemDetails[0].equals(itemId)) {
					// disable search button
					searchb.setEnabled(false);
					// return array of item details, 5 elements
					return itemDetails;
				}
			}
			fileReader.close();
			bufferedReader.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return null;
	 }

	 public float getDiscount(int qty) {
		if (qty >= 1 && qty <= 4) {
			return 0;
		} else if (qty >= 5 && qty <= 9) {
			return 10;
		} else if (qty >= 10 && qty <= 14) {
			return 15;
		} else {
			return 20;
		}
	 }

	 public float calculateDiscountPrice(float price, int qty) {
		float discount = getDiscount(qty);
		return price * (1 - discount / 100);
	 }

	 public float calculateDiscountCost(float price, int qty) {
		float discountPrice = calculateDiscountPrice(price, qty);
		return discountPrice * qty;
	 }
 
	 // private methods handlers
	 private class SearchButtonHandler implements ActionListener {
		 public void actionPerformed(ActionEvent e) {
			String itemId = idTextField.getText();
			String itemQty = qtyTextField.getText();

			// Search for item in inventory
			String[] itemDetails = findItem(itemId);
			if (itemDetails == null) {
				JOptionPane.showMessageDialog(null, "Item not found in inventory.");
				
				return;
			}
		
			// If available quantity is 0, display error message
			if (Integer.parseInt(itemDetails[3].trim()) == 0) {
				JOptionPane.showMessageDialog(null, "Item is out of stock.");
				idTextField.setText("");
				qtyTextField.setText("");
				searchb.setEnabled(true);
				return;
			}

			// Calculate discount based on itemQty
			// 1-4 = 0%
			// 5-9 = 10%
			// 10-14 = 15%
			// >=15 = 20%
			// Stored as integer
			float discount = 0;
			int qty;
			try {
				qty = Integer.parseInt(itemQty.trim());
			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(null, "Quantity must be a positive integer.");
				return;
			}
			if (qty < 1) {
				JOptionPane.showMessageDialog(null, "Quantity must be at least 1.");
				return;
			}
			discount = getDiscount(qty);

			// Calculate discount price
			float price = Float.parseFloat(itemDetails[4]);
			float discountCost = calculateDiscountCost(price, qty);

			// Add details to detailsTextField
			// format:
			// id name $price qty discount% $discountprice
			String details = itemDetails[0] + " " + itemDetails[1] + " $" + price + " " + itemQty + " " + discount + "% $" + String.format("%.2f", discountCost);
			detailsTextField.setText(details);

			// Un-grey "Add Item #X To Cart" button
			if (itemCount < 5) addb.setEnabled(true);

			// Save details to detailsTextData
			// itemDetails[0], itemDetails[1], itemDetails[4], itemQty
			detailsTextData = new String[] { itemDetails[0], itemDetails[1], itemDetails[4], itemQty };
		 }
	 }

	public void updateSubtotal() {
		// Calculate subtotal from each item in shoppingCartData
		Float total = 0.0f;
		for (int i = 0; i < itemCount; i++) {
			total += calculateDiscountCost(Float.parseFloat(shoppingCartData[i][2]), Integer.parseInt(shoppingCartData[i][3]));
		}

		cartLabel.setText("Current Subtotal for " + itemCount + " items(s):");
		cartTextField.setText("$" + total);
	}
 
	 private class AddButtonHandler implements ActionListener {
		 public void actionPerformed(ActionEvent e) {
			// Check if quantity specified is available, if not, display error message
			int qty = Integer.parseInt(detailsTextData[3].trim());
			int availableQty = Integer.parseInt(findItem(detailsTextData[0])[3].trim());
			if (qty > availableQty) {
				JOptionPane.showMessageDialog(null, "Not enough quantity available.");
				qtyTextField.setText("");
				detailsTextField.setText("");
				return;
			}

			// Add item to shopping cart
			// Format: "Item x - SKU: itemIDX, Desc: X, Price Ea. $X, Qty: X, Total: $x"
			Float totalCost = calculateDiscountCost(Float.parseFloat(detailsTextData[2]), qty);
			String cartItem = "Item " + (itemCount+1) + " - SKU: " + detailsTextData[0] + ", Desc: " + detailsTextData[1] + ", Price Ea. $" + detailsTextData[2] + ", Qty: " + detailsTextData[3] + ", Total: $" + String.format("%.2f", totalCost);

			// Add to midPanel
			midFields[itemCount].setText(cartItem);

			// Copy detailsTextData to shoppingCartData
			shoppingCartData[itemCount] = detailsTextData;

			itemCount++;

			// Clear idTextField, qtyTextField
			idTextField.setText("");
			qtyTextField.setText("");

			//enable search and checkout  
			searchb.setEnabled(true);
			checkoutb.setEnabled(true);
			// Grey out "Add Item #X To Cart" button
			addb.setEnabled(false);
			

			updateSubtotal();

			// If cart is full, disable "Add Item #X To Cart" button
			if (itemCount == 4) {
				addb.setEnabled(false);
			}

			// Enable delete button
			deleteb.setEnabled(true);

			// Update labels
			updateLabels();
		 }
	 }
 
	 private class DeleteButtonHandler implements ActionListener {
		 public void actionPerformed(ActionEvent e) {
			 // Only delete the last item added using itemCount


			 // Clear details
			 detailsTextField.setText("");
			 
			 // Clear midFields
			 midFields[itemCount - 1].setText("");

			 // Clear shoppingCartData
			 shoppingCartData[itemCount - 1] = new String[5];

			 // Decrement itemCount
			 itemCount--;

			 updateSubtotal();

			 // If itemCount == 0, disable "Delete Last Item From Cart" button
			 if (itemCount == 0) {
				 deleteb.setEnabled(false);
			 }

			 // Update labels
			 updateLabels();
		 }
 
	 }

	 private class CheckoutButtonHandler implements ActionListener {
		 public void actionPerformed(ActionEvent e) {
			// Pop up dialog with shopping cart details
			/*
			    Date: DD/MM/YY HH:MM:SS TMZ

				Number of line items: itemCount+1

				Item# / ID / Title / Price / Qty / Disc % / Subtotal:

				*list shopping cart item details*

				Order subtotal: $subtotal

				Tax rate: 6%

				Tax amount: $X

				ORDER TOTAL: $X

				Thanks for shopping at Nile.com!
			 */

			// Get current date and time
			Date date = new Date();
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yy HH:mm:ss z");
			String strDate = formatter.format(date);

			// Calculate subtotal
			Float subtotal = 0.0f;
			for (int i = 0; i < itemCount; i++) {
				subtotal += calculateDiscountCost(Float.parseFloat(shoppingCartData[i][2]), Integer.parseInt(shoppingCartData[i][3]));
			}

			// Calculate tax amount
			Float taxRate = 0.06f;
			Float taxAmount = subtotal * taxRate;

			// Calculate order total
			Float orderTotal = subtotal + taxAmount;

			// Display dialog
			String dialogMessage = "Date: " + strDate + "\n\n" +
				"Number of line items: " + (itemCount) + "\n\n" +
				"Item# / ID / Title / Price / Qty / Disc % / Subtotal:\n\n";
			for (int i = 0; i < itemCount; i++) {
				float singletotal = calculateDiscountCost(Float.parseFloat(shoppingCartData[i][2]), Integer.parseInt(shoppingCartData[i][3]));
				dialogMessage += i+1 + ". " + shoppingCartData[i][0] + " " + shoppingCartData[i][1] + " $" + shoppingCartData[i][2].trim() + " " + shoppingCartData[i][3] + " " + getDiscount(Integer.parseInt(shoppingCartData[i][3])) + "% $" + String.format("%.2f", singletotal) + "\n";
			}
			dialogMessage += "\nOrder subtotal: $" + String.format("%.2f", subtotal) + "\n\n" +
				"Tax rate: 6%\n" +
				"Tax amount: $" + String.format("%.2f", taxAmount) + "\n\n" +
				"ORDER TOTAL: $" + String.format("%.2f", orderTotal) + "\n\n" +
				"Thanks for shopping at Nile.com!";

			JOptionPane.showMessageDialog(null, dialogMessage);

			// Disable search button
			searchb.setEnabled(false);

			// Disable "Add Item #X To Cart" button
			addb.setEnabled(false);

			// Disable "Delete Last Item From Cart" button
			deleteb.setEnabled(false);

			// Disable checkout button
			checkoutb.setEnabled(false);

			// Disable writing in idTextField, qtyTextField
			Color babyblue = new Color(137, 207, 240);
			idTextField.setBackground(babyblue);
			qtyTextField.setBackground(babyblue);
			idTextField.setEditable(false);
			qtyTextField.setEditable(false);
			

			// Append transaction to csv
			/*
			An  output  file  (append  only)  named  “transactions.csv”  must  be  created  that 
			uniquely  identifies  and  logs  each  user  transaction  with  the  e-store.    The  unique 
			transaction id will be generated as a permutation of the current date/time when the 
			transaction occurred (see below).
			foreach item:
			permutation, itemid, description, price, qty, discount(decimal), $totalprice, datetime
			then a blank line
			 */

			try {
				FileWriter fileWriter = new FileWriter("transactions.csv", true);
				BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

				for (int i = 0; i < itemCount; i++) {
					// Generate unique transaction id
					String transactionId = strDate.replaceAll("[^a-zA-Z0-9]", "") + i;

					// Write to file
					float discount = getDiscount(Integer.parseInt(shoppingCartData[i][3]));
					float discountCost = calculateDiscountCost(Float.parseFloat(shoppingCartData[i][2]), Integer.parseInt(shoppingCartData[i][3]));
					bufferedWriter.write(transactionId + ", " + shoppingCartData[i][0] + "," + shoppingCartData[i][1] + "," + shoppingCartData[i][2] + ", " + shoppingCartData[i][3] + ", " + String.format("%.2f", discount) + ", $" + String.format("%.2f", discountCost) + ", " + strDate);
					bufferedWriter.newLine();
				}
				bufferedWriter.newLine();
				bufferedWriter.close();
			} catch (IOException ex) {
				ex.printStackTrace();
			}
		 }
	 }
 
	 private class EmptyButtonHandler implements ActionListener {
		 public void actionPerformed(ActionEvent e) {
			 // Clear midFields
			 for (int i = 0; i < itemCount; i++) {
				 midFields[i].setText("");
			 }

			 // Clear shoppingCartData
			 shoppingCartData = new String[5][5];

			 // Reset itemCount
			 itemCount = 0;

			 // Clear cartTextField
			 cartTextField.setText("");
			 detailsTextField.setText("");

			 // Disable "Delete Last Item From Cart" button
			 deleteb.setEnabled(false);
			 
			 // Enable "Add Item #X To Cart" button
			 addb.setEnabled(true);
			 
			 // Enable checkout button
			 checkoutb.setEnabled(true);

			 // Enable search button
			 searchb.setEnabled(true);

			 // Enable writing in idTextField, qtyTextField
			 idTextField.setEditable(true);
			 qtyTextField.setEditable(true);

			 // Update labels
			 updateLabels();
		 }
 
	 }
 
	 private class ExitButtonHandler implements ActionListener {
		 public void actionPerformed(ActionEvent e) {
			 System.exit(0);
		 }
	 }
 
	 public static void main(String[] args) {
		 Project1GUI_JustinR frame = new Project1GUI_JustinR();
		 frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		 frame.centerFrame(WIDTH, HEIGHT);
		 frame.setVisible(true);
	 }
 }