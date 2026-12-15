
// package com.techforge.jdbc;

// import java.sql.Connection;
// import java.sql.ResultSet;
// import java.sql.ResultSetMetaData;
// import java.sql.Statement;
// import java.sql.PreparedStatement;
// import java.util.Scanner;

// public class CarChallanDisplay {

//     static Scanner sc = new Scanner(System.in);

//     // Display All Records
//     public static void displayAll() {

//         String query = "SELECT * FROM car_challan_details";

//         try (
//             Connection con = DBConnection.getConnection();
//             Statement stmt = con.createStatement();
//             ResultSet rs = stmt.executeQuery(query)
//         ) {

//             ResultSetMetaData meta = rs.getMetaData();
//             int columns = meta.getColumnCount();

//             System.out.println("\n========== CAR CHALLAN DETAILS ==========");

//             for (int i = 1; i <= columns; i++) {
//                 System.out.printf("%-25s", meta.getColumnName(i));
//             }

//             System.out.println();

//             while (rs.next()) {

//                 for (int i = 1; i <= columns; i++) {
//                     System.out.printf("%-25s", rs.getString(i));
//                 }

//                 System.out.println();
//             }

//         } catch (Exception e) {
//             System.out.println("Display Error: " + e.getMessage());
//         }
//     }

//     // Insert New Record
//     public static void insert() {

//         String query = "INSERT INTO car_challan_details VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

//         try (
//             Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(query)
//         ) {

//             System.out.print("Enter Brand: ");
//             String brand = sc.nextLine();

//             System.out.print("Enter Vehicle ID: ");
//             int vehicleId = Integer.parseInt(sc.nextLine());

//             System.out.print("Enter Chassis Number: ");
//             int chassis = Integer.parseInt(sc.nextLine());

//             System.out.print("Enter Total Challans: ");
//             int challans = Integer.parseInt(sc.nextLine());

//             System.out.print("Enter Challan Category: ");
//             String category = sc.nextLine();

//             System.out.print("Enter Category Amount: ");
//             int categoryAmount = Integer.parseInt(sc.nextLine());

//             System.out.print("Enter Total Amount: ");
//             int totalAmount = Integer.parseInt(sc.nextLine());

//             System.out.print("Enter Vehicle Owner: ");
//             String owner = sc.nextLine();

//             System.out.print("Enter Mobile Number: ");
//             long mobile = Long.parseLong(sc.nextLine());

//             ps.setString(1, brand);
//             ps.setInt(2, vehicleId);
//             ps.setInt(3, chassis);
//             ps.setInt(4, challans);
//             ps.setString(5, category);
//             ps.setInt(6, categoryAmount);
//             ps.setInt(7, totalAmount);
//             ps.setString(8, owner);
//             ps.setLong(9, mobile);

//             int result = ps.executeUpdate();

//             if (result > 0) {
//                 System.out.println("Record Inserted Successfully!");
//             }

//         } catch (Exception e) {
//             System.out.println("Insert Error: " + e.getMessage());
//         }
//     }

//     // Update Existing Record
//     public static void update() {

//         String query = "UPDATE car_challan_details SET brand=?, chassis_number=?, total_no_of_challans=?, challan_category=?, challan_category_amount=?, total_amount=?, vehicle_owner=?, vehicle_owner_mob_no=? WHERE vehicle_id=?";

//         try (
//             Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(query)
//         ) {

//             System.out.print("Enter Vehicle ID to Update: ");
//             int vehicleId = Integer.parseInt(sc.nextLine());

//             System.out.print("Enter New Brand: ");
//             String brand = sc.nextLine();

//             System.out.print("Enter New Chassis Number: ");
//             int chassis = Integer.parseInt(sc.nextLine());

//             System.out.print("Enter New Total Challans: ");
//             int challans = Integer.parseInt(sc.nextLine());

//             System.out.print("Enter New Challan Category: ");
//             String category = sc.nextLine();

//             System.out.print("Enter New Category Amount: ");
//             int categoryAmount = Integer.parseInt(sc.nextLine());

//             System.out.print("Enter New Total Amount: ");
//             int totalAmount = Integer.parseInt(sc.nextLine());

//             System.out.print("Enter New Vehicle Owner: ");
//             String owner = sc.nextLine();

//             System.out.print("Enter New Mobile Number: ");
//             long mobile = Long.parseLong(sc.nextLine());

//             ps.setString(1, brand);
//             ps.setInt(2, chassis);
//             ps.setInt(3, challans);
//             ps.setString(4, category);
//             ps.setInt(5, categoryAmount);
//             ps.setInt(6, totalAmount);
//             ps.setString(7, owner);
//             ps.setLong(8, mobile);
//             ps.setInt(9, vehicleId);

//             int result = ps.executeUpdate();

//             if (result > 0) {
//                 System.out.println("Record Updated Successfully!");
//             } else {
//                 System.out.println("Vehicle ID Not Found!");
//             }

//         } catch (Exception e) {
//             System.out.println("Update Error: " + e.getMessage());
//         }
//     }

//     // Delete Record
//     public static void delete() {

//         String query = "DELETE FROM car_challan_details WHERE vehicle_id=?";

//         try (
//             Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(query)
//         ) {

//             System.out.print("Enter Vehicle ID to Delete: ");
//             int vehicleId = Integer.parseInt(sc.nextLine());

//             ps.setInt(1, vehicleId);

//             int result = ps.executeUpdate();

//             if (result > 0) {
//                 System.out.println("Record Deleted Successfully!");
//             } else {
//                 System.out.println("Vehicle ID Not Found!");
//             }

//         } catch (Exception e) {
//             System.out.println("Delete Error: " + e.getMessage());
//         }
//     }

//     // Menu Using Switch Case
//     public static void menu() {

//         int choice;

//         do {

//             System.out.println("\n==================================");
//             System.out.println("   CAR CHALLAN MANAGEMENT SYSTEM");
//             System.out.println("==================================");

//             System.out.println("1. Display All Records");
//             System.out.println("2. Insert New Record");
//             System.out.println("3. Update Existing Record");
//             System.out.println("4. Delete Record");
//             System.out.println("5. Exit");

//             System.out.println("==================================");

//             System.out.print("Enter Your Choice: ");
//             choice = Integer.parseInt(sc.nextLine());

//             switch (choice) {

//                 case 1:
//                     displayAll();
//                     break;

//                 case 2:
//                     insert();
//                     break;

//                 case 3:
//                     update();
//                     break;

//                 case 4:
//                     delete();
//                     break;

//                 case 5:
//                     System.out.println("Exiting Program...");
//                     break;

//                 default:
//                     System.out.println("Invalid Choice! Try Again.");
//             }

//         } while (choice != 5);
//     }
// }
