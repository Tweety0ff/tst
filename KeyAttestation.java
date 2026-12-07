package com.defract;

import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.security.spec.ECGenParameterSpec;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
final class KeyAttestation {
    static final int CHALLENGE_BYTES = 32;
    private static final String KEYSTORE = "AndroidKeyStore";
    static final int MAX_PEM_BYTES = 48000;

    private KeyAttestation() {
    }

    static byte[] challenge(String str) {
        if (str.length() != 64) {
            throw new IllegalArgumentException();
        }
        byte[] bArr = new byte[32];
        for (int i = 0; i < 32; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (hexDigit(str.charAt(i2 + 1)) | (hexDigit(str.charAt(i2)) << 4));
        }
        return bArr;
    }

    private static int hexDigit(char c) {
        if ('0' <= c && c <= '9') {
            return c - '0';
        }
        if ('a' <= c && c <= 'f') {
            return c - 'W';
        }
        if ('A' > c || c > 'F') {
            throw new IllegalArgumentException();
        }
        return c - '7';
    }

    static boolean supported() {
        return Build.VERSION.SDK_INT >= 24;
    }

    static byte[] collect(byte[] bArr) throws GeneralSecurityException, IOException {
        if (bArr.length != 32) {
            throw new IllegalArgumentException();
        }
        if (!supported()) {
            throw new GeneralSecurityException("Key attestation is unavailable");
        }
        return Api24.collect((byte[]) bArr.clone());
    }

    private static final class Api24 {
        private Api24() {
        }

        static byte[] collect(byte[] bArr) throws GeneralSecurityException, IOException {
            String str = "com.defract.attestation." + UUID.randomUUID();
            KeyStore keyStore = KeyStore.getInstance(KeyAttestation.KEYSTORE);
            keyStore.load(null);
            TemporaryKey temporaryKey = new TemporaryKey(keyStore, str);
            try {
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", KeyAttestation.KEYSTORE);
                keyPairGenerator.initialize(new KeyGenParameterSpec.Builder(temporaryKey.alias, 4).setAlgorithmParameterSpec(new ECGenParameterSpec("secp256r1")).setDigests("SHA-256").setAttestationChallenge(bArr).build());
                keyPairGenerator.generateKeyPair();
                Certificate[] certificateChain = keyStore.getCertificateChain(temporaryKey.alias);
                if (certificateChain == null || certificateChain.length < 1 || certificateChain.length > 8) {
                    throw new GeneralSecurityException("Attestation chain is unavailable");
                }
                StringBuilder sb = new StringBuilder();
                for (Certificate certificate : certificateChain) {
                    if (!(certificate instanceof X509Certificate)) {
                        throw new GeneralSecurityException("Invalid attestation certificate");
                    }
                    byte[] encoded = certificate.getEncoded();
                    if (encoded.length == 0 || encoded.length > 8192) {
                        throw new GeneralSecurityException("Invalid attestation certificate size");
                    }
                    sb.append("-----BEGIN CERTIFICATE-----\n");
                    sb.append(Base64.encodeToString(encoded, 0));
                    sb.append("-----END CERTIFICATE-----\n");
                    if (sb.length() > KeyAttestation.MAX_PEM_BYTES) {
                        throw new GeneralSecurityException("Attestation chain is too large");
                    }
                }
                byte[] bytes = sb.toString().getBytes(StandardCharsets.US_ASCII);
                temporaryKey.close();
                return bytes;
            } catch (Throwable th) {
                try {
                    temporaryKey.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    private static final class TemporaryKey implements AutoCloseable {
        final String alias;
        private final KeyStore store;

        TemporaryKey(KeyStore keyStore, String str) {
            this.store = keyStore;
            this.alias = str;
        }

        @Override // java.lang.AutoCloseable
        public void close() throws GeneralSecurityException {
            this.store.deleteEntry(this.alias);
        }
    }
}
