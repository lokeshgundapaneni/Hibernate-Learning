package com.telsuko.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
public class AnswerTable {
	@Id
	@Column(name="Answer_id")
	private Integer id;
	
	private String answer;
	@ManyToOne(cascade=CascadeType.ALL)
	private QuestionTable questionlist;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getAnswer() {
		return answer;
	}
	public void setAnswer(String answer) {
		this.answer = answer;
	}
	public QuestionTable getQuestionlist() {
		return questionlist;
	}
	public void setQuestionlist(QuestionTable questionlist) {
		this.questionlist = questionlist;
	}
	@Override
	public String toString() {
		return "AnswerTable [id=" + id + ", answer=" + answer + ", questionlist=" + questionlist + "]";
	}

	
	
}
