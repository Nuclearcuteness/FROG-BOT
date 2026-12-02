package p015B6;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.webkit.WebView;
import androidx.lifecycle.AbstractC6195S;
import com.anilili.playback.EpisodeDownloadService;
import com.frogmode.skeleton.MainActivity;
import java.io.File;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.chromium.net.CronetEngine;
import org.chromium.net.UrlRequest;
import p003A2.C0064d0;
import p008B.AbstractC0203L;
import p039E4.C0812O;
import p039E4.C0854p0;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p043F.C0966e;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1144m;
import p053G0.C1177b;
import p053G0.C1183h;
import p058G5.AbstractC1302e;
import p091K4.C2021C;
import p091K4.C2519m1;
import p091K4.C2621t5;
import p109M4.C3057n0;
import p125O4.C3250A;
import p125O4.C3374e0;
import p125O4.C3418n;
import p125O4.EnumC3380f1;
import p125O4.EnumC3413m;
import p129P.AbstractC3487a;
import p133P4.C3531v;
import p141Q4.C3679c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.InterfaceC5113U0;
import p193W4.C5363j2;
import p193W4.C5371l2;
import p193W4.C5411w;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p239b5.C6349A0;
import p239b5.C6421x;
import p257d5.C6860F;
import p257d5.C6862H;
import p260e.C6922j;
import p291h5.AbstractC7598c;
import p291h5.EnumC7597b;
import p293h7.AbstractC7635F;
import p300i5.AbstractC7979T1;
import p300i5.AbstractC8276x5;
import p300i5.C7851F6;
import p320k5.AbstractC9460y4;
import p320k5.C9058H0;
import p320k5.C9099L5;
import p320k5.C9117N5;
import p320k5.C9384q0;
import p320k5.C9402s0;
import p320k5.C9406s4;
import p320k5.C9415t4;
import p320k5.EnumC9062H4;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p350o0.C10334d;
import p395t2.C10990m;
import p396t3.C11122w;
import p407v.C11363c;
import p423w7.C11862s;
import p425x0.C11885b;
import p425x0.InterfaceC11884a;
import p442z0.AbstractC12295c;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;

/* renamed from: B6.l */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0374l implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f1282m;

    /* renamed from: n */
    public final /* synthetic */ Object f1283n;

    public /* synthetic */ C0374l(int i8, Object obj) {
        this.f1282m = i8;
        this.f1283n = obj;
    }

    /* renamed from: f */
    private final Object m890f() {
        List m2332r1;
        if (((C3418n) this.f1283n).m6105g()) {
            C3250A c3250a = C3250A.f11730a;
            C1144m c1144m = C3250A.f11732c;
            synchronized (c1144m) {
                m2332r1 = AbstractC1147p.m2332r1(c1144m);
                c1144m.clear();
                C3250A.m5759j();
            }
            C9528m0 c9528m0 = C3250A.f11736g;
            C3418n c3418n = (C3418n) c9528m0.getValue();
            c9528m0.m15772i(c3418n != null ? C3418n.m6099a(c3418n, 0, 0, null, EnumC3413m.f12318o, 15) : null);
            C3250A.m5756f(m2332r1, EnumC3380f1.f12206p);
        } else {
            C9528m0 c9528m02 = C3250A.f11736g;
            C3418n c3418n2 = (C3418n) c9528m02.getValue();
            if (c3418n2 == null || !c3418n2.m6105g()) {
                c9528m02.m15772i(null);
            }
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: Finally extract failed */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        Float f8;
        Object obj;
        int i8 = 0;
        Object obj2 = null;
        switch (this.f1282m) {
            case 0:
                C0376n c0376n = (C0376n) this.f1283n;
                c0376n.getClass();
                C1183h c1183h = AbstractC0369g.f1278a;
                Float f9 = (Float) AbstractC0203L.m500a(c0376n, c1183h);
                float floatValue = ((Number) c0376n.f1287B.getValue()).floatValue() + (f9 != null ? f9.floatValue() : 0.0f);
                Float valueOf = Float.valueOf(floatValue);
                if (!(c0376n.mo879j() != C1177b.f4009g)) {
                    AbstractC5779a.m9576T("In order to provide locals you must override providedValues: ModifierLocalMap");
                    throw null;
                }
                if (c0376n.mo879j().mo2389m(c1183h)) {
                    c0376n.mo879j().mo2388P(c1183h, valueOf);
                    c0376n.f1286A.f1248c.m8387g(floatValue);
                    return C0900B.f3255a;
                }
                AbstractC5779a.m9576T("Any provided key must be initially provided in the overridden providedValues: ModifierLocalMap property. Key " + c1183h + " was not found.");
                throw null;
            case 1:
                return ((Iterable) this.f1283n).iterator();
            case 2:
                C0064d0 c0064d0 = (C0064d0) this.f1283n;
                return new C2021C((C12470D) c0064d0.f163n, (C11862s) c0064d0.f164o);
            case 3:
                C12472F c12472f = new C12472F();
                c12472f.m19719i("https://hstream.moe/sitemap.xml");
                c12472f.m19715e("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36");
                c12472f.m19715e("Accept", "application/xml,text/html,*/*");
                c12472f.m19714d();
                C12476J m2010f = ((C2621t5) this.f1283n).f9407a.m19710b(c12472f.m19712b()).m2010f();
                try {
                    AbstractC12477K abstractC12477K = m2010f.f52606s;
                    String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                    if (m19744m == null) {
                        m19744m = "";
                    }
                    if (m2010f.m19739e()) {
                        m2010f.close();
                        return m19744m;
                    }
                    throw new IllegalStateException(("HStream HTTP " + m2010f.f52603p).toString());
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                    }
                }
            case 4:
                C2519m1 c2519m1 = (C2519m1) this.f1283n;
                c2519m1.getClass();
                C12472F c12472f2 = new C12472F();
                c12472f2.m19719i("https://onepace.net/en/watch");
                c12472f2.m19715e("RSC", "1");
                c12472f2.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
                C12476J m2010f2 = c2519m1.f9091a.m19710b(c12472f2.m19712b()).m2010f();
                try {
                    if (!m2010f2.m19739e()) {
                        throw new IllegalStateException(("One Pace watch page HTTP " + m2010f2.f52603p).toString());
                    }
                    C11862s c11862s = c2519m1.f9092b;
                    AbstractC12477K abstractC12477K2 = m2010f2.f52606s;
                    String m19744m2 = abstractC12477K2 != null ? abstractC12477K2.m19744m() : null;
                    if (m19744m2 == null) {
                        m19744m2 = "";
                    }
                    ArrayList m2707P = AbstractC1302e.m2707P(m19744m2, c11862s);
                    if (m2707P.isEmpty()) {
                        throw new IllegalStateException("One Pace watch page carried no episodes");
                    }
                    C3057n0.f11008a.m5415e("One Pace catalogue downloaded episodes=" + m2707P.size());
                    m2010f2.close();
                    return m2707P;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                    }
                }
            case 5:
                C12470D c12470d = AbstractC10102f.f43270b;
                if (c12470d == null) {
                    AbstractC5444k.m9032l("httpClient");
                    throw null;
                }
                C12476J m2010f3 = c12470d.m19710b(((C12472F) this.f1283n).m19712b()).m2010f();
                try {
                    Integer valueOf2 = Integer.valueOf(m2010f3.f52603p);
                    AbstractC12477K abstractC12477K3 = m2010f3.f52606s;
                    String m19744m3 = abstractC12477K3 != null ? abstractC12477K3.m19744m() : null;
                    if (m19744m3 == null) {
                        m19744m3 = "";
                    }
                    C0911j c0911j = new C0911j(valueOf2, m19744m3);
                    m2010f3.close();
                    return c0911j;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } finally {
                    }
                }
            case 6:
                return (File) this.f1283n;
            case 7:
                try {
                    ((C6922j) this.f1283n).m12217t0("image/*");
                } catch (ActivityNotFoundException unused) {
                }
                return C0900B.f3255a;
            case 8:
                int i9 = EpisodeDownloadService.f26548C;
                return new C10990m((EpisodeDownloadService) this.f1283n);
            case 9:
                ((CronetEngine) this.f1283n).shutdown();
                return C0900B.f3255a;
            case 10:
                return m890f();
            case 11:
                return Float.valueOf(((Number) ((InterfaceC5113U0) this.f1283n).getValue()).floatValue());
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return Float.valueOf(AbstractC3487a.m6300D(((Number) ((C11363c) this.f1283n).m18567d()).floatValue(), 0.0f, 1.0f));
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C3374e0 c3374e0 = (C3374e0) this.f1283n;
                if (c3374e0 != null && (f8 = c3374e0.f12179e) != null) {
                    r0 = f8.floatValue();
                }
                return Float.valueOf(r0 / 100.0f);
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                ((C11885b) ((InterfaceC11884a) this.f1283n)).m19065a(9);
                return C0900B.f3255a;
            case AbstractC12295c.f51960e /* 15 */:
                C6349A0 c6349a0 = C6349A0.f25652a;
                C6349A0.m10962d(((C6421x) this.f1283n).f25920b);
                return C0900B.f3255a;
            case 16:
                C6862H c6862h = (C6862H) this.f1283n;
                AbstractC7635F.m13243x(AbstractC6195S.m10581j(c6862h), null, null, new C6860F(false, c6862h, null), 3);
                return C0900B.f3255a;
            case 17:
                return AbstractC5157r.m8564S(((C3679c) this.f1283n).m6847i() ? "player" : null, C5112U.f20651r);
            case 18:
                return (C10334d) AbstractC7598c.f31366c.get((EnumC7597b) this.f1283n);
            case 19:
                AbstractC7979T1.m13612A((WebView) this.f1283n);
                return C0900B.f3255a;
            case 20:
                AbstractC8276x5.m13810R((C11122w) this.f1283n, null);
                return C0900B.f3255a;
            case 21:
                C0812O c0812o = C0812O.f2913a;
                C7851F6 c7851f6 = (C7851F6) ((C3531v) this.f1283n).f12820a;
                C0812O.m1864u(new C0854p0(c7851f6.f32269g, 32, c7851f6.f32277o, c7851f6.f32274l, c7851f6.f32275m, c7851f6.f32276n));
                return C0900B.f3255a;
            case 22:
                int i10 = MainActivity.f26602H;
                Context applicationContext = ((MainActivity) this.f1283n).getApplicationContext();
                AbstractC5444k.m9027g(applicationContext, "getApplicationContext(...)");
                return new C9402s0(applicationContext);
            case 23:
                C9406s4 c9406s4 = (C9406s4) this.f1283n;
                AbstractList m15697d = AbstractC9460y4.m15697d(c9406s4.f39730b);
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m15697d, 10));
                Iterator it = m15697d.iterator();
                while (it.hasNext()) {
                    arrayList.add((C5411w) c9406s4.f39730b.get(((Number) it.next()).intValue()));
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj3 = arrayList.get(i11);
                    i11++;
                    BigDecimal m15694a = AbstractC9460y4.m15694a((C5411w) obj3);
                    if (m15694a != null) {
                        arrayList2.add(m15694a);
                    }
                }
                ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
                int size2 = arrayList2.size();
                int i12 = 0;
                while (i12 < size2) {
                    Object obj4 = arrayList2.get(i12);
                    i12++;
                    BigDecimal bigDecimal = (BigDecimal) obj4;
                    arrayList3.add(bigDecimal.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : bigDecimal.stripTrailingZeros());
                }
                List m2295G0 = AbstractC1147p.m2295G0(arrayList3);
                int size3 = m2295G0.size();
                HashSet hashSet = new HashSet();
                ArrayList arrayList4 = new ArrayList();
                int size4 = arrayList.size();
                while (i8 < size4) {
                    Object obj5 = arrayList.get(i8);
                    i8++;
                    if (hashSet.add(((C5411w) obj5).f22018b)) {
                        arrayList4.add(obj5);
                    }
                }
                int size5 = arrayList4.size();
                BigDecimal bigDecimal2 = (BigDecimal) AbstractC1147p.m2309U0(m2295G0);
                if (bigDecimal2 == null) {
                    bigDecimal2 = BigDecimal.ZERO;
                }
                AbstractC5444k.m9025e(bigDecimal2);
                return new C9415t4(size3, size5, bigDecimal2);
            case 24:
                return Integer.valueOf(((C0966e) this.f1283n).m2050j());
            case 25:
                C9058H0 c9058h0 = C9058H0.f37912a;
                C9384q0 c9384q0 = (C9384q0) this.f1283n;
                AbstractC5444k.m9028h(c9384q0, "release");
                C9058H0.f37916e.m15772i(c9384q0.f39606a + "|" + c9384q0.f39607b);
                return C0900B.f3255a;
            case 26:
                return AbstractC5157r.m8564S((EnumC9062H4) this.f1283n, C5112U.f20651r);
            case 27:
                Boolean bool = Boolean.FALSE;
                C9402s0 c9402s0 = (C9402s0) this.f1283n;
                c9402s0.f39691j.setValue(bool);
                c9402s0.f39682a.edit().putBoolean("adultAccessAccepted", false).apply();
                if (c9402s0.m15636f() == EnumC9062H4.f37942w) {
                    c9402s0.m15639i();
                }
                return C0900B.f3255a;
            case 28:
                C5371l2 c5371l2 = C5371l2.f21793a;
                String str = ((C5363j2) this.f1283n).f21766a;
                AbstractC5444k.m9028h(str, "id");
                List list = C5371l2.f21796d;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (AbstractC5444k.m9023c(((C5363j2) it2.next()).f21766a, str)) {
                                List list2 = C5371l2.f21796d;
                                ArrayList arrayList5 = new ArrayList();
                                for (Object obj6 : list2) {
                                    if (!AbstractC5444k.m9023c(((C5363j2) obj6).f21766a, str)) {
                                        arrayList5.add(obj6);
                                    }
                                }
                                C5371l2.f21796d = arrayList5;
                                C5371l2.f21797e = AbstractC1130L.m2240S(C5371l2.f21797e, str);
                                C5371l2.m8863c();
                            }
                        }
                    }
                }
                return C0900B.f3255a;
            default:
                C9099L5 c9099l5 = (C9099L5) this.f1283n;
                C9117N5 c9117n5 = C9117N5.f38291a;
                String str2 = c9099l5.f38183a;
                synchronized (c9117n5) {
                    try {
                        AbstractC5444k.m9028h(str2, "id");
                        ArrayList m2317c1 = AbstractC1147p.m2317c1(C9117N5.f38296f, C9117N5.f38297g);
                        int size6 = m2317c1.size();
                        while (true) {
                            if (i8 < size6) {
                                Object obj7 = m2317c1.get(i8);
                                i8++;
                                if (AbstractC5444k.m9023c(((C9099L5) obj7).f38183a, str2)) {
                                    obj2 = obj7;
                                }
                            }
                        }
                        C9099L5 c9099l52 = (C9099L5) obj2;
                        if (c9099l52 != null) {
                            if (c9099l52.f38185c.equals("stremio")) {
                                List list3 = C9117N5.f38297g;
                                ArrayList arrayList6 = new ArrayList();
                                for (Object obj8 : list3) {
                                    if (!AbstractC5444k.m9023c(((C9099L5) obj8).f38183a, str2)) {
                                        arrayList6.add(obj8);
                                    }
                                }
                                try {
                                    C9117N5.m15264i(arrayList6);
                                    obj = C0900B.f3255a;
                                } catch (Throwable th4) {
                                    obj = AbstractC4759u.m7903z(th4);
                                }
                                if (!(obj instanceof C0913l)) {
                                    C9117N5.f38297g = arrayList6;
                                }
                            } else {
                                List list4 = C9117N5.f38296f;
                                ArrayList arrayList7 = new ArrayList();
                                for (Object obj9 : list4) {
                                    if (!AbstractC5444k.m9023c(((C9099L5) obj9).f38183a, str2)) {
                                        arrayList7.add(obj9);
                                    }
                                }
                                C9117N5.f38296f = arrayList7;
                            }
                            C9117N5.f38299i = AbstractC1130L.m2240S(C9117N5.f38299i, str2);
                            EnumC9062H4 enumC9062H4 = c9099l52.f38187e;
                            if (enumC9062H4 != null && C9117N5.m15260d(enumC9062H4).isEmpty()) {
                                C9117N5.f38299i = AbstractC1130L.m2240S(C9117N5.f38299i, "vidrock");
                            }
                            C9117N5.m15263h();
                        }
                    } finally {
                    }
                }
                return C0900B.f3255a;
        }
    }
}
