package p162T;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p195W6.AbstractC5445l;

/* renamed from: T.m0 */
/* loaded from: classes.dex */
public final class C4390m0 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: o */
    public static final C4390m0 f16910o = new C4390m0(2, 0);

    /* renamed from: p */
    public static final C4390m0 f16911p = new C4390m0(2, 1);

    /* renamed from: q */
    public static final C4390m0 f16912q = new C4390m0(2, 2);

    /* renamed from: r */
    public static final C4390m0 f16913r = new C4390m0(2, 3);

    /* renamed from: s */
    public static final C4390m0 f16914s = new C4390m0(2, 4);

    /* renamed from: n */
    public final /* synthetic */ int f16915n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4390m0(int i8, int i9) {
        super(i8);
        this.f16915n = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f16915n) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                }
                break;
            case 3:
                C5155q c5155q4 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                }
                break;
            default:
                C5155q c5155q5 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                }
                break;
        }
        return C0900B.f3255a;
    }
}
