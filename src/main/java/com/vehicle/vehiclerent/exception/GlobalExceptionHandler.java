package com.vehicle.vehiclerent.exception;
import com.vehicle.vehiclerent.dto.ApiError; import java.time.LocalDateTime; import java.util.*; import org.springframework.http.*; import org.springframework.web.bind.MethodArgumentNotValidException; import org.springframework.web.bind.annotation.*; import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.authentication.BadCredentialsException;
@RestControllerAdvice
public class GlobalExceptionHandler {
 @ExceptionHandler(ResourceNotFoundException.class) ResponseEntity<ApiError> notFound(RuntimeException e){return error(HttpStatus.NOT_FOUND,e.getMessage());}
 @ExceptionHandler(ForbiddenException.class) ResponseEntity<ApiError> forbidden(RuntimeException e){return error(HttpStatus.FORBIDDEN,e.getMessage());}
 @ExceptionHandler(BadCredentialsException.class) ResponseEntity<ApiError> unauthorized(BadCredentialsException e){return error(HttpStatus.UNAUTHORIZED,"Invalid email or password");}
 @ExceptionHandler({BadRequestException.class,IllegalArgumentException.class}) ResponseEntity<ApiError> badRequest(RuntimeException e){return error(HttpStatus.BAD_REQUEST,e.getMessage());}
 @ExceptionHandler(DataIntegrityViolationException.class) ResponseEntity<ApiError> conflict(DataIntegrityViolationException e){return error(HttpStatus.CONFLICT,"The request conflicts with an existing record or database rule");}
 @ExceptionHandler(MethodArgumentNotValidException.class) ResponseEntity<ApiError> validation(MethodArgumentNotValidException e){List<String> errors=e.getBindingResult().getFieldErrors().stream().map(x->x.getField()+": "+x.getDefaultMessage()).toList();return ResponseEntity.badRequest().body(new ApiError(false,"Validation failed",errors,LocalDateTime.now()));}
 @ExceptionHandler(Exception.class) ResponseEntity<ApiError> internal(Exception e){return error(HttpStatus.INTERNAL_SERVER_ERROR,"An unexpected error occurred");}
 private ResponseEntity<ApiError> error(HttpStatus s,String message){return ResponseEntity.status(s).body(new ApiError(false,message,List.of(),LocalDateTime.now()));}
}
