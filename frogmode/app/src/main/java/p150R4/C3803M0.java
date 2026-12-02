package p150R4;

import p041E6.C0900B;
import p085J7.AbstractC1965l;
import p129P.AbstractC3489c;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p186V6.InterfaceC5044e;
import p188W.C5155q;

/* renamed from: R4.M0 */
/* loaded from: classes3.dex */
public final class C3803M0 implements InterfaceC5044e {

    /* renamed from: n */
    public static final C3803M0 f13780n = new C3803M0(0);

    /* renamed from: o */
    public static final C3803M0 f13781o = new C3803M0(1);

    /* renamed from: p */
    public static final C3803M0 f13782p = new C3803M0(2);

    /* renamed from: m */
    public final /* synthetic */ int f13783m;

    public /* synthetic */ C3803M0(int i8) {
        this.f13783m = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f13783m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC4237E3.m7395b("List name", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 6, 0, 131070);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC4239F0.m7398b(AbstractC1965l.m4121q(), null, null, 0L, c5155q2, 48, 12);
                }
                break;
            default:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    AbstractC4239F0.m7398b(AbstractC3489c.m6448a0(), null, null, 0L, c5155q3, 48, 12);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
