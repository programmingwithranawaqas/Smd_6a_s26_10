package com.example.smd_6a_s26_10;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

/*
Structured Format
Database Engines - CRUD
SQLite Database
 - SQL language
Model Class
Database Helper
SQLiteOpenHelper
CRUD - insert, single vs all records, update, delete
 */

public class MainActivity extends AppCompatActivity {

    TextView tvBook;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        tvBook = findViewById(R.id.tvBook);

        DatabaseManager manager = new DatabaseManager(this);
        manager.open();
       // long id= manager.insertBook(new Book("C++ Programming", "Ahmad Kamal", "30-March-2026"));
//        if(id>0)
//        {
//            Toast.makeText(this, "Book inserted", Toast.LENGTH_SHORT).show();
//        }
//        else
//        {
//            Toast.makeText(this, "Book not inserted", Toast.LENGTH_SHORT).show();
//        }

        Book book = manager.getBookById(1);
        if(book!=null)
            tvBook.setText(book.getBookName()+"\n"+book.getBookAuthor());

        ArrayList<Book> books = new ArrayList<>();
        books = manager.getAllBooks();
        if(books.size()>0)
        {
            StringBuilder sb = new StringBuilder();
            for (Book b: books) {
                sb.append(b.getBookName()).append("\n");
            }
            tvBook.setText(sb.toString());
        }
//
//        Book book = books.get(0);
//        book.setBookName("JAVA Programming");
//        int id = manager.update(book);
//        if(id>0)
//        {
//            Toast.makeText(this, "Records updated", Toast.LENGTH_SHORT).show();
//        }

//        int id = manager.deleteBook(1);
//        if(id>0)
//        {
//            Toast.makeText(this, "Book deleted", Toast.LENGTH_SHORT).show();
//        }

        manager.close();

    }
}