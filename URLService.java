package urlshortener;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Random;

@Service
public class URLService {

    private HashMap<String, URLData> database = new HashMap<>();

    public String generateShortCode() {

        String chars = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ123456789";

        StringBuilder code = new StringBuilder();

        Random random = new Random();

        for (int i = 0; i < 6; i++) {
            code.append(chars.charAt(random.nextInt(chars.length())));
        }

        return code.toString();
    }

    public String shortenURL(String originalURL) {

        String code = generateShortCode();

        URLData data = new URLData(originalURL, code);

        database.put(code, data);

        return code;
    }

    public String openURL(String code) {

        if (database.containsKey(code)) {

            URLData data = database.get(code);

            data.increaseClicks();

            return "Opening URL: " + data.getOriginalURL();
        }

        return "URL not found!";
    }

    public HashMap<String, URLData> getAnalytics() {
        return database;
    }
}
