package p219Z4;

import p041E6.C0900B;
import p085J7.AbstractC1965l;
import p162T.AbstractC4237E3;
import p162T.AbstractC4352e2;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p445z3.C12387i;
import p446z4.EnumC12436d;

/* renamed from: Z4.a */
/* loaded from: classes3.dex */
public final class C5817a implements InterfaceC5044e {

    /* renamed from: n */
    public static final C5817a f22960n = new C5817a(0);

    /* renamed from: o */
    public static final C5817a f22961o = new C5817a(1);

    /* renamed from: p */
    public static final C5817a f22962p = new C5817a(2);

    /* renamed from: q */
    public static final C5817a f22963q = new C5817a(3);

    /* renamed from: m */
    public final /* synthetic */ int f22964m;

    public /* synthetic */ C5817a(int i8) {
        this.f22964m = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C0900B c0900b = C0900B.f3255a;
        switch (this.f22964m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q.m8487E()) {
                    C12387i c12387i = EnumC12436d.f52427n;
                    AbstractC4237E3.m7395b("MyAnimeList", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 6, 0, 131070);
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q2.m8487E()) {
                    AbstractC4352e2.m7457b(0.0f, 0, 0, 31, 0L, 0L, c5155q2, null);
                    AbstractC1965l.m4107a("Sending the account to your television…", c5155q2, 6);
                    break;
                } else {
                    c5155q2.m8500S();
                    break;
                }
            case 2:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q3.m8487E()) {
                    C12387i c12387i2 = EnumC12436d.f52427n;
                    AbstractC4237E3.m7395b("AniList", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q3, 6, 0, 131070);
                    break;
                } else {
                    c5155q3.m8500S();
                    break;
                }
            default:
                C5155q c5155q4 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q4.m8487E()) {
                    AbstractC4237E3.m7395b("192.168.1.50:47001", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q4, 6, 0, 131070);
                    break;
                } else {
                    c5155q4.m8500S();
                    break;
                }
        }
        return c0900b;
    }
}
