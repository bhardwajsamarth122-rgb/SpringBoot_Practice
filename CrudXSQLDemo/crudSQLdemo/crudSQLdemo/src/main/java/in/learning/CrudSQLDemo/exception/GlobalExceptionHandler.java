package in.learning.CrudSQLDemo.exception;

import in.learning.CrudSQLDemo.dto.ExceptionResponseDto;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice // Controller Helper class for exception handling
public class GlobalExceptionHandler {

//  <------------------------------------ Hierarchy Is Set For All The Exception Methods ------------------------------------>
//  Order Doesnt Matter
// Order Matters in Try Catch Block Of Java

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ExceptionResponseDto> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException ex, HttpServletRequest request) {

        ExceptionResponseDto exceptionResponseDto = new ExceptionResponseDto(
                LocalDateTime.now(),
                HttpStatus.CONFLICT.value(),
                HttpStatus.CONFLICT.getReasonPhrase(),
                ex.getMessage(),
                request.getContextPath()
        );

        return ResponseEntity
                .status(409)
                .body(exceptionResponseDto);

    }

//    <------------------------------ Resource Not Foud ------------------------------>

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ExceptionResponseDto> resourceNotFound(ResourceNotFoundException e, HttpServletRequest req) {

        ExceptionResponseDto exceptionResponseDto = new ExceptionResponseDto(
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                HttpStatus.NOT_FOUND.getReasonPhrase(),
                e.getMessage(),
                req.getRequestURI()
        );

        return ResponseEntity
                .status(404)
                .body(exceptionResponseDto);
    }

//    <------------------------------ Resource Not Foud ------------------------------>

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ExceptionResponseDto> duplicateResourceException(DuplicateResourceException e, HttpServletRequest req){

        ExceptionResponseDto exceptionResponseDto = new ExceptionResponseDto(
                LocalDateTime.now(),
                HttpStatus.CONFLICT.value(),
                HttpStatus.CONFLICT.getReasonPhrase(),
                e.getMessage(),
                req.getRequestURI()
        );

        return ResponseEntity
                .status(409)
                .body(exceptionResponseDto);
    }

//    <------------------------------ RunTime Exception ------------------------------>

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ExceptionResponseDto> handelRuntimeException(RuntimeException ex, HttpServletRequest req){

        ExceptionResponseDto exceptionResponseDto = new ExceptionResponseDto(
                LocalDateTime.now(),
                HttpStatus.CONFLICT.value(),
                HttpStatus.CONFLICT.getReasonPhrase(),
                ex.getMessage(),
                req.getRequestURI()
        );

        return ResponseEntity
                .status(500)
                .body(exceptionResponseDto);
    }

//    <------------------------------ Genric Exception ------------------------------>

    @ExceptionHandler
    public ResponseEntity<ExceptionResponseDto> handleGenricException(Exception ex, HttpServletRequest req) {

        ExceptionResponseDto ExceptionResponseDto = new ExceptionResponseDto(
                LocalDateTime.now(),
                HttpStatus.CONFLICT.value(),
                HttpStatus.CONFLICT.getReasonPhrase(),
                ex.getMessage(),
                req.getRequestURI()
        );

        return ResponseEntity
                .status(500)
                .body(ExceptionResponseDto);
    }

}
