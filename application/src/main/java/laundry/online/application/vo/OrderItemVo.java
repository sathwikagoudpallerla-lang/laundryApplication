package laundry.online.application.vo;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)

public class OrderItemVo {
	private Long id;
    private String garmentType;
    private int quantity;
    private double price;
    private OrderVo order;


}
