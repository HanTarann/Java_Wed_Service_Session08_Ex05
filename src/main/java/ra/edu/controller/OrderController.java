package ra.edu.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import ra.edu.model.dto.request.StockOrderRequest;
import ra.edu.model.dto.response.ApiDataResponse;
import ra.edu.model.entity.StockOrder;
import ra.edu.service.PlaceOrderService;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final PlaceOrderService
            placeOrderService;

    @PostMapping("/place")
    public ResponseEntity<
            ApiDataResponse<StockOrder>>
    placeOrder(

            @Valid
            @RequestBody
            StockOrderRequest request,

            @RequestHeader("X-User")
            String username
    ) {

        return new ResponseEntity<>(
                new ApiDataResponse<>(
                        true,
                        "Đặt lệnh thành công",
                        placeOrderService
                                .placeOrder(
                                        request,
                                        username
                                ),
                        HttpStatus.OK
                ),
                HttpStatus.OK
        );
    }
}