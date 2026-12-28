package start.exception;

import java.util.Date;

//Dados de formatação do JSON customizado da exceção
public record ExceptionResponse(
        Date timestamp,
        String message,
        String details
) {}

