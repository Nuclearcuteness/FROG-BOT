package p159S4;

import p008B.AbstractC0203L;
import p041E6.C0900B;
import p153R7.AbstractC4002a;
import p162T.AbstractC4239F0;
import p186V6.InterfaceC5044e;
import p188W.C5144k0;
import p188W.C5155q;
import p213Y6.AbstractC5779a;
import p359p0.C10525d0;
import p359p0.C10548x;
import p408v0.AbstractC11418H;
import p408v0.C11427f;
import p408v0.C11428g;

/* renamed from: S4.b */
/* loaded from: classes3.dex */
public final class C4133b implements InterfaceC5044e {

    /* renamed from: n */
    public static final C4133b f15291n = new C4133b(0);

    /* renamed from: o */
    public static final C4133b f15292o = new C4133b(1);

    /* renamed from: p */
    public static final C4133b f15293p = new C4133b(2);

    /* renamed from: m */
    public final /* synthetic */ int f15294m;

    public /* synthetic */ C4133b(int i8) {
        this.f15294m = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C0900B c0900b = C0900B.f3255a;
        switch (this.f15294m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q.m8487E()) {
                    C11428g c11428g = AbstractC4002a.f14700h;
                    if (c11428g == null) {
                        C11427f c11427f = new C11427f("Filled.Share", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i8 = AbstractC11418H.f48460a;
                        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
                        C5144k0 m504e = AbstractC0203L.m504e(18.0f, 16.08f);
                        m504e.m8407k(-0.76f, 0.0f, -1.44f, 0.3f, -1.96f, 0.77f);
                        m504e.m8411o(8.91f, 12.7f);
                        m504e.m8407k(0.05f, -0.23f, 0.09f, -0.46f, 0.09f, -0.7f);
                        m504e.m8415s(-0.04f, -0.47f, -0.09f, -0.7f);
                        m504e.m8412p(7.05f, -4.11f);
                        m504e.m8407k(0.54f, 0.5f, 1.25f, 0.81f, 2.04f, 0.81f);
                        m504e.m8407k(1.66f, 0.0f, 3.0f, -1.34f, 3.0f, -3.0f);
                        m504e.m8415s(-1.34f, -3.0f, -3.0f, -3.0f);
                        m504e.m8415s(-3.0f, 1.34f, -3.0f, 3.0f);
                        m504e.m8407k(0.0f, 0.24f, 0.04f, 0.47f, 0.09f, 0.7f);
                        m504e.m8411o(8.04f, 9.81f);
                        m504e.m8406j(7.5f, 9.31f, 6.79f, 9.0f, 6.0f, 9.0f);
                        m504e.m8407k(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
                        m504e.m8415s(1.34f, 3.0f, 3.0f, 3.0f);
                        m504e.m8407k(0.79f, 0.0f, 1.5f, -0.31f, 2.04f, -0.81f);
                        m504e.m8412p(7.12f, 4.16f);
                        m504e.m8407k(-0.05f, 0.21f, -0.08f, 0.43f, -0.08f, 0.65f);
                        m504e.m8407k(0.0f, 1.61f, 1.31f, 2.92f, 2.92f, 2.92f);
                        m504e.m8407k(1.61f, 0.0f, 2.92f, -1.31f, 2.92f, -2.92f);
                        m504e.m8415s(-1.31f, -2.92f, -2.92f, -2.92f);
                        m504e.m8405i();
                        C11427f.m18650a(c11427f, m504e.f20693a, 0, c10525d0);
                        c11428g = c11427f.m18651b();
                        AbstractC4002a.f14700h = c11428g;
                    }
                    AbstractC4239F0.m7398b(c11428g, "Share link", null, 0L, c5155q, 48, 12);
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q2.m8487E()) {
                    AbstractC4239F0.m7398b(AbstractC5779a.m9601u(), "Back", null, 0L, c5155q2, 48, 12);
                    break;
                } else {
                    c5155q2.m8500S();
                    break;
                }
                break;
            default:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                    break;
                }
                break;
        }
        return c0900b;
    }
}
