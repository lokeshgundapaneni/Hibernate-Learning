package com.telsuko.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class QuestionTable {
	@Id
	@Column(name="Question_id")
	private Integer id;
	
	private String question;
	@OneToMany(cascade=CascadeType.ALL)
	private List<AnswerTable> answerlist;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getQuestion() {
		return question;
	}
	public void setQuestion(String question) {
		this.question = question;
	}
	public List<AnswerTable> getAnswerlist() {
		return answerlist;
	}
	public void setAnswerlist(List<AnswerTable> answerlist) {
		this.answerlist = answerlist;
	}
	@Override
	public String toString() {
		return "QuestionTable [id=" + id + ", question=" + question + ", answerlist=" + answerlist + "]";
	}	
}
