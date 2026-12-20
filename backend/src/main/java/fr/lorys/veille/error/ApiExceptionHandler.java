package fr.lorys.veille.error;

import fr.lorys.veille.article.ArticleNotFoundException;
import fr.lorys.veille.article.SlugAlreadyUsedException;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
public class ApiExceptionHandler extends ResponseEntityExceptionHandler {

  private static final Logger log = LoggerFactory.getLogger(
    ApiExceptionHandler.class
  );

  @ExceptionHandler(ArticleNotFoundException.class)
  public ProblemDetail handleArticleNotFound(ArticleNotFoundException ex) {
    return ProblemDetail.forStatusAndDetail(
      HttpStatus.NOT_FOUND,
      ex.getMessage()
    );
  }

  @ExceptionHandler(SlugAlreadyUsedException.class)
  public ProblemDetail handleSlugAlreadyUsed(SlugAlreadyUsedException ex) {
    return ProblemDetail.forStatusAndDetail(
      HttpStatus.CONFLICT,
      ex.getMessage()
    );
  }

  @Override
  protected ResponseEntity<Object> handleMethodArgumentNotValid(
    MethodArgumentNotValidException ex,
    HttpHeaders headers,
    HttpStatusCode status,
    WebRequest request
  ) {
    List<InvalidField> errors = ex
      .getFieldErrors()
      .stream()
      .map(error ->
        new InvalidField(error.getField(), error.getDefaultMessage())
      )
      .toList();
    ex.getBody().setProperty("errors", errors);
    return super.handleMethodArgumentNotValid(ex, headers, status, request);
  }

  record InvalidField(String field, String message) {}

  @ExceptionHandler(Exception.class)
  public ProblemDetail handleUnexpected(Exception ex) {
    log.error("Unexpected error", ex);
    return ProblemDetail.forStatusAndDetail(
      HttpStatus.INTERNAL_SERVER_ERROR,
      "An unexpected error occurred."
    );
  }
}
