package com.webhuong.project.model;

import java.util.List;

import org.springframework.web.bind.annotation.PathVariable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Status {
   String elapsed ;
   
   @JsonProperty(value = "long")
   private String chieudai ;
  

   @JsonProperty(value = "short")
   private String chieurong ;
   
   
public String getChieurong() {
	return chieurong;
}

public void setChieurong(String chieurong) {
	this.chieurong = chieurong;
}

/**
 * 
 */
public Status() {
	super();
	// TODO Auto-generated constructor stub
}

public String getElapsed() {
	return elapsed;
}

public void setElapsed(String elapsed) {
	this.elapsed = elapsed;
}

public String getChieudai() {
	return chieudai;
}

public void setChieudai(String chieudai) {
	this.chieudai = chieudai;
}
   




   
}
