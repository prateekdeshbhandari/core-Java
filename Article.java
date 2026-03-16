class Article {
	int articleId;
	String headline;
	String category;
	String author;
	boolean isBreakingNews;
	public void getArticleDetails() {
		System.out.println("ArticleId: " + articleId);
		System.out.println("Headline: " + headline);
		System.out.println("Category: " + category);
		System.out.println("Author: " + author);
		System.out.println("IsBreakingNews: " + isBreakingNews);
	}
}