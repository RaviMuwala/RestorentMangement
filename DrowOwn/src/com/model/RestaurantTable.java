package com.model;

public class RestaurantTable  {
	private int tableId;
	private String status;
	
	public int getTableId() {
		return tableId;
	}
	public void setTableId(int tableId) {
		this.tableId = tableId;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public RestaurantTable (int tableId, String status) {
		super();
		this.tableId = tableId;
		this.status = status;
	}
	@Override
	public String toString() {
		return "Table [tableId=" + tableId + ", status=" + status + "]";
	}
	
}






