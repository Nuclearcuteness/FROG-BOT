package p150R4;

import androidx.compose.foundation.layout.AbstractC6079e;
import com.anilili.data.model.DiscoverOptions;
import org.chromium.net.UrlRequest;
import p008B.AbstractC0203L;
import p008B.C0195H;
import p041E6.C0900B;
import p058G5.AbstractC1302e;
import p085J7.AbstractC1965l;
import p125O4.C3356a2;
import p125O4.C3374e0;
import p125O4.C3389h0;
import p129P.AbstractC3487a;
import p141Q4.C3679c;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4352e2;
import p162T.C4223C;
import p167T4.C4556c0;
import p169T7.AbstractC4587d;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.C5144k0;
import p188W.C5155q;
import p193W4.C5318Y;
import p193W4.C5399s2;
import p219Z4.C5829m;
import p222a.AbstractC5852a;
import p228a5.AbstractC5927D0;
import p228a5.C6006r;
import p257d5.C6871i;
import p264e5.C6996i;
import p295i0.C7735n;
import p300i5.C8016X2;
import p300i5.EnumC8040a;
import p320k5.C9167T2;
import p320k5.C9203X2;
import p320k5.C9462y6;
import p359p0.C10525d0;
import p359p0.C10548x;
import p408v0.AbstractC11418H;
import p408v0.C11427f;
import p408v0.C11428g;
import p437y4.C12173T1;
import p442z0.AbstractC12295c;

/* renamed from: R4.v1 */
/* loaded from: classes3.dex */
public final class C3964v1 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14580m;

    /* renamed from: n */
    public final /* synthetic */ Object f14581n;

    public /* synthetic */ C3964v1(int i8, Object obj) {
        this.f14580m = i8;
        this.f14581n = obj;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        Object m7380b;
        C0900B c0900b = C0900B.f3255a;
        Object obj3 = this.f14581n;
        switch (this.f14580m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q.m8487E()) {
                    AbstractC4237E3.m7395b(((C3934p1) obj3).f14393a, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 0, 0, 131070);
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                ((Number) obj2).intValue();
                c5155q2.m8506Y(1241673435);
                if (((C4556c0) obj3) != null) {
                    m7380b = new C0195H();
                } else {
                    C4223C c4223c = C4223C.f15816a;
                    m7380b = C4223C.m7380b(c5155q2);
                }
                c5155q2.m8536q(false);
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q3.m8487E()) {
                    C3374e0 c3374e0 = (C3374e0) obj3;
                    AbstractC4239F0.m7398b(c3374e0.m6066k() ? AbstractC3487a.m6312Q() : AbstractC1965l.m4128y(), c3374e0.m6066k() ? "Resume download" : "Pause download", null, 0L, c5155q3, 0, 12);
                    break;
                } else {
                    c5155q3.m8500S();
                    break;
                }
                break;
            case 3:
                C5155q c5155q4 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q4.m8487E()) {
                    C11428g c11428g = AbstractC5852a.f23069g;
                    if (c11428g == null) {
                        C11427f c11427f = new C11427f("Filled.MoreVert", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i8 = AbstractC11418H.f48460a;
                        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
                        C5144k0 m504e = AbstractC0203L.m504e(12.0f, 8.0f);
                        m504e.m8407k(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        m504e.m8415s(-0.9f, -2.0f, -2.0f, -2.0f);
                        m504e.m8415s(-2.0f, 0.9f, -2.0f, 2.0f);
                        m504e.m8415s(0.9f, 2.0f, 2.0f, 2.0f);
                        m504e.m8405i();
                        m504e.m8413q(12.0f, 10.0f);
                        m504e.m8407k(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        m504e.m8415s(0.9f, 2.0f, 2.0f, 2.0f);
                        m504e.m8415s(2.0f, -0.9f, 2.0f, -2.0f);
                        m504e.m8415s(-0.9f, -2.0f, -2.0f, -2.0f);
                        m504e.m8405i();
                        m504e.m8413q(12.0f, 16.0f);
                        m504e.m8407k(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        m504e.m8415s(0.9f, 2.0f, 2.0f, 2.0f);
                        m504e.m8415s(2.0f, -0.9f, 2.0f, -2.0f);
                        m504e.m8415s(-0.9f, -2.0f, -2.0f, -2.0f);
                        m504e.m8405i();
                        C11427f.m18650a(c11427f, m504e.f20693a, 0, c10525d0);
                        c11428g = c11427f.m18651b();
                        AbstractC5852a.f23069g = c11428g;
                    }
                    AbstractC4239F0.m7398b(c11428g, "More for episode " + ((C3389h0) obj3).f12234c, null, 0L, c5155q4, 0, 12);
                    break;
                } else {
                    c5155q4.m8500S();
                    break;
                }
                break;
            case 4:
                C5155q c5155q5 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q5.m8487E()) {
                    AbstractC4237E3.m7395b(AbstractC5147m.m8448s(new StringBuilder("The publisher has not announced an exact chapter time. Choose a personal reminder time on "), ((C5318Y) obj3).f21515e, ", in your local time zone."), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q5, 0, 0, 131070);
                    break;
                } else {
                    c5155q5.m8500S();
                    break;
                }
                break;
            case 5:
                C5155q c5155q6 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q6.m8487E()) {
                    AbstractC4352e2.m7457b(0.0f, 0, 0, 31, 0L, 0L, c5155q6, null);
                    AbstractC1965l.m4107a("Connecting to " + ((C5829m) obj3).f23009a + "…", c5155q6, 0);
                    break;
                } else {
                    c5155q6.m8500S();
                    break;
                }
            case 6:
                C5155q c5155q7 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q7.m8487E()) {
                    C6006r c6006r = (C6006r) obj3;
                    AbstractC4237E3.m7395b(c6006r.f23861a + "  " + c6006r.f23862b, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q7, 0, 0, 131070);
                    break;
                } else {
                    c5155q7.m8500S();
                    break;
                }
                break;
            case 7:
                C5155q c5155q8 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q8.m8487E()) {
                    AbstractC5927D0.m9813c(((C3679c) obj3).m6847i() ? AbstractC4587d.m7657s() : AbstractC1965l.m4099A(), c5155q8, 0);
                    break;
                } else {
                    c5155q8.m8500S();
                    break;
                }
                break;
            case 8:
                C5155q c5155q9 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q9.m8487E()) {
                    AbstractC4237E3.m7395b(((C6871i) obj3).f27511b, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q9, 0, 0, 131070);
                    break;
                } else {
                    c5155q9.m8500S();
                    break;
                }
                break;
            case 9:
                C5155q c5155q10 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q10.m8487E()) {
                    AbstractC4237E3.m7395b(AbstractC5147m.m8448s(new StringBuilder("Delete "), ((C6996i) obj3).f28179b, "?"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q10, 0, 0, 131070);
                    break;
                } else {
                    c5155q10.m8500S();
                    break;
                }
                break;
            case 10:
                C5155q c5155q11 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q11.m8487E()) {
                    AbstractC4237E3.m7395b(AbstractC0203L.m513n("Search all ", ((DiscoverOptions) obj3).getTags().size(), " AniList tags"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q11, 0, 0, 131070);
                    break;
                } else {
                    c5155q11.m8500S();
                    break;
                }
                break;
            case 11:
                C5155q c5155q12 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q12.m8487E()) {
                    AbstractC4237E3.m7395b(((C12173T1) obj3).f51360b, AbstractC6079e.m10227r(C7735n.f31624m, 0.0f, 280, 1), 0L, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, null, c5155q12, 48, 3120, 120828);
                    break;
                } else {
                    c5155q12.m8500S();
                    break;
                }
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C5155q c5155q13 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q13.m8487E()) {
                    AbstractC4237E3.m7395b(((EnumC8040a) obj3).f33828m, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q13, 0, 0, 131070);
                    break;
                } else {
                    c5155q13.m8500S();
                    break;
                }
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C5155q c5155q14 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q14.m8487E()) {
                    AbstractC4239F0.m7398b(((C8016X2) obj3).f33621a ? AbstractC1302e.m2744z() : AbstractC3487a.m6310O(), null, null, 0L, c5155q14, 48, 12);
                    break;
                } else {
                    c5155q14.m8500S();
                    break;
                }
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C5155q c5155q15 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q15.m8487E()) {
                    AbstractC4237E3.m7395b(AbstractC5147m.m8443n("Delete ", ((C9203X2) obj3).f38789b, "?"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q15, 0, 0, 131070);
                    break;
                } else {
                    c5155q15.m8500S();
                    break;
                }
            case AbstractC12295c.f51960e /* 15 */:
                C5155q c5155q16 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q16.m8487E()) {
                    AbstractC4237E3.m7395b(((C9462y6) obj3).f39950d, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q16, 0, 0, 131070);
                    break;
                } else {
                    c5155q16.m8500S();
                    break;
                }
            case 16:
                C5155q c5155q17 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q17.m8487E()) {
                    AbstractC4237E3.m7395b(((C5399s2) obj3).f21975c.f22017a, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q17, 0, 0, 131070);
                    break;
                } else {
                    c5155q17.m8500S();
                    break;
                }
                break;
            case 17:
                C5155q c5155q18 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q18.m8487E()) {
                    C3356a2 c3356a2 = (C3356a2) obj3;
                    AbstractC4237E3.m7395b(AbstractC5147m.m8428G(c3356a2.m5990b().f12233b, " · Episode ", c3356a2.m5990b().f12234c), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q18, 0, 0, 131070);
                    break;
                } else {
                    c5155q18.m8500S();
                    break;
                }
            default:
                C5155q c5155q19 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q19.m8487E()) {
                    AbstractC4237E3.m7395b(AbstractC5147m.m8448s(new StringBuilder("Disconnect "), ((C9167T2) obj3).f38557d, "?"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q19, 0, 0, 131070);
                    break;
                } else {
                    c5155q19.m8500S();
                    break;
                }
        }
        return c0900b;
    }
}
