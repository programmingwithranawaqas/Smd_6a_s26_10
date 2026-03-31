package com.example.smd_6a_s26_10;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.util.ArrayList;

public class DatabaseManager {
    static final String DATABASE_NAME = "LibraryDB";
    static final int DATABASE_VERSION = 2;
    static final String TABLE_BOOK = "books";
    static final String COLUMN_ID = "book_id";
    static final String COLUMN_NAME = "book_name";
    static final String COLUMN_AUTHOR = "book_author";
    static final String COLUMN_DATE = "publication_date";

    Context context;
    DBHelper helper;



    public DatabaseManager(Context context)
    {
        this.context = context;
    }

    public void open()
    {
        helper = new DBHelper(context);
    }

    public long insertBook(Book book)
    {
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COLUMN_NAME, book.getBookName());
        cv.put(COLUMN_AUTHOR, book.getBookAuthor());
        cv.put(COLUMN_DATE, book.getPublicationDate());
        long id = db.insert(TABLE_BOOK, null, cv);
        db.close();
        return id;
    }

    public Book getBookById(int id)
    {
        SQLiteDatabase db = helper.getReadableDatabase();

        Cursor cursor = db.query(TABLE_BOOK,
                null,
                COLUMN_ID+"=?",
                new String[]{String.valueOf(id)},
                null, null, null);

        Book book = null;

        if(cursor!=null && cursor.moveToFirst())
        {
            int index_name = cursor.getColumnIndex(COLUMN_NAME);
            int index_author = cursor.getColumnIndex(COLUMN_AUTHOR);
            int index_date = cursor.getColumnIndex(COLUMN_DATE);

            book = new Book();
            book.setBookId(id);
            book.setBookName(cursor.getString(index_name));
            book.setBookAuthor(cursor.getString(index_author));
            book.setPublicationDate(cursor.getString(index_date));
            cursor.close();
        }
        db.close();
        return book;
    }

    public ArrayList<Book> getAllBooks()
    {
        SQLiteDatabase db = helper.getReadableDatabase();

        Cursor cursor = db.query(TABLE_BOOK,
                null,
                null,
                null,
                null, null, null);

        ArrayList<Book> books = new ArrayList<>();

        if(cursor!=null && cursor.moveToFirst())
        {
            do {
                int index_name = cursor.getColumnIndex(COLUMN_NAME);
                int index_id = cursor.getColumnIndex(COLUMN_ID);
                int index_author = cursor.getColumnIndex(COLUMN_AUTHOR);
                int index_date = cursor.getColumnIndex(COLUMN_DATE);

                Book book = new Book();
                book.setBookId(cursor.getInt(index_id));
                book.setBookName(cursor.getString(index_name));
                book.setBookAuthor(cursor.getString(index_author));
                book.setPublicationDate(cursor.getString(index_date));
                books.add(book);
            }while(cursor.moveToNext());

            cursor.close();
        }

        db.close();
        return books;
    }

    public int update(Book book)
    {
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COLUMN_NAME, book.getBookName());
        cv.put(COLUMN_AUTHOR, book.getBookAuthor());
        cv.put(COLUMN_DATE, book.getPublicationDate());
        int id = db.update(TABLE_BOOK,
                cv,
                COLUMN_ID+"=?",
                new String[]{String.valueOf(book.getBookId())});
        db.close();
        return id;
    }

    public int deleteBook(int id)
    {
        SQLiteDatabase db = helper.getWritableDatabase();
        int count = db.delete(TABLE_BOOK, COLUMN_ID+"=?",
                new String[]{String.valueOf(id)});
        db.close();
        return count;
    }

    public void close()
    {
        helper.close();
    }


    private class DBHelper extends SQLiteOpenHelper
    {

        public DBHelper(@Nullable Context context) {
            super(context, DATABASE_NAME, null, DATABASE_VERSION);
        }

        @Override
        public void onCreate(SQLiteDatabase sqLiteDatabase) {
            // schema
            String createTable = "CREATE TABLE "+TABLE_BOOK+"("
                    +COLUMN_ID+" INTEGER PRIMARY KEY AUTOINCREMENT, "
                    +COLUMN_NAME+" TEXT, "
                    +COLUMN_AUTHOR+" TEXT, "
                    +COLUMN_DATE+" TEXT)";
            sqLiteDatabase.execSQL(createTable);
        }

        @Override
        public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
            // backup data
            // drop
            sqLiteDatabase.execSQL("DROP TABLE IF EXISTS "+TABLE_BOOK);
            onCreate(sqLiteDatabase);
        }
    }

}
