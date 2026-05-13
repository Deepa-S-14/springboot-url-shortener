package urlshortener;

public class URLData {

    private String originalURL;
    private String shortCode;
    private int clicks;

    public URLData(String originalURL, String shortCode) {
        this.originalURL = originalURL;
        this.shortCode = shortCode;
        this.clicks = 0;
    }

    public String getOriginalURL() {
        return originalURL;
    }

    public String getShortCode() {
        return shortCode;
    }

    public int getClicks() {
        return clicks;
    }

    public void increaseClicks() {
        clicks++;
    }
}