package p225a2;

import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p008B.AbstractC0203L;
import p129P.AbstractC3489c;
import p172U1.AbstractC4663N;

/* renamed from: a2.m */
/* loaded from: classes3.dex */
public final class C5889m {

    /* renamed from: a */
    public final Uri f23179a;

    /* renamed from: b */
    public final long f23180b;

    /* renamed from: c */
    public final int f23181c;

    /* renamed from: d */
    public final byte[] f23182d;

    /* renamed from: e */
    public final Map f23183e;

    /* renamed from: f */
    public final long f23184f;

    /* renamed from: g */
    public final long f23185g;

    /* renamed from: h */
    public final String f23186h;

    /* renamed from: i */
    public final int f23187i;

    static {
        AbstractC4663N.m7716a("media3.datasource");
    }

    public C5889m(Uri uri) {
        this(uri, 0L, -1L);
    }

    /* renamed from: b */
    public static String m9749b(int i8) {
        if (i8 == 1) {
            return "GET";
        }
        if (i8 == 2) {
            return "POST";
        }
        if (i8 == 3) {
            return "HEAD";
        }
        throw new IllegalStateException();
    }

    /* renamed from: a */
    public final C5888l m9750a() {
        C5888l c5888l = new C5888l();
        c5888l.f23170a = this.f23179a;
        c5888l.f23171b = this.f23180b;
        c5888l.f23172c = this.f23181c;
        c5888l.f23173d = this.f23182d;
        c5888l.f23174e = this.f23183e;
        c5888l.f23175f = this.f23184f;
        c5888l.f23176g = this.f23185g;
        c5888l.f23177h = this.f23186h;
        c5888l.f23178i = this.f23187i;
        return c5888l;
    }

    /* renamed from: c */
    public final C5889m m9751c(long j8) {
        long j9 = this.f23185g;
        return m9752d(j8, j9 != -1 ? j9 - j8 : -1L);
    }

    /* renamed from: d */
    public final C5889m m9752d(long j8, long j9) {
        if (j8 == 0 && this.f23185g == j9) {
            return this;
        }
        long j10 = this.f23184f + j8;
        return new C5889m(this.f23179a, this.f23180b, this.f23181c, this.f23182d, this.f23183e, j10, j9, this.f23186h, this.f23187i);
    }

    /* renamed from: e */
    public final C5889m m9753e(Map map) {
        HashMap hashMap = new HashMap(this.f23183e);
        hashMap.putAll(map);
        return new C5889m(this.f23179a, this.f23180b, this.f23181c, this.f23182d, hashMap, this.f23184f, this.f23185g, this.f23186h, this.f23187i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DataSpec[");
        sb.append(m9749b(this.f23181c));
        sb.append(" ");
        sb.append(this.f23179a);
        sb.append(", ");
        sb.append(this.f23184f);
        sb.append(", ");
        sb.append(this.f23185g);
        sb.append(", ");
        sb.append(this.f23186h);
        sb.append(", ");
        return AbstractC0203L.m514o(sb, this.f23187i, "]");
    }

    public C5889m(Uri uri, long j8, long j9) {
        this(uri, 0L, 1, null, Collections.EMPTY_MAP, j8, j9, null, 0);
    }

    public C5889m(Uri uri, long j8, int i8, byte[] bArr, Map map, long j9, long j10, String str, int i9) {
        AbstractC3489c.m6489z(j8 + j9 >= 0);
        AbstractC3489c.m6489z(j9 >= 0);
        AbstractC3489c.m6489z(j10 > 0 || j10 == -1);
        uri.getClass();
        this.f23179a = uri;
        this.f23180b = j8;
        this.f23181c = i8;
        this.f23182d = (bArr == null || bArr.length == 0) ? null : bArr;
        this.f23183e = Collections.unmodifiableMap(new HashMap(map));
        this.f23184f = j9;
        this.f23185g = j10;
        this.f23186h = str;
        this.f23187i = i9;
    }
}
