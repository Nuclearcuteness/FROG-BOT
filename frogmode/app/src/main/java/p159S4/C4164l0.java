package p159S4;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import com.anilili.data.model.AppNotification;
import com.anilili.data.model.FuzzyDate;
import com.anilili.data.model.Media;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p017C.C0404d;
import p041E6.C0900B;
import p050F6.AbstractC1148q;
import p062H0.C1386i;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p137Q0.C3617M;
import p141Q4.AbstractC3692p;
import p141Q4.C3693q;
import p162T.AbstractC4219B0;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.AbstractC4365h0;
import p162T.AbstractC4380k0;
import p162T.C4272L3;
import p162T.C4370i0;
import p162T.C4417r2;
import p180V0.C4871t;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5148m0;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p211Y4.C5766i;
import p211Y4.C5767j;
import p211Y4.EnumC5776s;
import p247c4.AbstractC6513v;
import p261e0.AbstractC6929b;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;

/* renamed from: S4.l0 */
/* loaded from: classes3.dex */
public final class C4164l0 implements InterfaceC5046g {

    /* renamed from: m */
    public final /* synthetic */ int f15541m = 0;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5042c f15542n;

    /* renamed from: o */
    public final /* synthetic */ int f15543o;

    /* renamed from: p */
    public final /* synthetic */ List f15544p;

    /* renamed from: q */
    public final /* synthetic */ Object f15545q;

    public C4164l0(ArrayList arrayList, int i8, InterfaceC5042c interfaceC5042c, Map map) {
        this.f15544p = arrayList;
        this.f15543o = i8;
        this.f15542n = interfaceC5042c;
        this.f15545q = map;
    }

    /* JADX WARN: Type inference failed for: r5v23, types: [java.lang.Object, java.util.Map] */
    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        long j8;
        long j9;
        long j10;
        long j11;
        int i8;
        switch (this.f15541m) {
            case 0:
                int intValue = ((Number) obj2).intValue();
                C5155q c5155q = (C5155q) obj3;
                int intValue2 = ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$items");
                if ((intValue2 & 48) == 0) {
                    intValue2 |= c5155q.m8516e(intValue) ? 32 : 16;
                }
                if ((intValue2 & 145) == 144 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    Media media = (Media) ((ArrayList) this.f15544p).get(intValue);
                    int id = media.getId();
                    int i9 = this.f15543o;
                    boolean z8 = id == i9;
                    boolean m7270i = AbstractC4092M0.m7270i(i9, media);
                    C3693q m6858c = AbstractC3692p.m6858c(c5155q);
                    float f8 = 12;
                    InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC3692p.m6856a(AbstractC6513v.m11426u(C7735n.f31624m, m7270i ? 1.0f : 0.38f), m6858c, AbstractC1523g.m3266b(f8), 0.0f, c5155q, 0, 4), AbstractC1523g.m3266b(f8));
                    if (z8) {
                        c5155q.m8506Y(-1133580516);
                        j8 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16768a;
                        c5155q.m8536q(false);
                    } else {
                        c5155q.m8506Y(-1133578500);
                        j8 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16783p;
                        c5155q.m8536q(false);
                    }
                    InterfaceC7738q m10176b = AbstractC6065a.m10176b(m16047N, m6858c.m6859a(j8), AbstractC10513V.f44630a);
                    float f9 = 1;
                    if (z8) {
                        c5155q.m8506Y(-1133573604);
                        j9 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16768a;
                        c5155q.m8536q(false);
                    } else {
                        c5155q.m8506Y(-1133571588);
                        j9 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16745A;
                        c5155q.m8536q(false);
                    }
                    InterfaceC7738q m16044K = AbstractC10102f.m16044K(m10176b, f9, j9, AbstractC1523g.m3266b(f8));
                    c5155q.m8506Y(-1633490746);
                    InterfaceC5042c interfaceC5042c = this.f15542n;
                    boolean m8520g = c5155q.m8520g(interfaceC5042c) | c5155q.m8524i(media);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        m8497O = new C4161k0(interfaceC5042c, media, 0);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6065a.m10179e(m16044K, m7270i, null, null, (InterfaceC5040a) m8497O, 6), 14, 8);
                    C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31612z, c5155q, 48);
                    int i10 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n = c5155q.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10198i);
                    InterfaceC1392l.f4899d.getClass();
                    InterfaceC5040a interfaceC5040a = C1390k.f4891b;
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                        c5155q.m8532m(interfaceC5040a);
                    } else {
                        c5155q.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m591a);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                        AbstractC10303E.m16437A(i10, c5155q, i10, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                    String str = (String) this.f15545q.get(Integer.valueOf(media.getId()));
                    if (str == null) {
                        str = AbstractC10303E.m16467u(intValue + 1, "Season ");
                    }
                    AbstractC5148m0 abstractC5148m0 = AbstractC4277M3.f16205a;
                    C3617M c3617m = ((C4272L3) c5155q.m8530l(abstractC5148m0)).f16152m;
                    C4871t c4871t = z8 ? C4871t.f19475v : C4871t.f19472s;
                    if (z8) {
                        c5155q.m8506Y(-378001324);
                        j10 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16769b;
                        c5155q.m8536q(false);
                    } else {
                        c5155q.m8506Y(-377999372);
                        j10 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16784q;
                        c5155q.m8536q(false);
                    }
                    AbstractC4237E3.m7395b(str, null, m6858c.m6864f(j10), 0L, c4871t, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 0, 0, 65498);
                    C5155q c5155q2 = c5155q;
                    Integer seasonYear = media.getSeasonYear();
                    if (seasonYear == null) {
                        FuzzyDate startDate = media.getStartDate();
                        seasonYear = startDate != null ? startDate.getYear() : null;
                    }
                    c5155q2.m8506Y(-377995968);
                    if (seasonYear != null) {
                        int intValue3 = seasonYear.intValue();
                        String m511l = AbstractC4092M0.m7266e(media) ? AbstractC0203L.m511l(intValue3, " · Upcoming") : String.valueOf(intValue3);
                        C3617M c3617m2 = ((C4272L3) c5155q2.m8530l(abstractC5148m0)).f16154o;
                        if (z8) {
                            c5155q2.m8506Y(55302151);
                            j11 = C10548x.m17061c(0.8f, ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16769b);
                            c5155q2.m8536q(false);
                        } else {
                            c5155q2.m8506Y(55304517);
                            j11 = ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16786s;
                            c5155q2.m8536q(false);
                        }
                        AbstractC4237E3.m7395b(m511l, null, m6858c.m6864f(j11), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m2, c5155q2, 0, 0, 65530);
                        c5155q2 = c5155q2;
                    }
                    c5155q2.m8536q(false);
                    c5155q2.m8536q(true);
                }
                return C0900B.f3255a;
            default:
                int intValue4 = ((Number) obj2).intValue();
                C5155q c5155q3 = (C5155q) obj3;
                int intValue5 = ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$items");
                if ((intValue5 & 48) == 0) {
                    intValue5 |= c5155q3.m8516e(intValue4) ? 32 : 16;
                }
                if ((intValue5 & 145) == 144 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    EnumC5776s enumC5776s = (EnumC5776s) EnumC5776s.f22883p.get(intValue4);
                    List<AppNotification> list = this.f15544p;
                    if ((list instanceof Collection) && list.isEmpty()) {
                        i8 = 0;
                    } else {
                        int i11 = 0;
                        for (AppNotification appNotification : list) {
                            if (appNotification.getUnread() && enumC5776s.m9559a(appNotification) && (i11 = i11 + 1) < 0) {
                                AbstractC1148q.m2352o0();
                                throw null;
                            }
                        }
                        i8 = i11;
                    }
                    C3693q m6858c2 = AbstractC3692p.m6858c(c5155q3);
                    C4417r2 m6863e = m6858c2.m6863e(AbstractC4219B0.m7373b(c5155q3));
                    boolean z9 = ((EnumC5776s) this.f15545q) == enumC5776s;
                    InterfaceC7738q m6856a = AbstractC3692p.m6856a(C7735n.f31624m, m6858c2, AbstractC1523g.m3266b(8), 0.0f, c5155q3, 6, 4);
                    c5155q3.m8506Y(-1633490746);
                    InterfaceC5042c interfaceC5042c2 = this.f15542n;
                    boolean m8520g2 = c5155q3.m8520g(interfaceC5042c2) | c5155q3.m8516e(enumC5776s.ordinal());
                    Object m8497O2 = c5155q3.m8497O();
                    if (m8520g2 || m8497O2 == C5145l.f20694a) {
                        m8497O2 = new C5766i(interfaceC5042c2, enumC5776s, 0);
                        c5155q3.m8525i0(m8497O2);
                    }
                    c5155q3.m8536q(false);
                    AbstractC4365h0.m7478c(z9, (InterfaceC5040a) m8497O2, AbstractC6929b.m12224b(1192700918, new C5767j(this.f15543o, enumC5776s, i8, 0), c5155q3), m6856a, false, null, null, null, m6863e, null, null, c5155q3, 384, 3824);
                }
                return C0900B.f3255a;
        }
    }

    public C4164l0(List list, EnumC5776s enumC5776s, InterfaceC5042c interfaceC5042c, int i8) {
        this.f15544p = list;
        this.f15545q = enumC5776s;
        this.f15542n = interfaceC5042c;
        this.f15543o = i8;
    }
}
