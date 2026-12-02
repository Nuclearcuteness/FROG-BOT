package p193W4;

import androidx.lifecycle.AbstractC6195S;
import com.anilili.data.model.DiscoverFilters;
import org.chromium.net.UrlRequest;
import org.json.JSONObject;
import p019C1.C0436f;
import p041E6.C0900B;
import p057G4.C1263V;
import p057G4.C1272c;
import p057G4.C1293v;
import p100L4.C2880c2;
import p186V6.InterfaceC5042c;
import p188W.C5136g0;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p219Z4.C5832p;
import p219Z4.C5841y;
import p257d5.C6860F;
import p257d5.C6862H;
import p264e5.C6961I0;
import p293h7.AbstractC7635F;
import p293h7.C7703r;
import p304j$.time.LocalDate;
import p304j$.time.YearMonth;
import p322k7.C9528m0;
import p442z0.AbstractC12295c;
import p446z4.C12438e;
import p446z4.C12447k;

/* renamed from: W4.I */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5271I extends AbstractC5442i implements InterfaceC5042c {

    /* renamed from: u */
    public final /* synthetic */ int f21294u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5271I(int i8, Object obj, Class cls, String str, String str2, int i9, int i10) {
        super(i8, i9, cls, obj, str, str2);
        this.f21294u = i10;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        boolean z8 = false;
        C0900B c0900b = C0900B.f3255a;
        Object obj2 = this.f22094n;
        switch (this.f21294u) {
            case 0:
                JSONObject jSONObject = (JSONObject) obj;
                AbstractC5444k.m9028h(jSONObject, "p0");
                break;
            case 1:
                JSONObject jSONObject2 = (JSONObject) obj;
                AbstractC5444k.m9028h(jSONObject2, "p0");
                ((C5274J) obj2).getClass();
                break;
            case 2:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "p0");
                break;
            case 3:
                String str2 = (String) obj;
                AbstractC5444k.m9028h(str2, "p0");
                C5841y c5841y = (C5841y) obj2;
                c5841y.getClass();
                String str3 = c5841y.f23042i;
                if (AbstractC5444k.m9023c(str3, "anilist")) {
                    C12438e c12438e = C12438e.f52436a;
                    z8 = C12438e.m19671f(str2);
                } else if (AbstractC5444k.m9023c(str3, "mal")) {
                    C12447k c12447k = C12447k.f52458a;
                    z8 = C12447k.m19683h(str2);
                }
                break;
            case 4:
                String str4 = (String) obj;
                AbstractC5444k.m9028h(str4, "p0");
                C5841y c5841y2 = (C5841y) obj2;
                c5841y2.getClass();
                String str5 = c5841y2.f23041h;
                if (str5 != null) {
                    String str6 = c5841y2.f23042i;
                    if (!AbstractC5444k.m9023c(str6, "anilist")) {
                        if (AbstractC5444k.m9023c(str6, "mal")) {
                            C12447k c12447k2 = C12447k.f52458a;
                            break;
                        }
                    } else {
                        C12438e c12438e2 = C12438e.f52436a;
                        break;
                    }
                }
                break;
            case 5:
                String str7 = (String) obj;
                AbstractC5444k.m9028h(str7, "p0");
                C5841y c5841y3 = (C5841y) obj2;
                c5841y3.getClass();
                C7703r c7703r = c5841y3.f23040g;
                if (c7703r != null) {
                    String str8 = c5841y3.f23042i;
                    Object c1272c = AbstractC5444k.m9023c(str8, "anilist") ? new C1272c(str7) : AbstractC5444k.m9023c(str8, "mal") ? new C1293v(str7) : null;
                    if (c1272c != null) {
                        C5832p c5832p = C5832p.f23013a;
                        C9528m0 c9528m0 = c5841y3.f23035b;
                        c9528m0.getClass();
                        c9528m0.m15773k(null, c5832p);
                        c7703r.m13344c0(c1272c);
                        break;
                    } else {
                        c7703r.m13318n0(new C1263V("The sign-in returned nothing usable"));
                        break;
                    }
                }
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                String str9 = (String) obj;
                AbstractC5444k.m9028h(str9, "p0");
                ((C12447k) obj2).getClass();
                String str10 = C12447k.f52463f;
                if (str10 != null) {
                    break;
                }
                break;
            case 9:
                String str11 = (String) obj;
                AbstractC5444k.m9028h(str11, "p0");
                ((C12438e) obj2).getClass();
                break;
            case 10:
                String str12 = (String) obj;
                AbstractC5444k.m9028h(str12, "p0");
                ((C12438e) obj2).getClass();
                break;
            case 11:
                String str13 = (String) obj;
                AbstractC5444k.m9028h(str13, "p0");
                ((C12447k) obj2).getClass();
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                String str14 = (String) obj;
                AbstractC5444k.m9028h(str14, "p0");
                ((C12438e) obj2).getClass();
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                String str15 = (String) obj;
                AbstractC5444k.m9028h(str15, "p0");
                ((C12438e) obj2).getClass();
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                String str16 = (String) obj;
                AbstractC5444k.m9028h(str16, "p0");
                ((C12447k) obj2).getClass();
                break;
            case AbstractC12295c.f51960e /* 15 */:
                String str17 = (String) obj;
                AbstractC5444k.m9028h(str17, "p0");
                ((C12447k) obj2).getClass();
                String str18 = C12447k.f52463f;
                if (str18 != null) {
                    break;
                }
                break;
            case 16:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                C9528m0 c9528m02 = C2880c2.f10111G0;
                C0436f c0436f = C2880c2.f10280l3;
                ((C2880c2) obj2).getClass();
                C2880c2.m5159d0(c0436f, booleanValue, c9528m02);
                break;
            case 17:
                LocalDate localDate = (LocalDate) obj;
                AbstractC5444k.m9028h(localDate, "p0");
                C6862H c6862h = (C6862H) obj2;
                c6862h.getClass();
                boolean equals = localDate.equals(c6862h.m12182e());
                C5136g0 c5136g0 = c6862h.f27464h;
                if (!equals) {
                    c6862h.f27463g.setValue(localDate);
                    c5136g0.setValue(YearMonth.from(localDate));
                    AbstractC7635F.m13243x(AbstractC6195S.m10581j(c6862h), null, null, new C6860F(false, c6862h, null), 3);
                    break;
                } else {
                    c5136g0.setValue(YearMonth.from(localDate));
                    break;
                }
            case 18:
                C6862H c6862h2 = (C6862H) obj2;
                YearMonth plusMonths = ((YearMonth) c6862h2.f27464h.getValue()).plusMonths(((Number) obj).longValue());
                AbstractC5444k.m9027g(plusMonths, "plusMonths(...)");
                C5136g0 c5136g02 = c6862h2.f27464h;
                if (!plusMonths.equals((YearMonth) c5136g02.getValue())) {
                    c5136g02.setValue(plusMonths);
                    break;
                }
                break;
            case 19:
                C6961I0 c6961i0 = (C6961I0) obj2;
                c6961i0.m12254I(DiscoverFilters.copy$default(c6961i0.m12260k(), null, null, null, null, null, null, null, null, (String) obj, null, null, null, null, null, null, null, null, null, false, null, null, 2096895, null), 120L);
                break;
            case 20:
                ((C6961I0) obj2).m12247B((String) obj);
                break;
            case 21:
                ((C6961I0) obj2).m12270u((String) obj);
                break;
            case 22:
                String str19 = (String) obj;
                AbstractC5444k.m9028h(str19, "p0");
                ((C6961I0) obj2).m12263n(str19);
                break;
            case 23:
                String str20 = (String) obj;
                AbstractC5444k.m9028h(str20, "p0");
                ((C6961I0) obj2).m12263n(str20);
                break;
            case 24:
                ((C6961I0) obj2).m12273x((String) obj);
                break;
            case 25:
                ((C6961I0) obj2).m12248C((String) obj);
                break;
            case 26:
                ((C6961I0) obj2).m12271v(((Boolean) obj).booleanValue());
                break;
            case 27:
                String str21 = (String) obj;
                AbstractC5444k.m9028h(str21, "p0");
                ((C6961I0) obj2).m12246A(str21);
                break;
            case 28:
                String str22 = (String) obj;
                AbstractC5444k.m9028h(str22, "p0");
                ((C6961I0) obj2).m12262m(str22);
                break;
            default:
                String str23 = (String) obj;
                AbstractC5444k.m9028h(str23, "p0");
                ((C6961I0) obj2).m12262m(str23);
                break;
        }
        return c0900b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5271I(int i8) {
        super(1, 0, C12447k.class, C12447k.f52458a, "extractCode", "extractCode(Ljava/lang/String;)Ljava/lang/String;");
        this.f21294u = i8;
        switch (i8) {
            case 9:
                super(1, 0, C12438e.class, C12438e.f52436a, "isRedirect", "isRedirect(Ljava/lang/String;)Z");
                break;
            case 10:
                super(1, 0, C12438e.class, C12438e.f52436a, "extractToken", "extractToken(Ljava/lang/String;)Ljava/lang/String;");
                break;
            case 11:
                super(1, 0, C12447k.class, C12447k.f52458a, "isRedirect", "isRedirect(Ljava/lang/String;)Z");
                break;
            default:
                break;
        }
    }
}
