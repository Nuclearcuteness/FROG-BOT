package p104M;

import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p137Q0.C3617M;
import p180V0.InterfaceC4859h;
import p244c1.C6446a;
import p244c1.C6448c;
import p244c1.EnumC6458m;

/* renamed from: M.b */
/* loaded from: classes3.dex */
public final class C2982b {

    /* renamed from: h */
    public static C2982b f10737h;

    /* renamed from: a */
    public final EnumC6458m f10738a;

    /* renamed from: b */
    public final C3617M f10739b;

    /* renamed from: c */
    public final C6448c f10740c;

    /* renamed from: d */
    public final InterfaceC4859h f10741d;

    /* renamed from: e */
    public final C3617M f10742e;

    /* renamed from: f */
    public float f10743f = Float.NaN;

    /* renamed from: g */
    public float f10744g = Float.NaN;

    public C2982b(EnumC6458m enumC6458m, C3617M c3617m, C6448c c6448c, InterfaceC4859h interfaceC4859h) {
        this.f10738a = enumC6458m;
        this.f10739b = c3617m;
        this.f10740c = c6448c;
        this.f10741d = interfaceC4859h;
        this.f10742e = AbstractC3487a.m6323b0(c3617m, enumC6458m);
    }

    /* renamed from: a */
    public final long m5266a(int i8, long j8) {
        int m11062i;
        float f8 = this.f10744g;
        float f9 = this.f10743f;
        if (Float.isNaN(f8) || Float.isNaN(f9)) {
            String str = AbstractC2983c.f10745a;
            long m6451c = AbstractC3489c.m6451c(0, 0, 0, 15);
            C6448c c6448c = this.f10740c;
            float m6731b = AbstractC3488b.m6398h(str, this.f10742e, m6451c, c6448c, this.f10741d, 1, 96).m6731b();
            float m6731b2 = AbstractC3488b.m6398h(AbstractC2983c.f10746b, this.f10742e, AbstractC3489c.m6451c(0, 0, 0, 15), c6448c, this.f10741d, 2, 96).m6731b() - m6731b;
            this.f10744g = m6731b;
            this.f10743f = m6731b2;
            f9 = m6731b2;
            f8 = m6731b;
        }
        if (i8 != 1) {
            int round = Math.round((f9 * (i8 - 1)) + f8);
            m11062i = round >= 0 ? round : 0;
            int m11060g = C6446a.m11060g(j8);
            if (m11062i > m11060g) {
                m11062i = m11060g;
            }
        } else {
            m11062i = C6446a.m11062i(j8);
        }
        return AbstractC3489c.m6449b(C6446a.m11063j(j8), C6446a.m11061h(j8), m11062i, C6446a.m11060g(j8));
    }
}
