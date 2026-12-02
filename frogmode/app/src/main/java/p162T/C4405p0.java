package p162T;

import p008B.C0241l0;
import p041E6.C0900B;
import p044F0.InterfaceC0996I;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p195W6.AbstractC5445l;

/* renamed from: T.p0 */
/* loaded from: classes3.dex */
public final class C4405p0 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: o */
    public static final C4405p0 f16988o = new C4405p0(2, 0);

    /* renamed from: p */
    public static final C4405p0 f16989p = new C4405p0(2, 1);

    /* renamed from: q */
    public static final C4405p0 f16990q = new C4405p0(2, 2);

    /* renamed from: r */
    public static final C4405p0 f16991r = new C4405p0(2, 3);

    /* renamed from: s */
    public static final C4405p0 f16992s = new C4405p0(2, 4);

    /* renamed from: t */
    public static final C4405p0 f16993t = new C4405p0(2, 5);

    /* renamed from: u */
    public static final C4405p0 f16994u = new C4405p0(2, 6);

    /* renamed from: v */
    public static final C4405p0 f16995v = new C4405p0(2, 7);

    /* renamed from: w */
    public static final C4405p0 f16996w = new C4405p0(2, 8);

    /* renamed from: n */
    public final /* synthetic */ int f16997n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4405p0(int i8, int i9) {
        super(i8);
        this.f16997n = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C0900B c0900b = C0900B.f3255a;
        switch (this.f16997n) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C4223C.f15816a.m7381a(null, 0.0f, 0.0f, null, 0L, c5155q, 196608);
                }
                return c0900b;
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C4223C.f15816a.m7381a(null, 0.0f, 0.0f, null, 0L, c5155q2, 196608);
                }
                return c0900b;
            case 2:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                }
                return c0900b;
            case 3:
                C5155q c5155q4 = (C5155q) obj;
                ((Number) obj2).intValue();
                c5155q4.m8506Y(58488196);
                C4223C c4223c = C4223C.f15816a;
                C0241l0 m7380b = C4223C.m7380b(c5155q4);
                c5155q4.m8536q(false);
                return m7380b;
            case 4:
                return Integer.valueOf(((InterfaceC0996I) obj).mo2101e(((Number) obj2).intValue()));
            case 5:
                return Integer.valueOf(((InterfaceC0996I) obj).mo2098U(((Number) obj2).intValue()));
            case 6:
                return Integer.valueOf(((InterfaceC0996I) obj).mo2099W(((Number) obj2).intValue()));
            case 7:
                return Integer.valueOf(((InterfaceC0996I) obj).mo2097O(((Number) obj2).intValue()));
            default:
                return (EnumC4226C2) ((C4221B2) obj2).f15815b.f17955g.getValue();
        }
    }
}
