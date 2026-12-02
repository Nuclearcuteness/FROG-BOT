package p025C7;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import p002A1.C0027a;
import p009B0.C0309z;
import p016B7.AbstractC0387c;
import p042E7.C0937j;
import p051F7.AbstractC1161d;
import p051F7.AbstractC1163f;
import p051F7.C1164g;
import p051F7.C1165h;
import p068H7.C1497g;
import p136P7.AbstractC3580b;
import p136P7.InterfaceC3573I;
import p188W.C5144k0;
import p195W6.AbstractC5444k;
import p247c4.C6494c;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p442z0.AbstractC12295c;
import p449z7.AbstractC12474H;
import p449z7.AbstractC12477K;
import p449z7.AbstractC12500u;
import p449z7.C12472F;
import p449z7.C12475I;
import p449z7.C12476J;
import p449z7.C12483d;
import p449z7.C12484e;
import p449z7.C12485f;
import p449z7.C12486g;
import p449z7.C12487h;
import p449z7.C12503x;
import p449z7.C12505z;
import p449z7.EnumC12471E;
import p449z7.InterfaceC12467A;

/* renamed from: C7.b */
/* loaded from: classes.dex */
public final class C0470b implements InterfaceC12467A {

    /* renamed from: a */
    public final C12486g f1648a;

    public C0470b(C12486g c12486g) {
        this.f1648a = c12486g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x060c  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x03b2  */
    @Override // p449z7.InterfaceC12467A
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C12476J mo1178a(C1164g c1164g) {
        C12476J c12476j;
        long j8;
        int i8;
        Date date;
        long j9;
        long j10;
        Date date2;
        Date date3;
        String str;
        String str2;
        String str3;
        C0937j c0937j;
        C6494c c6494c;
        String str4;
        String str5;
        Date date4;
        long j11;
        long j12;
        long j13;
        long j14;
        int i9;
        long j15;
        String str6;
        String str7;
        int i10;
        C1497g c1497g;
        C12486g c12486g;
        C0937j c0937j2;
        AbstractC12477K abstractC12477K;
        C0309z c0309z;
        C0471c c0471c;
        C0471c m1200e;
        C0471c c0471c2;
        AbstractC12477K abstractC12477K2;
        C0937j c0937j3 = c1164g.f3967a;
        C12486g c12486g2 = this.f1648a;
        if (c12486g2 != null) {
            C1497g c1497g2 = c1164g.f3971e;
            AbstractC5444k.m9028h(c1497g2, "request");
            C12505z c12505z = (C12505z) c1497g2.f5254b;
            try {
                C0474f m1201i = c12486g2.f52654m.m1201i(AbstractC12474H.m19729i(c12505z));
                if (m1201i == null) {
                    c12476j = null;
                } else {
                    try {
                        C12484e c12484e = new C12484e(m1201i.m1191c(0));
                        C12503x c12503x = c12484e.f52643b;
                        String str8 = c12484e.f52644c;
                        C12505z c12505z2 = c12484e.f52642a;
                        C12503x c12503x2 = c12484e.f52648g;
                        String m19768a = c12503x2.m19768a("Content-Type");
                        String m19768a2 = c12503x2.m19768a("Content-Length");
                        C12472F c12472f = new C12472F();
                        AbstractC5444k.m9028h(c12505z2, "url");
                        c12472f.f52579a = c12505z2;
                        c12472f.m19717g(str8, null);
                        c12472f.m19716f(c12503x);
                        C1497g m19712b = c12472f.m19712b();
                        C12475I c12475i = new C12475I();
                        c12475i.f52587a = m19712b;
                        EnumC12471E enumC12471E = c12484e.f52645d;
                        AbstractC5444k.m9028h(enumC12471E, "protocol");
                        c12475i.f52588b = enumC12471E;
                        c12475i.f52589c = c12484e.f52646e;
                        String str9 = c12484e.f52647f;
                        AbstractC5444k.m9028h(str9, "message");
                        c12475i.f52590d = str9;
                        c12475i.m19736c(c12503x2);
                        c12475i.f52593g = new C12483d(m1201i, m19768a, m19768a2);
                        c12475i.f52591e = c12484e.f52649h;
                        c12475i.f52597k = c12484e.f52650i;
                        c12475i.f52598l = c12484e.f52651j;
                        c12476j = c12475i.m19735a();
                        if (c12505z2.equals(c12505z) && str8.equals((String) c1497g2.f5256d)) {
                            Set<String> m19733m = AbstractC12474H.m19733m(c12476j.f52605r);
                            if (!(m19733m instanceof Collection) || !m19733m.isEmpty()) {
                                for (String str10 : m19733m) {
                                    if (!c12503x.m19773m(str10).equals(((C12503x) c1497g2.f5255c).m19773m(str10))) {
                                    }
                                }
                            }
                        }
                        AbstractC12477K abstractC12477K3 = c12476j.f52606s;
                        if (abstractC12477K3 != null) {
                            AbstractC0387c.m934d(abstractC12477K3);
                        }
                    } catch (IOException unused) {
                        AbstractC0387c.m934d(m1201i);
                    }
                }
            } catch (IOException unused2) {
            }
            long currentTimeMillis = System.currentTimeMillis();
            C1497g c1497g3 = c1164g.f3971e;
            AbstractC5444k.m9028h(c1497g3, "request");
            if (c12476j == null) {
                j9 = c12476j.f52610w;
                j10 = c12476j.f52611x;
                C12503x c12503x3 = c12476j.f52605r;
                int size = c12503x3.size();
                int i11 = 0;
                date = null;
                date2 = null;
                date3 = null;
                str = null;
                str2 = null;
                str3 = null;
                int i12 = -1;
                while (i11 < size) {
                    String m19769h = c12503x3.m19769h(i11);
                    long j16 = currentTimeMillis;
                    String m19772l = c12503x3.m19772l(i11);
                    int i13 = i11;
                    if (AbstractC7056w.m12384B0(m19769h, "Date", true)) {
                        str3 = m19772l;
                        date = AbstractC1161d.m2369a(m19772l);
                    } else if (AbstractC7056w.m12384B0(m19769h, "Expires", true)) {
                        date3 = AbstractC1161d.m2369a(m19772l);
                    } else if (AbstractC7056w.m12384B0(m19769h, "Last-Modified", true)) {
                        str2 = m19772l;
                        date2 = AbstractC1161d.m2369a(m19772l);
                    } else if (AbstractC7056w.m12384B0(m19769h, "ETag", true)) {
                        str = m19772l;
                    } else if (AbstractC7056w.m12384B0(m19769h, "Age", true)) {
                        i12 = AbstractC0387c.m956z(-1, m19772l);
                    }
                    i11 = i13 + 1;
                    currentTimeMillis = j16;
                }
                j8 = currentTimeMillis;
                i8 = i12;
            } else {
                j8 = currentTimeMillis;
                i8 = -1;
                date = null;
                j9 = 0;
                j10 = 0;
                date2 = null;
                date3 = null;
                str = null;
                str2 = null;
                str3 = null;
            }
            if (c12476j != null) {
                c0937j = null;
                c6494c = new C6494c(c1497g3, c0937j);
            } else {
                c0937j = null;
                if (((C12505z) c1497g3.f5254b).f52741j && c12476j.f52604q == null) {
                    c6494c = new C6494c(c1497g3, c0937j);
                } else if (AbstractC12295c.m19549z(c1497g3, c12476j)) {
                    C12487h m3220f = c1497g3.m3220f();
                    if (!m3220f.f52657a && ((C12503x) c1497g3.f5255c).m19768a("If-Modified-Since") == null && ((C12503x) c1497g3.f5255c).m19768a("If-None-Match") == null) {
                        C12487h m19738b = c12476j.m19738b();
                        if (date != null) {
                            str4 = "If-Modified-Since";
                            str5 = "If-None-Match";
                            date4 = date;
                            j11 = j9;
                            j12 = Math.max(0L, j10 - date.getTime());
                        } else {
                            str4 = "If-Modified-Since";
                            str5 = "If-None-Match";
                            date4 = date;
                            j11 = j9;
                            j12 = 0;
                        }
                        if (i8 != -1) {
                            j12 = Math.max(j12, TimeUnit.SECONDS.toMillis(i8));
                        }
                        long j17 = j12 + (j10 - j11) + (j8 - j10);
                        int i14 = c12476j.m19738b().f52659c;
                        if (i14 != -1) {
                            j14 = TimeUnit.SECONDS.toMillis(i14);
                        } else if (date3 != null) {
                            if (date4 != null) {
                                j10 = date4.getTime();
                            }
                            j14 = date3.getTime() - j10;
                            if (j14 <= 0) {
                                j14 = 0;
                            }
                        } else {
                            if (date2 == null || ((C12505z) c12476j.f52600m.f5254b).m19792g() != null) {
                                j13 = 0;
                            } else {
                                long time = (date4 != null ? date4.getTime() : j11) - date2.getTime();
                                j13 = 0;
                                if (time > 0) {
                                    j14 = time / 10;
                                    i9 = m3220f.f52659c;
                                    if (i9 != -1) {
                                        j15 = j17;
                                        j14 = Math.min(j14, TimeUnit.SECONDS.toMillis(i9));
                                    } else {
                                        j15 = j17;
                                    }
                                    int i15 = m3220f.f52665i;
                                    long millis = i15 != -1 ? TimeUnit.SECONDS.toMillis(i15) : j13;
                                    if (!m19738b.f52663g && (i10 = m3220f.f52664h) != -1) {
                                        j13 = TimeUnit.SECONDS.toMillis(i10);
                                    }
                                    if (!m19738b.f52657a) {
                                        long j18 = j15 + millis;
                                        if (j18 < j14 + j13) {
                                            C12475I m19740i = c12476j.m19740i();
                                            if (j18 >= j14) {
                                                m19740i.f52592f.m8398b("Warning", "110 HttpURLConnection \"Response is stale\"");
                                            }
                                            if (j15 > 86400000 && c12476j.m19738b().f52659c == -1 && date3 == null) {
                                                m19740i.f52592f.m8398b("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                                            }
                                            c6494c = new C6494c((Object) null, m19740i.m19735a());
                                            c0937j = null;
                                        }
                                    }
                                    if (str != null) {
                                        str7 = str;
                                        str6 = str5;
                                    } else if (date2 != null) {
                                        str6 = str4;
                                        str7 = str2;
                                    } else if (date4 != null) {
                                        str6 = str4;
                                        str7 = str3;
                                    } else {
                                        c0937j = null;
                                        c6494c = new C6494c(c1497g3, c0937j);
                                    }
                                    C5144k0 m19770j = ((C12503x) c1497g3.f5255c).m19770j();
                                    AbstractC5444k.m9025e(str7);
                                    m19770j.m8400d(str6, str7);
                                    C12472F m3225k = c1497g3.m3225k();
                                    m3225k.m19716f(m19770j.m8404h());
                                    c6494c = new C6494c(m3225k.m19712b(), c12476j);
                                    c0937j = null;
                                }
                            }
                            j14 = j13;
                            i9 = m3220f.f52659c;
                            if (i9 != -1) {
                            }
                            int i152 = m3220f.f52665i;
                            if (i152 != -1) {
                            }
                            if (!m19738b.f52663g) {
                                j13 = TimeUnit.SECONDS.toMillis(i10);
                            }
                            if (!m19738b.f52657a) {
                            }
                            if (str != null) {
                            }
                            C5144k0 m19770j2 = ((C12503x) c1497g3.f5255c).m19770j();
                            AbstractC5444k.m9025e(str7);
                            m19770j2.m8400d(str6, str7);
                            C12472F m3225k2 = c1497g3.m3225k();
                            m3225k2.m19716f(m19770j2.m8404h());
                            c6494c = new C6494c(m3225k2.m19712b(), c12476j);
                            c0937j = null;
                        }
                        j13 = 0;
                        i9 = m3220f.f52659c;
                        if (i9 != -1) {
                        }
                        int i1522 = m3220f.f52665i;
                        if (i1522 != -1) {
                        }
                        if (!m19738b.f52663g) {
                        }
                        if (!m19738b.f52657a) {
                        }
                        if (str != null) {
                        }
                        C5144k0 m19770j22 = ((C12503x) c1497g3.f5255c).m19770j();
                        AbstractC5444k.m9025e(str7);
                        m19770j22.m8400d(str6, str7);
                        C12472F m3225k22 = c1497g3.m3225k();
                        m3225k22.m19716f(m19770j22.m8404h());
                        c6494c = new C6494c(m3225k22.m19712b(), c12476j);
                        c0937j = null;
                    } else {
                        c0937j = null;
                        c6494c = new C6494c(c1497g3, c0937j);
                    }
                } else {
                    c6494c = new C6494c(c1497g3, c0937j);
                }
            }
            if (((C1497g) c6494c.f26220m) != null && c1497g3.m3220f().f52666j) {
                c6494c = new C6494c(c0937j, c0937j);
            }
            c1497g = (C1497g) c6494c.f26220m;
            C12476J c12476j2 = (C12476J) c6494c.f26221n;
            c12486g = this.f1648a;
            if (c12486g != null) {
                synchronized (c12486g) {
                }
            }
            c0937j2 = c0937j3 == null ? c0937j3 : c0937j;
            if (c0937j2 != null) {
                AbstractC12500u abstractC12500u = c0937j2.f3338q;
            }
            if (c12476j != null && c12476j2 == null && (abstractC12477K2 = c12476j.f52606s) != null) {
                AbstractC0387c.m934d(abstractC12477K2);
            }
            if (c1497g != null && c12476j2 == null) {
                ArrayList arrayList = new ArrayList(20);
                C1497g c1497g4 = c1164g.f3971e;
                AbstractC5444k.m9028h(c1497g4, "request");
                C12476J c12476j3 = new C12476J(c1497g4, EnumC12471E.HTTP_1_1, "Unsatisfiable Request (only-if-cached)", 504, null, new C12503x((String[]) arrayList.toArray(new String[0])), AbstractC0387c.f1315c, null, null, null, -1L, System.currentTimeMillis(), null);
                AbstractC5444k.m9028h(c0937j3, "call");
                return c12476j3;
            }
            if (c1497g != null) {
                AbstractC5444k.m9025e(c12476j2);
                C12475I m19740i2 = c12476j2.m19740i();
                C12476J m25d = C0027a.m25d(c12476j2);
                C12475I.m19734b("cacheResponse", m25d);
                m19740i2.f52595i = m25d;
                C12476J m19735a = m19740i2.m19735a();
                AbstractC5444k.m9028h(c0937j3, "call");
                return m19735a;
            }
            if (c12476j2 != null) {
                AbstractC5444k.m9028h(c0937j3, "call");
            } else if (this.f1648a != null) {
                AbstractC5444k.m9028h(c0937j3, "call");
            }
            try {
                C12476J m2381b = c1164g.m2381b(c1497g);
                if (c12476j2 != null) {
                    if (m2381b.f52603p == 304) {
                        C12475I m19740i3 = c12476j2.m19740i();
                        C12503x c12503x4 = c12476j2.f52605r;
                        C12503x c12503x5 = m2381b.f52605r;
                        ArrayList arrayList2 = new ArrayList(20);
                        int size2 = c12503x4.size();
                        for (int i16 = 0; i16 < size2; i16++) {
                            String m19769h2 = c12503x4.m19769h(i16);
                            String m19772l2 = c12503x4.m19772l(i16);
                            if ((!"Warning".equalsIgnoreCase(m19769h2) || !AbstractC7056w.m12391I0(m19772l2, "1", false)) && ("Content-Length".equalsIgnoreCase(m19769h2) || "Content-Encoding".equalsIgnoreCase(m19769h2) || "Content-Type".equalsIgnoreCase(m19769h2) || !C0027a.m30l(m19769h2) || c12503x5.m19768a(m19769h2) == null)) {
                                AbstractC5444k.m9028h(m19769h2, "name");
                                AbstractC5444k.m9028h(m19772l2, "value");
                                arrayList2.add(m19769h2);
                                arrayList2.add(AbstractC7049p.m12333E1(m19772l2).toString());
                            }
                        }
                        int size3 = c12503x5.size();
                        for (int i17 = 0; i17 < size3; i17++) {
                            String m19769h3 = c12503x5.m19769h(i17);
                            if (!"Content-Length".equalsIgnoreCase(m19769h3) && !"Content-Encoding".equalsIgnoreCase(m19769h3) && !"Content-Type".equalsIgnoreCase(m19769h3) && C0027a.m30l(m19769h3)) {
                                String m19772l3 = c12503x5.m19772l(i17);
                                AbstractC5444k.m9028h(m19769h3, "name");
                                AbstractC5444k.m9028h(m19772l3, "value");
                                arrayList2.add(m19769h3);
                                arrayList2.add(AbstractC7049p.m12333E1(m19772l3).toString());
                            }
                        }
                        m19740i3.m19736c(new C12503x((String[]) arrayList2.toArray(new String[0])));
                        m19740i3.f52597k = m2381b.f52610w;
                        m19740i3.f52598l = m2381b.f52611x;
                        C12476J m25d2 = C0027a.m25d(c12476j2);
                        C12475I.m19734b("cacheResponse", m25d2);
                        m19740i3.f52595i = m25d2;
                        C12476J m25d3 = C0027a.m25d(m2381b);
                        C12475I.m19734b("networkResponse", m25d3);
                        m19740i3.f52594h = m25d3;
                        C12476J m19735a2 = m19740i3.m19735a();
                        AbstractC12477K abstractC12477K4 = m2381b.f52606s;
                        AbstractC5444k.m9025e(abstractC12477K4);
                        abstractC12477K4.close();
                        C12486g c12486g3 = this.f1648a;
                        AbstractC5444k.m9025e(c12486g3);
                        c12486g3.m19760e();
                        this.f1648a.getClass();
                        C12484e c12484e2 = new C12484e(m19735a2);
                        AbstractC12477K abstractC12477K5 = c12476j2.f52606s;
                        AbstractC5444k.m9026f(abstractC12477K5, "null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody");
                        try {
                            C0471c m1190b = ((C12483d) abstractC12477K5).m19754q().m1190b();
                            if (m1190b != null) {
                                try {
                                    c12484e2.m19757c(m1190b);
                                    m1190b.m1180b();
                                } catch (IOException unused3) {
                                    c0471c2 = m1190b;
                                    if (c0471c2 != 0) {
                                        try {
                                            c0471c2.m1179a();
                                        } catch (IOException unused4) {
                                        }
                                    }
                                    AbstractC5444k.m9028h(c0937j3, "call");
                                    return m19735a2;
                                }
                            }
                        } catch (IOException unused5) {
                            c0471c2 = c0937j;
                        }
                        AbstractC5444k.m9028h(c0937j3, "call");
                        return m19735a2;
                    }
                    AbstractC12477K abstractC12477K6 = c12476j2.f52606s;
                    if (abstractC12477K6 != null) {
                        AbstractC0387c.m934d(abstractC12477K6);
                    }
                }
                C12475I m19740i4 = m2381b.m19740i();
                C12476J m25d4 = C0027a.m25d(c12476j2);
                C12475I.m19734b("cacheResponse", m25d4);
                m19740i4.f52595i = m25d4;
                C12476J m25d5 = C0027a.m25d(m2381b);
                C12475I.m19734b("networkResponse", m25d5);
                m19740i4.f52594h = m25d5;
                C12476J m19735a3 = m19740i4.m19735a();
                if (this.f1648a != null) {
                    if (AbstractC1163f.m2378a(m19735a3) && AbstractC12295c.m19549z(c1497g, m19735a3)) {
                        C12486g c12486g4 = this.f1648a;
                        c12486g4.getClass();
                        C1497g c1497g5 = m19735a3.f52600m;
                        String str11 = (String) c1497g5.f5256d;
                        AbstractC5444k.m9028h(str11, "method");
                        if (!str11.equals("POST") && !str11.equals("PATCH") && !str11.equals("PUT") && !str11.equals("DELETE") && !str11.equals("MOVE")) {
                            if (str11.equals("GET") && !AbstractC12474H.m19733m(m19735a3.f52605r).contains("*")) {
                                C12484e c12484e3 = new C12484e(m19735a3);
                                try {
                                    C0476h c0476h = c12486g4.f52654m;
                                    String m19729i = AbstractC12474H.m19729i((C12505z) c1497g5.f5254b);
                                    C7047n c7047n = C0476h.f1672E;
                                    m1200e = c0476h.m1200e(-1L, m19729i);
                                } catch (IOException unused6) {
                                    c0471c = c0937j;
                                }
                                if (m1200e != null) {
                                    try {
                                        c12484e3.m19757c(m1200e);
                                        C0309z c0309z2 = new C0309z();
                                        c0309z2.f1006e = c12486g4;
                                        c0309z2.f1003b = m1200e;
                                        InterfaceC3573I m1186h = m1200e.m1186h(1);
                                        c0309z2.f1004c = m1186h;
                                        c0309z2.f1005d = new C12485f(c12486g4, c0309z2, m1186h);
                                        c0309z = c0309z2;
                                    } catch (IOException unused7) {
                                        c0471c = m1200e;
                                        if (c0471c != 0) {
                                            c0471c.m1179a();
                                        }
                                        c0309z = c0937j;
                                        if (c0309z != 0) {
                                        }
                                        if (c12476j2 != null) {
                                        }
                                        return m19735a3;
                                    }
                                    if (c0309z != 0) {
                                        C12485f c12485f = (C12485f) c0309z.f1005d;
                                        AbstractC12477K abstractC12477K7 = m19735a3.f52606s;
                                        AbstractC5444k.m9025e(abstractC12477K7);
                                        C0469a c0469a = new C0469a(abstractC12477K7.mo2384l(), c0309z, AbstractC3580b.m6624b(c12485f));
                                        String m19737c = C12476J.m19737c("Content-Type", m19735a3);
                                        long mo2382e = m19735a3.f52606s.mo2382e();
                                        C12475I m19740i5 = m19735a3.m19740i();
                                        m19740i5.f52593g = new C1165h(m19737c, mo2382e, AbstractC3580b.m6625c(c0469a), 0);
                                        m19735a3 = m19740i5.m19735a();
                                    }
                                    if (c12476j2 != null) {
                                        AbstractC5444k.m9028h(c0937j3, "call");
                                    }
                                    return m19735a3;
                                }
                            }
                            c0309z = c0937j;
                            if (c0309z != 0) {
                            }
                            if (c12476j2 != null) {
                            }
                            return m19735a3;
                        }
                        c12486g4.m19759c(c1497g5);
                        c0309z = c0937j;
                        if (c0309z != 0) {
                        }
                        if (c12476j2 != null) {
                        }
                        return m19735a3;
                    }
                    String str12 = (String) c1497g.f5256d;
                    AbstractC5444k.m9028h(str12, "method");
                    if (str12.equals("POST") || str12.equals("PATCH") || str12.equals("PUT") || str12.equals("DELETE") || str12.equals("MOVE")) {
                        try {
                            this.f1648a.m19759c(c1497g);
                        } catch (IOException unused8) {
                        }
                    }
                }
                return m19735a3;
            } catch (Throwable th) {
                if (c12476j != null && (abstractC12477K = c12476j.f52606s) != null) {
                    AbstractC0387c.m934d(abstractC12477K);
                }
                throw th;
            }
        }
        c12476j = null;
        long currentTimeMillis2 = System.currentTimeMillis();
        C1497g c1497g32 = c1164g.f3971e;
        AbstractC5444k.m9028h(c1497g32, "request");
        if (c12476j == null) {
        }
        if (c12476j != null) {
        }
        if (((C1497g) c6494c.f26220m) != null) {
            c6494c = new C6494c(c0937j, c0937j);
        }
        c1497g = (C1497g) c6494c.f26220m;
        C12476J c12476j22 = (C12476J) c6494c.f26221n;
        c12486g = this.f1648a;
        if (c12486g != null) {
        }
        if (c0937j3 == null) {
        }
        if (c0937j2 != null) {
        }
        if (c12476j != null) {
            AbstractC0387c.m934d(abstractC12477K2);
        }
        if (c1497g != null) {
        }
        if (c1497g != null) {
        }
    }
}
