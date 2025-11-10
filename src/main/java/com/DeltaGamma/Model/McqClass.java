package com.DeltaGamma.Model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class McqClass {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	  private String subject;

	 
	    private String question;

	
	    private String option1;


	    private String option2;

	    private String option3;

	    private String option4;

	
	    private int correctOption;


		public int getId() {
			return id;
		}


		public void setId(int id) {
			this.id = id;
		}


		public String getSubject() {
			return subject;
		}


		public void setSubject(String subject) {
			this.subject = subject;
		}


		public String getQuestion() {
			return question;
		}


		public void setQuestion(String question) {
			this.question = question;
		}


		public String getOption1() {
			return option1;
		}


		public void setOption1(String option1) {
			this.option1 = option1;
		}


		public String getOption2() {
			return option2;
		}


		public void setOption2(String option2) {
			this.option2 = option2;
		}


		public String getOption3() {
			return option3;
		}


		public void setOption3(String option3) {
			this.option3 = option3;
		}


		public String getOption4() {
			return option4;
		}


		public void setOption4(String option4) {
			this.option4 = option4;
		}


		public int getCorrectOption() {
			return correctOption;
		}


		public void setCorrectOption(int correctOption) {
			this.correctOption = correctOption;
		}


		
}
