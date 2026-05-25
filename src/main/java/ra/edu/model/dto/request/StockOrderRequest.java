package ra.edu.model.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class StockOrderRequest {
    @Pattern(
            regexp = "^[A-Z]{3}$",
            message = "Mã chứng khoán phải gồm 3 ký tự in hoa"
    )
    private String stockCode;
    @Min(
            value = 100,
            message = "Khối lượng tối thiểu là 100"
    )
    private Integer quantity;

    @Positive(message = "Giá phải > 0")
    private Double price;

    @Pattern(
            regexp = "^(BUY|SELL)$",
            message = "Order type phải là BUY hoặc SELL"
    )
    private String orderType;
}