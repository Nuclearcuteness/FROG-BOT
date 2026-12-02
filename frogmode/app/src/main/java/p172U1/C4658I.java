package p172U1;

import android.net.Uri;
import android.os.Bundle;
import android.support.v4.media.session.C6062z;
import p199X1.AbstractC5617G;
import p304j$.util.Objects;

/* renamed from: U1.I */
/* loaded from: classes3.dex */
public final class C4658I {

    /* renamed from: d */
    public static final C4658I f18085d = new C4658I(new C6062z(14, false));

    /* renamed from: e */
    public static final String f18086e;

    /* renamed from: f */
    public static final String f18087f;

    /* renamed from: g */
    public static final String f18088g;

    /* renamed from: a */
    public final Uri f18089a;

    /* renamed from: b */
    public final String f18090b;

    /* renamed from: c */
    public final Bundle f18091c;

    static {
        String str = AbstractC5617G.f22445a;
        f18086e = Integer.toString(0, 36);
        f18087f = Integer.toString(1, 36);
        f18088g = Integer.toString(2, 36);
    }

    public C4658I(C6062z c6062z) {
        this.f18089a = (Uri) c6062z.f24121n;
        this.f18090b = (String) c6062z.f24122o;
        this.f18091c = (Bundle) c6062z.f24123p;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4658I)) {
            return false;
        }
        C4658I c4658i = (C4658I) obj;
        if (Objects.equals(this.f18089a, c4658i.f18089a) && Objects.equals(this.f18090b, c4658i.f18090b)) {
            if ((this.f18091c == null) == (c4658i.f18091c == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Uri uri = this.f18089a;
        int hashCode = (uri == null ? 0 : uri.hashCode()) * 31;
        String str = this.f18090b;
        return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.f18091c != null ? 1 : 0);
    }
}
