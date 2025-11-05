package br.com.fiap.myassistfinal.config;

import br.com.fiap.myassistfinal.commom.exceptions.UnprocessableException;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class ControllerAdvisor {

//    MethodArgumentNotValidException
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseBody
    public Map<String, String> handleValidationExceptions(MethodArgumentNotValidException ex){
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        return errors;
        }

        //UnprocessableException
        @ResponseStatus(HttpStatus.UNPROCESSABLE_ENTITY)
        @ExceptionHandler(UnprocessableException.class)
        @ResponseBody
        public Map<String, String> handlerUnprocessableException(
                UnprocessableException exception) {
            Map<String, String> error = new HashMap<>();
            error.put("error", exception.getMensagem());

            return error;

        }


}

