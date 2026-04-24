package util;

import org.apache.commons.codec.binary.Base64;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class MaHoa {
    // md5
    // sha-1 => thường được sử dụng
    public static String toSHA1(String str) {
        String salt = "assddH@jGHMN1111j@bhvhjjn";
        String result = null;

        str = str + salt;
        try {
            byte[] dataBytes = str.getBytes(StandardCharsets.UTF_8);
            MessageDigest md = MessageDigest.getInstance("SHA-1");
            result = Base64.encodeBase64String(md.digest(md.digest(dataBytes)));
        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println(toSHA1("1234789"));
    }
}
