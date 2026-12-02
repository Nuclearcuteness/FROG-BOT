package p008B;

import android.os.CancellationSignal;
import com.google.android.gms.internal.cast.AbstractC6773z;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import org.chromium.net.UrlRequest;
import p004A3.C0143q;
import p009B0.C0281L;
import p017C.C0396I;
import p017C.C0401a;
import p026D.C0488K;
import p026D.C0516x;
import p026D.C0517y;
import p026D.C0518z;
import p035E.AbstractC0653J;
import p035E.C0647D;
import p041E6.C0900B;
import p043F.C0961Q;
import p043F.C0966e;
import p044F0.AbstractC1022e0;
import p044F0.C0993F;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC1024f0;
import p044F0.InterfaceC1041r;
import p050F6.AbstractC1147p;
import p062H0.C1351G;
import p070I0.C1549I0;
import p070I0.C1592c0;
import p070I0.C1660z;
import p078J.C1821N0;
import p078J.C1832T0;
import p078J.EnumC1835V;
import p095L.InputConnectionC2745E;
import p112N.AbstractC3104A;
import p112N.C3152z;
import p112N.InterfaceC3138l;
import p119N6.InterfaceC3207a;
import p121O0.C3223k;
import p129P.AbstractC3489c;
import p137Q0.C3613I;
import p162T.AbstractC4416r1;
import p186V6.InterfaceC5042c;
import p188W.C5079D;
import p188W.C5128c0;
import p188W.ChoreographerFrameCallbackC5077C;
import p188W.InterfaceC5113U0;
import p189W0.InputConnectionC5202p;
import p189W0.InterfaceC5196j;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p206Y.C5707d;
import p213Y6.AbstractC5779a;
import p244c1.C6457l;
import p244c1.InterfaceC6447b;
import p293h7.C7691l;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10102f;
import p339m6.InterfaceFutureC10167G;
import p342n0.C10243b;
import p342n0.C10263v;
import p350o0.C10333c;
import p359p0.C10506N;
import p359p0.C10516Y;
import p359p0.InterfaceC10545u;
import p384s.C10812C;
import p384s.C10844x;
import p399u.C11191n;
import p407v.C11363c;
import p407v.C11400u0;
import p415w.C11704y;
import p424x.C11879j;
import p424x.C11881l;
import p432y.EnumC11999d0;
import p442z0.AbstractC12295c;
import p445z3.C12400v;

/* renamed from: B.P */
/* loaded from: classes3.dex */
public final class C0208P extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f722n;

    /* renamed from: o */
    public final /* synthetic */ Object f723o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0208P(int i8, Object obj) {
        super(1);
        this.f722n = i8;
        this.f723o = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x020a  */
    /* JADX WARN: Type inference failed for: r2v51, types: [V6.c, W6.l] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, java.util.List] */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo350c(Object obj) {
        float f8;
        C0518z c0518z;
        int i8;
        float f9;
        boolean z8;
        int i9;
        C5707d c5707d;
        switch (this.f722n) {
            case 0:
                C5707d c5707d2 = (C5707d) this.f723o;
                int i10 = c5707d2.f22632o;
                if (i10 > 0) {
                    Object[] objArr = c5707d2.f22630m;
                    int i11 = 0;
                    do {
                        ((InterfaceC0998K) objArr[i11]).mo972m();
                        i11++;
                    } while (i11 < i10);
                }
                return C0900B.f3255a;
            case 1:
                Throwable th = (Throwable) obj;
                C0281L c0281l = (C0281L) this.f723o;
                C7691l c7691l = c0281l.f914o;
                if (c7691l != null) {
                    c7691l.mo13292o(th);
                }
                c0281l.f914o = null;
                return C0900B.f3255a;
            case 2:
                List list = (List) obj;
                return new C0396I(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue(), (C0401a) this.f723o);
            case 3:
                float f10 = -((Number) obj).floatValue();
                C0488K c0488k = (C0488K) this.f723o;
                if ((f10 < 0.0f && !c0488k.mo962d()) || (f10 > 0.0f && !c0488k.mo959a())) {
                    f10 = 0.0f;
                } else {
                    if (Math.abs(c0488k.f1738e) > 0.5f) {
                        throw new IllegalStateException(("entered drag with non-zero pending scroll: " + c0488k.f1738e).toString());
                    }
                    float f11 = c0488k.f1738e + f10;
                    c0488k.f1738e = f11;
                    if (Math.abs(f11) > 0.5f) {
                        C0516x c0516x = (C0516x) c0488k.f1736c.getValue();
                        float f12 = c0488k.f1738e;
                        int m9570M = AbstractC5779a.m9570M(f12);
                        if (!c0516x.f1830e) {
                            ?? r8 = c0516x.f1832g;
                            if (!r8.isEmpty() && (c0518z = c0516x.f1826a) != null && (i8 = c0516x.f1827b - m9570M) >= 0 && i8 < c0518z.f1869g) {
                                C0517y c0517y = (C0517y) AbstractC1147p.m2299K0(r8);
                                C0517y c0517y2 = (C0517y) AbstractC1147p.m2307S0(r8);
                                if (!c0517y.f1862w && !c0517y2.f1862w) {
                                    EnumC11999d0 enumC11999d0 = c0516x.f1836k;
                                    int i12 = c0516x.f1834i;
                                    int i13 = c0516x.f1833h;
                                    if (m9570M >= 0 ? Math.min(i13 - AbstractC6773z.m12092r(c0517y, enumC11999d0), i12 - AbstractC6773z.m12092r(c0517y2, enumC11999d0)) > m9570M : Math.min((AbstractC6773z.m12092r(c0517y, enumC11999d0) + c0517y.f1854o) - i13, (AbstractC6773z.m12092r(c0517y2, enumC11999d0) + c0517y2.f1854o) - i12) > (-m9570M)) {
                                        c0516x.f1827b -= m9570M;
                                        int size = r8.size();
                                        int i14 = 0;
                                        while (i14 < size) {
                                            C0517y c0517y3 = (C0517y) r8.get(i14);
                                            if (c0517y3.f1862w) {
                                                f9 = f12;
                                            } else {
                                                long j8 = c0517y3.f1859t;
                                                f9 = f12;
                                                c0517y3.f1859t = AbstractC3489c.m6465j((int) (j8 >> 32), ((int) (j8 & 4294967295L)) + m9570M);
                                                int size2 = c0517y3.f1846g.size();
                                                int i15 = 0;
                                                while (i15 < size2) {
                                                    C0647D m10233a = c0517y3.f1849j.m10233a(i15, c0517y3.f1841b);
                                                    int i16 = i14;
                                                    if (m10233a != null) {
                                                        long j9 = m10233a.f2301j;
                                                        m10233a.f2301j = AbstractC3489c.m6465j((int) (j9 >> 32), ((int) (j9 & 4294967295L)) + m9570M);
                                                    }
                                                    i15++;
                                                    i14 = i16;
                                                }
                                            }
                                            i14++;
                                            f12 = f9;
                                        }
                                        float f13 = f12;
                                        f8 = 0.5f;
                                        c0516x.f1829d = m9570M;
                                        if (!c0516x.f1828c && m9570M > 0) {
                                            c0516x.f1828c = true;
                                        }
                                        c0488k.m1260f(c0516x, true);
                                        AbstractC0653J.m1525o(c0488k.f1749p);
                                        c0488k.m1262h(f13 - c0488k.f1738e, c0516x);
                                    }
                                }
                            }
                        }
                        f8 = 0.5f;
                        C1351G c1351g = c0488k.f1741h;
                        if (c1351g != null) {
                            c1351g.m2871k();
                        }
                        c0488k.m1262h(f12 - c0488k.f1738e, c0488k.m1261g());
                    } else {
                        f8 = 0.5f;
                    }
                    if (Math.abs(c0488k.f1738e) > f8) {
                        f10 -= c0488k.f1738e;
                        c0488k.f1738e = 0.0f;
                    }
                }
                return Float.valueOf(-f10);
            case 4:
                float floatValue = ((Number) obj).floatValue();
                C0961Q c0961q = (C0961Q) this.f723o;
                int m2054n = c0961q.f3484b.m2054n();
                C0966e c0966e = c0961q.f3484b;
                c0966e.f3459r.m8390g(c0966e.m2049i(c0966e.m2050j() + AbstractC5779a.m9570M(m2054n != 0 ? floatValue / c0966e.m2054n() : 0.0f)));
                return C0900B.f3255a;
            case 5:
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                InterfaceC1024f0 interfaceC1024f0 = (InterfaceC1024f0) entry.getValue();
                C0993F c0993f = (C0993F) this.f723o;
                int m9510j = c0993f.f3625y.m9510j(key);
                if (m9510j < 0 || m9510j >= c0993f.f3617q) {
                    interfaceC1024f0.mo2066a();
                    z8 = true;
                } else {
                    z8 = false;
                }
                return Boolean.valueOf(z8);
            case 6:
                Boolean m16075w0 = AbstractC10102f.m16075w0((C10263v) obj, ((C10243b) this.f723o).f43688a);
                return Boolean.valueOf(m16075w0 != null ? m16075w0.booleanValue() : true);
            case 7:
                C1660z c1660z = (C1660z) this.f723o;
                return new C1592c0(c1660z, c1660z.getTextInputService(), (InterfaceC7631D) obj);
            case 8:
                InputConnectionC5202p inputConnectionC5202p = (InputConnectionC5202p) obj;
                InputConnectionC2745E inputConnectionC2745E = inputConnectionC5202p.f20949b;
                if (inputConnectionC2745E != null) {
                    inputConnectionC5202p.mo8689a(inputConnectionC2745E);
                    inputConnectionC5202p.f20949b = null;
                }
                C1549I0 c1549i0 = (C1549I0) this.f723o;
                C5707d c5707d3 = c1549i0.f5448d;
                int i17 = c5707d3.f22632o;
                if (i17 > 0) {
                    Object[] objArr2 = c5707d3.f22630m;
                    i9 = 0;
                    while (!AbstractC5444k.m9023c((WeakReference) objArr2[i9], inputConnectionC5202p)) {
                        i9++;
                        if (i9 >= i17) {
                        }
                    }
                    c5707d = c1549i0.f5448d;
                    if (i9 >= 0) {
                        c5707d.m9514n(i9);
                    }
                    if (c5707d.m9511k()) {
                        c1549i0.f5446b.mo15a();
                    }
                    return C0900B.f3255a;
                }
                i9 = -1;
                c5707d = c1549i0.f5448d;
                if (i9 >= 0) {
                }
                if (c5707d.m9511k()) {
                }
                return C0900B.f3255a;
            case 9:
                ((C0143q) this.f723o).mo3i((InterfaceC10545u) obj, null);
                return C0900B.f3255a;
            case 10:
                ((C3223k) obj).m5610h(AbstractC3104A.f11120c, new C3152z(EnumC1835V.f6566m, ((InterfaceC3138l) this.f723o).mo3871a(), 2, true));
                return C0900B.f3255a;
            case 11:
                C3613I c3613i = (C3613I) obj;
                C1832T0 c1832t0 = (C1832T0) this.f723o;
                if (c1832t0 != null) {
                    c1832t0.f6559b.setValue(c3613i);
                }
                return C0900B.f3255a;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                float[] fArr = ((C10506N) obj).f44621a;
                InterfaceC1041r interfaceC1041r = (InterfaceC1041r) this.f723o;
                if (interfaceC1041r.mo2095u()) {
                    AbstractC1022e0.m2128f(interfaceC1041r).mo2092j(interfaceC1041r, fArr);
                }
                return C0900B.f3255a;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                float floatValue2 = ((Number) obj).floatValue();
                C1821N0 c1821n0 = (C1821N0) this.f723o;
                float m8386f = c1821n0.f6524a.m8386f() + floatValue2;
                C5128c0 c5128c0 = c1821n0.f6525b;
                float m8386f2 = c5128c0.m8386f();
                C5128c0 c5128c02 = c1821n0.f6524a;
                if (m8386f > m8386f2) {
                    floatValue2 = c5128c0.m8386f() - c5128c02.m8386f();
                } else if (m8386f < 0.0f) {
                    floatValue2 = -c5128c02.m8386f();
                }
                c5128c02.m8387g(c5128c02.m8386f() + floatValue2);
                return Float.valueOf(floatValue2);
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                ((InputConnectionC2745E) this.f723o).m4926a((InterfaceC5196j) obj);
                return C0900B.f3255a;
            case AbstractC12295c.f51960e /* 15 */:
                if (((Throwable) obj) != null) {
                    ((CancellationSignal) this.f723o).cancel();
                }
                return C0900B.f3255a;
            case 16:
                C10516Y c10516y = (C10516Y) obj;
                float floatValue3 = ((Number) ((C11363c) this.f723o).m18567d()).floatValue();
                float m7505d = AbstractC4416r1.m7505d(c10516y, floatValue3);
                float m7506e = AbstractC4416r1.m7506e(c10516y, floatValue3);
                c10516y.m16931m(m7506e == 0.0f ? 1.0f : m7505d / m7506e);
                c10516y.m16935r(AbstractC4416r1.f17034c);
                return C0900B.f3255a;
            case 17:
                ((Number) obj).floatValue();
                return Float.valueOf(((InterfaceC6447b) this.f723o).mo627y(56));
            case 18:
                C5079D.f20534n.removeFrameCallback((ChoreographerFrameCallbackC5077C) this.f723o);
                return C0900B.f3255a;
            case 19:
                return ((AbstractC5445l) this.f723o).mo350c(Long.valueOf(((Number) obj).longValue() / 1000000));
            case 20:
                ((C1351G) this.f723o).m2859W((InterfaceC6447b) obj);
                return C0900B.f3255a;
            case 21:
                ((InterfaceC3207a) this.f723o).get(((Number) obj).intValue());
                return null;
            case 22:
                ((InterfaceFutureC10167G) this.f723o).cancel(false);
                return C0900B.f3255a;
            case 23:
                return obj == ((C10844x) this.f723o) ? "(this)" : String.valueOf(obj);
            case 24:
                return obj == ((C10812C) this.f723o) ? "(this)" : String.valueOf(obj);
            case 25:
                InterfaceC5113U0 interfaceC5113U0 = (InterfaceC5113U0) ((C11191n) this.f723o).f47590d.m17466e(obj);
                return new C6457l(interfaceC5113U0 != null ? ((C6457l) interfaceC5113U0.getValue()).f25998a : 0L);
            case 26:
                return Boolean.valueOf(!AbstractC5444k.m9023c(obj, ((C11400u0) this.f723o).f48377d.getValue()));
            case 27:
                long j10 = ((C10333c) obj).f44133a;
                C11704y c11704y = (C11704y) this.f723o;
                if (c11704y.f49430F) {
                    c11704y.f49431G.mo15a();
                }
                return C0900B.f3255a;
            case 28:
                ((C11881l) this.f723o).f50217a.setValue(new C11879j(((C10333c) obj).f44133a));
                return C0900B.f3255a;
            default:
                AbstractC5444k.m9028h((String) obj, "key");
                return Boolean.valueOf(!((C12400v) this.f723o).m19643c().contains(r1));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0208P(InterfaceC5042c interfaceC5042c) {
        super(1);
        this.f722n = 19;
        this.f723o = (AbstractC5445l) interfaceC5042c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0208P(Object obj, int i8, Object obj2) {
        super(1);
        this.f722n = i8;
        this.f723o = obj;
    }
}
