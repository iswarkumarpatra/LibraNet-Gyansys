package task;

import java.util.*;

//common blueprint class for all 3 items
abstract class Item {
  private int id;
  protected String title;
  private String author;
  private int copies;
  private int yearOfPub;
  private boolean available;
  private int finePerDay = 10;
  private int maxBorrowDays = 7;
  private int totalFine;

  public Item(int id, String title, String author, int copies, int yearOfPub) {
      this.id = id;
      this.title = title;
      this.author = author;
      this.copies = copies;
      this.yearOfPub = yearOfPub;
      setAvailable();
  }   

  public int getId() {
      return id;
  }

  public String getTitle() {
      return title;
  }

  public boolean isAvailable() {
      return available;
  }

  public void setAvailable() {
      this.available = this.copies > 0;
  }

  public void calculateFine(int borrowedDays) {
      this.totalFine = 0;
      if (borrowedDays > this.maxBorrowDays) {
          this.totalFine = (borrowedDays - this.maxBorrowDays) * this.finePerDay;
      }
  }

  public int getTotalFine() {
      return totalFine;
  }

  public void displayItemDetails() {
      System.out.println("ID: " + this.id);
      System.out.println("Title: " + this.title);
      System.out.println("Author: " + this.author);
      System.out.println("Copies: " + this.copies);
      System.out.println("Year of Publication: " + this.yearOfPub);
      if (this.available) {
          System.out.println("Status: Available");
      } else {
          System.out.println("Status: Not Available");
      }
  }

  public void decreaseCopies() {
      if (copies > 0) {
          copies--;
      }
      setAvailable();
  }

  public void increaseCopies() {
      copies++;
      setAvailable();
  }
}

//class for book item
class Book extends Item {
  private int pages;

  public Book(int id, String title, String author, int copies, int yearOfPub, int pages) {
      super(id, title, author, copies, yearOfPub);
      this.pages = pages;
  }

  public int getPages() {
      return this.pages;
  }
}

//class for audiobook item
interface Playable {
  void play();
  void pause();
  void restart();
}

class Audiobook extends Item implements Playable {
  private int duration;

  public Audiobook(int id, String title, String author, int copies, int yearOfPub, int duration) {
      super(id, title, author, copies, yearOfPub);
      this.duration = duration;
  }

  public int getDuration() {
      return this.duration;
  }

  @Override
  public void play() {
      System.out.println("Playing audiobook: " + this.getTitle());
  }

  @Override
  public void pause() {
      System.out.println("Pausing audiobook: " + this.getTitle());
  }

  @Override
  public void restart() {
      System.out.println("Restarting audiobook: " + this.getTitle());
  }
}

//class for magazine item
class Magazine extends Item {
  private int issueNo;

  public Magazine(int id, String title, String author, int copies, int yearOfPub, int issueNo) {
      super(id, title, author, copies, yearOfPub);
      this.issueNo = issueNo;
  }

  public int getIssueNo() {
      return this.issueNo;
  }
}

//class for customer
class Customer {
  private String custId;
  private String custName;
  private String password;

  public Customer(String custId, String custName, String password) {
      this.custId = custId;
      this.custName = custName;
      this.password = password;
  }

  public String getCustomerId() {
      return custId;
  }

  public String getCustomerName() {
      return custName;
  }

  public boolean validatePassword(String inputPassword) {
      return password.equals(inputPassword);
  }
}

//class for Creating Item
class CreateItem {
  public static Item createItem(String itemType, int id, String title, String author, int copies, int yearOfPub,
          int extra) {
      switch (itemType.toLowerCase()) {
          case "book":
              return new Book(id, title, author, copies, yearOfPub, extra);
          case "audiobook":
              return new Audiobook(id, title, author, copies, yearOfPub, extra);
          case "magazine":
              return new Magazine(id, title, author, copies, yearOfPub, extra);
          default:
              throw new IllegalArgumentException("Invalid item type: " + itemType);
      }
  }
}

//class for borrowing item
class BorrowItem {
  private Item item;
  private Customer customer;
  private int borrowedDays;

  public BorrowItem(Item item, Customer customer) {
      this.item = item;
      this.customer = customer;
      item.decreaseCopies();
  }

  public void returnItem(int borrowedDays) {
      this.borrowedDays = borrowedDays;
      item.calculateFine(borrowedDays);
      item.increaseCopies();
  }

  public Item getItem() {
      return item;
  }

  public Customer getCustomer() {
      return customer;
  }

  public int getBorrowedDays() {
      return borrowedDays;
  }

  public int getTotalFine() {
      return item.getTotalFine();
  }
}

//class for library management
class LibraryManagement {
  List<Item> items;
  List<Customer> customers;
  List<BorrowItem> borrowList;

  public LibraryManagement() {
      this.items = new ArrayList<>();
      this.customers = new ArrayList<>();
      this.borrowList = new ArrayList<>();
  }

  public void addItem(Item item) {
      items.add(item);
  }

  public void addCustomer(Customer customer) {
      customers.add(customer);
  }

  public Item searchItemByTitle(String title) {
      for (Item i : items) {
          if (i.getTitle().equalsIgnoreCase(title)) {
              return i;
          }
      }
      return null;
  }

  public Customer authenticateCustomer(String custId, String password) {
      for (Customer c : customers) {
          if (c.getCustomerId().equals(custId) && c.validatePassword(password)) {
              return c;
          }
      }
      return null;
  }

  public void borrowItem(Item item, Customer customer) {
      if (item.isAvailable()) {
          BorrowItem borrow = new BorrowItem(item, customer);
          borrowList.add(borrow);
          System.out.println("Item borrowed successfully by " + customer.getCustomerName());
      } else {
          System.out.println("Item is not available for borrowing.");
      }
  }

  public void returnItem(BorrowItem borrowRecord, int borrowedDays) {
      borrowRecord.returnItem(borrowedDays);
      borrowList.remove(borrowRecord);
      System.out.println("Item returned successfully by " + borrowRecord.getCustomer().getCustomerName()
              + ". Fine: Rs " + borrowRecord.getTotalFine());
  }
}

public class source1 {
  public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      LibraryManagement lib = new LibraryManagement();

     

      while (true) {
          System.out.println("Library Menu");
          System.out.println("1. Add Item");
          System.out.println("2. Add Customer");
          System.out.println("3. Search Item");
          System.out.println("4. Borrow Item");
          System.out.println("5. Return Item");
          System.out.println("6. Exit");
          System.out.print("Enter choice: ");
          int choice = sc.nextInt();
          sc.nextLine();

          switch (choice) {
              case 1:
                  System.out.print("Enter type (book/audiobook/magazine): ");
                  String type = sc.nextLine();
                  System.out.print("Enter ID: ");
                  int id = sc.nextInt();
                  sc.nextLine();
                  System.out.print("Enter Title: ");
                  String title = sc.nextLine();
                  System.out.print("Enter Author: ");
                  String author = sc.nextLine();
                  System.out.print("Enter No of Copies: ");
                  int copies = sc.nextInt();
                  System.out.print("Enter Year of Publication: ");
                  int year = sc.nextInt();
                  System.out.print("Enter Extra Attribute (pages/duration/issue): ");
                  int extra = sc.nextInt();

                  Item newItem = CreateItem.createItem(type, id, title, author, copies, year, extra);
                  lib.addItem(newItem);
                  System.out.println("Item added successfully!");
                  break;

              case 2:
                  System.out.print("Enter Customer ID: ");
                  String custId = sc.nextLine();
                  System.out.print("Enter Customer Name: ");
                  String custName = sc.nextLine();
                  System.out.print("Enter Password: ");
                  String pass = sc.nextLine();

                  Customer newCust = new Customer(custId, custName, pass);
                  lib.addCustomer(newCust);
                  System.out.println("Customer added successfully!");
                  break;

              case 3:
                  System.out.print("Enter title to search: ");
                  String stitle = sc.nextLine();
                  Item found = lib.searchItemByTitle(stitle);
                  if (found != null) {
                      found.displayItemDetails();
                  } else {
                      System.out.println("Item not found!");
                  }
                  break;

              case 4:
                  System.out.print("Enter Customer ID: ");
                  String cid = sc.nextLine();
                  System.out.print("Enter Password: ");
                  String pwd = sc.nextLine();
                  Customer cust = lib.authenticateCustomer(cid, pwd);

                  if (cust != null) {
                      System.out.print("Enter Item Title to borrow: ");
                      String t = sc.nextLine();
                      Item i = lib.searchItemByTitle(t);
                      if (i != null) {
                          lib.borrowItem(i, cust);
                      } else {
                          System.out.println("Item not found!");
                      }
                  } else {
                      System.out.println("Invalid login!");
                  }
                  break;

              case 5:
                  System.out.print("Enter Item Title to return: ");
                  String ret = sc.nextLine();
                  Item itemToReturn = lib.searchItemByTitle(ret);
                  if (itemToReturn != null) {
                      BorrowItem record = null;
                      for (BorrowItem b : new ArrayList<>(lib.borrowList)) {
                          if (b.getItem().equals(itemToReturn)) {
                              record = b;
                              break;
                          }
                      }
                      if (record != null) {
                          System.out.print("Enter number of days item was borrowed: ");
                          int days = sc.nextInt();
                          lib.returnItem(record, days);
                      } else {
                          System.out.println("This item was not borrowed!");
                      }
                  } else {
                      System.out.println("Item not found!");
                  }
                  break;

              case 6:
                  System.out.println("Exiting");
                  sc.close();
                  return;

              default:
                  System.out.println("Invalid choice!");
          }
      }
  }
}
