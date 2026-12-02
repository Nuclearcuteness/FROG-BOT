package p004A3;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.compose.p231ui.draw.ShadowGraphicsLayerElement;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import org.chromium.net.UrlRequest;
import p009B0.C0307x;
import p016B7.AbstractC0387c;
import p017C.C0396I;
import p017C.C0423w;
import p025C7.C0476h;
import p035E.AbstractC0653J;
import p035E.C0654K;
import p035E.C0655L;
import p035E.C0667Y;
import p035E.C0676d0;
import p035E.C0682g0;
import p035E.C0710u0;
import p041E6.C0900B;
import p042E7.C0932e;
import p043F.AbstractC0954J;
import p043F.C0947C;
import p043F.C0973l;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p044F0.C1037n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.C1134c;
import p050F6.C1144m;
import p062H0.AbstractC1370a;
import p062H0.AbstractC1383g0;
import p062H0.C1351G;
import p062H0.EnumC1413v0;
import p062H0.InterfaceC1372b;
import p062H0.InterfaceC1415w0;
import p070I0.AbstractC1540F0;
import p070I0.C1543G0;
import p070I0.C1661z0;
import p121O0.AbstractC3234v;
import p121O0.C3220h;
import p121O0.C3223k;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p180V0.C4848C;
import p180V0.C4861j;
import p186V6.InterfaceC5042c;
import p188W.C5128c0;
import p188W.C5165v;
import p188W.C5168w0;
import p188W.C5173z;
import p188W.EnumC5156q0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p195W6.C5457x;
import p206Y.C5707d;
import p213Y6.AbstractC5779a;
import p247c4.C6491A;
import p268f0.C7066h;
import p268f0.InterfaceC7069k;
import p277g0.AbstractC7342B;
import p277g0.AbstractC7361n;
import p277g0.C7353f;
import p277g0.C7358k;
import p277g0.C7370w;
import p277g0.C7371x;
import p293h7.C7691l;
import p293h7.InterfaceC7692l0;
import p295i0.InterfaceC7736o;
import p313j7.C8947e;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p342n0.C10243b;
import p342n0.C10263v;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10516Y;
import p359p0.C10523c0;
import p359p0.C10535k;
import p359p0.C10548x;
import p359p0.InterfaceC10545u;
import p368q0.AbstractC10659c;
import p368q0.C10660d;
import p375q7.C10730h;
import p377r0.InterfaceC10742d;
import p384s.C10812C;
import p384s.C10843w;
import p385s0.C10849c;
import p407v.C11391q;
import p442z0.AbstractC12295c;
import p445z3.C12363D;
import p445z3.C12392n;

/* renamed from: A3.A */
/* loaded from: classes.dex */
public final class C0109A extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f422n;

    /* renamed from: o */
    public final /* synthetic */ Object f423o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0109A(int i8, Object obj) {
        super(1);
        this.f422n = i8;
        this.f423o = obj;
    }

    /* renamed from: f */
    private final Object m348f(Object obj) {
        int i8;
        C7358k c7358k = (C7358k) obj;
        synchronized (AbstractC7361n.f30185b) {
            i8 = AbstractC7361n.f30187d;
            AbstractC7361n.f30187d = i8 + 1;
        }
        return new C7353f(i8, c7358k, (InterfaceC5042c) this.f423o);
    }

    /* renamed from: g */
    private final Object m349g(Object obj) {
        C7371x c7371x = (C7371x) this.f423o;
        c7371x.getClass();
        synchronized (c7371x.f30226f) {
            C7370w c7370w = c7371x.f30228h;
            AbstractC5444k.m9025e(c7370w);
            Object obj2 = c7370w.f30210b;
            AbstractC5444k.m9025e(obj2);
            int i8 = c7370w.f30212d;
            C10843w c10843w = c7370w.f30211c;
            if (c10843w == null) {
                c10843w = new C10843w();
                c7370w.f30211c = c10843w;
                c7370w.f30214f.m17470i(obj2, c10843w);
            }
            c7370w.m12752c(obj, i8, obj2, c10843w);
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: Removed duplicated region for block: B:176:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0486  */
    /* JADX WARN: Type inference failed for: r2v25, types: [F0.U, H0.b] */
    /* JADX WARN: Type inference failed for: r2v70, types: [V6.c, W6.l] */
    /* JADX WARN: Type inference failed for: r2v71, types: [V6.c, W6.l] */
    /* JADX WARN: Type inference failed for: r3v43, types: [java.lang.Object, java.util.List] */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo350c(Object obj) {
        float f8;
        float f9;
        C1351G c1351g;
        int i8;
        boolean z8;
        switch (this.f422n) {
            case 0:
                int i9 = 0;
                Bundle bundle = (Bundle) obj;
                C12363D m7894o = AbstractC4759u.m7894o((Context) this.f423o);
                if (bundle != null) {
                    bundle.setClassLoader(m7894o.f52198a.getClassLoader());
                    m7894o.f52201d = bundle.getBundle("android-support-nav:controller:navigatorState");
                    m7894o.f52202e = bundle.getParcelableArray("android-support-nav:controller:backStack");
                    LinkedHashMap linkedHashMap = m7894o.f52211n;
                    linkedHashMap.clear();
                    int[] intArray = bundle.getIntArray("android-support-nav:controller:backStackDestIds");
                    ArrayList<String> stringArrayList = bundle.getStringArrayList("android-support-nav:controller:backStackIds");
                    if (intArray != null && stringArrayList != null) {
                        int length = intArray.length;
                        int i10 = 0;
                        int i11 = 0;
                        while (i10 < length) {
                            m7894o.f52210m.put(Integer.valueOf(intArray[i10]), stringArrayList.get(i11));
                            i10++;
                            i11++;
                        }
                    }
                    ArrayList<String> stringArrayList2 = bundle.getStringArrayList("android-support-nav:controller:backStackStates");
                    if (stringArrayList2 != null) {
                        int size = stringArrayList2.size();
                        while (i9 < size) {
                            String str = stringArrayList2.get(i9);
                            i9++;
                            String str2 = str;
                            Parcelable[] parcelableArray = bundle.getParcelableArray("android-support-nav:controller:backStackStates:" + str2);
                            if (parcelableArray != null) {
                                AbstractC5444k.m9027g(str2, "id");
                                C1144m c1144m = new C1144m(parcelableArray.length);
                                C1134c m9030j = AbstractC5444k.m9030j(parcelableArray);
                                while (m9030j.hasNext()) {
                                    Parcelable parcelable = (Parcelable) m9030j.next();
                                    AbstractC5444k.m9026f(parcelable, "null cannot be cast to non-null type androidx.navigation.NavBackStackEntryState");
                                    c1144m.addLast((C12392n) parcelable);
                                }
                                linkedHashMap.put(str2, c1144m);
                            }
                        }
                    }
                    m7894o.f52203f = bundle.getBoolean("android-support-nav:controller:deepLinkHandled");
                }
                return m7894o;
            case 1:
                float f10 = -((Number) obj).floatValue();
                C0396I c0396i = (C0396I) this.f423o;
                if ((f10 < 0.0f && !c0396i.mo962d()) || (f10 > 0.0f && !c0396i.mo959a())) {
                    f8 = 0.0f;
                } else {
                    if (Math.abs(c0396i.f1348h) > 0.5f) {
                        throw new IllegalStateException(("entered drag with non-zero pending scroll: " + c0396i.f1348h).toString());
                    }
                    float f11 = c0396i.f1348h + f10;
                    c0396i.f1348h = f11;
                    if (Math.abs(f11) > 0.5f) {
                        C0423w c0423w = (C0423w) c0396i.f1346f.getValue();
                        float f12 = c0396i.f1348h;
                        int round = Math.round(f12);
                        C0423w c0423w2 = c0396i.f1343c;
                        boolean m997a = c0423w.m997a(round, !c0396i.f1342b);
                        if (m997a && c0423w2 != null) {
                            m997a = c0423w2.m997a(round, true);
                        }
                        if (m997a) {
                            c0396i.m965g(c0423w, c0396i.f1342b, true);
                            AbstractC0653J.m1525o(c0396i.f1362v);
                            c0396i.m967i(f12 - c0396i.f1348h, c0423w);
                        } else {
                            C1351G c1351g2 = c0396i.f1351k;
                            if (c1351g2 != null) {
                                c1351g2.m2871k();
                            }
                            c0396i.m967i(f12 - c0396i.f1348h, c0396i.m966h());
                        }
                    }
                    if (Math.abs(c0396i.f1348h) > 0.5f) {
                        f10 -= c0396i.f1348h;
                        c0396i.f1348h = 0.0f;
                    }
                    f8 = f10;
                }
                return Float.valueOf(-f8);
            case 2:
                AbstractC5444k.m9028h((IOException) obj, "it");
                byte[] bArr = AbstractC0387c.f1313a;
                ((C0476h) this.f423o).f1690v = true;
                return C0900B.f3255a;
            case 3:
                return new C0654K(0, (C0655L) this.f423o);
            case 4:
                return new C0654K(2, (C0667Y) this.f423o);
            case 5:
                InterfaceC1415w0 interfaceC1415w0 = (InterfaceC1415w0) obj;
                AbstractC5444k.m9026f(interfaceC1415w0, "null cannot be cast to non-null type androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode");
                C0676d0 c0676d0 = ((C0710u0) interfaceC1415w0).f2492z;
                C5457x c5457x = (C5457x) this.f423o;
                List list = (List) c5457x.f22113m;
                if (list != null) {
                    list.add(c0676d0);
                } else {
                    list = AbstractC1148q.m2348k0(c0676d0);
                }
                c5457x.f22113m = list;
                return EnumC1413v0.f4927n;
            case 6:
                float floatValue = ((Number) obj).floatValue();
                AbstractC0954J abstractC0954J = (AbstractC0954J) this.f423o;
                abstractC0954J.getClass();
                C0932e c0932e = abstractC0954J.f3444c;
                long m9571N = AbstractC5779a.m9571N(((C5128c0) c0932e.f3312d).m8386f() * abstractC0954J.m2054n()) + (abstractC0954J.m2050j() * abstractC0954J.m2054n());
                float f13 = abstractC0954J.f3449h + floatValue;
                long m9571N2 = AbstractC5779a.m9571N(f13);
                abstractC0954J.f3449h = f13 - m9571N2;
                if (Math.abs(floatValue) >= 1.0E-4f) {
                    long j8 = m9571N + m9571N2;
                    long m6303G = AbstractC3487a.m6303G(j8, abstractC0954J.f3448g, abstractC0954J.f3447f);
                    boolean z9 = j8 != m6303G;
                    long j9 = m6303G - m9571N;
                    float f14 = j9;
                    abstractC0954J.f3450i = f14;
                    if (Math.abs(j9) != 0) {
                        abstractC0954J.f3440F.setValue(Boolean.valueOf(f14 > 0.0f));
                        abstractC0954J.f3441G.setValue(Boolean.valueOf(f14 < 0.0f));
                    }
                    C0947C c0947c = (C0947C) abstractC0954J.f3456o.getValue();
                    int i12 = (int) j9;
                    int i13 = -i12;
                    int i14 = c0947c.f3399b + c0947c.f3400c;
                    if (!c0947c.f3413p) {
                        ?? r3 = c0947c.f3398a;
                        if (!r3.isEmpty() && c0947c.f3407j != null && (i8 = c0947c.f3410m - i13) >= 0 && i8 < i14) {
                            float f15 = i14 != 0 ? i13 / i14 : 0.0f;
                            float f16 = c0947c.f3409l - f15;
                            if (c0947c.f3408k == null || f16 >= 0.5f || f16 <= -0.5f) {
                                f9 = floatValue;
                            } else {
                                C0973l c0973l = (C0973l) AbstractC1147p.m2299K0(r3);
                                C0973l c0973l2 = (C0973l) AbstractC1147p.m2307S0(r3);
                                int i15 = c0947c.f3404g;
                                f9 = floatValue;
                                int i16 = c0947c.f3403f;
                                if (i13 >= 0 ? Math.min(i16 - c0973l.f3539m, i15 - c0973l2.f3539m) > i13 : Math.min((c0973l.f3539m + i14) - i16, (c0973l2.f3539m + i14) - i15) > (-i13)) {
                                    c0947c.f3409l -= f15;
                                    c0947c.f3410m -= i13;
                                    int size2 = r3.size();
                                    for (int i17 = 0; i17 < size2; i17++) {
                                        ((C0973l) r3.get(i17)).m2062a(i13);
                                    }
                                    List list2 = c0947c.f3414q;
                                    int size3 = list2.size();
                                    for (int i18 = 0; i18 < size3; i18++) {
                                        ((C0973l) list2.get(i18)).m2062a(i13);
                                    }
                                    List list3 = c0947c.f3415r;
                                    int size4 = list3.size();
                                    for (int i19 = 0; i19 < size4; i19++) {
                                        ((C0973l) list3.get(i19)).m2062a(i13);
                                    }
                                    if (c0947c.f3411n || i13 <= 0) {
                                        z8 = true;
                                    } else {
                                        z8 = true;
                                        c0947c.f3411n = true;
                                    }
                                    abstractC0954J.m2048h(c0947c, z8);
                                    AbstractC0653J.m1525o(abstractC0954J.f3436B);
                                    floatValue = (z9 ? Long.valueOf(j9) : Float.valueOf(f9)).floatValue();
                                }
                            }
                            float m2054n = ((AbstractC0954J) c0932e.f3310b).m2054n() != 0 ? 0.0f : i12 / r0.m2054n();
                            C5128c0 c5128c0 = (C5128c0) c0932e.f3312d;
                            c5128c0.m8387g(c5128c0.m8386f() + m2054n);
                            c1351g = (C1351G) abstractC0954J.f3465x.getValue();
                            if (c1351g != null) {
                                c1351g.m2871k();
                            }
                            floatValue = (z9 ? Long.valueOf(j9) : Float.valueOf(f9)).floatValue();
                        }
                    }
                    f9 = floatValue;
                    if (((AbstractC0954J) c0932e.f3310b).m2054n() != 0) {
                    }
                    C5128c0 c5128c02 = (C5128c0) c0932e.f3312d;
                    c5128c02.m8387g(c5128c02.m8386f() + m2054n);
                    c1351g = (C1351G) abstractC0954J.f3465x.getValue();
                    if (c1351g != null) {
                    }
                    floatValue = (z9 ? Long.valueOf(j9) : Float.valueOf(f9)).floatValue();
                }
                return Float.valueOf(floatValue);
            case 7:
                InterfaceC1372b interfaceC1372b = (InterfaceC1372b) obj;
                if (interfaceC1372b.mo2920r()) {
                    if (interfaceC1372b.mo2912l().f4792b) {
                        interfaceC1372b.mo2918q();
                    }
                    Iterator it = interfaceC1372b.mo2912l().f4799i.entrySet().iterator();
                    while (true) {
                        boolean hasNext = it.hasNext();
                        AbstractC1370a abstractC1370a = (AbstractC1370a) this.f423o;
                        if (hasNext) {
                            Map.Entry entry = (Map.Entry) it.next();
                            AbstractC1370a.m2973a(abstractC1370a, (C1037n) entry.getKey(), ((Number) entry.getValue()).intValue(), interfaceC1372b.mo2911k());
                        } else {
                            AbstractC1383g0 abstractC1383g0 = interfaceC1372b.mo2911k().f4876z;
                            AbstractC5444k.m9025e(abstractC1383g0);
                            while (!abstractC1383g0.equals(abstractC1370a.f4791a.mo2911k())) {
                                for (C1037n c1037n : abstractC1370a.mo2888c(abstractC1383g0).keySet()) {
                                    AbstractC1370a.m2973a(abstractC1370a, c1037n, abstractC1370a.mo2889d(abstractC1383g0, c1037n), abstractC1383g0);
                                }
                                abstractC1383g0 = abstractC1383g0.f4876z;
                                AbstractC5444k.m9025e(abstractC1383g0);
                            }
                        }
                    }
                }
                return C0900B.f3255a;
            case 8:
                ((C5707d) this.f423o).m9502b((InterfaceC7736o) obj);
                return Boolean.TRUE;
            case 9:
                Boolean m16075w0 = AbstractC10102f.m16075w0((C10263v) obj, ((C10243b) this.f423o).f43688a);
                return Boolean.valueOf(m16075w0 != null ? m16075w0.booleanValue() : true);
            case 10:
                Configuration configuration = new Configuration((Configuration) obj);
                C5173z c5173z = AndroidCompositionLocals_androidKt.f24547a;
                ((InterfaceC5122Z) this.f423o).setValue(configuration);
                return C0900B.f3255a;
            case 11:
                return new C0654K(3, (C1661z0) this.f423o);
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                boolean compareAndSet = AbstractC1540F0.f5396b.compareAndSet(false, true);
                C0900B c0900b = C0900B.f3255a;
                if (compareAndSet) {
                    ((C8947e) this.f423o).mo14943s(c0900b);
                }
                return c0900b;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
                InterfaceC10545u m11306w = interfaceC10742d.mo2890C().m11306w();
                C0143q c0143q = ((C1543G0) this.f423o).f5412p;
                if (c0143q != null) {
                    c0143q.mo3i(m11306w, (C10849c) interfaceC10742d.mo2890C().f26215o);
                }
                return C0900B.f3255a;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                AbstractC3234v.m5639j((C3223k) obj, ((C3220h) this.f423o).f11591a);
                return C0900B.f3255a;
            case AbstractC12295c.f51960e /* 15 */:
                ((List) obj).add((Float) ((C0682g0) this.f423o).mo15a());
                return true;
            case 16:
                C4848C c4848c = (C4848C) obj;
                return ((C4861j) this.f423o).m8029a(new C4848C(null, c4848c.f19424b, c4848c.f19425c, c4848c.f19426d, c4848c.f19427e)).getValue();
            case 17:
                Throwable th = (Throwable) obj;
                CancellationException cancellationException = new CancellationException("Recomposer effect job completed");
                cancellationException.initCause(th);
                C5168w0 c5168w0 = (C5168w0) this.f423o;
                synchronized (c5168w0.f20837b) {
                    try {
                        InterfaceC7692l0 interfaceC7692l0 = c5168w0.f20838c;
                        if (interfaceC7692l0 != null) {
                            C9528m0 c9528m0 = c5168w0.f20853r;
                            EnumC5156q0 enumC5156q0 = EnumC5156q0.f20768n;
                            c9528m0.getClass();
                            c9528m0.m15773k(null, enumC5156q0);
                            C9528m0 c9528m02 = C5168w0.f20834v;
                            interfaceC7692l0.mo13203c(cancellationException);
                            c5168w0.f20850o = null;
                            interfaceC7692l0.mo13205q(new C0113E(c5168w0, 15, th));
                        } else {
                            c5168w0.f20839d = cancellationException;
                            C9528m0 c9528m03 = c5168w0.f20853r;
                            EnumC5156q0 enumC5156q02 = EnumC5156q0.f20767m;
                            c9528m03.getClass();
                            c9528m03.m15773k(null, enumC5156q02);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return C0900B.f3255a;
            case 18:
                ((C5165v) this.f423o).m8629w(obj);
                return C0900B.f3255a;
            case 19:
                if (obj instanceof AbstractC7342B) {
                    ((AbstractC7342B) obj).m12673e(4);
                }
                ((C10812C) this.f423o).m17351a(obj);
                return C0900B.f3255a;
            case 20:
                InterfaceC7069k interfaceC7069k = ((C7066h) this.f423o).f28426c;
                return Boolean.valueOf(interfaceC7069k != null ? interfaceC7069k.mo1553a(obj) : true);
            case 21:
                return m348f(obj);
            case 22:
                return m349g(obj);
            case 23:
                C0900B c0900b2 = C0900B.f3255a;
                ((C7691l) this.f423o).mo623k(c0900b2);
                return c0900b2;
            case 24:
                C10516Y c10516y = (C10516Y) obj;
                ShadowGraphicsLayerElement shadowGraphicsLayerElement = (ShadowGraphicsLayerElement) this.f423o;
                c10516y.m16932n(c10516y.mo615b() * shadowGraphicsLayerElement.f24503m);
                c10516y.m16933o(shadowGraphicsLayerElement.f24504n);
                c10516y.m16924f(shadowGraphicsLayerElement.f24505o);
                c10516y.m16922d(shadowGraphicsLayerElement.f24506p);
                c10516y.m16934q(shadowGraphicsLayerElement.f24507q);
                return C0900B.f3255a;
            case 25:
                C10516Y c10516y2 = (C10516Y) obj;
                C10523c0 c10523c0 = (C10523c0) this.f423o;
                c10516y2.m16930l(c10523c0.f44676z);
                c10516y2.m16931m(c10523c0.f44665A);
                c10516y2.m16921a(c10523c0.f44666B);
                c10516y2.m16936s(0.0f);
                c10516y2.m16937u(0.0f);
                c10516y2.m16932n(c10523c0.f44667C);
                c10516y2.m16927i(0.0f);
                c10516y2.m16928j(0.0f);
                c10516y2.m16929k(c10523c0.f44668D);
                c10516y2.m16923e(c10523c0.f44669E);
                c10516y2.m16935r(c10523c0.f44670F);
                c10516y2.m16933o(c10523c0.f44671G);
                c10516y2.m16924f(c10523c0.f44672H);
                c10516y2.m16926h(null);
                c10516y2.m16922d(c10523c0.f44673I);
                c10516y2.m16934q(c10523c0.f44674J);
                c10516y2.m16925g(0);
                return C0900B.f3255a;
            case 26:
                ((C10730h) this.f423o).m17205c();
                return C0900B.f3255a;
            case 27:
                InterfaceC10742d interfaceC10742d2 = (InterfaceC10742d) obj;
                C10849c c10849c = (C10849c) this.f423o;
                C10535k c10535k = c10849c.f46140l;
                if (c10849c.f46142n && c10849c.f46150v && c10535k != null) {
                    ?? r22 = c10849c.f46132d;
                    C6491A mo2890C = interfaceC10742d2.mo2890C();
                    long m11270B = mo2890C.m11270B();
                    mo2890C.m11306w().mo17011m();
                    try {
                        ((C6491A) ((C0307x) mo2890C.f26214n).f990n).m11306w().mo17001c(c10535k);
                        r22.mo350c(interfaceC10742d2);
                    } finally {
                        AbstractC10303E.m16438B(mo2890C, m11270B);
                    }
                } else {
                    c10849c.f46132d.mo350c(interfaceC10742d2);
                }
                return C0900B.f3255a;
            case 28:
                AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
                ArrayList arrayList = (ArrayList) this.f423o;
                int size5 = arrayList.size();
                for (int i20 = 0; i20 < size5; i20++) {
                    AbstractC1006T.m2108d(0, 0, abstractC1006T, (AbstractC1007U) arrayList.get(i20));
                }
                return C0900B.f3255a;
            default:
                C11391q c11391q = (C11391q) obj;
                float f17 = c11391q.f48327b;
                if (f17 < 0.0f) {
                    f17 = 0.0f;
                }
                if (f17 > 1.0f) {
                    f17 = 1.0f;
                }
                float f18 = c11391q.f48328c;
                if (f18 < -0.5f) {
                    f18 = -0.5f;
                }
                if (f18 > 0.5f) {
                    f18 = 0.5f;
                }
                float f19 = c11391q.f48329d;
                float f20 = f19 >= -0.5f ? f19 : -0.5f;
                float f21 = f20 <= 0.5f ? f20 : 0.5f;
                float f22 = c11391q.f48326a;
                float f23 = f22 >= 0.0f ? f22 : 0.0f;
                return new C10548x(C10548x.m17060b(AbstractC10513V.m16892b(f17, f18, f21, f23 <= 1.0f ? f23 : 1.0f, C10660d.f45436t), (AbstractC10659c) this.f423o));
        }
    }
}
