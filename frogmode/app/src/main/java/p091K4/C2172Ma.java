package p091K4;

import com.anilili.data.model.EpisodeItem;
import java.util.List;
import p039E4.C0827c;
import p039E4.C0853p;
import p039E4.C0854p0;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0914m;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p050F6.AbstractC1148q;
import p050F6.C1127I;
import p109M4.C3057n0;
import p125O4.C3467y0;
import p150R4.AbstractC3780G1;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p202X4.C5664j;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p277g0.C7368u;
import p342n0.C10257p;
import p342n0.InterfaceC10251j;
import p445z3.C12363D;

/* renamed from: K4.Ma */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2172Ma implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f7901m;

    /* renamed from: n */
    public final /* synthetic */ int f7902n;

    /* renamed from: o */
    public final /* synthetic */ Object f7903o;

    public /* synthetic */ C2172Ma(int i8, Object obj, int i9) {
        this.f7901m = i9;
        this.f7902n = i8;
        this.f7903o = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0119, code lost:
    
        r0 = null;
     */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo350c(Object obj) {
        Object m7903z;
        C7045l m12323b;
        String str;
        String sb;
        C0900B c0900b = C0900B.f3255a;
        Object obj2 = this.f7903o;
        int i8 = this.f7902n;
        switch (this.f7901m) {
            case 0:
                C2241Ra c2241Ra = (C2241Ra) obj2;
                C0911j c0911j = (C0911j) obj;
                AbstractC5444k.m9028h(c0911j, "<destruct>");
                String str2 = (String) c0911j.f3268m;
                try {
                    m7903z = c2241Ra.m4400i(((C2144Ka) c0911j.f3269n).f7772a, str2);
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                Throwable m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    C3057n0.f11008a.m5419t("RareAnimes resolve failed ep=" + i8 + " lang=" + str2, m1988a);
                }
                break;
            case 1:
                C7045l c7045l = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l, "anchor");
                C7047n c7047n = AbstractC2017B9.f7277a;
                String m4164d = AbstractC2017B9.m4164d(c7045l.m12319c(), "href");
                if (AbstractC7049p.m12354c1(m4164d)) {
                    m4164d = null;
                }
                if (m4164d != null) {
                    String m4161a = AbstractC2017B9.m4161a((String) obj2, m4164d);
                    AbstractC5444k.m9028h(m4161a, "url");
                    if (AbstractC7049p.m12340O0(m4161a, "/redirect/", true) && (m12323b = C2048Dc.f7433j.m12323b(m4161a, 0)) != null && (str = (String) ((C1127I) m12323b.m12317a()).get(1)) != null) {
                        String m12336H1 = AbstractC7049p.m12336H1(str, '=');
                        StringBuilder sb2 = new StringBuilder(m12336H1.length());
                        int i9 = 0;
                        int i10 = 0;
                        int i11 = 0;
                        while (true) {
                            if (i9 < m12336H1.length()) {
                                char charAt = m12336H1.charAt(i9);
                                if (charAt == '-') {
                                    charAt = '+';
                                } else if (charAt == '_') {
                                    charAt = '/';
                                }
                                int m12351Z0 = AbstractC7049p.m12351Z0("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", charAt, 0, 6);
                                if (m12351Z0 < 0) {
                                    break;
                                } else {
                                    i10 = (i10 << 6) | m12351Z0;
                                    int i12 = i11 + 6;
                                    if (i12 >= 8) {
                                        i11 -= 2;
                                        sb2.append((char) ((i10 >> i11) & 255));
                                    } else {
                                        i11 = i12;
                                    }
                                    i9++;
                                }
                            } else {
                                if (sb2.length() <= 0) {
                                    sb2 = null;
                                }
                                if (sb2 != null) {
                                    sb = sb2.toString();
                                }
                            }
                        }
                        if (sb != null) {
                            if (!AbstractC7056w.m12391I0(sb, "http://", true) && !AbstractC7056w.m12391I0(sb, "https://", true)) {
                                sb = null;
                            }
                            if (sb != null) {
                                m4161a = sb;
                            }
                        }
                    }
                    C7047n c7047n2 = C2048Dc.f7424a;
                    if (C2048Dc.m4216b(m4161a)) {
                        break;
                    }
                }
                break;
            case 2:
                C0827c c0827c = (C0827c) obj;
                AbstractC5444k.m9028h(c0827c, "list");
                C0853p.f3034a.m1918n(c0827c.f2971a, (C0854p0) obj2, !AbstractC3780G1.m7022f0(c0827c, i8));
                break;
            case 3:
                InterfaceC10251j interfaceC10251j = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j, "$this$focusProperties");
                if (i8 == 0) {
                    interfaceC10251j.mo3058g(C10257p.f43721c);
                }
                if (i8 == AbstractC1148q.m2344g0((List) obj2)) {
                    interfaceC10251j.mo3052a(C10257p.f43721c);
                    break;
                }
                break;
            case 4:
                EpisodeItem episodeItem = (EpisodeItem) obj;
                AbstractC5444k.m9028h(episodeItem, "episode");
                C3467y0 c3467y0 = C3467y0.f12539a;
                break;
            case 5:
                C7368u c7368u = (C7368u) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    c7368u.remove(Integer.valueOf(i8));
                    break;
                } else {
                    c7368u.put(Integer.valueOf(i8), Boolean.TRUE);
                    break;
                }
            case 6:
                AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
                AbstractC5444k.m9028h(abstractC1006T, "$this$layout");
                AbstractC1006T.m2108d((-i8) / 2, 0, abstractC1006T, (AbstractC1007U) obj2);
                break;
            default:
                int intValue = ((Integer) obj).intValue();
                if (intValue != i8) {
                    C12363D.m19579p((C12363D) obj2, C5664j.m9465a(intValue, null), null, 6);
                    break;
                }
                break;
        }
        return c0900b;
    }

    public /* synthetic */ C2172Ma(Object obj, int i8, int i9) {
        this.f7901m = i9;
        this.f7903o = obj;
        this.f7902n = i8;
    }
}
