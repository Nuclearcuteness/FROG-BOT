package p329l5;

import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1148q;
import p162T.AbstractC4239F0;
import p176U5.AbstractC4802a;
import p186V6.InterfaceC5044e;
import p188W.C5144k0;
import p188W.C5155q;
import p320k5.C9180U6;
import p359p0.C10525d0;
import p359p0.C10548x;
import p408v0.AbstractC11418H;
import p408v0.C11427f;
import p408v0.C11428g;

/* renamed from: l5.h3 */
/* loaded from: classes3.dex */
public final class C9892h3 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f42175m;

    /* renamed from: n */
    public final /* synthetic */ List f42176n;

    /* renamed from: o */
    public final /* synthetic */ C9180U6 f42177o;

    public C9892h3(int i8, List list, C9180U6 c9180u6) {
        this.f42175m = i8;
        this.f42176n = list;
        this.f42177o = c9180u6;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C11428g c11428g = AbstractC4802a.f19049d;
            if (c11428g == null) {
                C11427f c11427f = new C11427f("AutoMirrored.Filled.ArrowForward", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                int i8 = AbstractC11418H.f48460a;
                C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
                C5144k0 c5144k0 = new C5144k0(3);
                c5144k0.m8413q(12.0f, 4.0f);
                c5144k0.m8412p(-1.41f, 1.41f);
                c5144k0.m8411o(16.17f, 11.0f);
                c5144k0.m8409m(4.0f);
                c5144k0.m8421y(2.0f);
                c5144k0.m8410n(12.17f);
                c5144k0.m8412p(-5.58f, 5.59f);
                c5144k0.m8411o(12.0f, 20.0f);
                c5144k0.m8412p(8.0f, -8.0f);
                c5144k0.m8405i();
                C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
                c11428g = c11427f.m18651b();
                AbstractC4802a.f19049d = c11428g;
            }
            int m2344g0 = AbstractC1148q.m2344g0(this.f42176n);
            C9180U6 c9180u6 = this.f42177o;
            AbstractC4239F0.m7398b(c11428g, null, null, this.f42175m < m2344g0 ? c9180u6.f38630k : C10548x.m17061c(0.35f, c9180u6.f38631l), c5155q, 48, 4);
        }
        return C0900B.f3255a;
    }
}
