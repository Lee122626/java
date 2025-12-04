import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

// 1. 图书实体类：封装属性，提供getter/setter
class Book implements Serializable { // 实现序列化接口，支持文件存储
    private String isbn;       // ISBN编号
    private String bookName;   // 书名
    private String author;     // 作者
    private int stock;         // 库存数量

    public Book(String isbn, String bookName, String author, int stock) {
        this.isbn = isbn;
        this.bookName = bookName;
        this.author = author;
        this.stock = stock;
    }

    // getter/setter方法（用于排序、库存修改）
    public String getIsbn() { return isbn; }
    public String getBookName() { return bookName; }
    public String getAuthor() { return author; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    // 重写toString，方便展示图书信息
    @Override
    public String toString() {
        return "ISBN：" + isbn + " | 书名：" + bookName + " | 作者：" + author + " | 库存：" + stock;
    }
}

// 2. 图书管理核心类：实现所有业务功能
public class BookManagementSystem {
    private static final String FILE_PATH = "books.dat"; // 图书数据存储文件
    private ArrayList<Book> bookList = new ArrayList<>(); // 存储图书的集合
    private Scanner scanner = new Scanner(System.in);

    // 初始化：启动时从文件加载图书数据
    public BookManagementSystem() {
        loadBooksFromFile();
    }

    // 功能1：添加图书
    public void addBook() {
        System.out.print("请输入ISBN编号：");
        String isbn = scanner.nextLine();
        System.out.print("请输入书名：");
        String bookName = scanner.nextLine();
        System.out.print("请输入作者：");
        String author = scanner.nextLine();
        System.out.print("请输入库存数量：");
        int stock = Integer.parseInt(scanner.nextLine());

        // 检查ISBN是否重复
        for (Book book : bookList) {
            if (book.getIsbn().equals(isbn)) {
                System.out.println("错误：该ISBN编号已存在，添加失败！");
                return;
            }
        }

        bookList.add(new Book(isbn, bookName, author, stock));
        sortBooksByIsbn(); // 添加后按ISBN升序排序
        saveBooksToFile(); // 持久化到文件
        System.out.println("图书添加成功！");
    }

    // 功能2：查看所有图书（按ISBN升序）
    public void viewAllBooks() {
        if (bookList.isEmpty()) {
            System.out.println("暂无图书信息！");
            return;
        }
        System.out.println("\n===== 图书列表（按ISBN升序） =====");
        for (int i = 0; i < bookList.size(); i++) {
            System.out.println((i + 1) + ". " + bookList.get(i));
        }
        System.out.println("=================================\n");
    }

    // 功能3：借书（按ISBN）
    public void borrowBook() {
        System.out.print("请输入要借阅的图书ISBN编号：");
        String isbn = scanner.nextLine();
        Book targetBook = findBookByIsbn(isbn);

        if (targetBook == null) {
            System.out.println("错误：未找到该ISBN对应的图书！");
        } else if (targetBook.getStock() <= 0) {
            System.out.println("错误：该图书库存不足，借阅失败！");
        } else {
            targetBook.setStock(targetBook.getStock() - 1);
            saveBooksToFile(); // 持久化库存变更
            System.out.println("借阅成功！当前库存：" + targetBook.getStock());
        }
    }

    // 功能4：还书（按ISBN）
    public void returnBook() {
        System.out.print("请输入要归还的图书ISBN编号：");
        String isbn = scanner.nextLine();
        Book targetBook = findBookByIsbn(isbn);

        if (targetBook == null) {
            System.out.println("错误：未找到该ISBN对应的图书！");
        } else {
            targetBook.setStock(targetBook.getStock() + 1);
            saveBooksToFile(); // 持久化库存变更
            System.out.println("归还成功！当前库存：" + targetBook.getStock());
        }
    }

    // 辅助方法：按ISBN查找图书
    private Book findBookByIsbn(String isbn) {
        for (Book book : bookList) {
            if (book.getIsbn().equals(isbn)) {
                return book;
            }
        }
        return null;
    }

    // 辅助方法：按ISBN升序排序图书（使用Comparator）
    private void sortBooksByIsbn() {
        Collections.sort(bookList, new Comparator<Book>() {
            @Override
            public int compare(Book b1, Book b2) {
                return b1.getIsbn().compareTo(b2.getIsbn()); // 字符串按字典序升序
            }
        });
    }

    // 功能5-1：将图书信息保存到文件（序列化）
    private void saveBooksToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {
            oos.writeObject(bookList);
        } catch (IOException e) {
            System.out.println("保存图书数据失败：" + e.getMessage());
        }
    }

    // 功能5-2：从文件加载图书信息（反序列化）
    @SuppressWarnings("unchecked")
    private void loadBooksFromFile() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return; // 文件不存在则初始化空集合
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_PATH))) {
            bookList = (ArrayList<Book>) ois.readObject();
            sortBooksByIsbn(); // 加载后重新排序
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("加载图书数据失败：" + e.getMessage());
        }
    }

    // 系统菜单
    public void showMenu() {
        while (true) {
            System.out.println("===== 图书管理系统 =====");
            System.out.println("1. 添加图书");
            System.out.println("2. 查看所有图书");
            System.out.println("3. 借书");
            System.out.println("4. 还书");
            System.out.println("5. 退出系统");
            System.out.print("请选择操作（1-5）：");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addBook();
                    break;
                case "2":
                    viewAllBooks();
                    break;
                case "3":
                    borrowBook();
                    break;
                case "4":
                    returnBook();
                    break;
                case "5":
                    System.out.println("退出系统，数据已自动保存！");
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("输入错误，请选择1-5的选项！");
            }
        }
    }

    // 主方法：启动系统
    public static void main(String[] args) {
        BookManagementSystem system = new BookManagementSystem();
        system.showMenu();
    }
}