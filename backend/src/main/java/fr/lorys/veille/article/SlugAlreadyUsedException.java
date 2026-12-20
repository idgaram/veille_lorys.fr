package fr.lorys.veille.article;

public class SlugAlreadyUsedException extends RuntimeException {

  SlugAlreadyUsedException(String slug) {
    super("Slug '" + slug + "' is already used");
  }
}
