package p104M;

import p050F6.C1157z;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p137Q0.C3617M;
import p137Q0.C3620a;
import p137Q0.InterfaceC3639t;
import p180V0.InterfaceC4859h;
import p195W6.AbstractC5444k;
import p207Y0.C5712c;
import p213Y6.AbstractC5779a;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p442z0.AbstractC12295c;

/* renamed from: M.e */
/* loaded from: classes.dex */
public final class C2985e {

    /* renamed from: a */
    public String f10763a;

    /* renamed from: b */
    public C3617M f10764b;

    /* renamed from: c */
    public InterfaceC4859h f10765c;

    /* renamed from: d */
    public int f10766d;

    /* renamed from: e */
    public boolean f10767e;

    /* renamed from: f */
    public int f10768f;

    /* renamed from: g */
    public int f10769g;

    /* renamed from: i */
    public InterfaceC6447b f10771i;

    /* renamed from: j */
    public C3620a f10772j;

    /* renamed from: k */
    public boolean f10773k;

    /* renamed from: m */
    public C2982b f10775m;

    /* renamed from: n */
    public InterfaceC3639t f10776n;

    /* renamed from: o */
    public EnumC6458m f10777o;

    /* renamed from: h */
    public long f10770h = AbstractC2981a.f10735a;

    /* renamed from: l */
    public long f10774l = AbstractC3487a.m6332g(0, 0);

    /* renamed from: p */
    public long f10778p = AbstractC3489c.m6434N(0, 0, 0, 0);

    /* renamed from: q */
    public int f10779q = -1;

    /* renamed from: r */
    public int f10780r = -1;

    public C2985e(String str, C3617M c3617m, InterfaceC4859h interfaceC4859h, int i8, boolean z8, int i9, int i10) {
        this.f10763a = str;
        this.f10764b = c3617m;
        this.f10765c = interfaceC4859h;
        this.f10766d = i8;
        this.f10767e = z8;
        this.f10768f = i9;
        this.f10769g = i10;
    }

    /* renamed from: a */
    public final int m5272a(int i8, EnumC6458m enumC6458m) {
        int i9 = this.f10779q;
        int i10 = this.f10780r;
        if (i8 == i9 && i9 != -1) {
            return i10;
        }
        int m19532i = AbstractC12295c.m19532i(m5273b(AbstractC3489c.m6449b(0, i8, 0, Integer.MAX_VALUE), enumC6458m).m6731b());
        this.f10779q = i8;
        this.f10780r = m19532i;
        return m19532i;
    }

    /* renamed from: b */
    public final C3620a m5273b(long j8, EnumC6458m enumC6458m) {
        InterfaceC3639t m5275d = m5275d(enumC6458m);
        long m9597p = AbstractC5779a.m9597p(j8, this.f10767e, this.f10766d, m5275d.mo6765c());
        boolean z8 = this.f10767e;
        int i8 = this.f10766d;
        int i9 = this.f10768f;
        return new C3620a((C5712c) m5275d, ((z8 || i8 != 2) && i9 >= 1) ? i9 : 1, i8 == 2, m9597p);
    }

    /* renamed from: c */
    public final void m5274c(InterfaceC6447b interfaceC6447b) {
        long j8;
        InterfaceC6447b interfaceC6447b2 = this.f10771i;
        if (interfaceC6447b != null) {
            int i8 = AbstractC2981a.f10736b;
            j8 = AbstractC2981a.m5265a(interfaceC6447b.mo615b(), interfaceC6447b.mo625p());
        } else {
            j8 = AbstractC2981a.f10735a;
        }
        if (interfaceC6447b2 == null) {
            this.f10771i = interfaceC6447b;
            this.f10770h = j8;
            return;
        }
        if (interfaceC6447b == null || this.f10770h != j8) {
            this.f10771i = interfaceC6447b;
            this.f10770h = j8;
            this.f10772j = null;
            this.f10776n = null;
            this.f10777o = null;
            this.f10779q = -1;
            this.f10780r = -1;
            this.f10778p = AbstractC3489c.m6434N(0, 0, 0, 0);
            this.f10774l = AbstractC3487a.m6332g(0, 0);
            this.f10773k = false;
        }
    }

    /* renamed from: d */
    public final InterfaceC3639t m5275d(EnumC6458m enumC6458m) {
        InterfaceC3639t interfaceC3639t = this.f10776n;
        if (interfaceC3639t == null || enumC6458m != this.f10777o || interfaceC3639t.mo6764b()) {
            this.f10777o = enumC6458m;
            String str = this.f10763a;
            C3617M m6323b0 = AbstractC3487a.m6323b0(this.f10764b, enumC6458m);
            InterfaceC6447b interfaceC6447b = this.f10771i;
            AbstractC5444k.m9025e(interfaceC6447b);
            InterfaceC4859h interfaceC4859h = this.f10765c;
            C1157z c1157z = C1157z.f3959m;
            interfaceC3639t = new C5712c(str, m6323b0, c1157z, c1157z, interfaceC4859h, interfaceC6447b);
        }
        this.f10776n = interfaceC3639t;
        return interfaceC3639t;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphLayoutCache(paragraph=");
        sb.append(this.f10772j != null ? "<paragraph>" : "null");
        sb.append(", lastDensity=");
        long j8 = this.f10770h;
        int i8 = AbstractC2981a.f10736b;
        sb.append((Object) ("InlineDensity(density=" + Float.intBitsToFloat((int) (j8 >> 32)) + ", fontScale=" + Float.intBitsToFloat((int) (j8 & 4294967295L)) + ')'));
        sb.append(')');
        return sb.toString();
    }
}
