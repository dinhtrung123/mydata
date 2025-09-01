package com.webhuong.project.model;

public class GioHangMap {
	 private Long rowid ;
	  private Integer qty ;
	
	
	public GioHangMap(Long rowid, Integer qty) {
		super();
		this.rowid = rowid;
		this.qty = qty;
	}
	public Integer getQty() {
		return qty;
	}
	public void setQty(Integer qty) {
		this.qty = qty;
	}
	public Long getRowid() {
		return rowid;
	}
	public void setRowid(Long rowid) {
		this.rowid = rowid;
	}
	@Override
	public String toString() {
		return "GioHangMap [qty=" + qty + ", rowid=" + rowid + "]";
	}
  
    
}
