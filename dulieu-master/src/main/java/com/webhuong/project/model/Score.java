package com.webhuong.project.model;

public class Score {
  Halftime halftime = new Halftime() ;
  Fulltime fulltime = new Fulltime() ;
  Extratime extratime = new Extratime() ;
  Penalty penalty = new Penalty() ;
  
  
public Halftime getHalftime() {
	return halftime;
}
public void setHalftime(Halftime halftime) {
	this.halftime = halftime;
}
public Fulltime getFulltime() {
	return fulltime;
}
public void setFulltime(Fulltime fulltime) {
	this.fulltime = fulltime;
}
public Extratime getExtratime() {
	return extratime;
}
public void setExtratime(Extratime extratime) {
	this.extratime = extratime;
}
public Penalty getPenalty() {
	return penalty;
}
public void setPenalty(Penalty penalty) {
	this.penalty = penalty;
}
/**
 * 
 */
public Score() {
	super();
	// TODO Auto-generated constructor stub
}
  
	
	
}
