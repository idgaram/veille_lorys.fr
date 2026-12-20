package fr.lorys.veille.article;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ArticleRequest(
  @NotBlank(message = "Slug must not be blank")
  @Size(max = 120, message = "Slug must be at most {max} characters")
  @Pattern(
    message = "Slug must contain only lowercase letters, digits and hyphens",
    regexp = "^[a-z0-9-]+$"
  )
  String slug,
  @NotBlank(message = "Title must not be blank")
  @Size(max = 160, message = "Title must be at most {max} characters")
  String title,
  @NotBlank(message = "Content must not be blank") String content,
  @NotBlank(message = "Excerpt must not be blank")
  @Size(max = 300, message = "Excerpt must be at most {max} characters")
  String excerpt
) {}
