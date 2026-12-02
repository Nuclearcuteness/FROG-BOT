package p449z7;

import p042E7.C0932e;
import p068H7.C1497g;
import p188W.C5144k0;
import p195W6.AbstractC5444k;

/* renamed from: z7.I */
/* loaded from: classes.dex */
public final class C12475I {

    /* renamed from: a */
    public C1497g f52587a;

    /* renamed from: b */
    public EnumC12471E f52588b;

    /* renamed from: d */
    public String f52590d;

    /* renamed from: e */
    public C12502w f52591e;

    /* renamed from: g */
    public AbstractC12477K f52593g;

    /* renamed from: h */
    public C12476J f52594h;

    /* renamed from: i */
    public C12476J f52595i;

    /* renamed from: j */
    public C12476J f52596j;

    /* renamed from: k */
    public long f52597k;

    /* renamed from: l */
    public long f52598l;

    /* renamed from: m */
    public C0932e f52599m;

    /* renamed from: c */
    public int f52589c = -1;

    /* renamed from: f */
    public C5144k0 f52592f = new C5144k0(4);

    /* renamed from: b */
    public static void m19734b(String str, C12476J c12476j) {
        if (c12476j != null) {
            if (c12476j.f52606s != null) {
                throw new IllegalArgumentException(str.concat(".body != null").toString());
            }
            if (c12476j.f52607t != null) {
                throw new IllegalArgumentException(str.concat(".networkResponse != null").toString());
            }
            if (c12476j.f52608u != null) {
                throw new IllegalArgumentException(str.concat(".cacheResponse != null").toString());
            }
            if (c12476j.f52609v != null) {
                throw new IllegalArgumentException(str.concat(".priorResponse != null").toString());
            }
        }
    }

    /* renamed from: a */
    public final C12476J m19735a() {
        int i8 = this.f52589c;
        if (i8 < 0) {
            throw new IllegalStateException(("code < 0: " + this.f52589c).toString());
        }
        C1497g c1497g = this.f52587a;
        if (c1497g == null) {
            throw new IllegalStateException("request == null");
        }
        EnumC12471E enumC12471E = this.f52588b;
        if (enumC12471E == null) {
            throw new IllegalStateException("protocol == null");
        }
        String str = this.f52590d;
        if (str != null) {
            return new C12476J(c1497g, enumC12471E, str, i8, this.f52591e, this.f52592f.m8404h(), this.f52593g, this.f52594h, this.f52595i, this.f52596j, this.f52597k, this.f52598l, this.f52599m);
        }
        throw new IllegalStateException("message == null");
    }

    /* renamed from: c */
    public final void m19736c(C12503x c12503x) {
        AbstractC5444k.m9028h(c12503x, "headers");
        this.f52592f = c12503x.m19770j();
    }
}
