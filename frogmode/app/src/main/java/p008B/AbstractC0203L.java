package p008B;

import android.content.ContentProviderClient;
import android.content.res.TypedArray;
import android.drm.DrmManagerClient;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import p017C.C0421u;
import p017C.InterfaceC0425y;
import p053G0.C1183h;
import p053G0.InterfaceC1180e;
import p055G2.AbstractC1226k;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1398o;
import p062H0.C1351G;
import p062H0.C1373b0;
import p062H0.C1411u0;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5144k0;
import p188W.C5150n0;
import p188W.C5155q;
import p188W.C5173z;
import p195W6.AbstractC5444k;
import p206Y.C5707d;
import p213Y6.AbstractC5779a;
import p261e0.C6928a;
import p295i0.AbstractC7737p;
import p342n0.C10257p;
import p359p0.C10548x;

/* renamed from: B.L */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0203L {
    /* renamed from: A */
    public static /* synthetic */ String m496A(int i8) {
        if (i8 == 1) {
            return "REPLACE";
        }
        if (i8 == 2) {
            return "KEEP";
        }
        if (i8 == 3) {
            return "APPEND";
        }
        if (i8 == 4) {
            return "APPEND_OR_REPLACE";
        }
        throw null;
    }

    /* renamed from: B */
    public static /* synthetic */ String m497B(int i8) {
        return i8 != 1 ? i8 != 2 ? i8 != 3 ? i8 != 4 ? i8 != 5 ? "null" : "Idle" : "LookaheadLayingOut" : "LayingOut" : "LookaheadMeasuring" : "Measuring";
    }

    /* renamed from: C */
    public static /* synthetic */ String m498C(int i8) {
        switch (i8) {
            case 1:
                return "NOT_REQUIRED";
            case 2:
                return "CONNECTED";
            case 3:
                return "UNMETERED";
            case 4:
                return "NOT_ROAMING";
            case 5:
                return "METERED";
            case 6:
                return "TEMPORARILY_UNMETERED";
            default:
                return "null";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [G0.e, H0.n] */
    /* renamed from: a */
    public static Object m500a(InterfaceC1180e interfaceC1180e, C1183h c1183h) {
        C1373b0 c1373b0;
        AbstractC7737p abstractC7737p = ((AbstractC7737p) interfaceC1180e).f31625m;
        boolean z8 = abstractC7737p.f31637y;
        if (!z8) {
            AbstractC5779a.m9576T("ModifierLocal accessed from an unattached node");
            throw null;
        }
        if (!z8) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        AbstractC7737p abstractC7737p2 = abstractC7737p.f31629q;
        C1351G m3016q = AbstractC1382g.m3016q(interfaceC1180e);
        while (m3016q != null) {
            if ((((AbstractC7737p) m3016q.f4651J.f4811f).f31628p & 32) != 0) {
                while (abstractC7737p2 != null) {
                    if ((abstractC7737p2.f31627o & 32) != 0) {
                        AbstractC1398o abstractC1398o = abstractC7737p2;
                        ?? r3 = 0;
                        while (abstractC1398o != 0) {
                            if (abstractC1398o instanceof InterfaceC1180e) {
                                InterfaceC1180e interfaceC1180e2 = (InterfaceC1180e) abstractC1398o;
                                if (interfaceC1180e2.mo879j().mo2389m(c1183h)) {
                                    return interfaceC1180e2.mo879j().mo2390t(c1183h);
                                }
                            } else if ((abstractC1398o.f31627o & 32) != 0 && (abstractC1398o instanceof AbstractC1398o)) {
                                AbstractC7737p abstractC7737p3 = abstractC1398o.f4900A;
                                int i8 = 0;
                                abstractC1398o = abstractC1398o;
                                r3 = r3;
                                while (abstractC7737p3 != null) {
                                    if ((abstractC7737p3.f31627o & 32) != 0) {
                                        i8++;
                                        r3 = r3;
                                        if (i8 == 1) {
                                            abstractC1398o = abstractC7737p3;
                                        } else {
                                            if (r3 == 0) {
                                                r3 = new C5707d(new AbstractC7737p[16]);
                                            }
                                            if (abstractC1398o != 0) {
                                                r3.m9502b(abstractC1398o);
                                                abstractC1398o = 0;
                                            }
                                            r3.m9502b(abstractC7737p3);
                                        }
                                    }
                                    abstractC7737p3 = abstractC7737p3.f31630r;
                                    abstractC1398o = abstractC1398o;
                                    r3 = r3;
                                }
                                if (i8 == 1) {
                                }
                            }
                            abstractC1398o = AbstractC1382g.m3003d(r3);
                        }
                    }
                    abstractC7737p2 = abstractC7737p2.f31629q;
                }
            }
            m3016q = m3016q.m2879s();
            abstractC7737p2 = (m3016q == null || (c1373b0 = m3016q.f4651J) == null) ? null : (C1411u0) c1373b0.f4810e;
        }
        return c1183h.f4016a.mo15a();
    }

    /* renamed from: b */
    public static /* synthetic */ void m501b(InterfaceC0425y interfaceC0425y, Object obj, InterfaceC5045f interfaceC5045f, int i8) {
        if ((i8 & 1) != 0) {
            obj = null;
        }
        interfaceC0425y.mo986a(obj, null, interfaceC5045f);
    }

    /* renamed from: c */
    public static /* synthetic */ void m502c(InterfaceC0425y interfaceC0425y, int i8, InterfaceC5042c interfaceC5042c, C6928a c6928a, int i9) {
        if ((i9 & 2) != 0) {
            interfaceC5042c = null;
        }
        interfaceC0425y.mo988c(i8, interfaceC5042c, C0421u.f1471p, c6928a);
    }

    /* renamed from: d */
    public static int m503d(int i8, int i9, String str) {
        return (str.hashCode() + i8) * i9;
    }

    /* renamed from: e */
    public static C5144k0 m504e(float f8, float f9) {
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(f8, f9);
        return c5144k0;
    }

    /* renamed from: f */
    public static C5150n0 m505f(long j8, C5173z c5173z) {
        return c5173z.mo8381a(new C10548x(j8));
    }

    /* renamed from: g */
    public static Object m506g(int i8, int i9, C5155q c5155q) {
        c5155q.m8506Y(i8);
        c5155q.m8506Y(i9);
        return c5155q.m8497O();
    }

    /* renamed from: h */
    public static Object m507h(int i8, C5155q c5155q, boolean z8) {
        c5155q.m8536q(z8);
        c5155q.m8506Y(i8);
        return c5155q.m8497O();
    }

    /* renamed from: i */
    public static String m508i(char c6, String str, String str2) {
        return str + str2 + c6;
    }

    /* renamed from: j */
    public static String m509j(int i8, int i9, String str, String str2) {
        return str + i8 + str2 + i9;
    }

    /* renamed from: k */
    public static String m510k(int i8, int i9, String str, String str2, String str3) {
        return str + i8 + str2 + i9 + str3;
    }

    /* renamed from: l */
    public static String m511l(int i8, String str) {
        return i8 + str;
    }

    /* renamed from: m */
    public static String m512m(long j8, String str, String str2) {
        return str + j8 + str2;
    }

    /* renamed from: n */
    public static String m513n(String str, int i8, String str2) {
        return str + i8 + str2;
    }

    /* renamed from: o */
    public static String m514o(StringBuilder sb, int i8, String str) {
        sb.append(i8);
        sb.append(str);
        return sb.toString();
    }

    /* renamed from: p */
    public static String m515p(StringBuilder sb, String str, String str2, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    /* renamed from: q */
    public static String m516q(Locale locale, String str, String str2, Locale locale2, String str3) {
        AbstractC5444k.m9027g(locale, str);
        String lowerCase = str2.toLowerCase(locale2);
        AbstractC5444k.m9027g(lowerCase, str3);
        return lowerCase;
    }

    /* renamed from: r */
    public static StringBuilder m517r(int i8, int i9, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i8);
        sb.append(str2);
        sb.append(i9);
        sb.append(str3);
        return sb;
    }

    /* renamed from: s */
    public static StringBuilder m518s(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        return sb;
    }

    /* renamed from: t */
    public static StringBuilder m519t(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    /* renamed from: u */
    public static C10257p m520u(C5155q c5155q) {
        C10257p c10257p = new C10257p();
        c5155q.m8525i0(c10257p);
        return c10257p;
    }

    /* renamed from: v */
    public static void m521v(int i8, C5155q c5155q, C6928a c6928a, boolean z8) {
        c6928a.mo3i(c5155q, Integer.valueOf(i8));
        c5155q.m8536q(z8);
    }

    /* renamed from: w */
    public static void m522w(C5144k0 c5144k0, float f8, float f9, float f10, float f11) {
        c5144k0.m8413q(f8, f9);
        c5144k0.m8410n(f10);
        c5144k0.m8421y(f11);
    }

    /* renamed from: x */
    public static /* synthetic */ void m523x(AutoCloseable autoCloseable) {
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
            return;
        }
        if (autoCloseable instanceof ExecutorService) {
            AbstractC1226k.m2567l((ExecutorService) autoCloseable);
            return;
        }
        if (autoCloseable instanceof TypedArray) {
            ((TypedArray) autoCloseable).recycle();
            return;
        }
        if (autoCloseable instanceof MediaMetadataRetriever) {
            ((MediaMetadataRetriever) autoCloseable).release();
            return;
        }
        if (autoCloseable instanceof MediaDrm) {
            ((MediaDrm) autoCloseable).release();
        } else if (autoCloseable instanceof DrmManagerClient) {
            ((DrmManagerClient) autoCloseable).release();
        } else {
            if (!(autoCloseable instanceof ContentProviderClient)) {
                throw new IllegalArgumentException();
            }
            ((ContentProviderClient) autoCloseable).release();
        }
    }

    /* renamed from: y */
    public static /* synthetic */ void m524y(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    /* renamed from: z */
    public static void m525z(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
    }
}
