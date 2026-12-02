package p162T;

import p041E6.C0907f;
import p069I.AbstractC1517a;
import p069I.AbstractC1523g;
import p069I.C1520d;
import p069I.C1522f;
import p188W.C5115V0;
import p188W.C5155q;
import p359p0.AbstractC10513V;
import p359p0.InterfaceC10521b0;
import p407v.AbstractC11375i;

/* renamed from: T.x2 */
/* loaded from: classes.dex */
public abstract class AbstractC4447x2 {

    /* renamed from: a */
    public static final C5115V0 f17182a = new C5115V0(C4375j0.f16825w);

    /* renamed from: a */
    public static final InterfaceC10521b0 m7516a(int i8, C5155q c5155q) {
        C4442w2 c4442w2 = (C4442w2) c5155q.m8530l(f17182a);
        switch (AbstractC11375i.m18602c(i8)) {
            case 0:
                return c4442w2.f17158e;
            case 1:
                return m7517b(c4442w2.f17158e);
            case 2:
                return c4442w2.f17154a;
            case 3:
                return m7517b(c4442w2.f17154a);
            case 4:
                return AbstractC1523g.f5359a;
            case 5:
                return c4442w2.f17157d;
            case 6:
                C1522f c1522f = c4442w2.f17157d;
                float f8 = (float) 0.0d;
                return AbstractC1517a.m3262a(c1522f, new C1520d(f8), null, new C1520d(f8), 6);
            case 7:
                return m7517b(c4442w2.f17157d);
            case 8:
                return c4442w2.f17156c;
            case 9:
                return AbstractC10513V.f44630a;
            case 10:
                return c4442w2.f17155b;
            default:
                throw new C0907f();
        }
    }

    /* renamed from: b */
    public static final AbstractC1517a m7517b(C1522f c1522f) {
        float f8 = (float) 0.0d;
        return AbstractC1517a.m3262a(c1522f, null, new C1520d(f8), new C1520d(f8), 3);
    }
}
