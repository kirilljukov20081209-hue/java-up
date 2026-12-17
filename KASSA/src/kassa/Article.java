package kassa;

public class Article {
	private int idArticle;
    private String name;
    private int idType;

    public Article(int idArticle, String name, int idType) {
        this.idArticle = idArticle;
        this.name = name;
        this.idType = idType;
    }
    public int getIdArticle() { return idArticle; }
    public String getName() { return name; }
    public int getIdType() { return idType; }
}
