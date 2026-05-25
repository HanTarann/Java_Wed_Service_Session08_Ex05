package ra.edu.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ra.edu.exception.MarginViolationException;
import ra.edu.model.dto.request.StockOrderRequest;
import ra.edu.model.entity.StockOrder;
import ra.edu.repository.StockOrderRepository;

@Service
@RequiredArgsConstructor
public class PlaceOrderService {

    private final StockOrderRepository
            stockOrderRepository;

    public StockOrder placeOrder(
            StockOrderRequest request,
            String username
    ) {

        double referencePrice = 100.0;

        double percent =
                Math.abs(
                        request.getPrice()
                                - referencePrice
                ) / referencePrice * 100;

        if (percent > 7) {

            throw new MarginViolationException(
                    "Giá đặt vượt quá biên độ 7%"
            );
        }

        StockOrder order =
                StockOrder.builder()
                        .stockCode(
                                request.getStockCode()
                        )
                        .quantity(
                                request.getQuantity()
                        )
                        .price(
                                request.getPrice()
                        )
                        .orderType(
                                request.getOrderType()
                        )
                        .build();

        return stockOrderRepository.save(order);
    }
}