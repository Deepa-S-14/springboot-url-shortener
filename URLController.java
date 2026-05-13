package urlshortener;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

@RestController
public class URLController {

    @Autowired
    private URLService urlService;

    @GetMapping("/shorten")
    public String shorten(@RequestParam String url) {

        String code = urlService.shortenURL(url);

        return "Short URL: http://localhost:8080/" + code;
    }

    @GetMapping("/{code}")
    public String open(@PathVariable String code) {

        return urlService.openURL(code);
    }

    @GetMapping("/analytics")
    public HashMap<String, URLData> analytics() {

        return urlService.getAnalytics();
    }
}