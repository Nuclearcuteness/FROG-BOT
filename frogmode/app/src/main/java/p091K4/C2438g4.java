package p091K4;

import javax.net.ssl.SSLPeerUnverifiedException;
import p041E6.C0913l;
import p051F7.C1164g;
import p068H7.C1497g;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p449z7.C12476J;
import p449z7.C12505z;
import p449z7.InterfaceC12467A;

/* renamed from: K4.g4 */
/* loaded from: classes3.dex */
public final class C2438g4 implements InterfaceC12467A {

    /* renamed from: a */
    public static final C2438g4 f8837a = new C2438g4();

    @Override // p449z7.InterfaceC12467A
    /* renamed from: a */
    public final C12476J mo1178a(C1164g c1164g) {
        Object m7903z;
        C1497g c1497g = c1164g.f3971e;
        try {
            return c1164g.m2381b(c1497g);
        } catch (SSLPeerUnverifiedException e3) {
            C2466i4 c2466i4 = C2466i4.f8928b;
            String str = ((C12505z) c1497g.f5254b).f52735d;
            AbstractC5444k.m9028h(str, "hostname");
            if (C2466i4.f8933g == EnumC2302W4.f8337s) {
                try {
                    m7903z = Boolean.valueOf(((C2494k4) C2466i4.f8936j.getValue()).m4713b(str));
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                Object obj = Boolean.FALSE;
                if (m7903z instanceof C0913l) {
                    m7903z = obj;
                }
                if (((Boolean) m7903z).booleanValue()) {
                    return c1164g.m2381b(c1497g);
                }
            }
            throw e3;
        }
    }
}
