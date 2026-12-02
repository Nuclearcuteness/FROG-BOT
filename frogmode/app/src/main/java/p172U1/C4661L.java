package p172U1;

import android.net.Uri;
import p199X1.AbstractC5617G;
import p304j$.util.Objects;

/* renamed from: U1.L */
/* loaded from: classes3.dex */
public class C4661L {

    /* renamed from: h */
    public static final String f18099h;

    /* renamed from: i */
    public static final String f18100i;

    /* renamed from: j */
    public static final String f18101j;

    /* renamed from: k */
    public static final String f18102k;

    /* renamed from: l */
    public static final String f18103l;

    /* renamed from: m */
    public static final String f18104m;

    /* renamed from: n */
    public static final String f18105n;

    /* renamed from: a */
    public final Uri f18106a;

    /* renamed from: b */
    public final String f18107b;

    /* renamed from: c */
    public final String f18108c;

    /* renamed from: d */
    public final int f18109d;

    /* renamed from: e */
    public final int f18110e;

    /* renamed from: f */
    public final String f18111f;

    /* renamed from: g */
    public final String f18112g;

    static {
        String str = AbstractC5617G.f22445a;
        f18099h = Integer.toString(0, 36);
        f18100i = Integer.toString(1, 36);
        f18101j = Integer.toString(2, 36);
        f18102k = Integer.toString(3, 36);
        f18103l = Integer.toString(4, 36);
        f18104m = Integer.toString(5, 36);
        f18105n = Integer.toString(6, 36);
    }

    public C4661L(C4660K c4660k) {
        this.f18106a = c4660k.f18092a;
        this.f18107b = c4660k.f18093b;
        this.f18108c = c4660k.f18094c;
        this.f18109d = c4660k.f18095d;
        this.f18110e = c4660k.f18096e;
        this.f18111f = c4660k.f18097f;
        this.f18112g = c4660k.f18098g;
    }

    /* renamed from: a */
    public final C4660K m7712a() {
        C4660K c4660k = new C4660K();
        c4660k.f18092a = this.f18106a;
        c4660k.f18093b = this.f18107b;
        c4660k.f18094c = this.f18108c;
        c4660k.f18095d = this.f18109d;
        c4660k.f18096e = this.f18110e;
        c4660k.f18097f = this.f18111f;
        c4660k.f18098g = this.f18112g;
        return c4660k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4661L)) {
            return false;
        }
        C4661L c4661l = (C4661L) obj;
        return this.f18106a.equals(c4661l.f18106a) && Objects.equals(this.f18107b, c4661l.f18107b) && Objects.equals(this.f18108c, c4661l.f18108c) && this.f18109d == c4661l.f18109d && this.f18110e == c4661l.f18110e && Objects.equals(this.f18111f, c4661l.f18111f) && Objects.equals(this.f18112g, c4661l.f18112g);
    }

    public final int hashCode() {
        int hashCode = this.f18106a.hashCode() * 31;
        String str = this.f18107b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f18108c;
        int hashCode3 = (((((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f18109d) * 31) + this.f18110e) * 31;
        String str3 = this.f18111f;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f18112g;
        return hashCode4 + (str4 != null ? str4.hashCode() : 0);
    }
}
