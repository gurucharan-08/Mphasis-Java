package com.mphasis.myfirsthibernate.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="blogpost")
public class BlogPost {
	@Id
	@Column(name="id",length=5)
	private String id;
	@Column(name="title",length=20)
	private String title;
	@Column(name="author",length=20)
	private String author;
	@OneToMany(mappedBy = "blogpost",cascade = CascadeType.PERSIST)
	private List<Comment> comments = new ArrayList<Comment>();
	
	
	
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public BlogPost() {
		// TODO Auto-generated constructor stub
	}
	public BlogPost(String id, String title, String author) {
		
		this.id = id;
		this.title = title;
		this.author = author;
	}
	@Override
	public int hashCode() {
		return Objects.hash(id);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		BlogPost other = (BlogPost) obj;
		return Objects.equals(id, other.id);
	}
	public void addComment(Comment c) {
		comments.add(c);
	}
	
	public void removeComment(Comment c) {
		comments.remove(c);
	}
	public List<Comment> getComments() {
		return comments;
	}
	public void setComments(List<Comment> comments) {
		this.comments = comments;
	}
	
	
	

}
