package ra.edu.aspect;

import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ra.edu.exception.InsufficientFundsException;
import ra.edu.model.dto.request.StockOrderRequest;
import ra.edu.model.entity.AccountBalance;
import ra.edu.repository.AccountBalanceRepository;

@Aspect
@Component
@RequiredArgsConstructor
@Order(3)
public class BalanceValidationAspect {

    private final AccountBalanceRepository
            accountBalanceRepository;

    @Before("""
            execution(* ra.edu.service.PlaceOrderService.placeOrder(..))
            && args(request, username)
            """)
    public void checkBalance(
            StockOrderRequest request,
            String username
    ) {

        AccountBalance balance =
                accountBalanceRepository
                        .findById(username)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Không tìm thấy tài khoản"
                                ));

        double total =
                request.getQuantity()
                        * request.getPrice();

        if (balance.getCashAvailable()
                < total) {

            throw new InsufficientFundsException(
                    "Không đủ số dư để đặt lệnh"
            );
        }
    }
}