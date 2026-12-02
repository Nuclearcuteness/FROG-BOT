package p026D;

import android.content.ClipDescription;
import android.view.Choreographer;
import android.view.InputDevice;
import android.view.KeyEvent;
import androidx.compose.p231ui.focus.C6094b;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import org.chromium.net.UrlRequest;
import p000A.C0013n;
import p003A2.C0061c;
import p004A3.C0145s;
import p008B.C0253r0;
import p009B0.C0305v;
import p009B0.C0307x;
import p017C.C0399L;
import p018C0.C0429c;
import p020C2.C0445e;
import p035E.C0647D;
import p035E.C0715z;
import p041E6.C0900B;
import p041E6.C0911j;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p062H0.C1353I;
import p070I0.C1549I0;
import p070I0.C1592c0;
import p070I0.C1606h;
import p070I0.C1613j0;
import p070I0.C1655x0;
import p070I0.ChoreographerFrameCallbackC1610i0;
import p070I0.InterfaceC1599e1;
import p070I0.InterfaceC1640s0;
import p078J.AbstractC1852d0;
import p078J.C1832T0;
import p078J.C1860h0;
import p078J.C1866k0;
import p078J.C1877q;
import p078J.EnumC1837W;
import p093K6.C2715b;
import p095L.C2743C;
import p095L.InputConnectionC2745E;
import p112N.C3117N;
import p112N.C3121S;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p121O0.C3231s;
import p121O0.C3235w;
import p137Q0.C3616L;
import p150R4.C3906j3;
import p162T.AbstractC4284O1;
import p162T.AbstractC4288P1;
import p162T.AbstractC4416r1;
import p162T.C4217A3;
import p162T.C4221B2;
import p162T.C4381k1;
import p170U.C4600L;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p189W0.C5208v;
import p189W0.InputConnectionC5202p;
import p195W6.AbstractC5445l;
import p195W6.C5455v;
import p206Y.C5707d;
import p244c1.C6446a;
import p244c1.C6454i;
import p244c1.EnumC6458m;
import p247c4.C6491A;
import p249c7.InterfaceC6566e;
import p266e7.C7045l;
import p277g0.C7365r;
import p293h7.AbstractC7635F;
import p333m0.C10100d;
import p333m0.C10101e;
import p342n0.InterfaceC10248g;
import p349o.AbstractC10303E;
import p350o0.C10336f;
import p359p0.AbstractC10510S;
import p359p0.AbstractC10513V;
import p359p0.C10516Y;
import p359p0.C10548x;
import p359p0.InterfaceC10521b0;
import p377r0.C10740b;
import p377r0.InterfaceC10742d;
import p385s0.C10849c;
import p407v.C11363c;
import p424x.C11876g;
import p424x.C11881l;
import p442z0.AbstractC12295c;
import p442z0.C12294b;

/* renamed from: D.u */
/* loaded from: classes3.dex */
public final class C0513u extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f1810n;

    /* renamed from: o */
    public final /* synthetic */ Object f1811o;

    /* renamed from: p */
    public final /* synthetic */ Object f1812p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0513u(Object obj, int i8, Object obj2) {
        super(1);
        this.f1810n = i8;
        this.f1811o = obj;
        this.f1812p = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x034c  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo350c(Object obj) {
        ArrayList arrayList;
        int i8;
        C10849c c10849c;
        InputConnectionC2745E inputConnectionC2745E;
        C1860h0 c1860h0;
        boolean z8;
        InterfaceC1640s0 interfaceC1640s0;
        C10849c c10849c2 = null;
        int i9 = 3;
        int i10 = 2;
        int i11 = 0;
        r8 = 0;
        r8 = 0;
        r8 = 0;
        char c6 = 0;
        r8 = false;
        r8 = false;
        r8 = false;
        r8 = false;
        r8 = false;
        boolean z9 = false;
        r8 = false;
        r8 = false;
        boolean z10 = false;
        int i12 = 1;
        switch (this.f1810n) {
            case 0:
                C0482E m1255b = ((C0483F) this.f1811o).m1255b(((Number) obj).intValue());
                ?? r3 = m1255b.f1711o;
                ArrayList arrayList2 = new ArrayList(r3.size());
                int size = r3.size();
                int i13 = m1255b.f1710n;
                int i14 = 0;
                for (int i15 = 0; i15 < size; i15++) {
                    int i16 = (int) ((C0498f) r3.get(i15)).f1761a;
                    arrayList2.add(new C0911j(Integer.valueOf(i13), new C6446a(((C0429c) this.f1812p).m1026c(i14, i16))));
                    i13++;
                    i14 += i16;
                }
                return arrayList2;
            case 1:
                AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
                ArrayList arrayList3 = (ArrayList) this.f1811o;
                int size2 = arrayList3.size();
                int i17 = 0;
                while (i17 < size2) {
                    C0517y c0517y = (C0517y) arrayList3.get(i17);
                    if (c0517y.f1855p == Integer.MIN_VALUE) {
                        throw new IllegalArgumentException("position() should be called first");
                    }
                    List list = c0517y.f1846g;
                    int size3 = list.size();
                    int i18 = 0;
                    while (i18 < size3) {
                        AbstractC1007U abstractC1007U = (AbstractC1007U) list.get(i18);
                        int i19 = c0517y.f1856q - abstractC1007U.f3639n;
                        int i20 = c0517y.f1857r;
                        int i21 = i17;
                        long j8 = c0517y.f1859t;
                        C0647D m10233a = c0517y.f1849j.m10233a(i18, c0517y.f1841b);
                        if (m10233a != null) {
                            arrayList = arrayList3;
                            i8 = size2;
                            long m11110d = C6454i.m11110d(j8, ((C6454i) m10233a.f2306o.getValue()).f25992a);
                            int i22 = (int) (j8 & 4294967295L);
                            if (((i22 > i19 || ((int) (m11110d & 4294967295L)) > i19) && (i22 < i20 || ((int) (m11110d & 4294967295L)) < i20)) || !((Boolean) m10233a.f2297f.getValue()).booleanValue()) {
                                c10849c = null;
                            } else {
                                c10849c = null;
                                AbstractC7635F.m13243x(m10233a.f2292a, null, null, new C0715z(m10233a, null), 3);
                            }
                            c10849c2 = m10233a.f2303l;
                            j8 = m11110d;
                        } else {
                            arrayList = arrayList3;
                            i8 = size2;
                            c10849c = c10849c2;
                        }
                        long m11110d2 = C6454i.m11110d(j8, c0517y.f1847h);
                        if (m10233a != null) {
                            m10233a.f2302k = m11110d2;
                        }
                        if (c10849c2 != null) {
                            abstractC1006T.getClass();
                            AbstractC1006T.m2107a(abstractC1006T, abstractC1007U);
                            abstractC1007U.mo2120g0(C6454i.m11110d(m11110d2, abstractC1007U.f3642q), 0.0f, c10849c2);
                        } else {
                            AbstractC1006T.m2114j(abstractC1006T, abstractC1007U, m11110d2);
                        }
                        i18++;
                        i17 = i21;
                        c10849c2 = c10849c;
                        arrayList3 = arrayList;
                        size2 = i8;
                    }
                    i17++;
                }
                ((InterfaceC5122Z) this.f1812p).getValue();
                return C0900B.f3255a;
            case 2:
                return new C1549I0((C2743C) this.f1811o, new C0399L(i9, (C1592c0) this.f1812p));
            case 3:
                C1549I0 c1549i0 = (C1549I0) this.f1811o;
                synchronized (c1549i0.f5447c) {
                    try {
                        c1549i0.f5449e = true;
                        C5707d c5707d = c1549i0.f5448d;
                        int i23 = c5707d.f22632o;
                        if (i23 > 0) {
                            Object[] objArr = c5707d.f22630m;
                            do {
                                InputConnectionC5202p inputConnectionC5202p = (InputConnectionC5202p) ((WeakReference) objArr[i11]).get();
                                if (inputConnectionC5202p != null && (inputConnectionC2745E = inputConnectionC5202p.f20949b) != null) {
                                    inputConnectionC5202p.mo8689a(inputConnectionC2745E);
                                    inputConnectionC5202p.f20949b = null;
                                }
                                i11++;
                            } while (i11 < i23);
                        }
                        c1549i0.f5448d.m9507g();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                ((C1592c0) this.f1812p).f5617n.f20870a.mo4936h();
                return C0900B.f3255a;
            case 4:
                ((Choreographer) ((C1613j0) this.f1811o).f5654n).removeFrameCallback((ChoreographerFrameCallbackC1610i0) this.f1812p);
                return C0900B.f3255a;
            case 5:
                KeyEvent keyEvent = ((C12294b) obj).f51955a;
                if (((C1860h0) this.f1811o).m3918a() == EnumC1837W.f6574n && keyEvent.getKeyCode() == 4 && AbstractC12295c.m19546w(keyEvent) == 1) {
                    ((C3117N) this.f1812p).m5515e(null);
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            case 6:
                AbstractC1006T abstractC1006T2 = (AbstractC1006T) obj;
                ArrayList m7895p = AbstractC4759u.m7895p((List) this.f1811o, (InterfaceC5040a) ((C1866k0) this.f1812p).f6700b);
                if (m7895p != null) {
                    int size4 = m7895p.size();
                    for (int i24 = 0; i24 < size4; i24++) {
                        C0911j c0911j = (C0911j) m7895p.get(i24);
                        AbstractC1007U abstractC1007U2 = (AbstractC1007U) c0911j.f3268m;
                        InterfaceC5040a interfaceC5040a = (InterfaceC5040a) c0911j.f3269n;
                        AbstractC1006T.m2109e(abstractC1006T2, abstractC1007U2, interfaceC5040a != null ? ((C6454i) interfaceC5040a.mo15a()).f25992a : 0L);
                    }
                }
                return C0900B.f3255a;
            case 7:
                KeyEvent keyEvent2 = ((C12294b) obj).f51955a;
                InputDevice device = keyEvent2.getDevice();
                if (device != null && device.supportsSource(Secp256k1CFunctions.SECP256K1_CONTEXT_SIGN) && !device.isVirtual() && AbstractC12295c.m19546w(keyEvent2) == 2 && keyEvent2.getSource() != 257) {
                    boolean m3905h = AbstractC1852d0.m3905h(19, keyEvent2);
                    InterfaceC10248g interfaceC10248g = (InterfaceC10248g) this.f1811o;
                    if (m3905h) {
                        z9 = ((C6094b) interfaceC10248g).m10262d(5);
                    } else if (AbstractC1852d0.m3905h(20, keyEvent2)) {
                        z9 = ((C6094b) interfaceC10248g).m10262d(6);
                    } else if (AbstractC1852d0.m3905h(21, keyEvent2)) {
                        z9 = ((C6094b) interfaceC10248g).m10262d(3);
                    } else if (AbstractC1852d0.m3905h(22, keyEvent2)) {
                        z9 = ((C6094b) interfaceC10248g).m10262d(4);
                    } else if (AbstractC1852d0.m3905h(23, keyEvent2)) {
                        InterfaceC1599e1 interfaceC1599e1 = ((C1860h0) this.f1812p).f6644c;
                        if (interfaceC1599e1 != null) {
                            ((C1655x0) interfaceC1599e1).m3564b();
                        }
                        z9 = true;
                    }
                }
                return Boolean.valueOf(z9);
            case 8:
                return new C0145s((InterfaceC5122Z) this.f1811o, i12, (C0013n) this.f1812p);
            case 9:
                C1832T0 c1832t0 = (C1832T0) this.f1811o;
                C7365r c7365r = c1832t0.f6561d;
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) this.f1812p;
                c7365r.add(interfaceC5042c);
                return new C0145s(c1832t0, i10, interfaceC5042c);
            case 10:
                AbstractC1006T abstractC1006T3 = (AbstractC1006T) obj;
                ArrayList arrayList4 = (ArrayList) this.f1811o;
                if (arrayList4 != null) {
                    int size5 = arrayList4.size();
                    for (int i25 = 0; i25 < size5; i25++) {
                        C0911j c0911j2 = (C0911j) arrayList4.get(i25);
                        AbstractC1006T.m2109e(abstractC1006T3, (AbstractC1007U) c0911j2.f3268m, ((C6454i) c0911j2.f3269n).f25992a);
                    }
                }
                ArrayList arrayList5 = (ArrayList) this.f1812p;
                if (arrayList5 != null) {
                    int size6 = arrayList5.size();
                    for (int i26 = 0; i26 < size6; i26++) {
                        C0911j c0911j3 = (C0911j) arrayList5.get(i26);
                        AbstractC1007U abstractC1007U3 = (AbstractC1007U) c0911j3.f3268m;
                        InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) c0911j3.f3269n;
                        AbstractC1006T.m2109e(abstractC1006T3, abstractC1007U3, interfaceC5040a2 != null ? ((C6454i) interfaceC5040a2.mo15a()).f25992a : 0L);
                    }
                }
                return C0900B.f3255a;
            case 11:
                C7045l c7045l = (C7045l) obj;
                C5455v c5455v = (C5455v) this.f1811o;
                if (c5455v.f22111m == -1) {
                    c5455v.f22111m = c7045l.m12318b().f25935m;
                }
                ((C5455v) this.f1812p).f22111m = c7045l.m12318b().f25936n + 1;
                return "";
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C0305v c0305v = (C0305v) obj;
                long j9 = c0305v.f975c;
                C0061c c0061c = (C0061c) this.f1812p;
                C0445e c0445e = (C0445e) this.f1811o;
                C3117N c3117n = (C3117N) c0445e.f1553n;
                if (c3117n.m5518h() && c3117n.m5520j().f20867a.f13147m.length() != 0 && (c1860h0 = c3117n.f11163d) != null && c1860h0.m3921d() != null) {
                    c0445e.m1066L(c3117n.m5520j(), j9, false, c0061c);
                    c6 = 1;
                }
                if (c6 != 0) {
                    c0305v.m695a();
                }
                return C0900B.f3255a;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C11876g c11876g = (C11876g) obj;
                C3117N c3117n2 = (C3117N) this.f1811o;
                boolean z11 = c3117n2.f11165f instanceof C5208v;
                boolean m6717b = C3616L.m6717b(c3117n2.m5520j().f20868b);
                C5136g0 c5136g0 = c3117n2.f11170k;
                boolean z12 = (m6717b || !((Boolean) c5136g0.getValue()).booleanValue() || z11) ? false : true;
                C1877q c1877q = new C1877q(1);
                C11881l c11881l = (C11881l) this.f1812p;
                C11876g.m19059b(c11876g, c1877q, z12, new C3121S(c11881l, c3117n2, i11));
                C11876g.m19059b(c11876g, new C1877q(2), (m6717b || z11) ? false : true, new C3121S(c11881l, c3117n2, i12));
                if (((Boolean) c5136g0.getValue()).booleanValue() && (interfaceC1640s0 = c3117n2.f11166g) != null) {
                    ClipDescription primaryClipDescription = ((C1606h) interfaceC1640s0).f5636a.getPrimaryClipDescription();
                    if (primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/*") : false) {
                        z8 = true;
                        C11876g.m19059b(c11876g, new C1877q(3), z8, new C3121S(c11881l, c3117n2, i10));
                        C11876g.m19059b(c11876g, new C1877q(4), C3616L.m6718c(c3117n2.m5520j().f20868b) != c3117n2.m5520j().f20867a.f13147m.length(), new C3121S(c11881l, c3117n2, i9));
                        return C0900B.f3255a;
                    }
                }
                z8 = false;
                C11876g.m19059b(c11876g, new C1877q(3), z8, new C3121S(c11881l, c3117n2, i10));
                C11876g.m19059b(c11876g, new C1877q(4), C3616L.m6718c(c3117n2.m5520j().f20868b) != c3117n2.m5520j().f20867a.f13147m.length(), new C3121S(c11881l, c3117n2, i9));
                return C0900B.f3255a;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                int intValue = ((Number) obj).intValue();
                return ((C2715b) this.f1811o).mo3i(Integer.valueOf(intValue), ((ArrayList) this.f1812p).get(intValue));
            case AbstractC12295c.f51960e /* 15 */:
                return ((C3906j3) this.f1811o).mo350c(((List) this.f1812p).get(((Number) obj).intValue()));
            case 16:
                return ((C3906j3) this.f1811o).mo350c(((ArrayList) this.f1812p).get(((Number) obj).intValue()));
            case 17:
                int intValue2 = ((Number) obj).intValue();
                return ((C2715b) this.f1811o).mo3i(Integer.valueOf(intValue2), ((ArrayList) this.f1812p).get(intValue2));
            case 18:
                int intValue3 = ((Number) obj).intValue();
                return ((C2715b) this.f1811o).mo3i(Integer.valueOf(intValue3), ((List) this.f1812p).get(intValue3));
            case 19:
                return ((C3906j3) this.f1811o).mo350c(((ArrayList) this.f1812p).get(((Number) obj).intValue()));
            case 20:
                int intValue4 = ((Number) obj).intValue();
                return ((C2715b) this.f1811o).mo3i(Integer.valueOf(intValue4), ((List) this.f1812p).get(intValue4));
            case 21:
                int intValue5 = ((Number) obj).intValue();
                return ((C2715b) this.f1811o).mo3i(Integer.valueOf(intValue5), ((ArrayList) this.f1812p).get(intValue5));
            case 22:
                C10516Y c10516y = (C10516Y) obj;
                float m8386f = ((C4221B2) this.f1811o).f15815b.f17958j.m8386f();
                float m16552b = C10336f.m16552b(c10516y.f44639D);
                if (!Float.isNaN(m8386f) && !Float.isNaN(m16552b) && m16552b != 0.0f) {
                    float floatValue = ((Number) ((C11363c) this.f1812p).m18567d()).floatValue();
                    c10516y.m16930l(AbstractC4416r1.m7505d(c10516y, floatValue));
                    c10516y.m16931m(AbstractC4416r1.m7506e(c10516y, floatValue));
                    c10516y.m16935r(AbstractC10513V.m16900j(0.5f, (m8386f + m16552b) / m16552b));
                }
                return C0900B.f3255a;
            case 23:
                C3223k c3223k = (C3223k) obj;
                InterfaceC6566e[] interfaceC6566eArr = AbstractC3234v.f11684a;
                C3235w c3235w = C3231s.f11669n;
                InterfaceC6566e interfaceC6566e = AbstractC3234v.f11684a[9];
                c3235w.m5642a(c3223k, Float.valueOf(1.0f));
                AbstractC3234v.m5635f(c3223k, (String) this.f1811o);
                AbstractC3234v.m5634e(c3223k, null, new C4381k1(i12, (InterfaceC5040a) this.f1812p));
                return C0900B.f3255a;
            case 24:
                C1353I c1353i = (C1353I) obj;
                long j10 = ((C10336f) ((C4600L) this.f1811o).get()).f44147a;
                float m16555e = C10336f.m16555e(j10);
                if (m16555e > 0.0f) {
                    float mo627y = c1353i.mo627y(AbstractC4288P1.f16249a);
                    float mo627y2 = c1353i.mo627y(((C0253r0) this.f1812p).mo567d(c1353i.getLayoutDirection())) - mo627y;
                    float f8 = 2;
                    float f9 = (mo627y * f8) + m16555e + mo627y2;
                    EnumC6458m layoutDirection = c1353i.getLayoutDirection();
                    int[] iArr = AbstractC4284O1.f16233a;
                    int i27 = iArr[layoutDirection.ordinal()];
                    C10740b c10740b = c1353i.f4678m;
                    float m16555e2 = i27 == 1 ? C10336f.m16555e(c10740b.f45701n.m11270B()) - f9 : mo627y2 < 0.0f ? 0.0f : mo627y2;
                    if (iArr[c1353i.getLayoutDirection().ordinal()] == 1) {
                        f9 = C10336f.m16555e(c10740b.f45701n.m11270B()) - (mo627y2 >= 0.0f ? mo627y2 : 0.0f);
                    }
                    float f10 = f9;
                    float m16552b2 = C10336f.m16552b(j10);
                    float f11 = (-m16552b2) / f8;
                    float f12 = m16552b2 / f8;
                    C6491A c6491a = c10740b.f45701n;
                    long m11270B = c6491a.m11270B();
                    c6491a.m11306w().mo17011m();
                    try {
                        ((C0307x) c6491a.f26214n).m739r(m16555e2, f11, f10, f12, 0);
                        c1353i.m2900a();
                    } finally {
                        AbstractC10303E.m16438B(c6491a, m11270B);
                    }
                } else {
                    c1353i.m2900a();
                }
                return C0900B.f3255a;
            case 25:
                AbstractC10513V.m16907q((InterfaceC10742d) obj, (AbstractC10510S) this.f1811o, ((C10548x) ((C4217A3) this.f1812p).f15803m.get()).f44723a);
                return C0900B.f3255a;
            case 26:
                C10101e c10101e = (C10101e) obj;
                return c10101e.m16032a(new C10100d(new C0513u(((InterfaceC10521b0) this.f1811o).mo1084x(c10101e.f43267m.mo2995c(), c10101e.f43267m.getLayoutDirection(), c10101e), 25, (C4217A3) this.f1812p), i11));
            case 27:
                int intValue6 = ((Number) obj).intValue();
                return ((C2715b) this.f1811o).mo3i(Integer.valueOf(intValue6), ((List) this.f1812p).get(intValue6));
            case 28:
                return ((C3906j3) this.f1811o).mo350c(((List) this.f1812p).get(((Number) obj).intValue()));
            default:
                int intValue7 = ((Number) obj).intValue();
                return ((C2715b) this.f1811o).mo3i(Integer.valueOf(intValue7), ((List) this.f1812p).get(intValue7));
        }
    }
}
