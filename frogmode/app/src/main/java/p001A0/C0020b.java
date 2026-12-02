package p001A0;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.AbstractC6195S;
import androidx.lifecycle.InterfaceC6210d0;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import java.io.File;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import org.chromium.net.UrlRequest;
import p035E.C0696n0;
import p041E6.C0900B;
import p041E6.C0911j;
import p044F0.C0993F;
import p044F0.C1028h0;
import p044F0.C1046w;
import p047F3.AbstractC1081t;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.C1119A;
import p053G0.C1179d;
import p053G0.C1183h;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1383g0;
import p062H0.C1351G;
import p062H0.C1352H;
import p062H0.C1357M;
import p062H0.C1358N;
import p062H0.C1360P;
import p062H0.C1376d;
import p070I0.C1595d0;
import p090K3.C1986c;
import p090K3.C1989f;
import p090K3.C1990g;
import p090K3.C1992i;
import p100L4.C2792A;
import p104M.C2988h;
import p104M.C2991k;
import p136P7.AbstractC3594p;
import p136P7.C3565A;
import p140Q3.AbstractC3656a;
import p144Q7.C3709e;
import p145R.C3719g;
import p152R6.AbstractC4000l;
import p154S.C4009b;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.C5101O;
import p188W.C5103P;
import p188W.C5120Y;
import p188W.C5140i0;
import p188W.C5168w0;
import p188W.EnumC5156q0;
import p189W0.C5180F;
import p195W6.AbstractC5433A;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p204X6.InterfaceC5668a;
import p204X6.InterfaceC5670c;
import p206Y.C5704a;
import p206Y.C5707d;
import p210Y3.AbstractC5746c;
import p235b1.InterfaceC6311m;
import p247c4.C6491A;
import p247c4.C6501j;
import p247c4.C6516y;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p268f0.C7060b;
import p268f0.InterfaceC7069k;
import p268f0.InterfaceC7072n;
import p277g0.C7370w;
import p277g0.C7371x;
import p293h7.C7691l;
import p293h7.InterfaceC7689k;
import p295i0.AbstractC7737p;
import p322k7.InterfaceC9517h;
import p359p0.C10516Y;
import p384s.C10812C;
import p384s.C10846z;
import p442z0.AbstractC12295c;

/* renamed from: A0.b */
/* loaded from: classes.dex */
public final class C0020b extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f23n;

    /* renamed from: o */
    public final /* synthetic */ Object f24o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0020b(int i8, Object obj) {
        super(0);
        this.f23n = i8;
        this.f24o = obj;
    }

    /* renamed from: f */
    private final Object m14f() {
        InterfaceC7689k m8649x;
        C5168w0 c5168w0 = (C5168w0) this.f24o;
        synchronized (c5168w0.f20837b) {
            m8649x = c5168w0.m8649x();
            if (((EnumC5156q0) c5168w0.f20853r.getValue()).compareTo(EnumC5156q0.f20768n) <= 0) {
                Throwable th = c5168w0.f20839d;
                CancellationException cancellationException = new CancellationException("Recomposer shutdown; frame clock awaiter will never resume");
                cancellationException.initCause(th);
                throw cancellationException;
            }
        }
        if (m8649x != null) {
            ((C7691l) m8649x).mo623k(C0900B.f3255a);
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v28, types: [W.P, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v30, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r7v26, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r7v27, types: [java.lang.Object[]] */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C1989f c1989f;
        int m12356e1;
        C0911j c0911j;
        C0911j c0911j2;
        C5707d c5707d;
        char c6;
        C0020b c0020b = this;
        int i8 = 2;
        boolean z8 = true;
        switch (c0020b.f23n) {
            case 0:
                return ((C0023e) c0020b.f24o).f33c;
            case 1:
                return ((C0026h) c0020b.f24o).m22y0();
            case 2:
                return AbstractC4759u.m7894o((Context) c0020b.f24o);
            case 3:
                File file = (File) ((InterfaceC5040a) c0020b.f24o).mo15a();
                if (AbstractC4000l.m7146w0(file).equals("preferences_pb")) {
                    File absoluteFile = file.getAbsoluteFile();
                    AbstractC5444k.m9027g(absoluteFile, "file.absoluteFile");
                    return absoluteFile;
                }
                throw new IllegalStateException(("File extension for file: " + file + " does not match required extension for Preferences file: preferences_pb").toString());
            case 4:
                return new C0696n0((InterfaceC7069k) c0020b.f24o, C1119A.f3913m);
            case 5:
                C0993F m2130a = ((C1028h0) c0020b.f24o).m2130a();
                C1351G c1351g = m2130a.f3613m;
                if (m2130a.f3626z != ((C5704a) c1351g.m2876p()).f22624m.f22632o) {
                    Iterator it = m2130a.f3618r.entrySet().iterator();
                    while (it.hasNext()) {
                        ((C1046w) ((Map.Entry) it.next()).getValue()).f3704d = true;
                    }
                    if (!c1351g.f4652K.f4743d) {
                        C1351G.m2839T(c1351g, false, 7);
                    }
                }
                return C0900B.f3255a;
            case 6:
                return ((AbstractC1081t) c0020b.f24o).m2171b();
            case 7:
                C1179d c1179d = (C1179d) c0020b.f24o;
                c1179d.f4015f = false;
                HashSet hashSet = new HashSet();
                C5707d c5707d2 = c1179d.f4013d;
                int i9 = c5707d2.f22632o;
                C5707d c5707d3 = c1179d.f4014e;
                if (i9 > 0) {
                    Object[] objArr = c5707d2.f22630m;
                    int i10 = 0;
                    do {
                        C1351G c1351g2 = (C1351G) objArr[i10];
                        C1183h c1183h = (C1183h) c5707d3.f22630m[i10];
                        AbstractC7737p abstractC7737p = (AbstractC7737p) c1351g2.f4651J.f4811f;
                        if (abstractC7737p.f31637y) {
                            C1179d.m2391b(abstractC7737p, c1183h, hashSet);
                        }
                        i10++;
                    } while (i10 < i9);
                }
                c5707d2.m9507g();
                c5707d3.m9507g();
                C5707d c5707d4 = c1179d.f4011b;
                int i11 = c5707d4.f22632o;
                C5707d c5707d5 = c1179d.f4012c;
                if (i11 > 0) {
                    Object[] objArr2 = c5707d4.f22630m;
                    int i12 = 0;
                    while (true) {
                        C1376d c1376d = (C1376d) objArr2[i12];
                        C1183h c1183h2 = (C1183h) c5707d5.f22630m[i12];
                        if (c1376d.f31637y) {
                            C1179d.m2391b(c1376d, c1183h2, hashSet);
                        }
                        int i13 = i12 + 1;
                        if (i13 < i11) {
                            i12 = i13;
                        }
                    }
                }
                c5707d4.m9507g();
                c5707d5.m9507g();
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((C1376d) it2.next()).m2993A0();
                }
                return C0900B.f3255a;
            case 8:
                C1360P c1360p = ((C1351G) c0020b.f24o).f4652K;
                c1360p.f4757r.f4716I = true;
                C1357M c1357m = c1360p.f4758s;
                if (c1357m != null) {
                    c1357m.f4693F = true;
                }
                return C0900B.f3255a;
            case 9:
                C1358N c1358n = (C1358N) c0020b.f24o;
                C1360P c1360p2 = c1358n.f4727T;
                c1360p2.f4750k = 0;
                C5707d m2882v = c1360p2.f4740a.m2882v();
                int i14 = m2882v.f22632o;
                if (i14 > 0) {
                    Object[] objArr3 = m2882v.f22630m;
                    int i15 = 0;
                    do {
                        C1358N c1358n2 = ((C1351G) objArr3[i15]).f4652K.f4757r;
                        c1358n2.f4729s = c1358n2.f4730t;
                        c1358n2.f4730t = Integer.MAX_VALUE;
                        c1358n2.f4713F = false;
                        if (c1358n2.f4733w == 2) {
                            c1358n2.f4733w = 3;
                        }
                        i15++;
                    } while (i15 < i14);
                }
                C1360P c1360p3 = c1358n.f4727T;
                C5707d m2882v2 = c1360p3.f4740a.m2882v();
                int i16 = m2882v2.f22632o;
                if (i16 > 0) {
                    Object[] objArr4 = m2882v2.f22630m;
                    int i17 = 0;
                    do {
                        ((C1351G) objArr4[i17]).f4652K.f4757r.f4714G.f4794d = false;
                        i17++;
                    } while (i17 < i16);
                }
                c1358n.mo2911k().mo2947t0().mo972m();
                C1351G c1351g3 = c1360p3.f4740a;
                C5707d m2882v3 = c1351g3.m2882v();
                int i18 = m2882v3.f22632o;
                if (i18 > 0) {
                    Object[] objArr5 = m2882v3.f22630m;
                    int i19 = 0;
                    do {
                        C1351G c1351g4 = (C1351G) objArr5[i19];
                        if (c1351g4.f4652K.f4757r.f4729s != c1351g4.m2880t()) {
                            c1351g3.m2851K();
                            c1351g3.m2885y();
                            if (c1351g4.m2880t() == Integer.MAX_VALUE) {
                                c1351g4.f4652K.f4757r.m2926p0();
                            }
                        }
                        i19++;
                    } while (i19 < i18);
                }
                C5707d m2882v4 = c1351g3.m2882v();
                int i20 = m2882v4.f22632o;
                if (i20 > 0) {
                    Object[] objArr6 = m2882v4.f22630m;
                    int i21 = 0;
                    do {
                        C1352H c1352h = ((C1351G) objArr6[i21]).f4652K.f4757r.f4714G;
                        c1352h.f4795e = c1352h.f4794d;
                        i21++;
                    } while (i21 < i20);
                }
                return C0900B.f3255a;
            case 10:
                C1360P c1360p4 = (C1360P) c0020b.f24o;
                c1360p4.m2933a().mo2100d(c1360p4.f4759t);
                return C0900B.f3255a;
            case 11:
                AbstractC1383g0 abstractC1383g0 = ((AbstractC1383g0) c0020b.f24o).f4876z;
                if (abstractC1383g0 != null) {
                    abstractC1383g0.m3035Q0();
                }
                return C0900B.f3255a;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C10516Y c10516y = AbstractC1383g0.f4852R;
                ((InterfaceC5042c) c0020b.f24o).mo350c(c10516y);
                c10516y.f44643H = c10516y.f44636A.mo1084x(c10516y.f44639D, c10516y.f44641F, c10516y.f44640E);
                return C0900B.f3255a;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                ((C1595d0) c0020b.f24o).f5626b = null;
                return C0900B.f3255a;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                int i22 = Build.VERSION.SDK_INT;
                C1990g c1990g = (C1990g) c0020b.f24o;
                if (i22 < 23 || c1990g.f7188n == null || !c1990g.f7190p) {
                    c1989f = new C1989f(c1990g.f7187m, c1990g.f7188n, new C1986c(), c1990g.f7189o, c1990g.f7191q);
                } else {
                    Context context = c1990g.f7187m;
                    File noBackupFilesDir = context.getNoBackupFilesDir();
                    AbstractC5444k.m9027g(noBackupFilesDir, "context.noBackupFilesDir");
                    c1989f = new C1989f(context, new File(noBackupFilesDir, c1990g.f7188n).getAbsolutePath(), new C1986c(), c1990g.f7189o, c1990g.f7191q);
                }
                c1989f.setWriteAheadLoggingEnabled(c1990g.f7193s);
                return c1989f;
            case AbstractC12295c.f51960e /* 15 */:
                C2988h c2988h = (C2988h) c0020b.f24o;
                c2988h.f10800N = null;
                AbstractC1382g.m3011l(c2988h);
                AbstractC1382g.m3010k(c2988h);
                AbstractC1382g.m3009j(c2988h);
                return Boolean.TRUE;
            case 16:
                C2991k c2991k = (C2991k) c0020b.f24o;
                c2991k.f10817J = null;
                AbstractC1382g.m3011l(c2991k);
                AbstractC1382g.m3010k(c2991k);
                AbstractC1382g.m3009j(c2991k);
                return Boolean.TRUE;
            case 17:
                C3709e c3709e = (C3709e) c0020b.f24o;
                ClassLoader classLoader = c3709e.f13442b;
                Enumeration<URL> resources = classLoader.getResources("");
                AbstractC5444k.m9027g(resources, "getResources(...)");
                ArrayList list = Collections.list(resources);
                AbstractC5444k.m9027g(list, "list(...)");
                ArrayList arrayList = new ArrayList();
                int size = list.size();
                int i23 = 0;
                while (true) {
                    AbstractC3594p abstractC3594p = c3709e.f13443c;
                    if (i23 >= size) {
                        Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
                        AbstractC5444k.m9027g(resources2, "getResources(...)");
                        ArrayList list2 = Collections.list(resources2);
                        AbstractC5444k.m9027g(list2, "list(...)");
                        ArrayList arrayList2 = new ArrayList();
                        int size2 = list2.size();
                        int i24 = 0;
                        while (i24 < size2) {
                            Object obj = list2.get(i24);
                            i24++;
                            URL url = (URL) obj;
                            AbstractC5444k.m9025e(url);
                            String url2 = url.toString();
                            AbstractC5444k.m9027g(url2, "toString(...)");
                            if (AbstractC7056w.m12391I0(url2, "jar:file:", false) && (m12356e1 = AbstractC7049p.m12356e1(0, 6, url2, "!")) != -1) {
                                String str = C3565A.f12929n;
                                String substring = url2.substring(4, m12356e1);
                                AbstractC5444k.m9027g(substring, "substring(...)");
                                c0911j = new C0911j(AbstractC3656a.m6782G(abstractC3594p, C2792A.m5112r(new File(URI.create(substring)))), C3709e.f13441e);
                            } else {
                                c0911j = null;
                            }
                            if (c0911j != null) {
                                arrayList2.add(c0911j);
                            }
                        }
                        return AbstractC1147p.m2317c1(arrayList, arrayList2);
                    }
                    Object obj2 = list.get(i23);
                    i23++;
                    URL url3 = (URL) obj2;
                    AbstractC5444k.m9025e(url3);
                    if (AbstractC5444k.m9023c(url3.getProtocol(), "file")) {
                        String str2 = C3565A.f12929n;
                        c0911j2 = new C0911j(abstractC3594p, C2792A.m5112r(new File(url3.toURI())));
                    } else {
                        c0911j2 = null;
                    }
                    if (c0911j2 != null) {
                        arrayList.add(c0911j2);
                    }
                }
                break;
            case 18:
                return Float.valueOf(((C3719g) c0020b.f24o).f13494f.m8386f() * 0.5f);
            case 19:
                AbstractC1382g.m3009j((C4009b) c0020b.f24o);
                return C0900B.f3255a;
            case 20:
                C5140i0 c5140i0 = (C5140i0) c0020b.f24o;
                C10846z c10846z = new C10846z(c5140i0.f20686a.size());
                ArrayList arrayList3 = c5140i0.f20686a;
                int size3 = arrayList3.size();
                for (int i25 = 0; i25 < size3; i25++) {
                    ?? r62 = (C5103P) arrayList3.get(i25);
                    Object obj3 = r62.f20617b;
                    int i26 = r62.f20616a;
                    Object c5101o = obj3 != null ? new C5101O(Integer.valueOf(i26), r62.f20617b) : Integer.valueOf(i26);
                    int m17465d = c10846z.m17465d(c5101o);
                    boolean z9 = m17465d < 0;
                    Object obj4 = z9 ? null : c10846z.f46120c[m17465d];
                    if (obj4 != null) {
                        if (!(obj4 instanceof List) || ((obj4 instanceof InterfaceC5668a) && !(obj4 instanceof InterfaceC5670c))) {
                            r62 = AbstractC1148q.m2348k0(new Object[]{obj4, r62});
                        } else {
                            List m9008b = AbstractC5433A.m9008b(obj4);
                            m9008b.add(r62);
                            r62 = m9008b;
                        }
                    }
                    if (z9) {
                        int i27 = ~m17465d;
                        c10846z.f46119b[i27] = c5101o;
                        c10846z.f46120c[i27] = r62;
                    } else {
                        c10846z.f46120c[m17465d] = r62;
                    }
                }
                return new C5120Y(c10846z);
            case 21:
                return c0020b.m14f();
            case 22:
                Object systemService = ((View) ((C6491A) c0020b.f24o).f26214n).getContext().getSystemService("input_method");
                AbstractC5444k.m9026f(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                return (InputMethodManager) systemService;
            case 23:
                return new BaseInputConnection(((C5180F) c0020b.f24o).f20879a, false);
            case 24:
                return new AbstractC5746c[((InterfaceC9517h[]) c0020b.f24o).length];
            case 25:
                return AbstractC6195S.m10580i((InterfaceC6210d0) c0020b.f24o);
            case 26:
                return (InterfaceC6311m) c0020b.f24o;
            case 27:
                C6516y mo10831v = ((WorkDatabase) c0020b.f24o).mo10831v();
                WorkDatabase_Impl workDatabase_Impl = mo10831v.f26307a;
                workDatabase_Impl.m10812b();
                C6501j c6501j = mo10831v.f26321o;
                C1992i m2170a = c6501j.m2170a();
                try {
                    workDatabase_Impl.m10813c();
                    try {
                        m2170a.m4152b();
                        workDatabase_Impl.m10827q();
                        c6501j.m2173d(m2170a);
                        return C0900B.f3255a;
                    } finally {
                        workDatabase_Impl.m10821k();
                    }
                } catch (Throwable th) {
                    c6501j.m2173d(m2170a);
                    throw th;
                }
            case 28:
                C7060b c7060b = (C7060b) c0020b.f24o;
                InterfaceC7072n interfaceC7072n = c7060b.f28403m;
                Object obj5 = c7060b.f28406p;
                if (obj5 != null) {
                    return interfaceC7072n.mo6690a(c7060b, obj5);
                }
                throw new IllegalArgumentException("Value should be initialized");
        }
        while (true) {
            C7371x c7371x = (C7371x) c0020b.f24o;
            C5707d c5707d6 = c7371x.f30226f;
            synchronized (c5707d6) {
                try {
                    if (c7371x.f30223c) {
                        c5707d = c5707d6;
                    } else {
                        try {
                            c7371x.f30223c = z8;
                        } catch (Throwable th2) {
                            th = th2;
                            c5707d = c5707d6;
                        }
                        try {
                            C5707d c5707d7 = c7371x.f30226f;
                            int i28 = c5707d7.f22632o;
                            if (i28 > 0) {
                                Object[] objArr7 = c5707d7.f22630m;
                                int i29 = 0;
                                while (true) {
                                    C7370w c7370w = (C7370w) objArr7[i29];
                                    C10812C c10812c = c7370w.f30215g;
                                    Object[] objArr8 = c10812c.f46015b;
                                    long[] jArr = c10812c.f46014a;
                                    int length = jArr.length - i8;
                                    c5707d = c5707d6;
                                    if (length >= 0) {
                                        int i30 = 0;
                                        while (true) {
                                            try {
                                                long j8 = jArr[i30];
                                                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i31 = 8;
                                                    int i32 = 8 - ((~(i30 - length)) >>> 31);
                                                    int i33 = 0;
                                                    while (i33 < i32) {
                                                        if ((j8 & 255) < 128) {
                                                            c6 = '\b';
                                                            c7370w.f30209a.mo350c(objArr8[(i30 << 3) + i33]);
                                                        } else {
                                                            c6 = '\b';
                                                        }
                                                        j8 >>= c6;
                                                        i33++;
                                                        i31 = 8;
                                                    }
                                                    if (i32 != i31) {
                                                    }
                                                }
                                                if (i30 != length) {
                                                    i30++;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                c7371x.f30223c = false;
                                                throw th;
                                            }
                                        }
                                    }
                                    c10812c.m17352b();
                                    i29++;
                                    if (i29 < i28) {
                                        c5707d6 = c5707d;
                                        i8 = 2;
                                    }
                                }
                            } else {
                                c5707d = c5707d6;
                            }
                            try {
                                c7371x.f30223c = false;
                            } catch (Throwable th4) {
                                th = th4;
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            c5707d = c5707d6;
                        }
                    }
                    c0020b = this;
                    if (!C7371x.m12755a((C7371x) c0020b.f24o)) {
                        return C0900B.f3255a;
                    }
                    i8 = 2;
                    z8 = true;
                } catch (Throwable th6) {
                    th = th6;
                    c5707d = c5707d6;
                }
            }
        }
    }
}
