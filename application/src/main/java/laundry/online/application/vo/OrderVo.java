package laundry.online.application.vo;

import java.time.OffsetDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)

public class OrderVo {
	private Long id;

    private String customerName;
    private String phone;
    private String status;
    private Double totalAmount;
    private OffsetDateTime createdAt;
    private List<OrderItemVo>orderItemsVo;
}
