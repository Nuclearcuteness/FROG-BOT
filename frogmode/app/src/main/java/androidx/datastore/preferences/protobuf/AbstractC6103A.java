package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* renamed from: androidx.datastore.preferences.protobuf.A */
/* loaded from: classes.dex */
public abstract class AbstractC6103A {

    /* renamed from: a */
    public static final Charset f24613a;

    /* renamed from: b */
    public static final byte[] f24614b;

    static {
        Charset.forName("US-ASCII");
        f24613a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f24614b = bArr;
        ByteBuffer.wrap(bArr);
        try {
            new C6144i(bArr, 0, 0, false).mo10439e(0);
        } catch (C6105C e3) {
            throw new IllegalArgumentException(e3);
        }
    }

    /* renamed from: a */
    public static void m10311a(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* renamed from: b */
    public static int m10312b(long j8) {
        return (int) (j8 ^ (j8 >>> 32));
    }
}
