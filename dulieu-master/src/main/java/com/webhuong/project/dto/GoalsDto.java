package com.webhuong.project.dto;

import javax.persistence.Column;

public class GoalsDto {
	
	
	   
	    private Integer match_no ;
	  	
	  
	    private Integer goal_time;
	    
	    
	    private String goal_type ;
		
	  
	    private Integer goal_haif	;
		
	  
	    private Integer full_time	;

		public Integer getMatch_no() {
			return match_no;
		}

		public void setMatch_no(Integer match_no) {
			this.match_no = match_no;
		}

		public Integer getGoal_time() {
			return goal_time;
		}

		public void setGoal_time(Integer goal_time) {
			this.goal_time = goal_time;
		}

		public String getGoal_type() {
			return goal_type;
		}

		public void setGoal_type(String goal_type) {
			this.goal_type = goal_type;
		}

		public Integer getGoal_haif() {
			return goal_haif;
		}

		public void setGoal_haif(Integer goal_haif) {
			this.goal_haif = goal_haif;
		}

		public Integer getFull_time() {
			return full_time;
		}

		public void setFull_time(Integer full_time) {
			this.full_time = full_time;
		}
	    
	
	
	
	
}
