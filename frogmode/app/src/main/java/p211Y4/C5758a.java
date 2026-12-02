package p211Y4;

import p041E6.C0900B;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p180V0.C4871t;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p194W5.AbstractC5427e;
import p213Y6.AbstractC5779a;

/* renamed from: Y4.a */
/* loaded from: classes3.dex */
public final class C5758a implements InterfaceC5044e {

    /* renamed from: n */
    public static final C5758a f22784n = new C5758a(0);

    /* renamed from: o */
    public static final C5758a f22785o = new C5758a(1);

    /* renamed from: p */
    public static final C5758a f22786p = new C5758a(2);

    /* renamed from: m */
    public final /* synthetic */ int f22787m;

    public /* synthetic */ C5758a(int i8) {
        this.f22787m = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f22787m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Notifications", null, 0L, 0L, C4871t.f19476w, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 196614, 0, 131038);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC4239F0.m7398b(AbstractC5427e.m8940x(), "Refresh", null, 0L, c5155q2, 48, 12);
                }
                break;
            default:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    AbstractC4239F0.m7398b(AbstractC5779a.m9601u(), "Back", null, 0L, c5155q3, 48, 12);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
