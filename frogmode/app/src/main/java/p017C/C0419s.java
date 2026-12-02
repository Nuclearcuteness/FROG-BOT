package p017C;

import java.util.List;
import p035E.C0663U;
import p035E.InterfaceC0664V;
import p035E.InterfaceC0665W;
import p129P.AbstractC3489c;
import p244c1.C6446a;
import p295i0.C7729h;
import p295i0.InterfaceC7724c;

/* renamed from: C.s */
/* loaded from: classes.dex */
public final class C0419s implements InterfaceC0665W {

    /* renamed from: a */
    public final C0415o f1444a;

    /* renamed from: b */
    public final C0663U f1445b;

    /* renamed from: c */
    public final long f1446c;

    /* renamed from: d */
    public final /* synthetic */ boolean f1447d;

    /* renamed from: e */
    public final /* synthetic */ C0663U f1448e;

    /* renamed from: f */
    public final /* synthetic */ int f1449f;

    /* renamed from: g */
    public final /* synthetic */ int f1450g;

    /* renamed from: h */
    public final /* synthetic */ InterfaceC7724c f1451h;

    /* renamed from: i */
    public final /* synthetic */ C7729h f1452i;

    /* renamed from: j */
    public final /* synthetic */ boolean f1453j;

    /* renamed from: k */
    public final /* synthetic */ int f1454k;

    /* renamed from: l */
    public final /* synthetic */ int f1455l;

    /* renamed from: m */
    public final /* synthetic */ long f1456m;

    /* renamed from: n */
    public final /* synthetic */ C0396I f1457n;

    public C0419s(long j8, boolean z8, C0415o c0415o, C0663U c0663u, int i8, int i9, InterfaceC7724c interfaceC7724c, C7729h c7729h, boolean z9, int i10, int i11, long j9, C0396I c0396i) {
        this.f1447d = z8;
        this.f1448e = c0663u;
        this.f1449f = i8;
        this.f1450g = i9;
        this.f1451h = interfaceC7724c;
        this.f1452i = c7729h;
        this.f1453j = z9;
        this.f1454k = i10;
        this.f1455l = i11;
        this.f1456m = j9;
        this.f1457n = c0396i;
        this.f1444a = c0415o;
        this.f1445b = c0663u;
        this.f1446c = AbstractC3489c.m6451c(0, z8 ? C6446a.m11061h(j8) : Integer.MAX_VALUE, z8 ? Integer.MAX_VALUE : C6446a.m11060g(j8), 5);
    }

    @Override // p035E.InterfaceC0665W
    /* renamed from: a */
    public final InterfaceC0664V mo995a(int i8, int i9, int i10, long j8) {
        return m996b(i8, j8);
    }

    /* renamed from: b */
    public final C0424x m996b(int i8, long j8) {
        C0415o c0415o = this.f1444a;
        Object mo992c = c0415o.mo992c(i8);
        Object m1527l = c0415o.f1421b.m1527l(i8);
        List m1533a = this.f1445b.m1533a(i8, j8);
        int i9 = i8 == this.f1449f + (-1) ? 0 : this.f1450g;
        return new C0424x(i8, m1533a, this.f1447d, this.f1451h, this.f1452i, this.f1448e.f2351n.getLayoutDirection(), this.f1453j, this.f1454k, this.f1455l, i9, this.f1456m, mo992c, m1527l, this.f1457n.f1354n, j8);
    }
}
