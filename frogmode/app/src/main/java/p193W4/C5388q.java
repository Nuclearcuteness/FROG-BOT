package p193W4;

import p041E6.C0900B;
import p129P.AbstractC3487a;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p213Y6.AbstractC5779a;
import p359p0.C10548x;

/* renamed from: W4.q */
/* loaded from: classes3.dex */
public final class C5388q implements InterfaceC5044e {

    /* renamed from: n */
    public static final C5388q f21904n = new C5388q(0);

    /* renamed from: o */
    public static final C5388q f21905o = new C5388q(1);

    /* renamed from: p */
    public static final C5388q f21906p = new C5388q(2);

    /* renamed from: q */
    public static final C5388q f21907q = new C5388q(3);

    /* renamed from: r */
    public static final C5388q f21908r = new C5388q(4);

    /* renamed from: s */
    public static final C5388q f21909s = new C5388q(5);

    /* renamed from: m */
    public final /* synthetic */ int f21910m;

    public /* synthetic */ C5388q(int i8) {
        this.f21910m = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f21910m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Remind me", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 6, 0, 131070);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC4239F0.m7398b(AbstractC5779a.m9601u(), "Back", null, 0L, c5155q2, 48, 12);
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    AbstractC4239F0.m7398b(AbstractC3487a.m6310O(), "Save chapter offline", null, AbstractC5343e2.f21674a, c5155q3, 3120, 4);
                }
                break;
            case 3:
                C5155q c5155q4 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    AbstractC4239F0.m7398b(AbstractC5779a.m9601u(), "Back", null, C10548x.f44717e, c5155q4, 3120, 4);
                }
                break;
            case 4:
                C5155q c5155q5 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    AbstractC4239F0.m7398b(AbstractC5779a.m9601u(), "Back", null, C10548x.f44717e, c5155q5, 3120, 4);
                }
                break;
            default:
                C5155q c5155q6 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q6.m8487E()) {
                    c5155q6.m8500S();
                } else {
                    AbstractC4239F0.m7398b(AbstractC3487a.m6311P(), "Jump to page", null, AbstractC5343e2.f21674a, c5155q6, 3120, 4);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
