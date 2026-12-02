package p137Q0;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import p020C2.C0445e;
import p050F6.C1157z;
import p068H7.C1493c;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p180V0.InterfaceC4859h;
import p244c1.C6446a;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;

/* renamed from: Q0.K */
/* loaded from: classes3.dex */
public final class C3615K {

    /* renamed from: a */
    public final InterfaceC4859h f13115a;

    /* renamed from: b */
    public final InterfaceC6447b f13116b;

    /* renamed from: c */
    public final EnumC6458m f13117c;

    /* renamed from: d */
    public final C0445e f13118d = new C0445e(23);

    public C3615K(InterfaceC4859h interfaceC4859h, InterfaceC6447b interfaceC6447b, EnumC6458m enumC6458m) {
        this.f13115a = interfaceC4859h;
        this.f13116b = interfaceC6447b;
        this.f13117c = enumC6458m;
    }

    /* renamed from: a */
    public static C3613I m6714a(C3615K c3615k, String str, C3617M c3617m) {
        long m6451c = AbstractC3489c.m6451c(0, 0, 0, 15);
        EnumC6458m enumC6458m = c3615k.f13117c;
        InterfaceC6447b interfaceC6447b = c3615k.f13116b;
        InterfaceC4859h interfaceC4859h = c3615k.f13115a;
        c3615k.getClass();
        return m6715b(c3615k, new C3625f(str, null, 6), c3617m, Integer.MAX_VALUE, m6451c, enumC6458m, interfaceC6447b, interfaceC4859h, 32);
    }

    /* renamed from: b */
    public static C3613I m6715b(C3615K c3615k, C3625f c3625f, C3617M c3617m, int i8, long j8, EnumC6458m enumC6458m, InterfaceC6447b interfaceC6447b, InterfaceC4859h interfaceC4859h, int i9) {
        C1157z c1157z = C1157z.f3959m;
        long m6451c = (i9 & 64) != 0 ? AbstractC3489c.m6451c(0, 0, 0, 15) : j8;
        EnumC6458m enumC6458m2 = (i9 & 128) != 0 ? c3615k.f13117c : enumC6458m;
        InterfaceC6447b interfaceC6447b2 = (i9 & 256) != 0 ? c3615k.f13116b : interfaceC6447b;
        InterfaceC4859h interfaceC4859h2 = (i9 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? c3615k.f13115a : interfaceC4859h;
        c3615k.getClass();
        C3612H c3612h = new C3612H(c3625f, c3617m, c1157z, i8, false, 1, interfaceC6447b2, enumC6458m2, interfaceC4859h2, m6451c);
        C3613I c3613i = null;
        C0445e c0445e = c3615k.f13118d;
        if (c0445e != null) {
            C3613I c3613i2 = (C3613I) ((C1493c) c0445e.f1553n).m3199b(new C3628i(c3612h));
            if (c3613i2 != null && !c3613i2.f13106b.f13170a.mo6764b()) {
                c3613i = c3613i2;
            }
        }
        if (c3613i != null) {
            return new C3613I(c3612h, c3613i.f13106b, AbstractC3489c.m6430J(m6451c, AbstractC3487a.m6332g((int) Math.ceil(r13.f13173d), (int) Math.ceil(r13.f13174e))));
        }
        C3636q c3636q = new C3636q(c3625f, AbstractC3487a.m6323b0(c3617m, enumC6458m2), c1157z, interfaceC6447b2, interfaceC4859h2);
        int m11063j = C6446a.m11063j(m6451c);
        int m6301E = m11063j == Integer.MAX_VALUE ? Integer.MAX_VALUE : AbstractC3487a.m6301E((int) Math.ceil(c3636q.mo6765c()), m11063j, Integer.MAX_VALUE);
        int m11060g = C6446a.m11060g(m6451c);
        int min = Math.min(0, 262142);
        int min2 = m6301E == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(m6301E, 262142);
        int m6475o = AbstractC3489c.m6475o(min2 == Integer.MAX_VALUE ? min : min2);
        C3613I c3613i3 = new C3613I(c3612h, new C3634o(c3636q, AbstractC3489c.m6449b(min, min2, Math.min(m6475o, 0), m11060g != Integer.MAX_VALUE ? Math.min(m6475o, m11060g) : Integer.MAX_VALUE), i8, false), AbstractC3489c.m6430J(m6451c, AbstractC3487a.m6332g((int) Math.ceil(r3.f13173d), (int) Math.ceil(r3.f13174e))));
        if (c0445e != null) {
        }
        return c3613i3;
    }
}
