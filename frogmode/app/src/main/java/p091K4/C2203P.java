package p091K4;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p005A4.C0158f;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p042E7.C0937j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p100L4.C2792A;
import p136P7.C3591m;
import p136P7.InterfaceC3590l;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p449z7.AbstractC12477K;
import p449z7.C12476J;
import p449z7.InterfaceC12489j;

/* renamed from: K4.P */
/* loaded from: classes3.dex */
public final class C2203P implements InterfaceC12489j {
    /* renamed from: a */
    public static String m4343a(byte[] bArr, String str, long j8, String str2, String str3, String str4, C2189O c2189o) {
        int i8 = 4;
        AbstractC5444k.m9028h(bArr, "mask");
        AbstractC5444k.m9028h(str3, "refererHost");
        AbstractC5444k.m9028h(c2189o, "scheme");
        byte[] m4348g = m4348g(c2189o.f7974e + str, bArr);
        Map m2226e0 = AbstractC1125G.m2226e0(new C0911j("buildId", str), new C0911j("group", str2), new C0911j("host", str3), new C0911j("epoch", String.valueOf(j8)), new C0911j("lane", str4));
        boolean z8 = c2189o.f7977h;
        Iterable iterable = c2189o.f7976g;
        if (z8 && str4.length() == 0) {
            iterable = AbstractC1147p.m2315a1(iterable, "lane");
        }
        return AbstractC1145n.m2280n0(m4348g(AbstractC1147p.m2306R0(iterable, c2189o.f7975f, null, null, 0, null, new C0158f(7, m2226e0), 30), m4348g), "", new C2601s(i8), 30);
    }

    /* renamed from: b */
    public static String m4344b(String str, byte[] bArr) {
        Object m7903z;
        Object m7903z2;
        C3591m m5105j;
        AbstractC5444k.m9028h(str, "payload");
        AbstractC5444k.m9028h(bArr, "key");
        try {
            C3591m c3591m = C3591m.f12992p;
            m5105j = C2792A.m5105j(str);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m5105j == null) {
            throw new IllegalArgumentException("Invalid Base64");
        }
        m7903z = m5105j.mo6604r();
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        byte[] bArr2 = (byte[]) m7903z;
        if (bArr2 == null || bArr2.length <= 29 || bArr2[0] != 1) {
            return null;
        }
        try {
            byte[] m2271e0 = AbstractC1145n.m2271e0(bArr2, 1, 13);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, new SecretKeySpec(bArr, "AES"), new GCMParameterSpec(128, m2271e0));
            byte[] doFinal = cipher.doFinal(AbstractC1145n.m2271e0(bArr2, 13, bArr2.length));
            AbstractC5444k.m9027g(doFinal, "doFinal(...)");
            Charset charset = StandardCharsets.UTF_8;
            AbstractC5444k.m9027g(charset, "UTF_8");
            m7903z2 = new String(doFinal, charset);
        } catch (Throwable th2) {
            m7903z2 = AbstractC4759u.m7903z(th2);
        }
        return (String) (m7903z2 instanceof C0913l ? null : m7903z2);
    }

    /* renamed from: c */
    public static byte[] m4345c(byte[] bArr, byte[] bArr2) {
        AbstractC5444k.m9028h(bArr, "mask");
        if (bArr.length == 0 || bArr2.length < 32) {
            return null;
        }
        byte[] bArr3 = new byte[32];
        for (int i8 = 0; i8 < 32; i8++) {
            bArr3[i8] = (byte) ((bArr2[i8] & 255) ^ (bArr[i8 % bArr.length] & 255));
        }
        return bArr3;
    }

    /* renamed from: d */
    public static byte[] m4346d(String str, List list, C2189O c2189o) {
        Object m7903z;
        C3591m m5105j;
        AbstractC5444k.m9028h(str, "buildId");
        AbstractC5444k.m9028h(list, "seeds");
        AbstractC5444k.m9028h(c2189o, "scheme");
        if (str.length() != 0 && list.size() == 4) {
            byte[] bArr = new byte[32];
            for (int i8 = 0; i8 < 32; i8++) {
                bArr[i8] = (byte) (str.charAt(i8 % str.length()) ^ (((c2189o.f7970a * i8) + c2189o.f7971b) & 255));
            }
            byte[] bArr2 = new byte[32];
            int i9 = 0;
            for (Object obj : list) {
                int i10 = i9 + 1;
                if (i9 < 0) {
                    AbstractC1148q.m2353p0();
                    throw null;
                }
                String str2 = (String) obj;
                try {
                    AbstractC5444k.m9028h(str2, "value");
                    C3591m c3591m = C3591m.f12992p;
                    m5105j = C2792A.m5105j(str2);
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                if (m5105j == null) {
                    throw new IllegalArgumentException("Invalid Base64");
                }
                m7903z = m5105j.mo6604r();
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                byte[] bArr3 = (byte[]) m7903z;
                if (bArr3 != null && bArr3.length >= 8) {
                    int i11 = i9 * 8;
                    for (int i12 = 0; i12 < 8; i12++) {
                        int i13 = i11 + i12;
                        bArr2[i13] = (byte) (((bArr3[i12] & 255) ^ (bArr[i13] & 255)) ^ (((c2189o.f7973d * i12) + (c2189o.f7972c * i9)) & 255));
                    }
                    i9 = i10;
                }
            }
            return bArr2;
        }
        return null;
    }

    /* renamed from: e */
    public static List m4347e(long j8) {
        long j9 = j8 / 604800000;
        return (j8 - (604800000 * j9) >= 86400000 || j9 <= 0) ? AbstractC4759u.m7871M(Long.valueOf(j9)) : AbstractC1148q.m2345h0(Long.valueOf(j9 - 1), Long.valueOf(j9));
    }

    /* renamed from: g */
    public static byte[] m4348g(String str, byte[] bArr) {
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(bArr, "HmacSHA256"));
        Charset charset = StandardCharsets.UTF_8;
        AbstractC5444k.m9027g(charset, "UTF_8");
        byte[] bytes = str.getBytes(charset);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        byte[] doFinal = mac.doFinal(bytes);
        AbstractC5444k.m9027g(doFinal, "run(...)");
        return doFinal;
    }

    /* renamed from: h */
    public static String m4349h(byte[] bArr, long j8, String str, String str2) {
        long currentTimeMillis = System.currentTimeMillis();
        AbstractC5444k.m9028h(bArr, "key");
        AbstractC5444k.m9028h(str, "buildId");
        long j9 = (currentTimeMillis / 300000) * 300000;
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        Charset charset = StandardCharsets.UTF_8;
        AbstractC5444k.m9027g(charset, "UTF_8");
        byte[] bytes = (j8 + ":" + str + ":f4662f4b7510b26795dd53ef824a0bf1740fbbc5d1273fab18222ac831bca8d0:" + j9 + ":" + str2).getBytes(charset);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        byte[] digest = messageDigest.digest(bytes);
        AbstractC5444k.m9027g(digest, "digest(...)");
        byte[] m2271e0 = AbstractC1145n.m2271e0(digest, 0, 12);
        StringBuilder m8449t = AbstractC5147m.m8449t(j9, "{\"v\":1,\"ts\":", ",\"epoch\":");
        m8449t.append(j8);
        m8449t.append(",\"buildId\":\"");
        m8449t.append(str);
        String m515p = AbstractC0203L.m515p(m8449t, "\",\"qh\":\"f4662f4b7510b26795dd53ef824a0bf1740fbbc5d1273fab18222ac831bca8d0\",\"k\":\"", str2, "\"}");
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, new SecretKeySpec(bArr, "AES"), new GCMParameterSpec(128, m2271e0));
        byte[] m2282p0 = AbstractC1145n.m2282p0(new byte[]{1}, m2271e0);
        byte[] bytes2 = m515p.getBytes(charset);
        AbstractC5444k.m9027g(bytes2, "getBytes(...)");
        byte[] doFinal = cipher.doFinal(bytes2);
        AbstractC5444k.m9027g(doFinal, "doFinal(...)");
        byte[] m2282p02 = AbstractC1145n.m2282p0(m2282p0, doFinal);
        C3591m c3591m = C3591m.f12992p;
        return C2792A.m5116v(m2282p02).mo6591a();
    }

    /* renamed from: i */
    public static ArrayList m4350i(long j8) {
        long j9 = j8 / 604800000;
        int i8 = 0;
        List m2345h0 = AbstractC1148q.m2345h0(Long.valueOf(j9 + 1), Long.valueOf(j9 - 1));
        ArrayList arrayList = new ArrayList();
        for (Object obj : m2345h0) {
            if (((Number) obj).longValue() > 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i8 < size) {
            Object obj2 = arrayList.get(i8);
            i8++;
            if (!m4347e(j8).contains(Long.valueOf(((Number) obj2).longValue()))) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    @Override // p449z7.InterfaceC12489j
    /* renamed from: f */
    public void mo435f(C0937j c0937j, IOException iOException) {
        AbstractC5444k.m9028h(c0937j, "call");
        C2471i9.m4684a(iOException);
    }

    @Override // p449z7.InterfaceC12489j
    /* renamed from: p */
    public void mo445p(C0937j c0937j, C12476J c12476j) {
        Object m7903z;
        InterfaceC3590l mo2384l;
        AbstractC5444k.m9028h(c0937j, "call");
        try {
            try {
            } finally {
            }
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (!c12476j.m19739e()) {
            throw new IOException("MegaPlay health HTTP " + c12476j.f52603p);
        }
        AbstractC12477K abstractC12477K = c12476j.f52606s;
        if (abstractC12477K == null || (mo2384l = abstractC12477K.mo2384l()) == null) {
            throw new IOException("Empty MegaPlay health");
        }
        if (mo2384l.mo6574j(16385L)) {
            throw new IOException("Oversized MegaPlay health");
        }
        if (!C2471i9.f8940a.m11289a(mo2384l.mo6583v())) {
            throw new IOException("Invalid MegaPlay health");
        }
        c12476j.close();
        m7903z = C0900B.f3255a;
        C2471i9.m4684a(C0914m.m1988a(m7903z));
    }
}
