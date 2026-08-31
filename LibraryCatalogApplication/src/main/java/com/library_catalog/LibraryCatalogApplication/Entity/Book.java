package com.library_catalog.LibraryCatalogApplication.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Book {
	   private String bookId;
	    private String title;
	    private String author;
	    private String category;
	    
	    public Book(){
	    	
	    }

}
