package ra.edu.advice;

import org.springframework.http.*;
import org.springframework.web.bind.*;
import org.springframework.web.bind.annotation.*;
import ra.edu.exception.*;
import ra.edu.model.dto.response.ApiDataResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(
            MarketClosedException.class
    )
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiDataResponse<?> handleMarketClosed(
            MarketClosedException ex
    ) {

        return new ApiDataResponse<>(
                false,
                ex.getMessage(),
                null,
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(
            InsufficientFundsException.class
    )
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiDataResponse<?> handleFunds(
            InsufficientFundsException ex
    ) {

        return new ApiDataResponse<>(
                false,
                ex.getMessage(),
                null,
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(
            MarginViolationException.class
    )
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiDataResponse<?> handleMargin(
            MarginViolationException ex
    ) {

        return new ApiDataResponse<>(
                false,
                ex.getMessage(),
                null,
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(
            MethodArgumentNotValidException.class
    )
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiDataResponse<?> handleValidation(
            MethodArgumentNotValidException ex
    ) {

        String message =
                ex.getBindingResult()
                        .getFieldError()
                        .getDefaultMessage();

        return new ApiDataResponse<>(
                false,
                message,
                null,
                HttpStatus.BAD_REQUEST
        );
    }
}