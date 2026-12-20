package fr.lorys.veille.article;

import java.time.Instant;

public record ArticleResponse(
  Long id,
  String slug,
  String title,
  String excerpt,
  String content,
  ArticleStatus status,
  Instant publishedAt,
  Instant createdAt,
  Instant updatedAt
) {
  static ArticleResponse from(Article article) {
    return new ArticleResponse(
      article.getId(),
      article.getSlug(),
      article.getTitle(),
      article.getExcerpt(),
      article.getContent(),
      article.getStatus(),
      article.getPublishedAt(),
      article.getCreatedAt(),
      article.getUpdatedAt()
    );
  }
}
