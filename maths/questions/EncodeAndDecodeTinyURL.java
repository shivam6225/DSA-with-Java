package questions;

import java.util.*;

public class EncodeAndDecodeTinyURL {

    public class Codec {

        Map<Integer,String> urlMap = new HashMap<>();
        String base="http://tinyurl.com/";

        // Encodes a URL to a shortened URL.
        public String encode(String longUrl) {
            urlMap.put(longUrl.hashCode(),longUrl);
            return base+ longUrl.hashCode();
        }

        // Decodes a shortened URL to its original URL.
        public String decode(String shortUrl) {
            return urlMap.get(Integer.parseInt(shortUrl.substring(shortUrl.lastIndexOf('/')+1)));
        }
    }

// Your Codec object will be instantiated and called as such:
// Codec codec = new Codec();
// codec.decode(codec.encode(url));
}
