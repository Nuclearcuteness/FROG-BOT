package p150R4;

import android.os.Build;
import dev.chrisbanes.haze.AbstractC6912a;
import p015B6.C0377o;
import p015B6.C0378p;
import p015B6.C0380r;
import p050F6.AbstractC1125G;
import p100L4.C2880c2;
import p100L4.EnumC2947w;
import p133P4.C3518i;
import p141Q4.AbstractC3682f;
import p141Q4.C3679c;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p322k7.InterfaceC9524k0;
import p359p0.C10548x;

/* renamed from: R4.n0 */
/* loaded from: classes3.dex */
public abstract class AbstractC3923n0 {

    /* renamed from: a */
    public static final boolean f14352a;

    static {
        f14352a = Build.VERSION.SDK_INT >= 31;
    }

    /* renamed from: a */
    public static final InterfaceC7738q m7111a(InterfaceC7738q interfaceC7738q, C0377o c0377o, long j8, float f8) {
        AbstractC5444k.m9028h(interfaceC7738q, "$this$backdropBlur");
        return (c0377o == null || !f14352a) ? interfaceC7738q : AbstractC6912a.m12214a(interfaceC7738q, c0377o, new C0378p(C10548x.f44714b, new C0380r(3, j8), f8, 0.0f), new C3518i(10));
    }

    /* renamed from: b */
    public static InterfaceC7738q m7112b(C0377o c0377o, long j8) {
        return m7111a(C7735n.f31624m, c0377o, j8, 16);
    }

    /* renamed from: c */
    public static final boolean m7113c() {
        return f14352a;
    }

    /* renamed from: d */
    public static final boolean m7114d(EnumC2947w enumC2947w, C5155q c5155q) {
        c5155q.m8506Y(1041208576);
        boolean z8 = ((Boolean) AbstractC5157r.m8606z((InterfaceC9524k0) AbstractC1125G.m2222a0(enumC2947w, C2880c2.f10300p0), c5155q).getValue()).booleanValue() && f14352a && !((C3679c) c5155q.m8530l(AbstractC3682f.f13371a)).m6847i();
        c5155q.m8536q(false);
        return z8;
    }
}
