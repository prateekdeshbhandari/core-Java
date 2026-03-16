class Syntax {
	int syntaxId;
	String keyword;
	String useCase;
	String example;
	boolean isCaseSensitive;
	public void getSyntaxDetails() {
		System.out.println("SyntaxId: " + syntaxId);
		System.out.println("Keyword: " + keyword);
		System.out.println("UseCase: " + useCase);
		System.out.println("Example: " + example);
		System.out.println("IsCaseSensitive: " + isCaseSensitive);
	}
}