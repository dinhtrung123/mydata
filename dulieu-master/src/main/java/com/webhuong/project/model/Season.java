package com.webhuong.project.model;

public class Season {
  String year ;
  String  start ;
  String end ;
  boolean current ;
  
  Coverage coverage = new Coverage() ;
  
  
  
public Coverage getCoverage() {
	return coverage;
}
public void setCoverage(Coverage coverage) {
	this.coverage = coverage;
}
/**
 * 
 */
public Season() {
	super();
	// TODO Auto-generated constructor stub
}
public String getYear() {
	return year;
}
public void setYear(String year) {
	this.year = year;
}
public String getStart() {
	return start;
}
public void setStart(String start) {
	this.start = start;
}
public String getEnd() {
	return end;
}
public void setEnd(String end) {
	this.end = end;
}
public boolean isCurrent() {
	return current;
}
public void setCurrent(boolean current) {
	this.current = current;
}
  
}
