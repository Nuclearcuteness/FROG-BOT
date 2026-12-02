package p026D;

import androidx.compose.foundation.lazy.layout.C6080a;
import java.util.List;
import p035E.C0663U;
import p035E.InterfaceC0664V;
import p035E.InterfaceC0665W;
import p244c1.C6446a;
import p244c1.EnumC6458m;

/* renamed from: D.t */
/* loaded from: classes3.dex */
public final class C0512t implements InterfaceC0665W {

    /* renamed from: a */
    public final C0508p f1802a;

    /* renamed from: b */
    public final C0663U f1803b;

    /* renamed from: c */
    public final int f1804c;

    /* renamed from: d */
    public final /* synthetic */ C0663U f1805d;

    /* renamed from: e */
    public final /* synthetic */ C0488K f1806e;

    /* renamed from: f */
    public final /* synthetic */ int f1807f;

    /* renamed from: g */
    public final /* synthetic */ int f1808g;

    /* renamed from: h */
    public final /* synthetic */ long f1809h;

    public C0512t(C0508p c0508p, C0663U c0663u, int i8, C0488K c0488k, int i9, int i10, long j8) {
        this.f1805d = c0663u;
        this.f1806e = c0488k;
        this.f1807f = i9;
        this.f1808g = i10;
        this.f1809h = j8;
        this.f1802a = c0508p;
        this.f1803b = c0663u;
        this.f1804c = i8;
    }

    @Override // p035E.InterfaceC0665W
    /* renamed from: a */
    public final InterfaceC0664V mo995a(int i8, int i9, int i10, long j8) {
        return m1270b(i8, j8, i9, i10, this.f1804c);
    }

    /* renamed from: b */
    public final C0517y m1270b(int i8, long j8, int i9, int i10, int i11) {
        int m11062i;
        C0508p c0508p = this.f1802a;
        Object mo992c = c0508p.mo992c(i8);
        Object m1527l = c0508p.f1796b.m1527l(i8);
        List m1533a = this.f1803b.m1533a(i8, j8);
        if (C6446a.m11059f(j8)) {
            m11062i = C6446a.m11063j(j8);
        } else {
            if (!C6446a.m11058e(j8)) {
                throw new IllegalArgumentException("does not have fixed height");
            }
            m11062i = C6446a.m11062i(j8);
        }
        int i12 = m11062i;
        EnumC6458m layoutDirection = this.f1805d.f2351n.getLayoutDirection();
        C6080a c6080a = this.f1806e.f1744k;
        return new C0517y(i8, mo992c, i12, i11, layoutDirection, this.f1807f, this.f1808g, m1533a, this.f1809h, m1527l, c6080a, j8, i9, i10);
    }
}
