package p172U1;

import android.net.Uri;
import java.util.Arrays;
import java.util.UUID;
import p070I0.C1557L0;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8321U;
import p301i6.AbstractC8367u;
import p304j$.util.Objects;

/* renamed from: U1.E */
/* loaded from: classes3.dex */
public final class C4650E {

    /* renamed from: i */
    public static final String f18030i;

    /* renamed from: j */
    public static final String f18031j;

    /* renamed from: k */
    public static final String f18032k;

    /* renamed from: l */
    public static final String f18033l;

    /* renamed from: m */
    public static final String f18034m;

    /* renamed from: n */
    public static final String f18035n;

    /* renamed from: o */
    public static final String f18036o;

    /* renamed from: p */
    public static final String f18037p;

    /* renamed from: a */
    public final UUID f18038a;

    /* renamed from: b */
    public final Uri f18039b;

    /* renamed from: c */
    public final AbstractC8321U f18040c;

    /* renamed from: d */
    public final boolean f18041d;

    /* renamed from: e */
    public final boolean f18042e;

    /* renamed from: f */
    public final boolean f18043f;

    /* renamed from: g */
    public final AbstractC8318Q f18044g;

    /* renamed from: h */
    public final byte[] f18045h;

    static {
        String str = AbstractC5617G.f22445a;
        f18030i = Integer.toString(0, 36);
        f18031j = Integer.toString(1, 36);
        f18032k = Integer.toString(2, 36);
        f18033l = Integer.toString(3, 36);
        f18034m = Integer.toString(4, 36);
        f18035n = Integer.toString(5, 36);
        f18036o = Integer.toString(6, 36);
        f18037p = Integer.toString(7, 36);
    }

    public C4650E(C1557L0 c1557l0) {
        AbstractC3489c.m6426F((c1557l0.f5496c && ((Uri) c1557l0.f5498e) == null) ? false : true);
        UUID uuid = (UUID) c1557l0.f5497d;
        uuid.getClass();
        this.f18038a = uuid;
        this.f18039b = (Uri) c1557l0.f5498e;
        this.f18040c = (AbstractC8321U) c1557l0.f5499f;
        this.f18041d = c1557l0.f5494a;
        this.f18043f = c1557l0.f5496c;
        this.f18042e = c1557l0.f5495b;
        this.f18044g = (AbstractC8318Q) c1557l0.f5500g;
        byte[] bArr = (byte[]) c1557l0.f5501h;
        this.f18045h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
    }

    /* renamed from: a */
    public final C1557L0 m7693a() {
        C1557L0 c1557l0 = new C1557L0();
        c1557l0.f5497d = this.f18038a;
        c1557l0.f5498e = this.f18039b;
        c1557l0.f5499f = this.f18040c;
        c1557l0.f5494a = this.f18041d;
        c1557l0.f5495b = this.f18042e;
        c1557l0.f5496c = this.f18043f;
        c1557l0.f5500g = this.f18044g;
        c1557l0.f5501h = this.f18045h;
        return c1557l0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4650E)) {
            return false;
        }
        C4650E c4650e = (C4650E) obj;
        if (this.f18038a.equals(c4650e.f18038a) && Objects.equals(this.f18039b, c4650e.f18039b) && Objects.equals(this.f18040c, c4650e.f18040c) && this.f18041d == c4650e.f18041d && this.f18043f == c4650e.f18043f && this.f18042e == c4650e.f18042e) {
            AbstractC8318Q abstractC8318Q = this.f18044g;
            abstractC8318Q.getClass();
            if (AbstractC8367u.m13983l(abstractC8318Q, c4650e.f18044g) && Arrays.equals(this.f18045h, c4650e.f18045h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f18038a.hashCode() * 31;
        Uri uri = this.f18039b;
        return Arrays.hashCode(this.f18045h) + ((this.f18044g.hashCode() + ((((((((this.f18040c.hashCode() + ((hashCode + (uri != null ? uri.hashCode() : 0)) * 31)) * 31) + (this.f18041d ? 1 : 0)) * 31) + (this.f18043f ? 1 : 0)) * 31) + (this.f18042e ? 1 : 0)) * 31)) * 31);
    }
}
