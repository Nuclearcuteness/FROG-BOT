package p104M;

import java.util.List;
import p050F6.C1157z;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p137Q0.C3612H;
import p137Q0.C3613I;
import p137Q0.C3617M;
import p137Q0.C3625f;
import p137Q0.C3634o;
import p137Q0.C3636q;
import p180V0.InterfaceC4859h;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p442z0.AbstractC12295c;

/* renamed from: M.d */
/* loaded from: classes.dex */
public final class C2984d {

    /* renamed from: a */
    public C3625f f10747a;

    /* renamed from: b */
    public C3617M f10748b;

    /* renamed from: c */
    public InterfaceC4859h f10749c;

    /* renamed from: d */
    public int f10750d;

    /* renamed from: e */
    public boolean f10751e;

    /* renamed from: f */
    public int f10752f;

    /* renamed from: g */
    public int f10753g;

    /* renamed from: h */
    public List f10754h;

    /* renamed from: i */
    public C2982b f10755i;

    /* renamed from: k */
    public InterfaceC6447b f10757k;

    /* renamed from: l */
    public C3636q f10758l;

    /* renamed from: m */
    public EnumC6458m f10759m;

    /* renamed from: n */
    public C3613I f10760n;

    /* renamed from: j */
    public long f10756j = AbstractC2981a.f10735a;

    /* renamed from: o */
    public int f10761o = -1;

    /* renamed from: p */
    public int f10762p = -1;

    public C2984d(C3625f c3625f, C3617M c3617m, InterfaceC4859h interfaceC4859h, int i8, boolean z8, int i9, int i10, List list) {
        this.f10747a = c3625f;
        this.f10748b = c3617m;
        this.f10749c = interfaceC4859h;
        this.f10750d = i8;
        this.f10751e = z8;
        this.f10752f = i9;
        this.f10753g = i10;
        this.f10754h = list;
    }

    /* renamed from: a */
    public final int m5267a(int i8, EnumC6458m enumC6458m) {
        int i9 = this.f10761o;
        int i10 = this.f10762p;
        if (i8 == i9 && i9 != -1) {
            return i10;
        }
        int m19532i = AbstractC12295c.m19532i(m5268b(AbstractC3489c.m6449b(0, i8, 0, Integer.MAX_VALUE), enumC6458m).f13174e);
        this.f10761o = i8;
        this.f10762p = m19532i;
        return m19532i;
    }

    /* renamed from: b */
    public final C3634o m5268b(long j8, EnumC6458m enumC6458m) {
        C3636q m5270d = m5270d(enumC6458m);
        long m9597p = AbstractC5779a.m9597p(j8, this.f10751e, this.f10750d, m5270d.mo6765c());
        boolean z8 = this.f10751e;
        int i8 = this.f10750d;
        int i9 = this.f10752f;
        if ((!z8 && i8 == 2) || i9 < 1) {
            i9 = 1;
        }
        return new C3634o(m5270d, m9597p, i9, i8 == 2);
    }

    /* renamed from: c */
    public final void m5269c(InterfaceC6447b interfaceC6447b) {
        long j8;
        InterfaceC6447b interfaceC6447b2 = this.f10757k;
        if (interfaceC6447b != null) {
            int i8 = AbstractC2981a.f10736b;
            j8 = AbstractC2981a.m5265a(interfaceC6447b.mo615b(), interfaceC6447b.mo625p());
        } else {
            j8 = AbstractC2981a.f10735a;
        }
        if (interfaceC6447b2 == null) {
            this.f10757k = interfaceC6447b;
            this.f10756j = j8;
        } else if (interfaceC6447b == null || this.f10756j != j8) {
            this.f10757k = interfaceC6447b;
            this.f10756j = j8;
            this.f10758l = null;
            this.f10760n = null;
            this.f10762p = -1;
            this.f10761o = -1;
        }
    }

    /* renamed from: d */
    public final C3636q m5270d(EnumC6458m enumC6458m) {
        C3636q c3636q = this.f10758l;
        if (c3636q == null || enumC6458m != this.f10759m || c3636q.mo6764b()) {
            this.f10759m = enumC6458m;
            C3625f c3625f = this.f10747a;
            C3617M m6323b0 = AbstractC3487a.m6323b0(this.f10748b, enumC6458m);
            InterfaceC6447b interfaceC6447b = this.f10757k;
            AbstractC5444k.m9025e(interfaceC6447b);
            InterfaceC4859h interfaceC4859h = this.f10749c;
            List list = this.f10754h;
            if (list == null) {
                list = C1157z.f3959m;
            }
            c3636q = new C3636q(c3625f, m6323b0, list, interfaceC6447b, interfaceC4859h);
        }
        this.f10758l = c3636q;
        return c3636q;
    }

    /* renamed from: e */
    public final C3613I m5271e(EnumC6458m enumC6458m, long j8, C3634o c3634o) {
        float min = Math.min(c3634o.f13170a.mo6765c(), c3634o.f13173d);
        C3625f c3625f = this.f10747a;
        C3617M c3617m = this.f10748b;
        List list = this.f10754h;
        if (list == null) {
            list = C1157z.f3959m;
        }
        int i8 = this.f10752f;
        boolean z8 = this.f10751e;
        int i9 = this.f10750d;
        InterfaceC6447b interfaceC6447b = this.f10757k;
        AbstractC5444k.m9025e(interfaceC6447b);
        return new C3613I(new C3612H(c3625f, c3617m, list, i8, z8, i9, interfaceC6447b, enumC6458m, this.f10749c, j8), c3634o, AbstractC3489c.m6430J(j8, AbstractC3487a.m6332g(AbstractC12295c.m19532i(min), AbstractC12295c.m19532i(c3634o.f13174e))));
    }
}
