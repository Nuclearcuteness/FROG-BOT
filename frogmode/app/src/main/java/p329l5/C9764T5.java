package p329l5;

import android.os.SystemClock;
import android.util.LruCache;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.FillElement;
import com.anilili.data.model.StreamItem;
import com.anilili.data.model.SubtitleItem;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0222c;
import p008B.C0230g;
import p008B.C0238k;
import p041E6.C0900B;
import p041E6.C0911j;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1147p;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p117N4.C3172c;
import p129P.AbstractC3487a;
import p137Q0.C3617M;
import p150R4.C3954t1;
import p162T.AbstractC4237E3;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p235b1.C6307i;
import p241b7.AbstractC6437i;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC8276x5;
import p320k5.AbstractC9090K5;
import p320k5.AbstractC9300h2;
import p320k5.C9080J4;
import p320k5.C9089K4;
import p320k5.C9098L4;
import p320k5.C9125O4;
import p320k5.C9132P2;
import p320k5.C9144Q5;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p320k5.C9196W4;
import p320k5.C9243b5;
import p320k5.C9245b7;
import p320k5.C9263d5;
import p320k5.C9295g7;
import p320k5.EnumC9266d8;
import p339m6.InterfaceFutureC10167G;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p408v0.C11428g;

/* renamed from: l5.T5 */
/* loaded from: classes3.dex */
public final class C9764T5 implements InterfaceC5045f {

    /* renamed from: A */
    public final /* synthetic */ int f41306A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5122Z f41307B;

    /* renamed from: C */
    public final /* synthetic */ InterfaceC5122Z f41308C;

    /* renamed from: D */
    public final /* synthetic */ InterfaceC5122Z f41309D;

    /* renamed from: E */
    public final /* synthetic */ C5132e0 f41310E;

    /* renamed from: F */
    public final /* synthetic */ InterfaceC5122Z f41311F;

    /* renamed from: G */
    public final /* synthetic */ InterfaceC5122Z f41312G;

    /* renamed from: H */
    public final /* synthetic */ InterfaceC5122Z f41313H;

    /* renamed from: I */
    public final /* synthetic */ InterfaceC5122Z f41314I;

    /* renamed from: J */
    public final /* synthetic */ C9196W4 f41315J;

    /* renamed from: K */
    public final /* synthetic */ C5130d0 f41316K;

    /* renamed from: L */
    public final /* synthetic */ InterfaceC5122Z f41317L;

    /* renamed from: M */
    public final /* synthetic */ boolean f41318M;

    /* renamed from: N */
    public final /* synthetic */ boolean f41319N;

    /* renamed from: O */
    public final /* synthetic */ List f41320O;

    /* renamed from: P */
    public final /* synthetic */ InterfaceFutureC10167G f41321P;

    /* renamed from: Q */
    public final /* synthetic */ InterfaceC5122Z f41322Q;

    /* renamed from: R */
    public final /* synthetic */ boolean f41323R;

    /* renamed from: S */
    public final /* synthetic */ List f41324S;

    /* renamed from: T */
    public final /* synthetic */ C9180U6 f41325T;

    /* renamed from: U */
    public final /* synthetic */ InterfaceC5122Z f41326U;

    /* renamed from: m */
    public final /* synthetic */ C9080J4 f41327m;

    /* renamed from: n */
    public final /* synthetic */ List f41328n;

    /* renamed from: o */
    public final /* synthetic */ boolean f41329o;

    /* renamed from: p */
    public final /* synthetic */ C0911j f41330p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f41331q;

    /* renamed from: r */
    public final /* synthetic */ C9181U7 f41332r;

    /* renamed from: s */
    public final /* synthetic */ int f41333s;

    /* renamed from: t */
    public final /* synthetic */ Integer f41334t;

    /* renamed from: u */
    public final /* synthetic */ Integer f41335u;

    /* renamed from: v */
    public final /* synthetic */ C9132P2 f41336v;

    /* renamed from: w */
    public final /* synthetic */ String f41337w;

    /* renamed from: x */
    public final /* synthetic */ float f41338x;

    /* renamed from: y */
    public final /* synthetic */ String f41339y;

    /* renamed from: z */
    public final /* synthetic */ String f41340z;

    public C9764T5(C9080J4 c9080j4, List list, boolean z8, C0911j c0911j, InterfaceC5122Z interfaceC5122Z, C9181U7 c9181u7, int i8, Integer num, Integer num2, C9132P2 c9132p2, String str, float f8, String str2, String str3, int i9, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, C5132e0 c5132e0, InterfaceC5122Z interfaceC5122Z5, InterfaceC5122Z interfaceC5122Z6, InterfaceC5122Z interfaceC5122Z7, InterfaceC5122Z interfaceC5122Z8, C9196W4 c9196w4, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z9, boolean z9, boolean z10, List list2, InterfaceFutureC10167G interfaceFutureC10167G, InterfaceC5122Z interfaceC5122Z10, boolean z11, List list3, C9180U6 c9180u6, InterfaceC5122Z interfaceC5122Z11) {
        this.f41327m = c9080j4;
        this.f41328n = list;
        this.f41329o = z8;
        this.f41330p = c0911j;
        this.f41331q = interfaceC5122Z;
        this.f41332r = c9181u7;
        this.f41333s = i8;
        this.f41334t = num;
        this.f41335u = num2;
        this.f41336v = c9132p2;
        this.f41337w = str;
        this.f41338x = f8;
        this.f41339y = str2;
        this.f41340z = str3;
        this.f41306A = i9;
        this.f41307B = interfaceC5122Z2;
        this.f41308C = interfaceC5122Z3;
        this.f41309D = interfaceC5122Z4;
        this.f41310E = c5132e0;
        this.f41311F = interfaceC5122Z5;
        this.f41312G = interfaceC5122Z6;
        this.f41313H = interfaceC5122Z7;
        this.f41314I = interfaceC5122Z8;
        this.f41315J = c9196w4;
        this.f41316K = c5130d0;
        this.f41317L = interfaceC5122Z9;
        this.f41318M = z9;
        this.f41319N = z10;
        this.f41320O = list2;
        this.f41321P = interfaceFutureC10167G;
        this.f41322Q = interfaceC5122Z10;
        this.f41323R = z11;
        this.f41324S = list3;
        this.f41325T = c9180u6;
        this.f41326U = interfaceC5122Z11;
    }

    /* renamed from: f */
    public static final void m15936f(C9144Q5 c9144q5, C9181U7 c9181u7, C9132P2 c9132p2, int i8, C0911j c0911j, C9196W4 c9196w4, C9080J4 c9080j4, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C5132e0 c5132e0, InterfaceC5122Z interfaceC5122Z3, long j8, long j9) {
        if (j8 > 0 || (((C9144Q5) interfaceC5122Z.getValue()) == c9144q5 && AbstractC6437i.m11035k(interfaceC5122Z2))) {
            if (j9 > 0) {
                c5132e0.m8392g(j8 >= 0 ? j8 : 0L);
            }
            if (j9 > 30000) {
                c9181u7.f38641c.m15212k(c9132p2, i8, AbstractC3487a.m6300D(j8 / j9, 0.0f, 1.0f), AbstractC5444k.m9023c((C0911j) interfaceC5122Z3.getValue(), c0911j));
            }
            if (((C9144Q5) interfaceC5122Z.getValue()) == c9144q5 && AbstractC6437i.m11035k(interfaceC5122Z2) && j8 >= 1000) {
                c9196w4.getClass();
                AbstractC5444k.m9028h(c9080j4, "query");
                C9245b7 m15219a = c9080j4.m15219a(c9196w4.f38754a);
                String str = c9144q5.f38432a.f39042a;
                List list = c9080j4.f38084c;
                if ((list instanceof Collection) && list.isEmpty()) {
                    return;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (AbstractC5444k.m9023c(((C9263d5) it.next()).f39042a, str)) {
                        LruCache lruCache = c9196w4.f38759f;
                        if (AbstractC5444k.m9023c(lruCache.get(m15219a), str)) {
                            return;
                        }
                        lruCache.put(m15219a, str);
                        AbstractC7635F.m13243x(c9196w4.f38755b, null, null, new C9125O4(c9196w4, m15219a, str, null), 3);
                        return;
                    }
                }
            }
        }
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C1386i c1386i;
        C1386i c1386i2;
        C5112U c5112u;
        C1386i c1386i3;
        C5155q c5155q;
        boolean z8;
        final C0911j c0911j;
        InterfaceC5122Z interfaceC5122Z;
        final C5130d0 c5130d0;
        C0911j c0911j2;
        C9080J4 c9080j4;
        boolean z9;
        int i8;
        C9181U7 c9181u7;
        InterfaceC5122Z interfaceC5122Z2;
        InterfaceC5042c interfaceC5042c;
        boolean z10;
        InterfaceC5040a interfaceC5040a;
        InterfaceC5040a interfaceC5040a2;
        boolean z11;
        C9144Q5 c9144q5;
        InterfaceC5122Z interfaceC5122Z3;
        InterfaceC5122Z interfaceC5122Z4;
        String str;
        String str2;
        long j8;
        long j9;
        List list;
        C9181U7 c9181u72;
        C9132P2 c9132p2;
        int i9;
        C0911j c0911j3;
        InterfaceC5122Z interfaceC5122Z5;
        FillElement fillElement;
        InterfaceC5040a interfaceC5040a3;
        C0911j c0911j4;
        InterfaceC5122Z interfaceC5122Z6;
        int i10;
        C9144Q5 c9144q52;
        C9196W4 c9196w4;
        C9080J4 c9080j42;
        C9181U7 c9181u73;
        InterfaceC5122Z interfaceC5122Z7;
        InterfaceC5122Z interfaceC5122Z8;
        C5132e0 c5132e0;
        InterfaceC5122Z interfaceC5122Z9;
        InterfaceC5122Z interfaceC5122Z10;
        InterfaceC5122Z interfaceC5122Z11;
        C5130d0 c5130d02;
        C9144Q5 c9144q53;
        C9181U7 c9181u74;
        int i11;
        C0911j c0911j5;
        C9196W4 c9196w42;
        int i12;
        InterfaceC7738q interfaceC7738q = (InterfaceC7738q) obj;
        C5155q c5155q2 = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h(interfaceC7738q, "frame");
        if ((intValue & 6) == 0) {
            intValue |= c5155q2.m8520g(interfaceC7738q) ? 4 : 2;
        }
        if ((intValue & 19) == 18 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(interfaceC7738q, C10548x.f44714b, AbstractC10513V.f44630a);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i13 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10176b);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            C1386i c1386i4 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m587e);
            C1386i c1386i5 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i5, c5155q2, m8533n);
            C1386i c1386i6 = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i13))) {
                AbstractC10303E.m16437A(i13, c5155q2, i13, c1386i6);
            }
            C1386i c1386i7 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i7, c5155q2, m13360c);
            final InterfaceC5122Z interfaceC5122Z12 = this.f41308C;
            C9144Q5 c9144q54 = (C9144Q5) interfaceC5122Z12.getValue();
            C5112U c5112u2 = C5145l.f20694a;
            final InterfaceC5122Z interfaceC5122Z13 = this.f41311F;
            final InterfaceC5122Z interfaceC5122Z14 = this.f41312G;
            InterfaceC5122Z interfaceC5122Z15 = this.f41317L;
            boolean z12 = this.f41329o;
            final C9181U7 c9181u75 = this.f41332r;
            final InterfaceC5122Z interfaceC5122Z16 = this.f41309D;
            InterfaceC5122Z interfaceC5122Z17 = this.f41313H;
            InterfaceC5122Z interfaceC5122Z18 = this.f41314I;
            C5130d0 c5130d03 = this.f41316K;
            if (c9144q54 != null) {
                c5155q2.m8506Y(-244999535);
                C9263d5 c9263d5 = c9144q54.f38432a;
                String str3 = c9263d5.f39042a;
                C9080J4 c9080j43 = this.f41327m;
                c5155q2.m8504W(-146449759, c5155q2.m8489G(c5155q2.m8489G(c9080j43, str3), c9144q54.m15279c().getUrl()));
                final List list2 = this.f41328n;
                Iterator it = list2.iterator();
                int i14 = 0;
                while (true) {
                    boolean hasNext = it.hasNext();
                    Iterator it2 = it;
                    c0911j = this.f41330p;
                    if (!hasNext) {
                        interfaceC5122Z = interfaceC5122Z15;
                        c5130d0 = c5130d03;
                        i14 = -1;
                        break;
                    }
                    interfaceC5122Z = interfaceC5122Z15;
                    c5130d0 = c5130d03;
                    if (((C9243b5) it2.next()).f38964a == ((Number) c0911j.f3269n).intValue()) {
                        break;
                    }
                    i14++;
                    it = it2;
                    c5130d03 = c5130d0;
                    interfaceC5122Z15 = interfaceC5122Z;
                }
                int i15 = i14 < 0 ? 0 : i14;
                c5155q2.m8506Y(-146419690);
                final InterfaceC5122Z interfaceC5122Z19 = this.f41331q;
                final int i16 = this.f41333s;
                if (z12) {
                    c9080j4 = c9080j43;
                    c5155q2.m8506Y(-1224400529);
                    boolean m8524i = c5155q2.m8524i(list2) | c5155q2.m8520g(c0911j) | c5155q2.m8520g(interfaceC5122Z19) | c5155q2.m8520g(c9181u75) | c5155q2.m8516e(i16);
                    Object m8497O = c5155q2.m8497O();
                    if (m8524i || m8497O == c5112u2) {
                        m8497O = new InterfaceC5042c() { // from class: l5.L5
                            @Override // p186V6.InterfaceC5042c
                            /* renamed from: c */
                            public final Object mo350c(Object obj4) {
                                C9243b5 c9243b5 = (C9243b5) AbstractC1147p.m2302N0(((Integer) obj4).intValue(), list2);
                                if (c9243b5 != null) {
                                    AbstractC6437i.m11046v(c0911j, c9181u75, i16, interfaceC5122Z19, c9243b5.f38964a);
                                }
                                return C0900B.f3255a;
                            }
                        };
                        c0911j2 = c0911j;
                        c9181u7 = c9181u75;
                        i8 = i16;
                        interfaceC5122Z2 = interfaceC5122Z19;
                        c5155q2.m8525i0(m8497O);
                    } else {
                        c0911j2 = c0911j;
                        i8 = i16;
                        c9181u7 = c9181u75;
                        interfaceC5122Z2 = interfaceC5122Z19;
                    }
                    z9 = false;
                    c5155q2.m8536q(false);
                    interfaceC5042c = (InterfaceC5042c) m8497O;
                } else {
                    c0911j2 = c0911j;
                    c9080j4 = c9080j43;
                    z9 = false;
                    i8 = i16;
                    c9181u7 = c9181u75;
                    interfaceC5122Z2 = interfaceC5122Z19;
                    interfaceC5042c = null;
                }
                c5155q2.m8536q(z9);
                c5155q2.m8506Y(-146412288);
                Integer num = this.f41334t;
                if (num == null) {
                    z10 = false;
                    interfaceC5040a = null;
                } else {
                    final int intValue2 = num.intValue();
                    c5155q2.m8506Y(-1224400529);
                    boolean m8520g = c5155q2.m8520g(c0911j2) | c5155q2.m8520g(interfaceC5122Z2) | c5155q2.m8520g(c9181u7) | c5155q2.m8516e(i8) | c5155q2.m8516e(intValue2);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8520g || m8497O2 == c5112u2) {
                        final int i17 = 0;
                        final C9181U7 c9181u76 = c9181u7;
                        final C0911j c0911j6 = c0911j2;
                        final InterfaceC5122Z interfaceC5122Z20 = interfaceC5122Z2;
                        final int i18 = i8;
                        m8497O2 = new InterfaceC5040a() { // from class: l5.O5
                            @Override // p186V6.InterfaceC5040a
                            /* renamed from: a */
                            public final Object mo15a() {
                                switch (i17) {
                                    case 0:
                                        AbstractC6437i.m11046v(c0911j6, c9181u76, i18, interfaceC5122Z20, intValue2);
                                        break;
                                    default:
                                        AbstractC6437i.m11046v(c0911j6, c9181u76, i18, interfaceC5122Z20, intValue2);
                                        break;
                                }
                                return C0900B.f3255a;
                            }
                        };
                        c5155q2.m8525i0(m8497O2);
                    }
                    z10 = false;
                    c5155q2.m8536q(false);
                    interfaceC5040a = (InterfaceC5040a) m8497O2;
                }
                c5155q2.m8536q(z10);
                c5155q2.m8506Y(-146408800);
                Integer num2 = this.f41335u;
                if (num2 == null) {
                    interfaceC5040a2 = null;
                    z11 = false;
                } else {
                    final int intValue3 = num2.intValue();
                    c5155q2.m8506Y(-1224400529);
                    boolean m8520g2 = c5155q2.m8520g(c0911j2) | c5155q2.m8520g(interfaceC5122Z2) | c5155q2.m8520g(c9181u7) | c5155q2.m8516e(i8) | c5155q2.m8516e(intValue3);
                    Object m8497O3 = c5155q2.m8497O();
                    if (m8520g2 || m8497O3 == c5112u2) {
                        final int i19 = 1;
                        final C9181U7 c9181u77 = c9181u7;
                        final C0911j c0911j7 = c0911j2;
                        final InterfaceC5122Z interfaceC5122Z21 = interfaceC5122Z2;
                        final int i20 = i8;
                        m8497O3 = new InterfaceC5040a() { // from class: l5.O5
                            @Override // p186V6.InterfaceC5040a
                            /* renamed from: a */
                            public final Object mo15a() {
                                switch (i19) {
                                    case 0:
                                        AbstractC6437i.m11046v(c0911j7, c9181u77, i20, interfaceC5122Z21, intValue3);
                                        break;
                                    default:
                                        AbstractC6437i.m11046v(c0911j7, c9181u77, i20, interfaceC5122Z21, intValue3);
                                        break;
                                }
                                return C0900B.f3255a;
                            }
                        };
                        c5155q2.m8525i0(m8497O3);
                    }
                    interfaceC5040a2 = (InterfaceC5040a) m8497O3;
                    z11 = false;
                    c5155q2.m8536q(false);
                }
                c5155q2.m8536q(z11);
                StreamItem m15279c = c9144q54.m15279c();
                final C9132P2 c9132p22 = this.f41336v;
                InterfaceC5122Z interfaceC5122Z22 = this.f41322Q;
                List list3 = (List) interfaceC5122Z22.getValue();
                final int i21 = i8;
                c5155q2.m8506Y(-1633490746);
                List list4 = c9144q54.f38434c;
                boolean m8520g3 = c5155q2.m8520g(list4) | c5155q2.m8520g(list3);
                Object m8497O4 = c5155q2.m8497O();
                if (m8520g3 || m8497O4 == c5112u2) {
                    ArrayList m2317c1 = AbstractC1147p.m2317c1(list4, (List) interfaceC5122Z22.getValue());
                    HashSet hashSet = new HashSet();
                    c9144q5 = c9144q54;
                    ArrayList arrayList = new ArrayList();
                    interfaceC5122Z3 = interfaceC5122Z18;
                    int size = m2317c1.size();
                    interfaceC5122Z4 = interfaceC5122Z17;
                    int i22 = 0;
                    while (i22 < size) {
                        int i23 = size;
                        Object obj4 = m2317c1.get(i22);
                        int i24 = i22 + 1;
                        if (hashSet.add(((SubtitleItem) obj4).getUrl())) {
                            arrayList.add(obj4);
                        }
                        size = i23;
                        i22 = i24;
                    }
                    c5155q2.m8525i0(arrayList);
                    m8497O4 = arrayList;
                } else {
                    interfaceC5122Z3 = interfaceC5122Z18;
                    interfaceC5122Z4 = interfaceC5122Z17;
                    c9144q5 = c9144q54;
                }
                List list5 = (List) m8497O4;
                c5155q2.m8536q(false);
                String str4 = c9132p22.f38362m;
                if (AbstractC7049p.m12354c1(str4)) {
                    str4 = c9132p22.f38361l;
                }
                String str5 = z12 ? "tv" : "movie";
                String str6 = z12 ? this.f41337w : "Movie";
                FillElement fillElement2 = AbstractC6079e.f24408c;
                String str7 = str4;
                final C5132e0 c5132e02 = this.f41310E;
                if (c5132e02.m8391f() >= 0) {
                    str = str5;
                    str2 = str6;
                    j9 = c5132e02.m8391f();
                } else {
                    Long clipDurationMs = c9144q5.m15279c().getClipDurationMs();
                    if (clipDurationMs != null) {
                        j8 = clipDurationMs.longValue();
                        str = str5;
                        str2 = str6;
                    } else {
                        str = str5;
                        str2 = str6;
                        j8 = 60000 * c9132p22.f38358i;
                    }
                    j9 = (long) (this.f41338x * (j8 < 0 ? 0L : j8));
                }
                boolean booleanValue = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                long j10 = j9;
                c5155q2.m8506Y(-1224400529);
                boolean m8520g4 = c5155q2.m8520g(c9181u7) | c5155q2.m8520g(c9132p22);
                final int i25 = this.f41306A;
                boolean m8516e = m8520g4 | c5155q2.m8516e(i25);
                final C9181U7 c9181u78 = c9181u7;
                final InterfaceC5122Z interfaceC5122Z23 = this.f41307B;
                boolean m8520g5 = m8516e | c5155q2.m8520g(interfaceC5122Z23) | c5155q2.m8520g(c0911j2);
                Object m8497O5 = c5155q2.m8497O();
                if (m8520g5 || m8497O5 == c5112u2) {
                    final C0911j c0911j8 = c0911j2;
                    list = list5;
                    m8497O5 = new InterfaceC5040a() { // from class: l5.P5
                        @Override // p186V6.InterfaceC5040a
                        /* renamed from: a */
                        public final Object mo15a() {
                            C9181U7.this.f38641c.m15212k(c9132p22, i25, 1.0f, AbstractC5444k.m9023c((C0911j) interfaceC5122Z23.getValue(), c0911j8));
                            return C0900B.f3255a;
                        }
                    };
                    c9181u72 = c9181u78;
                    c9132p2 = c9132p22;
                    i9 = i25;
                    c0911j3 = c0911j8;
                    interfaceC5122Z5 = interfaceC5122Z23;
                    c5155q2.m8525i0(m8497O5);
                } else {
                    i9 = i25;
                    c9132p2 = c9132p22;
                    c0911j3 = c0911j2;
                    list = list5;
                    c9181u72 = c9181u78;
                    interfaceC5122Z5 = interfaceC5122Z23;
                }
                InterfaceC5040a interfaceC5040a4 = (InterfaceC5040a) m8497O5;
                c5155q2.m8536q(false);
                c5155q2.m8506Y(5004770);
                boolean m8520g6 = c5155q2.m8520g(interfaceC5040a2);
                Object m8497O6 = c5155q2.m8497O();
                if (m8520g6 || m8497O6 == c5112u2) {
                    fillElement = fillElement2;
                    m8497O6 = new C3954t1(17, interfaceC5040a2);
                    c5155q2.m8525i0(m8497O6);
                } else {
                    fillElement = fillElement2;
                }
                InterfaceC5040a interfaceC5040a5 = (InterfaceC5040a) m8497O6;
                final InterfaceC5122Z interfaceC5122Z24 = interfaceC5122Z4;
                boolean m16445I = AbstractC10303E.m16445I(c5155q2, false, -1224400529, interfaceC5122Z12) | c5155q2.m8520g(interfaceC5122Z16) | c5155q2.m8520g(c5132e02) | c5155q2.m8520g(interfaceC5122Z13) | c5155q2.m8520g(interfaceC5122Z14) | c5155q2.m8520g(interfaceC5122Z24) | c5155q2.m8520g(interfaceC5122Z3);
                final C9196W4 c9196w43 = this.f41315J;
                boolean m8524i2 = m16445I | c5155q2.m8524i(c9196w43) | c5155q2.m8524i(c9080j4) | c5155q2.m8520g(c9181u72) | c5155q2.m8520g(c5130d0) | c5155q2.m8524i(c9144q5);
                Object m8497O7 = c5155q2.m8497O();
                if (m8524i2 || m8497O7 == c5112u2) {
                    final C9144Q5 c9144q55 = c9144q5;
                    final C9181U7 c9181u79 = c9181u72;
                    final InterfaceC5122Z interfaceC5122Z25 = interfaceC5122Z3;
                    final C9080J4 c9080j44 = c9080j4;
                    interfaceC5040a3 = interfaceC5040a5;
                    c0911j4 = c0911j3;
                    interfaceC5122Z6 = interfaceC5122Z5;
                    i10 = i9;
                    m8497O7 = new InterfaceC5045f() { // from class: l5.Q5
                        @Override // p186V6.InterfaceC5045f
                        /* renamed from: e */
                        public final Object mo360e(Object obj5, Object obj6, Object obj7) {
                            C3172c c3172c = (C3172c) obj5;
                            String str8 = (String) obj6;
                            long longValue = ((Long) obj7).longValue();
                            AbstractC5444k.m9028h(c3172c, "failure");
                            AbstractC5444k.m9028h(str8, "url");
                            String m5556e = c3172c.m5556e(null);
                            EnumC9266d8 m15451b = AbstractC9300h2.m15451b(new IOException(m5556e));
                            AbstractC6437i.m11039o(c9196w43, c9080j44, c9181u79, interfaceC5122Z12, interfaceC5122Z16, c5132e02, interfaceC5122Z13, interfaceC5122Z14, interfaceC5122Z24, interfaceC5122Z25, c5130d0, C9144Q5.this, str8, longValue, m5556e, m15451b);
                            return C0900B.f3255a;
                        }
                    };
                    c9144q52 = c9144q55;
                    c9196w4 = c9196w43;
                    c9080j42 = c9080j44;
                    c9181u73 = c9181u79;
                    interfaceC5122Z7 = interfaceC5122Z12;
                    interfaceC5122Z8 = interfaceC5122Z16;
                    c5132e0 = c5132e02;
                    interfaceC5122Z9 = interfaceC5122Z13;
                    interfaceC5122Z10 = interfaceC5122Z14;
                    interfaceC5122Z11 = interfaceC5122Z25;
                    c5130d02 = c5130d0;
                    c5155q2.m8525i0(m8497O7);
                } else {
                    interfaceC5122Z8 = interfaceC5122Z16;
                    interfaceC5122Z9 = interfaceC5122Z13;
                    c9181u73 = c9181u72;
                    interfaceC5122Z10 = interfaceC5122Z14;
                    interfaceC5122Z7 = interfaceC5122Z12;
                    c0911j4 = c0911j3;
                    interfaceC5122Z6 = interfaceC5122Z5;
                    i10 = i9;
                    c9196w4 = c9196w43;
                    c5132e0 = c5132e02;
                    c9080j42 = c9080j4;
                    c5130d02 = c5130d0;
                    c9144q52 = c9144q5;
                    interfaceC5040a3 = interfaceC5040a5;
                    interfaceC5122Z11 = interfaceC5122Z3;
                }
                InterfaceC5045f interfaceC5045f = (InterfaceC5045f) m8497O7;
                final C9132P2 c9132p23 = c9132p2;
                boolean m16445I2 = AbstractC10303E.m16445I(c5155q2, false, -1224400529, interfaceC5122Z7) | c5155q2.m8520g(interfaceC5122Z8) | c5155q2.m8520g(c5132e0) | c5155q2.m8520g(interfaceC5122Z9) | c5155q2.m8520g(interfaceC5122Z10) | c5155q2.m8520g(interfaceC5122Z24) | c5155q2.m8520g(interfaceC5122Z11) | c5155q2.m8524i(c9196w4) | c5155q2.m8524i(c9080j42) | c5155q2.m8520g(c9181u73) | c5155q2.m8520g(c5130d02) | c5155q2.m8524i(c9144q52);
                Object m8497O8 = c5155q2.m8497O();
                if (m16445I2 || m8497O8 == c5112u2) {
                    final C5130d0 c5130d04 = c5130d02;
                    final InterfaceC5122Z interfaceC5122Z26 = interfaceC5122Z7;
                    final C9144Q5 c9144q56 = c9144q52;
                    final InterfaceC5122Z interfaceC5122Z27 = interfaceC5122Z11;
                    final InterfaceC5122Z interfaceC5122Z28 = interfaceC5122Z9;
                    final InterfaceC5122Z interfaceC5122Z29 = interfaceC5122Z10;
                    final C9080J4 c9080j45 = c9080j42;
                    final C9181U7 c9181u710 = c9181u73;
                    final InterfaceC5122Z interfaceC5122Z30 = interfaceC5122Z8;
                    final C5132e0 c5132e03 = c5132e0;
                    final C9196W4 c9196w44 = c9196w4;
                    m8497O8 = new InterfaceC5044e() { // from class: l5.R5
                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj5, Object obj6) {
                            String str8 = (String) obj5;
                            long longValue = ((Long) obj6).longValue();
                            AbstractC5444k.m9028h(str8, "url");
                            AbstractC6437i.m11039o(c9196w44, c9080j45, c9181u710, interfaceC5122Z26, interfaceC5122Z30, c5132e03, interfaceC5122Z28, interfaceC5122Z29, interfaceC5122Z24, interfaceC5122Z27, c5130d04, C9144Q5.this, str8, longValue, "Playback stalled", EnumC9266d8.f39059t);
                            return C0900B.f3255a;
                        }
                    };
                    c9144q53 = c9144q56;
                    c9181u74 = c9181u710;
                    c5155q2.m8525i0(m8497O8);
                } else {
                    c9144q53 = c9144q52;
                    c9181u74 = c9181u73;
                }
                InterfaceC5044e interfaceC5044e = (InterfaceC5044e) m8497O8;
                InterfaceC5122Z interfaceC5122Z31 = interfaceC5122Z;
                boolean m16445I3 = AbstractC10303E.m16445I(c5155q2, false, 5004770, interfaceC5122Z31);
                Object m8497O9 = c5155q2.m8497O();
                if (m16445I3 || m8497O9 == c5112u2) {
                    m8497O9 = new C9718O3(14, interfaceC5122Z31);
                    c5155q2.m8525i0(m8497O9);
                }
                InterfaceC5040a interfaceC5040a6 = (InterfaceC5040a) m8497O9;
                final int i26 = i10;
                final InterfaceC5122Z interfaceC5122Z32 = interfaceC5122Z6;
                final C0911j c0911j9 = c0911j4;
                boolean m8524i3 = c5155q2.m8524i(c9144q53) | AbstractC10303E.m16445I(c5155q2, false, -1224400529, interfaceC5122Z7) | c5155q2.m8520g(interfaceC5122Z8) | c5155q2.m8520g(c5132e0) | c5155q2.m8520g(c9181u74) | c5155q2.m8520g(c9132p23) | c5155q2.m8516e(i26) | c5155q2.m8520g(interfaceC5122Z32) | c5155q2.m8520g(c0911j9) | c5155q2.m8524i(c9196w4) | c5155q2.m8524i(c9080j42);
                Object m8497O10 = c5155q2.m8497O();
                if (m8524i3 || m8497O10 == c5112u2) {
                    final int i27 = 1;
                    final C9144Q5 c9144q57 = c9144q53;
                    final InterfaceC5122Z interfaceC5122Z33 = interfaceC5122Z7;
                    final C9080J4 c9080j46 = c9080j42;
                    final InterfaceC5122Z interfaceC5122Z34 = interfaceC5122Z8;
                    final C5132e0 c5132e04 = c5132e0;
                    final C9196W4 c9196w45 = c9196w4;
                    final C9181U7 c9181u711 = c9181u74;
                    m8497O10 = new InterfaceC5045f() { // from class: l5.M5
                        @Override // p186V6.InterfaceC5045f
                        /* renamed from: e */
                        public final Object mo360e(Object obj5, Object obj6, Object obj7) {
                            switch (i27) {
                                case 0:
                                    long longValue = ((Long) obj6).longValue();
                                    long longValue2 = ((Long) obj7).longValue();
                                    AbstractC5444k.m9028h((String) obj5, "<unused var>");
                                    C9764T5.m15936f(c9144q57, c9181u711, c9132p23, i26, c0911j9, c9196w45, c9080j46, interfaceC5122Z33, interfaceC5122Z34, c5132e04, interfaceC5122Z32, longValue, longValue2);
                                    break;
                                default:
                                    long longValue3 = ((Long) obj6).longValue();
                                    long longValue4 = ((Long) obj7).longValue();
                                    AbstractC5444k.m9028h((String) obj5, "<unused var>");
                                    C9764T5.m15936f(c9144q57, c9181u711, c9132p23, i26, c0911j9, c9196w45, c9080j46, interfaceC5122Z33, interfaceC5122Z34, c5132e04, interfaceC5122Z32, longValue3, longValue4);
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    i11 = i26;
                    c0911j5 = c0911j9;
                    c9196w42 = c9196w45;
                    c5155q2.m8525i0(m8497O10);
                } else {
                    c9196w42 = c9196w4;
                    i11 = i26;
                    c0911j5 = c0911j9;
                }
                InterfaceC5045f interfaceC5045f2 = (InterfaceC5045f) m8497O10;
                boolean m16445I4 = AbstractC10303E.m16445I(c5155q2, false, -1224400529, interfaceC5122Z7) | c5155q2.m8524i(c9144q53) | c5155q2.m8520g(interfaceC5122Z8) | c5155q2.m8520g(c5132e0) | c5155q2.m8520g(c9181u74) | c5155q2.m8520g(c9132p23) | c5155q2.m8516e(i11) | c5155q2.m8520g(interfaceC5122Z32) | c5155q2.m8520g(c0911j5) | c5155q2.m8524i(c9196w42) | c5155q2.m8524i(c9080j42);
                Object m8497O11 = c5155q2.m8497O();
                if (m16445I4 || m8497O11 == c5112u2) {
                    final int i28 = 0;
                    final C9144Q5 c9144q58 = c9144q53;
                    final InterfaceC5122Z interfaceC5122Z35 = interfaceC5122Z7;
                    final C9196W4 c9196w46 = c9196w42;
                    final C9181U7 c9181u712 = c9181u74;
                    final C0911j c0911j10 = c0911j5;
                    final C9080J4 c9080j47 = c9080j42;
                    final InterfaceC5122Z interfaceC5122Z36 = interfaceC5122Z8;
                    final C5132e0 c5132e05 = c5132e0;
                    final int i29 = i11;
                    m8497O11 = new InterfaceC5045f() { // from class: l5.M5
                        @Override // p186V6.InterfaceC5045f
                        /* renamed from: e */
                        public final Object mo360e(Object obj5, Object obj6, Object obj7) {
                            switch (i28) {
                                case 0:
                                    long longValue = ((Long) obj6).longValue();
                                    long longValue2 = ((Long) obj7).longValue();
                                    AbstractC5444k.m9028h((String) obj5, "<unused var>");
                                    C9764T5.m15936f(c9144q58, c9181u712, c9132p23, i29, c0911j10, c9196w46, c9080j47, interfaceC5122Z35, interfaceC5122Z36, c5132e05, interfaceC5122Z32, longValue, longValue2);
                                    break;
                                default:
                                    long longValue3 = ((Long) obj6).longValue();
                                    long longValue4 = ((Long) obj7).longValue();
                                    AbstractC5444k.m9028h((String) obj5, "<unused var>");
                                    C9764T5.m15936f(c9144q58, c9181u712, c9132p23, i29, c0911j10, c9196w46, c9080j47, interfaceC5122Z35, interfaceC5122Z36, c5132e05, interfaceC5122Z32, longValue3, longValue4);
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    c5155q2.m8525i0(m8497O11);
                }
                InterfaceC5045f interfaceC5045f3 = (InterfaceC5045f) m8497O11;
                boolean m8520g7 = c5155q2.m8520g(interfaceC5122Z8) | AbstractC10303E.m16445I(c5155q2, false, -1224400529, interfaceC5122Z7) | c5155q2.m8520g(interfaceC5122Z24) | c5155q2.m8524i(c9196w42) | c5155q2.m8524i(c9080j42) | c5155q2.m8520g(c9181u74) | c5155q2.m8516e(i21) | c5155q2.m8516e(i11) | c5155q2.m8520g(c9132p23) | c5155q2.m8524i(c9144q53);
                Object m8497O12 = c5155q2.m8497O();
                if (m8520g7 || m8497O12 == c5112u2) {
                    final C9144Q5 c9144q59 = c9144q53;
                    final InterfaceC5122Z interfaceC5122Z37 = interfaceC5122Z7;
                    final C9196W4 c9196w47 = c9196w42;
                    final C9181U7 c9181u713 = c9181u74;
                    final C9080J4 c9080j48 = c9080j42;
                    final InterfaceC5122Z interfaceC5122Z38 = interfaceC5122Z8;
                    final int i30 = i11;
                    m8497O12 = new InterfaceC5042c() { // from class: l5.N5
                        @Override // p186V6.InterfaceC5042c
                        /* renamed from: c */
                        public final Object mo350c(Object obj5) {
                            if (((Boolean) obj5).booleanValue()) {
                                C9144Q5 c9144q510 = (C9144Q5) interfaceC5122Z37.getValue();
                                C9144Q5 c9144q511 = C9144Q5.this;
                                if (c9144q510 == c9144q511) {
                                    InterfaceC5122Z interfaceC5122Z39 = interfaceC5122Z38;
                                    if (!AbstractC6437i.m11035k(interfaceC5122Z39)) {
                                        interfaceC5122Z39.setValue(Boolean.TRUE);
                                        interfaceC5122Z24.setValue(Boolean.FALSE);
                                        C9196W4 c9196w48 = c9196w47;
                                        c9196w48.getClass();
                                        C9080J4 c9080j49 = c9080j48;
                                        AbstractC5444k.m9028h(c9080j49, "query");
                                        c9196w48.f38758e.put(c9080j49, new C9098L4(c9144q511, SystemClock.elapsedRealtime()));
                                        C9181U7 c9181u714 = c9181u713;
                                        C9295g7 c9295g7 = (C9295g7) c9181u714.f38641c.f37998f.get(Integer.valueOf(i21));
                                        int i31 = i30;
                                        if (c9295g7 == null || c9295g7.f39192a != i31) {
                                            c9181u714.f38641c.m15212k(c9132p23, i31, 0.0f, false);
                                        }
                                    }
                                }
                            }
                            return C0900B.f3255a;
                        }
                    };
                    i12 = i21;
                    c5155q2.m8525i0(m8497O12);
                } else {
                    i12 = i21;
                }
                c5155q2.m8536q(false);
                AbstractC8276x5.m13819a(m15279c, false, c9132p23.f38370u, null, c9144q53.f38433b, list, null, null, null, null, c9132p23.f38352c, this.f41339y, this.f41340z, str7, i12, c9263d5.f39042a, str, false, str2, false, interfaceC5040a4, interfaceC5040a3, null, interfaceC5045f, interfaceC5044e, fillElement, interfaceC5040a6, j10, interfaceC5045f2, null, interfaceC5045f3, null, (InterfaceC5042c) m8497O12, interfaceC5040a, this.f41318M, null, this.f41319N, true, booleanValue, 0L, null, this.f41320O, i15, null, interfaceC5042c, null, true, false, false, null, false, null, null, null, null, this.f41321P, c5155q2, StreamItem.$stable | 1572864, 0, 196608, 12582912, 1572864, 0, 541721482, 16732945);
                c5155q = c5155q2;
                c5155q.m8536q(false);
                c5155q.m8536q(false);
                z8 = true;
            } else {
                c5155q2.m8506Y(-240456051);
                c5155q2.m8506Y(-146304732);
                if (((Boolean) interfaceC5122Z15.getValue()).booleanValue()) {
                    C11428g m9601u = AbstractC5779a.m9601u();
                    c5155q2.m8506Y(-1633490746);
                    boolean m8520g8 = c5155q2.m8520g(interfaceC5122Z15) | c5155q2.m8520g(c9181u75);
                    Object m8497O13 = c5155q2.m8497O();
                    if (m8520g8 || m8497O13 == c5112u2) {
                        m8497O13 = new C9918k2(c9181u75, interfaceC5122Z15, 3);
                        c5155q2.m8525i0(m8497O13);
                    }
                    c5155q2.m8536q(false);
                    c1386i = c1386i6;
                    c5112u = c5112u2;
                    c1386i3 = c1386i5;
                    c1386i2 = c1386i7;
                    AbstractC9778V1.m15954p(m9601u, "Back", (InterfaceC5040a) ((AbstractC5442i) m8497O13), null, 0L, c5155q2, 48, 24);
                } else {
                    c1386i = c1386i6;
                    c1386i2 = c1386i7;
                    c5112u = c5112u2;
                    c1386i3 = c1386i5;
                }
                c5155q2.m8536q(false);
                InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC6079e.f24408c, 16);
                C0222c c0222c = AbstractC0240l.f806a;
                C0181A m591a = AbstractC0266y.m591a(new C0230g(8, false, new C0238k(2)), C7723b.f31612z, c5155q2, 54);
                int i31 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10197h);
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8532m(c1388j);
                } else {
                    c5155q2.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q2, m591a);
                AbstractC5157r.m8579d0(c1386i3, c5155q2, m8533n2);
                if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i31))) {
                    AbstractC10303E.m16437A(i31, c5155q2, i31, c1386i);
                }
                AbstractC5157r.m8579d0(c1386i2, c5155q2, m13360c2);
                boolean z13 = this.f41323R;
                List list6 = this.f41324S;
                String str8 = z13 ? "Starting playback…" : list6.isEmpty() ? "No sources enabled" : (((Boolean) interfaceC5122Z18.getValue()).booleanValue() || ((C9089K4) interfaceC5122Z14.getValue()).f38142b.values().contains(EnumC9266d8.f39052m)) ? "English audio unavailable" : z12 ? "Episode unavailable" : "Movie unavailable";
                C3617M c3617m = AbstractC9820Z7.f41705d;
                C9180U6 c9180u6 = this.f41325T;
                AbstractC4237E3.m7395b(str8, null, c9180u6.f38630k, 0L, null, null, 0L, new C6307i(3), 0L, 0, false, 0, 0, null, c3617m, c5155q2, 0, 1572864, 65018);
                c5155q = c5155q2;
                c5155q.m8506Y(-556317065);
                if (!z13) {
                    if (!((Boolean) interfaceC5122Z17.getValue()).booleanValue()) {
                        Collection values = ((C9089K4) interfaceC5122Z14.getValue()).f38142b.values();
                        if (!(values instanceof Collection) || !values.isEmpty()) {
                            Iterator it3 = values.iterator();
                            while (it3.hasNext()) {
                                if (AbstractC9090K5.f38146b.contains((EnumC9266d8) it3.next())) {
                                }
                            }
                        }
                    }
                    AbstractC4237E3.m7395b("Some playback servers are temporarily unreachable.", null, c9180u6.f38631l, 0L, null, null, 0L, new C6307i(3), 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41706e, c5155q, 6, 1572864, 65018);
                    c5155q = c5155q;
                    break;
                }
                c5155q.m8536q(false);
                c5155q.m8506Y(-556303879);
                if (!z13 && !list6.isEmpty()) {
                    c5155q.m8506Y(-1224400529);
                    boolean m8520g9 = c5155q.m8520g(interfaceC5122Z13) | c5155q.m8520g(interfaceC5122Z12) | c5155q.m8520g(interfaceC5122Z16) | c5155q.m8520g(interfaceC5122Z17);
                    InterfaceC5122Z interfaceC5122Z39 = this.f41326U;
                    boolean m8520g10 = m8520g9 | c5155q.m8520g(interfaceC5122Z39) | c5155q.m8520g(c5130d03);
                    Object m8497O14 = c5155q.m8497O();
                    if (m8520g10 || m8497O14 == c5112u) {
                        m8497O14 = new C9755S5(interfaceC5122Z13, interfaceC5122Z12, interfaceC5122Z16, interfaceC5122Z17, interfaceC5122Z39, c5130d03);
                        c5155q.m8525i0(m8497O14);
                    }
                    c5155q.m8536q(false);
                    AbstractC9778V1.m15952n("Try again", null, (InterfaceC5040a) ((AbstractC5442i) m8497O14), null, false, false, c5155q, 24630, 40);
                }
                z8 = true;
                AbstractC5147m.m8422A(c5155q, false, true, false);
            }
            c5155q.m8536q(z8);
        }
        return C0900B.f3255a;
    }
}
