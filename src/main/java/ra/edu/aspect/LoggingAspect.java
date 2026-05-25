package ra.edu.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ra.edu.model.dto.request.StockOrderRequest;

@Aspect
@Component
@Order(1)
public class LoggingAspect {

    @Before("""
            execution(* ra.edu.service.PlaceOrderService.placeOrder(..))
            && args(request, username)
            """)
    public void logOrder(
            JoinPoint joinPoint,
            StockOrderRequest request,
            String username
    ) {

        System.out.println(
                "[LOG] User: "
                        + username
                        + " | Stock: "
                        + request.getStockCode()
                        + " | Quantity: "
                        + request.getQuantity()
                        + " | Price: "
                        + request.getPrice()
        );
    }
}