package p057G4;

import fr.acinq.secp256k1.Secp256k1;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p041E6.C0914m;
import p050F6.AbstractC1145n;
import p095L.C2770w;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p349o.AbstractC10303E;

/* renamed from: G4.N */
/* loaded from: classes3.dex */
public final class C1256N {
    /* renamed from: a */
    public static C2770w m2666a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        Secp256k1.Companion companion = Secp256k1.Companion;
        m2670e(bArr2);
        byte[] ecdh = companion.ecdh(bArr, bArr2);
        byte[] digest = MessageDigest.getInstance("SHA-256").digest(bArr3);
        AbstractC5444k.m9027g(digest, "digest(...)");
        AbstractC5444k.m9028h(ecdh, "keyMaterial");
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(digest, "HmacSHA256"));
        byte[] doFinal = mac.doFinal(ecdh);
        AbstractC5444k.m9027g(doFinal, "doFinal(...)");
        byte[] m2668c = m2668c(32, "anilili-pair/1 session", doFinal);
        if (m2668c(4, "anilili-pair/1 sas", doFinal).length < 4) {
            throw new IllegalArgumentException("Need at least 4 bytes to derive a code");
        }
        long j8 = 0;
        for (int i8 = 0; i8 < 4; i8++) {
            j8 = (j8 << 8) | (r8[i8] & 255);
        }
        return new C2770w(AbstractC7049p.m12361j1(6, String.valueOf(j8 % 1000000)), m2668c);
    }

    /* renamed from: b */
    public static C1262U m2667b() {
        SecureRandom secureRandom = new SecureRandom();
        for (int i8 = 0; i8 < 8; i8++) {
            byte[] bArr = new byte[32];
            secureRandom.nextBytes(bArr);
            Secp256k1.Companion companion = Secp256k1.Companion;
            if (companion.secKeyVerify(bArr)) {
                return new C1262U(bArr, companion.pubkeyCreate(bArr), 0);
            }
        }
        throw new IllegalStateException("Could not generate a valid secp256k1 key in 8 attempts");
    }

    /* renamed from: c */
    public static byte[] m2668c(int i8, String str, byte[] bArr) {
        byte[] bytes = str.getBytes(AbstractC7034a.f28352a);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        byte[] bArr2 = new byte[i8];
        byte[] bArr3 = new byte[0];
        int i9 = 0;
        int i10 = 1;
        while (i9 < i8) {
            byte[] m2282p0 = AbstractC1145n.m2282p0(AbstractC1145n.m2282p0(bArr3, bytes), new byte[]{(byte) i10});
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(bArr, "HmacSHA256"));
            byte[] doFinal = mac.doFinal(m2282p0);
            AbstractC5444k.m9027g(doFinal, "doFinal(...)");
            int min = Math.min(doFinal.length, i8 - i9);
            AbstractC1145n.m2270d0(doFinal, bArr2, i9, 0, min, 4);
            i9 += min;
            i10++;
            bArr3 = doFinal;
        }
        return bArr2;
    }

    /* renamed from: d */
    public static byte[] m2669d(byte[] bArr, byte[] bArr2, C1262U c1262u) {
        AbstractC5444k.m9028h(bArr, "sessionKey");
        byte[] bArr3 = c1262u.f4359a;
        if (bArr3.length != 12) {
            throw new IllegalArgumentException(AbstractC10303E.m16467u(bArr3.length, "IV must be 12 bytes, was ").toString());
        }
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, new SecretKeySpec(bArr, "AES"), new GCMParameterSpec(128, bArr3));
        cipher.updateAAD(bArr2);
        byte[] doFinal = cipher.doFinal(c1262u.f4360b);
        AbstractC5444k.m9027g(doFinal, "doFinal(...)");
        return doFinal;
    }

    /* renamed from: e */
    public static void m2670e(byte[] bArr) {
        Object m7903z;
        AbstractC5444k.m9028h(bArr, "publicKey");
        if (bArr.length != 65) {
            throw new IllegalArgumentException(AbstractC10303E.m16467u(bArr.length, "Public key must be 65 bytes, was ").toString());
        }
        if (bArr[0] != 4) {
            throw new IllegalArgumentException("Public key is not an uncompressed point");
        }
        try {
            m7903z = Secp256k1.Companion.pubkeyParse(bArr);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            throw new IllegalArgumentException("Public key is not on the curve", m1988a);
        }
    }

    /* renamed from: f */
    public static byte[] m2671f(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, String str) {
        AbstractC5444k.m9028h(bArr, "initiatorPublicKey");
        AbstractC5444k.m9028h(bArr2, "responderPublicKey");
        AbstractC5444k.m9028h(bArr3, "initiatorNonce");
        AbstractC5444k.m9028h(bArr4, "responderNonce");
        AbstractC5444k.m9028h(str, "service");
        Charset charset = AbstractC7034a.f28352a;
        byte[] bytes = "anilili-pair/1".getBytes(charset);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        byte[] m2282p0 = AbstractC1145n.m2282p0(AbstractC1145n.m2282p0(AbstractC1145n.m2282p0(AbstractC1145n.m2282p0(bytes, bArr), bArr2), bArr3), bArr4);
        byte[] bytes2 = str.getBytes(charset);
        AbstractC5444k.m9027g(bytes2, "getBytes(...)");
        return AbstractC1145n.m2282p0(m2282p0, bytes2);
    }
}
