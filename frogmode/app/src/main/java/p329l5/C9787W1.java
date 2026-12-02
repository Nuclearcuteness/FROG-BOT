package p329l5;

import androidx.compose.foundation.layout.AbstractC6075a;
import org.chromium.net.UrlRequest;
import p008B.InterfaceC0267y0;
import p017C.C0404d;
import p041E6.C0900B;
import p091K4.C2294V9;
import p162T.AbstractC4237E3;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p295i0.C7735n;
import p320k5.C9180U6;
import p442z0.AbstractC12295c;

/* renamed from: l5.W1 */
/* loaded from: classes3.dex */
public final class C9787W1 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f41519m;

    /* renamed from: n */
    public static final C9787W1 f41506n = new C9787W1(0);

    /* renamed from: o */
    public static final C9787W1 f41507o = new C9787W1(1);

    /* renamed from: p */
    public static final C9787W1 f41508p = new C9787W1(2);

    /* renamed from: q */
    public static final C9787W1 f41509q = new C9787W1(3);

    /* renamed from: r */
    public static final C9787W1 f41510r = new C9787W1(4);

    /* renamed from: s */
    public static final C9787W1 f41511s = new C9787W1(5);

    /* renamed from: t */
    public static final C9787W1 f41512t = new C9787W1(6);

    /* renamed from: u */
    public static final C9787W1 f41513u = new C9787W1(7);

    /* renamed from: v */
    public static final C9787W1 f41514v = new C9787W1(8);

    /* renamed from: w */
    public static final C9787W1 f41515w = new C9787W1(9);

    /* renamed from: x */
    public static final C9787W1 f41516x = new C9787W1(10);

    /* renamed from: y */
    public static final C9787W1 f41517y = new C9787W1(11);

    /* renamed from: z */
    public static final C9787W1 f41518z = new C9787W1(12);

    /* renamed from: A */
    public static final C9787W1 f41496A = new C9787W1(13);

    /* renamed from: B */
    public static final C9787W1 f41497B = new C9787W1(14);

    /* renamed from: C */
    public static final C9787W1 f41498C = new C9787W1(15);

    /* renamed from: D */
    public static final C9787W1 f41499D = new C9787W1(16);

    /* renamed from: E */
    public static final C9787W1 f41500E = new C9787W1(17);

    /* renamed from: F */
    public static final C9787W1 f41501F = new C9787W1(18);

    /* renamed from: G */
    public static final C9787W1 f41502G = new C9787W1(19);

    /* renamed from: H */
    public static final C9787W1 f41503H = new C9787W1(20);

    /* renamed from: I */
    public static final C9787W1 f41504I = new C9787W1(21);

    /* renamed from: J */
    public static final C9787W1 f41505J = new C9787W1(22);

    public /* synthetic */ C9787W1(int i8) {
        this.f41519m = i8;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f41519m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    c5155q.m8506Y(1849434622);
                    Object m8497O = c5155q.m8497O();
                    if (m8497O == C5145l.f20694a) {
                        m8497O = new C2294V9(24);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC9778V1.m15941c("All", true, (InterfaceC5040a) m8497O, null, 0, c5155q, 438, 24);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Delete playlist", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q2, 6, 0, 131070);
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue3 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Cancel", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q3, 6, 0, 131070);
                }
                break;
            case 3:
                C5155q c5155q4 = (C5155q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue4 & 17) == 16 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Create and add", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q4, 6, 0, 131070);
                }
                break;
            case 4:
                C5155q c5155q5 = (C5155q) obj2;
                int intValue5 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue5 & 17) == 16 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Done", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q5, 6, 0, 131070);
                }
                break;
            case 5:
                C5155q c5155q6 = (C5155q) obj2;
                int intValue6 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue6 & 17) == 16 && c5155q6.m8487E()) {
                    c5155q6.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Create", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q6, 6, 0, 131070);
                }
                break;
            case 6:
                C5155q c5155q7 = (C5155q) obj2;
                int intValue7 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue7 & 17) == 16 && c5155q7.m8487E()) {
                    c5155q7.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Cancel", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q7, 6, 0, 131070);
                }
                break;
            case 7:
                C5155q c5155q8 = (C5155q) obj2;
                int intValue8 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue8 & 17) == 16 && c5155q8.m8487E()) {
                    c5155q8.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Close", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q8, 6, 0, 131070);
                }
                break;
            case 8:
                C5155q c5155q9 = (C5155q) obj2;
                int intValue9 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue9 & 17) == 16 && c5155q9.m8487E()) {
                    c5155q9.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Delete", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q9, 6, 0, 131070);
                }
                break;
            case 9:
                C5155q c5155q10 = (C5155q) obj2;
                int intValue10 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue10 & 17) == 16 && c5155q10.m8487E()) {
                    c5155q10.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Keep", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q10, 6, 0, 131070);
                }
                break;
            case 10:
                C5155q c5155q11 = (C5155q) obj2;
                int intValue11 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue11 & 17) == 16 && c5155q11.m8487E()) {
                    c5155q11.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Remove", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q11, 6, 0, 131070);
                }
                break;
            case 11:
                C5155q c5155q12 = (C5155q) obj2;
                int intValue12 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue12 & 17) == 16 && c5155q12.m8487E()) {
                    c5155q12.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Remove", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q12, 6, 0, 131070);
                }
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C5155q c5155q13 = (C5155q) obj2;
                int intValue13 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue13 & 17) == 16 && c5155q13.m8487E()) {
                    c5155q13.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Keep", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q13, 6, 0, 131070);
                }
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C5155q c5155q14 = (C5155q) obj2;
                int intValue14 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue14 & 17) == 16 && c5155q14.m8487E()) {
                    c5155q14.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Keep", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q14, 6, 0, 131070);
                }
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C5155q c5155q15 = (C5155q) obj2;
                int intValue15 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue15 & 17) == 16 && c5155q15.m8487E()) {
                    c5155q15.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Remove", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q15, 6, 0, 131070);
                }
                break;
            case AbstractC12295c.f51960e /* 15 */:
                C5155q c5155q16 = (C5155q) obj2;
                int intValue16 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue16 & 17) == 16 && c5155q16.m8487E()) {
                    c5155q16.m8500S();
                } else {
                    AbstractC4237E3.m7395b("No downloads match your search.", AbstractC6075a.m10197h(C7735n.f31624m, 20), ((C9180U6) c5155q16.m8530l(AbstractC9778V1.f41423a)).f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41706e, c5155q16, 54, 1572864, 65528);
                }
                break;
            case 16:
                C5155q c5155q17 = (C5155q) obj2;
                int intValue17 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue17 & 17) == 16 && c5155q17.m8487E()) {
                    c5155q17.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Done", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q17, 6, 0, 131070);
                }
                break;
            case 17:
                C5155q c5155q18 = (C5155q) obj2;
                int intValue18 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue18 & 17) == 16 && c5155q18.m8487E()) {
                    c5155q18.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Remove", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q18, 6, 0, 131070);
                }
                break;
            case 18:
                C5155q c5155q19 = (C5155q) obj2;
                int intValue19 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue19 & 17) == 16 && c5155q19.m8487E()) {
                    c5155q19.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Keep", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q19, 6, 0, 131070);
                }
                break;
            case 19:
                C5155q c5155q20 = (C5155q) obj2;
                int intValue20 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue20 & 17) == 16 && c5155q20.m8487E()) {
                    c5155q20.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Disconnect", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q20, 6, 0, 131070);
                }
                break;
            case 20:
                C5155q c5155q21 = (C5155q) obj2;
                int intValue21 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue21 & 17) == 16 && c5155q21.m8487E()) {
                    c5155q21.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Cancel", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q21, 6, 0, 131070);
                }
                break;
            case 21:
                C5155q c5155q22 = (C5155q) obj2;
                int intValue22 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue22 & 17) == 16 && c5155q22.m8487E()) {
                    c5155q22.m8500S();
                } else {
                    AbstractC9778V1.m15955q("My List", null, c5155q22, 6);
                }
                break;
            default:
                C5155q c5155q23 = (C5155q) obj2;
                int intValue23 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue23 & 17) == 16 && c5155q23.m8487E()) {
                    c5155q23.m8500S();
                } else {
                    c5155q23.m8506Y(1849434622);
                    Object m8497O2 = c5155q23.m8497O();
                    if (m8497O2 == C5145l.f20694a) {
                        m8497O2 = new C2294V9(24);
                        c5155q23.m8525i0(m8497O2);
                    }
                    c5155q23.m8536q(false);
                    AbstractC9778V1.m15941c("All", true, (InterfaceC5040a) m8497O2, null, 0, c5155q23, 438, 24);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
