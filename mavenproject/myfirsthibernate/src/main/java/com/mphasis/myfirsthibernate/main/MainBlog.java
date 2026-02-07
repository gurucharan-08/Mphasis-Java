package com.mphasis.myfirsthibernate.main;

import com.mphasis.myfirsthibernate.DAO.BlogPostDAO;
import com.mphasis.myfirsthibernate.model.BlogPost;
import com.mphasis.myfirsthibernate.model.Comment;

public class MainBlog {
	
	public static void main(String[] args) {
		BlogPostDAO blogpostDAO= new BlogPostDAO();
		BlogPost b1 = new BlogPost("B1","Rich Dad Poor Dad","Dr .jow");
		Comment c1 = new Comment("C1","Jhon","nice article");
		Comment c2 = new Comment("C2","Wick","Must Read");
		b1.addComment(c1);
		b1.addComment(c2);
		BlogPost newb = blogpostDAO.save(b1);
		System.out.println(newb.getTitle()+" Saved....");
	}

}
