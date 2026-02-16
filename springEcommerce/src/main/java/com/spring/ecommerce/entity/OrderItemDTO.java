package com.spring.ecommerce.entity;

public class OrderItemDTO {

		private Integer productid;
		private Integer quantity;
		private Double unitPrice;
		public OrderItemDTO(Integer productid, Integer quantity, Double unitPrice) {
			super();
			this.productid = productid;
			this.quantity = quantity;
			this.unitPrice = unitPrice;
		}
		public Integer getProductid() {
			return productid;
		}
		public void setProductid(Integer productid) {
			this.productid = productid;
		}
		public Integer getQuantity() {
			return quantity;
		}
		public void setQuantity(Integer quantity) {
			this.quantity = quantity;
		}
		public Double getUnitPrice() {
			return unitPrice;
		}
		public void setUnitPrice(Double unitPrice) {
			this.unitPrice = unitPrice;
		}
	}
