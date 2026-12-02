package p257d5;

import p041E6.C0900B;
import p140Q3.AbstractC3656a;
import p153R7.AbstractC4002a;
import p162T.AbstractC4239F0;
import p186V6.InterfaceC5044e;
import p188W.C5155q;

/* renamed from: d5.a */
/* loaded from: classes3.dex */
public final class C6863a implements InterfaceC5044e {

    /* renamed from: n */
    public static final C6863a f27472n = new C6863a(0);

    /* renamed from: o */
    public static final C6863a f27473o = new C6863a(1);

    /* renamed from: p */
    public static final C6863a f27474p = new C6863a(2);

    /* renamed from: q */
    public static final C6863a f27475q = new C6863a(3);

    /* renamed from: m */
    public final /* synthetic */ int f27476m;

    public /* synthetic */ C6863a(int i8) {
        this.f27476m = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f27476m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC4239F0.m7398b(AbstractC4002a.m7174p(), "Next month", null, 0L, c5155q, 48, 12);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC4239F0.m7398b(AbstractC3656a.m6817x(), "Previous month", null, 0L, c5155q2, 48, 12);
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    AbstractC4239F0.m7398b(AbstractC3656a.m6817x(), "Previous day", null, 0L, c5155q3, 48, 12);
                }
                break;
            default:
                C5155q c5155q4 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    AbstractC4239F0.m7398b(AbstractC4002a.m7174p(), "Next day", null, 0L, c5155q4, 48, 12);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
