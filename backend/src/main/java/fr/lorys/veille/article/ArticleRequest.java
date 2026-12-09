package fr.lorys.veille.article;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ArticleRequest(
  @NotBlank(message = "Title must not be blank")
  @Size(max = 160, message = "Title must be less than {max} characters")
  String title,
  @NotBlank(message = "Content must not be blank") String content,
  @NotBlank(message = "Excerpt must not be blank")
  @Size(max = 300, message = "Excerpt must be less than {max} characters")
  String excerpt
) {}
