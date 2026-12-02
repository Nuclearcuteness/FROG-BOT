package p188W;

import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p384s.C10843w;
import p384s.C10846z;

/* renamed from: W.p0 */
/* loaded from: classes.dex */
public final class C5154p0 {

    /* renamed from: a */
    public int f20718a;

    /* renamed from: b */
    public C5165v f20719b;

    /* renamed from: c */
    public C5127c f20720c;

    /* renamed from: d */
    public InterfaceC5044e f20721d;

    /* renamed from: e */
    public int f20722e;

    /* renamed from: f */
    public C10843w f20723f;

    /* renamed from: g */
    public C10846z f20724g;

    public C5154p0(C5165v c5165v) {
        this.f20719b = c5165v;
    }

    /* renamed from: a */
    public static boolean m8476a(C5083F c5083f, C10846z c10846z) {
        AbstractC5444k.m9026f(c5083f, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
        InterfaceC5094K0 interfaceC5094K0 = c5083f.f20555o;
        if (interfaceC5094K0 == null) {
            interfaceC5094K0 = C5112U.f20651r;
        }
        return !interfaceC5094K0.mo8376a(c5083f.m8336g().f20549f, c10846z.m17466e(c5083f));
    }

    /* renamed from: b */
    public final boolean m8477b() {
        if (this.f20719b != null) {
            C5127c c5127c = this.f20720c;
            if (c5127c != null ? c5127c.m8384a() : false) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public final int m8478c(Object obj) {
        int m8622p;
        C5165v c5165v = this.f20719b;
        if (c5165v == null || (m8622p = c5165v.m8622p(this, obj)) == 0) {
            return 1;
        }
        return m8622p;
    }

    /* renamed from: d */
    public final void m8479d() {
        C5165v c5165v = this.f20719b;
        if (c5165v != null) {
            c5165v.f20803A = true;
        }
        this.f20719b = null;
        this.f20723f = null;
        this.f20724g = null;
    }

    /* renamed from: e */
    public final void m8480e(boolean z8) {
        if (z8) {
            this.f20718a |= 32;
        } else {
            this.f20718a &= -33;
        }
    }

    /* renamed from: f */
    public final void m8481f(InterfaceC5044e interfaceC5044e) {
        this.f20721d = interfaceC5044e;
    }
}
