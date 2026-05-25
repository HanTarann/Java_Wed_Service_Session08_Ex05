package ra.edu.aspect;

import org.aspectj.lang.annotation.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ra.edu.exception.MarketClosedException;

import java.time.LocalTime;

@Aspect
@Component
@Order(2)
public class TradingTimeAspect {

    @Before("""
            execution(* ra.edu.service.PlaceOrderService.placeOrder(..))
            """)
    public void checkTradingTime() {

        LocalTime now =
                LocalTime.now();

        LocalTime open =
                LocalTime.of(9, 0);

        LocalTime close =
                LocalTime.of(15, 0);

        if (now.isBefore(open)
                || now.isAfter(close)) {

            throw new MarketClosedException(
                    "Sàn giao dịch đã đóng cửa"
            );
        }
    }
}