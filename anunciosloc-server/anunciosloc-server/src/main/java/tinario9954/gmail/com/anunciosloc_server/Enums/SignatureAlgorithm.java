package tinario9954.gmail.com.anunciosloc_server.Enums;

import lombok.Getter;

@Getter
public enum SignatureAlgorithm {

    SHA256_WITH_ECDSA("SHA256withECDSA", "EC"),
    SHA384_WITH_ECDSA("SHA384withECDSA", "EC"),
    SHA256_WITH_RSA("SHA256withRSA", "RSA");

    /** Nome usado em Signature.getInstance(...) */
    private final String jcaName;

    /** Nome usado em KeyFactory.getInstance(...) */
    private final String keyAlgorithm;

    SignatureAlgorithm(String jcaName, String keyAlgorithm) {
        this.jcaName = jcaName;
        this.keyAlgorithm = keyAlgorithm;
    }
}