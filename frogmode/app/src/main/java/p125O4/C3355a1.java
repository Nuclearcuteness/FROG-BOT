package p125O4;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Semaphore;
import p013B4.C0340b;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.C1119A;
import p050F6.C1120B;
import p050F6.C1157z;
import p085J7.AbstractC1965l;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p117N4.C3171b;
import p117N4.C3172c;
import p117N4.EnumC3170a;
import p129P.AbstractC3487a;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p340m7.AbstractC10217o;
import p340m7.C10207e;
import p349o.AbstractC10303E;
import p357o7.C10363e;
import p395t2.C10989l;
import p414v7.C11588d;
import p423w7.C11862s;

/* renamed from: O4.a1 */
/* loaded from: classes.dex */
public final class C3355a1 {

    /* renamed from: a */
    public static final C3355a1 f12085a = new C3355a1();

    /* renamed from: b */
    public static final C11862s f12086b = AbstractC10102f.m16041H(new C0340b(17));

    /* renamed from: c */
    public static final C10207e f12087c = AbstractC7635F.m13221b(AbstractC4759u.m7874R(AbstractC7635F.m13223d(), AbstractC7655P.f31476b));

    /* renamed from: d */
    public static final C9528m0 f12088d;

    /* renamed from: e */
    public static final C9497U f12089e;

    /* renamed from: f */
    public static final C9528m0 f12090f;

    /* renamed from: g */
    public static final C9497U f12091g;

    /* renamed from: h */
    public static volatile boolean f12092h;

    /* renamed from: i */
    public static final Semaphore f12093i;

    static {
        C9528m0 m15748b = AbstractC9502Z.m15748b(C1119A.f3913m);
        f12088d = m15748b;
        f12089e = new C9497U(m15748b);
        C9528m0 m15748b2 = AbstractC9502Z.m15748b(C1157z.f3959m);
        f12090f = m15748b2;
        f12091g = new C9497U(m15748b2);
        f12093i = new Semaphore(1);
    }

    /* renamed from: a */
    public static final String m5971a(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case 96897:
                return !lowerCase.equals("ass") ? "text/vtt" : "text/x-ssa";
            case 114165:
                return !lowerCase.equals("srt") ? "text/vtt" : "application/x-subrip";
            case 114177:
                return !lowerCase.equals("ssa") ? "text/vtt" : "text/x-ssa";
            case 118807:
                return !lowerCase.equals("xml") ? "text/vtt" : "application/ttml+xml";
            case 3570719:
                return !lowerCase.equals("ttml") ? "text/vtt" : "application/ttml+xml";
            default:
                return "text/vtt";
        }
    }

    /* renamed from: b */
    public static void m5972b(Context context, String str) {
        SharedPreferences m5976j = m5976j(context);
        SharedPreferences.Editor putStringSet = m5976j.edit().putStringSet("pending", AbstractC1130L.m2240S(m5975h(context), str));
        Set<String> set = C1120B.f3914m;
        Set<String> stringSet = m5976j.getStringSet("delete_after", set);
        if (stringSet != null) {
            set = stringSet;
        }
        putStringSet.putStringSet("delete_after", AbstractC1130L.m2240S(set, str)).remove("attempts:" + str).remove("location:" + str).apply();
    }

    /* renamed from: c */
    public static void m5973c(Context context, String str) {
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(str, "downloadId");
        AbstractC7635F.m13243x(f12087c, null, null, new C3471z0(null, context.getApplicationContext(), str), 3);
    }

    /* renamed from: e */
    public static C0913l m5974e(Context context, String str, C3172c c3172c) {
        m5972b(context, str);
        m5980p(new C3365c1(str, EnumC3360b1.f12110p, null, null, c3172c, 12));
        return AbstractC4759u.m7903z(new C3171b(c3172c));
    }

    /* renamed from: h */
    public static Set m5975h(Context context) {
        SharedPreferences m5976j = m5976j(context);
        C1120B c1120b = C1120B.f3914m;
        Set<String> stringSet = m5976j.getStringSet("pending", c1120b);
        return stringSet == null ? c1120b : stringSet;
    }

    /* renamed from: j */
    public static SharedPreferences m5976j(Context context) {
        return context.getApplicationContext().getSharedPreferences("episode_exports", 0);
    }

    /* renamed from: k */
    public static boolean m5977k(List list) {
        List<C3374e0> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        for (C3374e0 c3374e0 : list2) {
            if (c3374e0.m6063h() == EnumC3399j0.f12287m || c3374e0.m6063h() == EnumC3399j0.f12288n || c3374e0.m6063h() == EnumC3399j0.f12292r) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: l */
    public static void m5978l(Context context, C3395i1 c3395i1) {
        Iterable iterable = (Iterable) f12090f.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (!AbstractC5444k.m9023c(((C3395i1) obj).m6088a(), c3395i1.m6088a())) {
                arrayList.add(obj);
            }
        }
        m5979o(context, AbstractC1147p.m2318d1(arrayList, c3395i1));
    }

    /* renamed from: o */
    public static void m5979o(Context context, ArrayList arrayList) {
        Object m7903z;
        List m2324j1 = AbstractC1147p.m2324j1(arrayList, new C3364c0(2));
        C9528m0 c9528m0 = f12090f;
        c9528m0.getClass();
        c9528m0.m15773k(null, m2324j1);
        SharedPreferences.Editor edit = m5976j(context).edit();
        try {
            C11862s c11862s = f12086b;
            c11862s.getClass();
            m7903z = c11862s.m19039c(new C11588d(C3395i1.Companion.serializer(), 0), m2324j1);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        edit.putString("records", (String) (m7903z instanceof C0913l ? null : m7903z)).apply();
    }

    /* renamed from: p */
    public static void m5980p(C3365c1 c3365c1) {
        C9528m0 c9528m0 = f12088d;
        c9528m0.m15773k(null, AbstractC1125G.m2230i0((Map) c9528m0.getValue(), new C0911j(c3365c1.m6010a(), c3365c1)));
    }

    /* renamed from: r */
    public static boolean m5981r(Context context) {
        return context.getApplicationContext().getSharedPreferences("episode_exports", 0).getBoolean("transformer_unsupported", false);
    }

    /* renamed from: d */
    public final C9497U m5982d(Context context) {
        AbstractC5444k.m9028h(context, "context");
        m5984g(context);
        return f12091g;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(6:5|6|7|(1:(2:10|11)(2:26|27))(11:28|29|(1:31)(1:42)|32|(2:35|(2:37|(1:39))(2:40|41))|15|16|(1:18)|19|(1:21)|22)|12|(7:14|15|16|(0)|19|(0)|22)(2:24|25)))|45|6|7|(0)(0)|12|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x002d, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00aa, code lost:
    
        r9 = p174U3.AbstractC4759u.m7903z(r9);
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009a A[Catch: all -> 0x002d, TryCatch #0 {all -> 0x002d, blocks: (B:11:0x0029, B:12:0x0091, B:24:0x009a, B:25:0x00a1, B:29:0x003b, B:32:0x004b, B:35:0x0053, B:37:0x0062, B:40:0x00a2, B:41:0x00a7), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5983f(Context context, String str, boolean z8, AbstractC3097c abstractC3097c) {
        C3251A0 c3251a0;
        Object obj;
        int i8;
        Object m7903z;
        Throwable m1988a;
        if (abstractC3097c instanceof C3251A0) {
            c3251a0 = (C3251A0) abstractC3097c;
            int i9 = c3251a0.f11745t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c3251a0.f11745t = i9 - Integer.MIN_VALUE;
                obj = c3251a0.f11743r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c3251a0.f11745t;
                C0900B c0900b = C0900B.f3255a;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    SharedPreferences m5976j = m5976j(context);
                    Set<String> set = C1120B.f3914m;
                    Set<String> stringSet = m5976j.getStringSet("delete_after", set);
                    if (stringSet != null) {
                        set = stringSet;
                    }
                    if (set.contains(str) && z8) {
                        C3467y0 c3467y0 = C3467y0.f12539a;
                        AbstractC5444k.m9028h(str, "id");
                        c3467y0.m6273p(context);
                        C10989l c10989l = C3467y0.f12562x;
                        if (c10989l == null) {
                            AbstractC5444k.m9032l("manager");
                            throw null;
                        }
                        c10989l.f46704f++;
                        c10989l.f46701c.obtainMessage(8, str).sendToTarget();
                        C3057n0.f11008a.m5415e("Episode download direct remove requested id=".concat(str));
                        C3271F0 c3271f0 = new C3271F0(null, context, str);
                        c3251a0.f11741p = context;
                        c3251a0.f11742q = str;
                        c3251a0.f11745t = 1;
                        obj = AbstractC7635F.m13218J(10000L, c3271f0, c3251a0);
                        if (obj == enumC2975a) {
                            return enumC2975a;
                        }
                    }
                    m7903z = c0900b;
                    if (!(m7903z instanceof C0913l)) {
                        m5972b(context, str);
                    }
                    m1988a = C0914m.m1988a(m7903z);
                    if (m1988a != null) {
                        C3057n0.f11008a.m5419t("Episode export cleanup deferred id=" + str, m1988a);
                    }
                    return c0900b;
                }
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = c3251a0.f11742q;
                context = c3251a0.f11741p;
                AbstractC4759u.m7881Y(obj);
                if (AbstractC5444k.m9023c(obj, Boolean.TRUE)) {
                    throw new IllegalStateException("Timed out removing the app download copy");
                }
                m7903z = c0900b;
                if (!(m7903z instanceof C0913l)) {
                }
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                }
                return c0900b;
            }
        }
        c3251a0 = new C3251A0(this, abstractC3097c);
        obj = c3251a0.f11743r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c3251a0.f11745t;
        C0900B c0900b2 = C0900B.f3255a;
        if (i8 != 0) {
        }
        if (AbstractC5444k.m9023c(obj, Boolean.TRUE)) {
        }
    }

    /* renamed from: g */
    public final void m5984g(Context context) {
        AbstractC5444k.m9028h(context, "context");
        if (f12092h) {
            return;
        }
        synchronized (this) {
            if (f12092h) {
                return;
            }
            f12092h = true;
            Context applicationContext = context.getApplicationContext();
            C10207e c10207e = f12087c;
            AbstractC7635F.m13243x(c10207e, null, null, new C3275G0(applicationContext, null), 3);
            AbstractC7635F.m13243x(c10207e, null, null, new C3299M0(applicationContext, null), 3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:201:0x052e, code lost:
    
        if (p125O4.AbstractC3265D2.m5798b(r3) != false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0510, code lost:
    
        r1 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x050e, code lost:
    
        if (p125O4.AbstractC3351Z1.m5942a(r20) == true) goto L148;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x06a7  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x05ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x061d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x04ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x07fd  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x073c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x075a  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x073e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable m5985i(Context context, String str, C3375e1 c3375e1, AbstractC3097c abstractC3097c) {
        C3303N0 c3303n0;
        int i8;
        Context applicationContext;
        Object obj;
        InterfaceC3294L interfaceC3294L;
        String str2;
        Object obj2;
        InterfaceC5044e interfaceC5044e;
        int i9;
        boolean z8;
        C3395i1 c3395i1;
        C3374e0 c3374e0;
        String str3;
        String str4;
        Context context2;
        Object obj3;
        String str5;
        String str6;
        C3355a1 c3355a1;
        String str7;
        String str8;
        InterfaceC3294L interfaceC3294L2;
        File file;
        Context context3;
        Object m13216H;
        String str9;
        Object obj4;
        C3355a1 c3355a12;
        C3389h0 c3389h0;
        String str10;
        Context context4;
        C3374e0 c3374e02;
        String m5953l;
        String str11;
        boolean m2294F0;
        Object obj5;
        boolean z9;
        int i10;
        C3355a1 c3355a13;
        EnumC2975a enumC2975a;
        File file2;
        String str12;
        String str13;
        String str14;
        Context context5;
        C3389h0 c3389h02;
        String str15;
        InterfaceC3294L interfaceC3294L3;
        String str16;
        String str17;
        int i11;
        String str18;
        Object m5986m;
        String str19;
        String str20;
        InterfaceC3294L interfaceC3294L4;
        File file3;
        Context context6;
        C3355a1 c3355a14;
        C3355a1 c3355a15;
        String str21;
        Object m13216H2;
        C3374e0 c3374e03;
        InterfaceC3294L interfaceC3294L5;
        String str22;
        C3389h0 c3389h03;
        Context context7;
        File file4;
        String str23;
        String str24;
        C3355a1 c3355a16;
        InterfaceC3294L interfaceC3294L6;
        Context context8;
        C3469y2 c3469y2;
        C3389h0 c3389h04;
        Object m13216H3;
        String str25;
        String str26;
        Context context9;
        C3389h0 c3389h05;
        String str27;
        C3355a1 c3355a17;
        String str28;
        boolean z10;
        C3469y2 c3469y22;
        Serializable m7903z;
        Throwable m1988a;
        if (abstractC3097c instanceof C3303N0) {
            c3303n0 = (C3303N0) abstractC3097c;
            int i12 = c3303n0.f11869C;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c3303n0.f11869C = i12 - Integer.MIN_VALUE;
                C3303N0 c3303n02 = c3303n0;
                Object obj6 = c3303n02.f11867A;
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                i8 = c3303n02.f11869C;
                C3355a1 c3355a18 = f12085a;
                switch (i8) {
                    case 0:
                        AbstractC4759u.m7881Y(obj6);
                        applicationContext = context.getApplicationContext();
                        AbstractC5444k.m9025e(applicationContext);
                        m5984g(applicationContext);
                        Iterator it = ((Iterable) f12090f.getValue()).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                obj = it.next();
                                if (AbstractC5444k.m9023c(((C3395i1) obj).m6088a(), str)) {
                                }
                            } else {
                                obj = null;
                            }
                        }
                        C3395i1 c3395i12 = (C3395i1) obj;
                        if (c3395i12 != null) {
                            Uri parse = Uri.parse(c3395i12.m6091d());
                            AbstractC5444k.m9027g(parse, "parse(...)");
                            byte[] m5951j = AbstractC3351Z1.m5951j(applicationContext, parse);
                            if (m5951j != null) {
                                i9 = 1;
                                if (AbstractC3351Z1.m5942a(m5951j)) {
                                    z8 = true;
                                    c3303n02.f11870p = c3395i12;
                                    c3303n02.f11869C = i9;
                                    if (c3355a18.m5983f(applicationContext, str, z8, c3303n02) != enumC2975a2) {
                                        c3395i1 = c3395i12;
                                        return c3395i1.m6090c();
                                    }
                                }
                            } else {
                                i9 = 1;
                            }
                            z8 = false;
                            c3303n02.f11870p = c3395i12;
                            c3303n02.f11869C = i9;
                            if (c3355a18.m5983f(applicationContext, str, z8, c3303n02) != enumC2975a2) {
                            }
                        } else {
                            String string = applicationContext.getApplicationContext().getSharedPreferences("episode_exports", 0).getString("location:" + str, null);
                            InterfaceC3294L m5880b = string == null ? C3306O.f11891a.m5880b(applicationContext) : AbstractC3265D2.m5782M(string);
                            C3306O c3306o = C3306O.f11891a;
                            EnumC3170a m5875o = C3306O.m5875o(applicationContext, m5880b);
                            if (m5875o != null) {
                                return m5974e(applicationContext, str, AbstractC3656a.m6791P(m5875o, new Object[0], null, null, AbstractC1125G.m2226e0(new C0911j("downloadId", str), new C0911j("stage", "export"), new C0911j("location", C3306O.m5870g(applicationContext, m5880b))), 6));
                            }
                            C3315Q0 c3315q0 = new C3315Q0(null, applicationContext, str);
                            c3303n02.f11870p = str;
                            c3303n02.f11871q = c3375e1;
                            c3303n02.f11872r = applicationContext;
                            c3303n02.f11873s = m5880b;
                            c3303n02.f11869C = 2;
                            Object m13218J = AbstractC7635F.m13218J(10000L, c3315q0, c3303n02);
                            if (m13218J != enumC2975a2) {
                                interfaceC3294L = m5880b;
                                str2 = str;
                                obj2 = m13218J;
                                interfaceC5044e = c3375e1;
                                Context context10 = applicationContext;
                                c3374e0 = (C3374e0) obj2;
                                if (c3374e0 != null) {
                                    AbstractC5444k.m9025e(context10);
                                    return m5974e(context10, str2, AbstractC3656a.m6791P(EnumC3170a.f11431t0, new Object[0], null, null, AbstractC10303E.m16471y("downloadId", str2), 6));
                                }
                                if (!c3374e0.m6065j()) {
                                    m5980p(new C3365c1(str2, EnumC3360b1.f12107m, null, null, null, 28));
                                    return AbstractC4759u.m7903z(new IllegalStateException("The download has not finished yet."));
                                }
                                String str29 = str2;
                                C3389h0 m6059d = c3374e0.m6059d();
                                C3467y0 c3467y0 = C3467y0.f12539a;
                                AbstractC5444k.m9028h(m6059d, "metadata");
                                String obj7 = AbstractC7049p.m12333E1(AbstractC7049p.m12332D1(80, C3467y0.m6268z(m6059d.m6086n()))).toString();
                                AbstractC5444k.m9025e(context10);
                                StringBuilder sb = new StringBuilder("Episode ");
                                String m6084l = m6059d.m6084l();
                                sb.append(C3467y0.m6268z(m6059d.m6078f()));
                                String m6079g = m6059d.m6079g();
                                if (m6079g != null) {
                                    if (AbstractC7049p.m12354c1(m6079g)) {
                                        m6079g = null;
                                    }
                                    if (m6079g != null) {
                                        sb.append(" - ");
                                        sb.append(C3467y0.m6268z(m6079g));
                                    }
                                }
                                if (m6084l != null) {
                                    String str30 = (AbstractC7049p.m12354c1(m6084l) || m6084l.equalsIgnoreCase("auto")) ? null : m6084l;
                                    if (str30 != null) {
                                        sb.append(" [");
                                        sb.append(C3467y0.m6268z(str30));
                                        sb.append(']');
                                    }
                                }
                                String m5811h0 = AbstractC3265D2.m5811h0(context10, interfaceC3294L, obj7, AbstractC7049p.m12333E1(AbstractC7049p.m12332D1(180, sb.toString())).toString());
                                m5980p(new C3365c1(str29, EnumC3360b1.f12108n, null, m5811h0, null, 16));
                                Long m6057b = c3374e0.m6057b();
                                long longValue = m6057b != null ? m6057b.longValue() : c3374e0.m6056a();
                                C3306O c3306o2 = C3306O.f11891a;
                                File m5872j = C3306O.m5872j(context10, interfaceC3294L);
                                boolean m5873m = C3306O.m5873m(context10, interfaceC3294L, m5872j);
                                InterfaceC5044e interfaceC5044e2 = interfaceC5044e;
                                long j8 = (m5873m ? 2 * longValue : longValue) + 1048576000;
                                if (AbstractC3349Z.m5939c(m5872j) < j8) {
                                    return m5974e(context10, str29, AbstractC3656a.m6791P(EnumC3170a.f11419l0, new Object[0], null, null, AbstractC1125G.m2226e0(new C0911j("downloadId", str29), new C0911j("neededBytes", new Long(j8)), new C0911j("freeBytes", new Long(AbstractC3349Z.m5939c(m5872j)))), 6));
                                }
                                Long m5867d = C3306O.m5867d(context10, interfaceC3294L);
                                if (m5873m) {
                                    m5867d = null;
                                }
                                if (m5867d != null) {
                                    str3 = "episode_exports";
                                    str4 = "avc3";
                                    long j9 = longValue + 1048576000;
                                    if (m5867d.longValue() < j9) {
                                        return m5974e(context10, str29, AbstractC3656a.m6791P(EnumC3170a.f11420m0, new Object[]{C3306O.m5870g(context10, interfaceC3294L)}, null, null, AbstractC1125G.m2226e0(new C0911j("downloadId", str29), new C0911j("neededBytes", new Long(j9)), new C0911j("freeBytes", m5867d)), 6));
                                    }
                                } else {
                                    str3 = "episode_exports";
                                    str4 = "avc3";
                                }
                                File file5 = new File(m5872j, AbstractC5147m.m8442m(AbstractC3487a.m6337i0(str29.hashCode(), 16), ".mp4"));
                                file5.delete();
                                try {
                                    String absolutePath = file5.getAbsolutePath();
                                    AbstractC5444k.m9027g(absolutePath, "getAbsolutePath(...)");
                                    str5 = m5811h0;
                                    try {
                                        C3307O0 c3307o0 = new C3307O0(this, str29, str5, interfaceC5044e2, null);
                                        c3303n02.f11870p = str29;
                                        c3303n02.f11871q = context10;
                                        c3303n02.f11872r = interfaceC3294L;
                                        c3303n02.f11873s = c3374e0;
                                        c3303n02.f11874t = m6059d;
                                        c3303n02.f11875u = obj7;
                                        c3303n02.f11876v = str5;
                                        c3303n02.f11877w = file5;
                                        try {
                                            c3303n02.f11878x = this;
                                            c3303n02.f11869C = 3;
                                            try {
                                                C10363e c10363e = AbstractC7655P.f31475a;
                                                context2 = context10;
                                                try {
                                                    m13216H = AbstractC7635F.m13216H(AbstractC10217o.f43607a, new C3342X0(context2, c3374e0, absolutePath, c3307o0, null), c3303n02);
                                                } catch (Throwable th) {
                                                    th = th;
                                                    obj3 = "downloadId";
                                                    str6 = str3;
                                                    c3355a1 = null;
                                                    str7 = str29;
                                                    str8 = str5;
                                                    interfaceC3294L2 = interfaceC3294L;
                                                    file = file5;
                                                    context3 = context2;
                                                    m7903z = AbstractC4759u.m7903z(th);
                                                    Context context11 = context3;
                                                    String str31 = str7;
                                                    String str32 = str8;
                                                    m1988a = C0914m.m1988a(m7903z);
                                                    if (m1988a != null) {
                                                    }
                                                    file.delete();
                                                    return m7903z;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                context2 = context10;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            context2 = context10;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        context2 = context10;
                                        obj3 = "downloadId";
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    context2 = context10;
                                    obj3 = "downloadId";
                                    str5 = m5811h0;
                                }
                                if ((m13216H == EnumC2975a.f10724m ? m13216H : C0900B.f3255a) != enumC2975a2) {
                                    str9 = str29;
                                    obj4 = "downloadId";
                                    c3355a12 = this;
                                    str8 = str5;
                                    interfaceC3294L2 = interfaceC3294L;
                                    c3389h0 = m6059d;
                                    file = file5;
                                    str10 = obj7;
                                    context4 = context2;
                                    c3374e02 = c3374e0;
                                    try {
                                        m5953l = AbstractC3351Z1.m5953l(file);
                                        str11 = str4;
                                        m2294F0 = AbstractC1147p.m2294F0(AbstractC1130L.m2244W("avc1", str11), m5953l);
                                        if (m2294F0) {
                                            z9 = m2294F0;
                                            obj5 = obj4;
                                            if (m5953l != null) {
                                                try {
                                                    break;
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    obj3 = obj5;
                                                    context3 = context4;
                                                    str7 = str9;
                                                    str6 = str3;
                                                    c3355a1 = null;
                                                    m7903z = AbstractC4759u.m7903z(th);
                                                    Context context112 = context3;
                                                    String str312 = str7;
                                                    String str322 = str8;
                                                    m1988a = C0914m.m1988a(m7903z);
                                                    if (m1988a != null) {
                                                    }
                                                    file.delete();
                                                    return m7903z;
                                                }
                                            }
                                            i10 = 0;
                                        } else {
                                            try {
                                                byte[] m5952k = AbstractC3351Z1.m5952k(file);
                                                if (m5952k != null) {
                                                    z9 = m2294F0;
                                                    obj5 = obj4;
                                                    break;
                                                } else {
                                                    z9 = m2294F0;
                                                    obj5 = obj4;
                                                }
                                                i10 = 0;
                                            } catch (Throwable th7) {
                                                th = th7;
                                                obj5 = obj4;
                                                obj3 = obj5;
                                                context3 = context4;
                                                str7 = str9;
                                                str6 = str3;
                                                c3355a1 = null;
                                                m7903z = AbstractC4759u.m7903z(th);
                                                Context context1122 = context3;
                                                String str3122 = str7;
                                                String str3222 = str8;
                                                m1988a = C0914m.m1988a(m7903z);
                                                if (m1988a != null) {
                                                }
                                                file.delete();
                                                return m7903z;
                                            }
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        obj3 = obj4;
                                        str6 = str3;
                                        c3355a1 = null;
                                        context3 = context4;
                                        str7 = str9;
                                        m7903z = AbstractC4759u.m7903z(th);
                                        Context context11222 = context3;
                                        String str31222 = str7;
                                        String str32222 = str8;
                                        m1988a = C0914m.m1988a(m7903z);
                                        if (m1988a != null) {
                                        }
                                        file.delete();
                                        return m7903z;
                                    }
                                    if (z9 || i10 != 0) {
                                        c3355a13 = c3355a12;
                                        enumC2975a = enumC2975a2;
                                        file2 = file;
                                        str12 = "avc1";
                                        int i13 = i10;
                                        str13 = str11;
                                        obj3 = obj5;
                                        str6 = str3;
                                        str14 = str9;
                                        context5 = context4;
                                        c3389h02 = c3389h0;
                                        str15 = str10;
                                        interfaceC3294L3 = interfaceC3294L2;
                                        str16 = m5953l;
                                        str17 = str8;
                                        i11 = i13;
                                        if (i11 != 0) {
                                            try {
                                                throw new C3171b(AbstractC3656a.m6791P(EnumC3170a.f11421n0, new Object[0], "The rewrapped video track carries no decoder configuration (codec=" + (str16 == null ? "unreadable" : str16) + "), so it would play as flat green. Publication refused; the library copy is kept.", null, AbstractC1125G.m2226e0(new C0911j(obj3, str14), new C0911j("videoCodec", str16), new C0911j("repairAttempted", Boolean.valueOf(AbstractC1147p.m2294F0(AbstractC1130L.m2244W(str12, str13), str16)))), 4));
                                            } catch (Throwable th9) {
                                                th = th9;
                                                str8 = str17;
                                                interfaceC3294L2 = interfaceC3294L3;
                                                str7 = str14;
                                                file = file2;
                                                context3 = context5;
                                                c3355a1 = null;
                                                m7903z = AbstractC4759u.m7903z(th);
                                                Context context112222 = context3;
                                                String str312222 = str7;
                                                String str322222 = str8;
                                                m1988a = C0914m.m1988a(m7903z);
                                                if (m1988a != null) {
                                                }
                                                file.delete();
                                                return m7903z;
                                            }
                                        }
                                        try {
                                            AbstractC5444k.m9025e(context5);
                                            c3303n02.f11870p = str14;
                                            c3303n02.f11871q = context5;
                                            c3303n02.f11872r = interfaceC3294L3;
                                            c3303n02.f11873s = c3374e02;
                                            c3303n02.f11874t = c3389h02;
                                            c3303n02.f11875u = str15;
                                            c3303n02.f11876v = str17;
                                            c3303n02.f11877w = file2;
                                            c3303n02.f11878x = c3355a13;
                                            c3355a15 = null;
                                            try {
                                                c3303n02.f11879y = null;
                                                c3303n02.f11880z = i11;
                                                c3303n02.f11869C = 5;
                                                try {
                                                    c3355a13.getClass();
                                                    str20 = str17;
                                                    interfaceC3294L4 = interfaceC3294L3;
                                                    str21 = str15;
                                                    file3 = file2;
                                                    context6 = context5;
                                                    try {
                                                        m13216H2 = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C3318R0(context6, file3, interfaceC3294L4, str21, str20, "video/mp4", null), c3303n02);
                                                    } catch (Throwable th10) {
                                                        th = th10;
                                                        c3355a14 = null;
                                                        c3355a1 = c3355a14;
                                                        str7 = str14;
                                                        context3 = context6;
                                                        file = file3;
                                                        interfaceC3294L2 = interfaceC3294L4;
                                                        str8 = str20;
                                                        m7903z = AbstractC4759u.m7903z(th);
                                                        Context context1122222 = context3;
                                                        String str3122222 = str7;
                                                        String str3222222 = str8;
                                                        m1988a = C0914m.m1988a(m7903z);
                                                        if (m1988a != null) {
                                                        }
                                                        file.delete();
                                                        return m7903z;
                                                    }
                                                } catch (Throwable th11) {
                                                    th = th11;
                                                    str20 = str17;
                                                    interfaceC3294L4 = interfaceC3294L3;
                                                    file3 = file2;
                                                    context6 = context5;
                                                }
                                            } catch (Throwable th12) {
                                                th = th12;
                                                str20 = str17;
                                                interfaceC3294L4 = interfaceC3294L3;
                                                file3 = file2;
                                                context6 = context5;
                                            }
                                        } catch (Throwable th13) {
                                            th = th13;
                                            str20 = str17;
                                            interfaceC3294L4 = interfaceC3294L3;
                                            file3 = file2;
                                            context6 = context5;
                                            c3355a14 = null;
                                        }
                                        if (m13216H2 == enumC2975a) {
                                            return enumC2975a;
                                        }
                                        c3374e03 = c3374e02;
                                        interfaceC3294L5 = interfaceC3294L4;
                                        str22 = str14;
                                        c3389h03 = c3389h02;
                                        context7 = context6;
                                        file4 = file3;
                                        str23 = str20;
                                        str24 = str21;
                                        try {
                                            c3469y2 = (C3469y2) m13216H2;
                                            AbstractC5444k.m9025e(context7);
                                            String m6280a = c3469y2.m6280a();
                                            c3303n02.f11870p = str22;
                                            c3303n02.f11871q = context7;
                                            c3303n02.f11872r = interfaceC3294L5;
                                            c3303n02.f11873s = c3389h03;
                                            c3303n02.f11874t = str23;
                                            c3303n02.f11875u = file4;
                                            c3303n02.f11876v = c3355a13;
                                            c3303n02.f11877w = c3469y2;
                                            c3303n02.f11878x = c3355a15;
                                            c3303n02.f11880z = i11;
                                            c3303n02.f11869C = 6;
                                            c3355a13.getClass();
                                            c3389h04 = c3389h03;
                                            interfaceC3294L6 = interfaceC3294L5;
                                            context8 = context7;
                                            try {
                                                m13216H3 = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C3350Z0(m6280a, context8, c3389h04, c3374e03, interfaceC3294L6, str24, null), c3303n02);
                                            } catch (Throwable th14) {
                                                th = th14;
                                                c3355a16 = c3355a15;
                                                file = file4;
                                                str8 = str23;
                                                c3355a1 = c3355a16;
                                                str7 = str22;
                                                context3 = context8;
                                                interfaceC3294L2 = interfaceC3294L6;
                                                m7903z = AbstractC4759u.m7903z(th);
                                                Context context11222222 = context3;
                                                String str31222222 = str7;
                                                String str32222222 = str8;
                                                m1988a = C0914m.m1988a(m7903z);
                                                if (m1988a != null) {
                                                }
                                                file.delete();
                                                return m7903z;
                                            }
                                        } catch (Throwable th15) {
                                            th = th15;
                                            c3355a16 = c3355a15;
                                            interfaceC3294L6 = interfaceC3294L5;
                                            context8 = context7;
                                        }
                                        if (m13216H3 != enumC2975a) {
                                            return enumC2975a;
                                        }
                                        str25 = str23;
                                        str26 = str22;
                                        context9 = context8;
                                        c3389h05 = c3389h04;
                                        interfaceC3294L2 = interfaceC3294L6;
                                        try {
                                            List list = (List) m13216H3;
                                            AbstractC5444k.m9025e(context9);
                                            String uri = c3469y2.m6281b().toString();
                                            AbstractC5444k.m9027g(uri, "toString(...)");
                                            C3395i1 c3395i13 = new C3395i1(str26, uri, c3469y2.m6280a(), c3389h05, file4.length(), System.currentTimeMillis(), list);
                                            c3355a13.getClass();
                                            m5978l(context9, c3395i13);
                                            str28 = str26;
                                            try {
                                                str27 = str28;
                                                try {
                                                    m5980p(new C3365c1(str28, EnumC3360b1.f12109o, new Integer(100), c3469y2.m6280a(), null, 16));
                                                    C3057n0 c3057n0 = C3057n0.f11008a;
                                                    String m6280a2 = c3469y2.m6280a();
                                                    Uri m6281b = c3469y2.m6281b();
                                                    int size = list.size();
                                                    try {
                                                        StringBuilder sb2 = new StringBuilder();
                                                        int i14 = i11;
                                                        sb2.append("Episode export finished id=");
                                                        sb2.append(str27);
                                                        sb2.append(" file=");
                                                        sb2.append(m6280a2);
                                                        sb2.append(" uri=");
                                                        sb2.append(m6281b);
                                                        sb2.append(" subtitles=");
                                                        sb2.append(size);
                                                        c3057n0.m5415e(sb2.toString());
                                                        z10 = i14 == 0;
                                                        c3303n02.f11870p = str27;
                                                        c3303n02.f11871q = context9;
                                                        c3303n02.f11872r = interfaceC3294L2;
                                                        c3303n02.f11873s = str25;
                                                        c3303n02.f11874t = file4;
                                                        c3303n02.f11875u = c3469y2;
                                                        c3355a17 = null;
                                                        try {
                                                            c3303n02.f11876v = null;
                                                            c3303n02.f11877w = null;
                                                            c3303n02.f11869C = 7;
                                                        } catch (Throwable th16) {
                                                            th = th16;
                                                            file = file4;
                                                            c3355a1 = c3355a17;
                                                            context3 = context9;
                                                            str8 = str25;
                                                            str7 = str27;
                                                            m7903z = AbstractC4759u.m7903z(th);
                                                            Context context112222222 = context3;
                                                            String str312222222 = str7;
                                                            String str322222222 = str8;
                                                            m1988a = C0914m.m1988a(m7903z);
                                                            if (m1988a != null) {
                                                            }
                                                            file.delete();
                                                            return m7903z;
                                                        }
                                                    } catch (Throwable th17) {
                                                        th = th17;
                                                        c3355a17 = null;
                                                    }
                                                } catch (Throwable th18) {
                                                    th = th18;
                                                    c3355a17 = c3355a15;
                                                }
                                            } catch (Throwable th19) {
                                                th = th19;
                                                c3355a17 = c3355a15;
                                                str27 = str28;
                                            }
                                        } catch (Throwable th20) {
                                            th = th20;
                                            c3355a17 = c3355a15;
                                            str27 = str26;
                                        }
                                        if (c3355a13.m5983f(context9, str27, z10, c3303n02) != enumC2975a) {
                                            return enumC2975a;
                                        }
                                        c3469y22 = c3469y2;
                                        file = file4;
                                        context3 = context9;
                                        str8 = str25;
                                        str7 = str27;
                                        try {
                                            m7903z = c3469y22.m6280a();
                                            c3355a1 = c3355a17;
                                        } catch (Throwable th21) {
                                            th = th21;
                                            c3355a1 = c3355a17;
                                            m7903z = AbstractC4759u.m7903z(th);
                                            Context context1122222222 = context3;
                                            String str3122222222 = str7;
                                            String str3222222222 = str8;
                                            m1988a = C0914m.m1988a(m7903z);
                                            if (m1988a != null) {
                                            }
                                            file.delete();
                                            return m7903z;
                                        }
                                        Context context11222222222 = context3;
                                        String str31222222222 = str7;
                                        String str32222222222 = str8;
                                        m1988a = C0914m.m1988a(m7903z);
                                        if (m1988a != null) {
                                            file.delete();
                                            if (m1988a instanceof CancellationException) {
                                                C9528m0 c9528m0 = f12088d;
                                                c9528m0.m15773k(c3355a1, AbstractC1125G.m2227f0(str31222222222, (Map) c9528m0.getValue()));
                                                throw m1988a;
                                            }
                                            AbstractC5444k.m9025e(context11222222222);
                                            String str33 = str6;
                                            SharedPreferences sharedPreferences = context11222222222.getApplicationContext().getSharedPreferences(str33, 0);
                                            String m8427F = AbstractC5147m.m8427F("attempts:", str31222222222);
                                            int i15 = sharedPreferences.getInt(m8427F, 0) + 1;
                                            sharedPreferences.edit().putInt(m8427F, i15).apply();
                                            boolean m5775F = AbstractC3265D2.m5775F(m1988a);
                                            if (m5775F && !m5981r(context11222222222)) {
                                                context11222222222.getApplicationContext().getSharedPreferences(str33, 0).edit().putBoolean("transformer_unsupported", true).apply();
                                                C3057n0.f11008a.m5415e("Episode export disabled: this device cannot run the transmuxer");
                                            }
                                            if (!AbstractC3265D2.m5801c0(i15, m1988a)) {
                                                m5972b(context11222222222, str31222222222);
                                            }
                                            EnumC3360b1 enumC3360b1 = EnumC3360b1.f12110p;
                                            C3172c m4112f = AbstractC1965l.m4112f(m1988a);
                                            if (m4112f == null) {
                                                EnumC3170a enumC3170a = m5775F ? EnumC3170a.f11422o0 : EnumC3170a.f11418k0;
                                                C3306O c3306o3 = C3306O.f11891a;
                                                m4112f = AbstractC3656a.m6791P(enumC3170a, new Object[]{C3306O.m5870g(context11222222222, interfaceC3294L2)}, null, m1988a, AbstractC1125G.m2226e0(new C0911j(obj3, str31222222222), new C0911j("attempts", new Integer(i15))), 2);
                                            }
                                            m5980p(new C3365c1(str31222222222, enumC3360b1, null, str32222222222, m4112f, 4));
                                        }
                                        file.delete();
                                        return m7903z;
                                    }
                                    try {
                                        AbstractC5444k.m9025e(context4);
                                        c3303n02.f11870p = str9;
                                        c3303n02.f11871q = context4;
                                        c3303n02.f11872r = interfaceC3294L2;
                                        c3303n02.f11873s = c3374e02;
                                        c3303n02.f11874t = c3389h0;
                                        c3303n02.f11875u = str10;
                                        c3303n02.f11876v = str8;
                                        c3303n02.f11877w = file;
                                    } catch (Throwable th22) {
                                        th = th22;
                                        obj3 = obj5;
                                        str6 = str3;
                                        context3 = context4;
                                        str7 = str9;
                                        c3355a1 = null;
                                        m7903z = AbstractC4759u.m7903z(th);
                                        Context context112222222222 = context3;
                                        String str312222222222 = str7;
                                        String str322222222222 = str8;
                                        m1988a = C0914m.m1988a(m7903z);
                                        if (m1988a != null) {
                                        }
                                        file.delete();
                                        return m7903z;
                                    }
                                    try {
                                        c3303n02.f11878x = c3355a12;
                                        c3303n02.f11879y = m5953l;
                                        c3303n02.f11869C = 4;
                                        c3355a13 = c3355a12;
                                        enumC2975a = enumC2975a2;
                                        file2 = file;
                                        str12 = "avc1";
                                        str13 = str11;
                                        str18 = str3;
                                        try {
                                            m5986m = c3355a13.m5986m(context4, c3374e02, file2, str9, c3303n02);
                                            if (m5986m == enumC2975a) {
                                                return enumC2975a;
                                            }
                                            str6 = str18;
                                            str14 = str9;
                                            context5 = context4;
                                            c3389h02 = c3389h0;
                                            str15 = str10;
                                            interfaceC3294L3 = interfaceC3294L2;
                                            str16 = m5953l;
                                            str17 = str8;
                                            i11 = ((Boolean) m5986m).booleanValue() ? 1 : 0;
                                            obj3 = obj5;
                                            if (i11 != 0) {
                                            }
                                        } catch (Throwable th23) {
                                            th = th23;
                                            obj3 = obj5;
                                            str6 = str18;
                                            context3 = context4;
                                            file = file2;
                                            str7 = str9;
                                            c3355a1 = null;
                                            m7903z = AbstractC4759u.m7903z(th);
                                            Context context1122222222222 = context3;
                                            String str3122222222222 = str7;
                                            String str3222222222222 = str8;
                                            m1988a = C0914m.m1988a(m7903z);
                                            if (m1988a != null) {
                                            }
                                            file.delete();
                                            return m7903z;
                                        }
                                    } catch (Throwable th24) {
                                        th = th24;
                                        file2 = file;
                                        str18 = str3;
                                        obj3 = obj5;
                                        str6 = str18;
                                        context3 = context4;
                                        file = file2;
                                        str7 = str9;
                                        c3355a1 = null;
                                        m7903z = AbstractC4759u.m7903z(th);
                                        Context context11222222222222 = context3;
                                        String str31222222222222 = str7;
                                        String str32222222222222 = str8;
                                        m1988a = C0914m.m1988a(m7903z);
                                        if (m1988a != null) {
                                        }
                                        file.delete();
                                        return m7903z;
                                    }
                                }
                            }
                        }
                        return enumC2975a2;
                    case 1:
                        c3395i1 = (C3395i1) c3303n02.f11870p;
                        AbstractC4759u.m7881Y(obj6);
                        return c3395i1.m6090c();
                    case 2:
                        InterfaceC3294L interfaceC3294L7 = (InterfaceC3294L) c3303n02.f11873s;
                        applicationContext = (Context) c3303n02.f11872r;
                        interfaceC5044e = (InterfaceC5044e) c3303n02.f11871q;
                        String str34 = (String) c3303n02.f11870p;
                        AbstractC4759u.m7881Y(obj6);
                        interfaceC3294L = interfaceC3294L7;
                        obj2 = obj6;
                        str2 = str34;
                        Context context102 = applicationContext;
                        c3374e0 = (C3374e0) obj2;
                        if (c3374e0 != null) {
                        }
                        break;
                    case 3:
                        C3355a1 c3355a19 = c3303n02.f11878x;
                        file = (File) c3303n02.f11877w;
                        str8 = (String) c3303n02.f11876v;
                        String str35 = (String) c3303n02.f11875u;
                        C3389h0 c3389h06 = (C3389h0) c3303n02.f11874t;
                        C3374e0 c3374e04 = (C3374e0) c3303n02.f11873s;
                        InterfaceC3294L interfaceC3294L8 = (InterfaceC3294L) c3303n02.f11872r;
                        Context context12 = (Context) c3303n02.f11871q;
                        str19 = (String) c3303n02.f11870p;
                        try {
                            AbstractC4759u.m7881Y(obj6);
                            c3389h0 = c3389h06;
                            interfaceC3294L2 = interfaceC3294L8;
                            str3 = "episode_exports";
                            str4 = "avc3";
                            obj4 = "downloadId";
                            c3355a12 = c3355a19;
                            str9 = str19;
                            c3374e02 = c3374e04;
                            context4 = context12;
                            str10 = str35;
                            m5953l = AbstractC3351Z1.m5953l(file);
                            str11 = str4;
                            m2294F0 = AbstractC1147p.m2294F0(AbstractC1130L.m2244W("avc1", str11), m5953l);
                            if (m2294F0) {
                            }
                            if (z9) {
                            }
                            c3355a13 = c3355a12;
                            enumC2975a = enumC2975a2;
                            file2 = file;
                            str12 = "avc1";
                            int i132 = i10;
                            str13 = str11;
                            obj3 = obj5;
                            str6 = str3;
                            str14 = str9;
                            context5 = context4;
                            c3389h02 = c3389h0;
                            str15 = str10;
                            interfaceC3294L3 = interfaceC3294L2;
                            str16 = m5953l;
                            str17 = str8;
                            i11 = i132;
                            if (i11 != 0) {
                            }
                        } catch (Throwable th25) {
                            th = th25;
                            interfaceC3294L2 = interfaceC3294L8;
                            context3 = context12;
                            str6 = "episode_exports";
                            obj3 = "downloadId";
                            str7 = str19;
                            c3355a1 = null;
                            m7903z = AbstractC4759u.m7903z(th);
                            Context context112222222222222 = context3;
                            String str312222222222222 = str7;
                            String str322222222222222 = str8;
                            m1988a = C0914m.m1988a(m7903z);
                            if (m1988a != null) {
                            }
                            file.delete();
                            return m7903z;
                        }
                        break;
                    case 4:
                        String str36 = c3303n02.f11879y;
                        C3355a1 c3355a110 = c3303n02.f11878x;
                        File file6 = (File) c3303n02.f11877w;
                        String str37 = (String) c3303n02.f11876v;
                        str10 = (String) c3303n02.f11875u;
                        c3389h0 = (C3389h0) c3303n02.f11874t;
                        C3374e0 c3374e05 = (C3374e0) c3303n02.f11873s;
                        interfaceC3294L2 = (InterfaceC3294L) c3303n02.f11872r;
                        Context context13 = (Context) c3303n02.f11871q;
                        str19 = (String) c3303n02.f11870p;
                        try {
                            AbstractC4759u.m7881Y(obj6);
                            m5986m = obj6;
                            enumC2975a = enumC2975a2;
                            str13 = "avc3";
                            obj5 = "downloadId";
                            str9 = str19;
                            c3355a13 = c3355a110;
                            c3374e02 = c3374e05;
                            str18 = "episode_exports";
                            str12 = "avc1";
                            context4 = context13;
                            file2 = file6;
                            str8 = str37;
                            m5953l = str36;
                            str6 = str18;
                            str14 = str9;
                            context5 = context4;
                            c3389h02 = c3389h0;
                            str15 = str10;
                            interfaceC3294L3 = interfaceC3294L2;
                            str16 = m5953l;
                            str17 = str8;
                            i11 = ((Boolean) m5986m).booleanValue() ? 1 : 0;
                            obj3 = obj5;
                            if (i11 != 0) {
                            }
                        } catch (Throwable th26) {
                            th = th26;
                            file = file6;
                            str8 = str37;
                            str6 = "episode_exports";
                            obj3 = "downloadId";
                            context3 = context13;
                            str7 = str19;
                            c3355a1 = null;
                            m7903z = AbstractC4759u.m7903z(th);
                            Context context1122222222222222 = context3;
                            String str3122222222222222 = str7;
                            String str3222222222222222 = str8;
                            m1988a = C0914m.m1988a(m7903z);
                            if (m1988a != null) {
                            }
                            file.delete();
                            return m7903z;
                        }
                        break;
                    case 5:
                        int i16 = c3303n02.f11880z;
                        C3355a1 c3355a111 = c3303n02.f11878x;
                        File file7 = (File) c3303n02.f11877w;
                        String str38 = (String) c3303n02.f11876v;
                        String str39 = (String) c3303n02.f11875u;
                        c3389h03 = (C3389h0) c3303n02.f11874t;
                        C3374e0 c3374e06 = (C3374e0) c3303n02.f11873s;
                        interfaceC3294L5 = (InterfaceC3294L) c3303n02.f11872r;
                        context7 = (Context) c3303n02.f11871q;
                        str22 = (String) c3303n02.f11870p;
                        try {
                            AbstractC4759u.m7881Y(obj6);
                            str24 = str39;
                            c3374e03 = c3374e06;
                            str6 = "episode_exports";
                            obj3 = "downloadId";
                            str23 = str38;
                            file4 = file7;
                            i11 = i16;
                            enumC2975a = enumC2975a2;
                            c3355a13 = c3355a111;
                            m13216H2 = obj6;
                            c3355a15 = null;
                            c3469y2 = (C3469y2) m13216H2;
                            AbstractC5444k.m9025e(context7);
                            String m6280a3 = c3469y2.m6280a();
                            c3303n02.f11870p = str22;
                            c3303n02.f11871q = context7;
                            c3303n02.f11872r = interfaceC3294L5;
                            c3303n02.f11873s = c3389h03;
                            c3303n02.f11874t = str23;
                            c3303n02.f11875u = file4;
                            c3303n02.f11876v = c3355a13;
                            c3303n02.f11877w = c3469y2;
                            c3303n02.f11878x = c3355a15;
                            c3303n02.f11880z = i11;
                            c3303n02.f11869C = 6;
                            c3355a13.getClass();
                            c3389h04 = c3389h03;
                            interfaceC3294L6 = interfaceC3294L5;
                            context8 = context7;
                            m13216H3 = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C3350Z0(m6280a3, context8, c3389h04, c3374e03, interfaceC3294L6, str24, null), c3303n02);
                            if (m13216H3 != enumC2975a) {
                            }
                        } catch (Throwable th27) {
                            th = th27;
                            file = file7;
                            str8 = str38;
                            str6 = "episode_exports";
                            interfaceC3294L2 = interfaceC3294L5;
                            context3 = context7;
                            obj3 = "downloadId";
                            c3355a1 = null;
                            str7 = str22;
                            m7903z = AbstractC4759u.m7903z(th);
                            Context context11222222222222222 = context3;
                            String str31222222222222222 = str7;
                            String str32222222222222222 = str8;
                            m1988a = C0914m.m1988a(m7903z);
                            if (m1988a != null) {
                            }
                            file.delete();
                            return m7903z;
                        }
                        break;
                    case 6:
                        int i17 = c3303n02.f11880z;
                        c3469y2 = (C3469y2) c3303n02.f11877w;
                        C3355a1 c3355a112 = (C3355a1) c3303n02.f11876v;
                        File file8 = (File) c3303n02.f11875u;
                        str25 = (String) c3303n02.f11874t;
                        C3389h0 c3389h07 = (C3389h0) c3303n02.f11873s;
                        InterfaceC3294L interfaceC3294L9 = (InterfaceC3294L) c3303n02.f11872r;
                        Context context14 = (Context) c3303n02.f11871q;
                        str27 = (String) c3303n02.f11870p;
                        try {
                            AbstractC4759u.m7881Y(obj6);
                            i11 = i17;
                            enumC2975a = enumC2975a2;
                            c3355a13 = c3355a112;
                            context9 = context14;
                            file4 = file8;
                            interfaceC3294L2 = interfaceC3294L9;
                            str26 = str27;
                            str6 = "episode_exports";
                            c3389h05 = c3389h07;
                            obj3 = "downloadId";
                            m13216H3 = obj6;
                            c3355a15 = null;
                            List list2 = (List) m13216H3;
                            AbstractC5444k.m9025e(context9);
                            String uri2 = c3469y2.m6281b().toString();
                            AbstractC5444k.m9027g(uri2, "toString(...)");
                            C3395i1 c3395i132 = new C3395i1(str26, uri2, c3469y2.m6280a(), c3389h05, file4.length(), System.currentTimeMillis(), list2);
                            c3355a13.getClass();
                            m5978l(context9, c3395i132);
                            str28 = str26;
                            str27 = str28;
                            m5980p(new C3365c1(str28, EnumC3360b1.f12109o, new Integer(100), c3469y2.m6280a(), null, 16));
                            C3057n0 c3057n02 = C3057n0.f11008a;
                            String m6280a22 = c3469y2.m6280a();
                            Uri m6281b2 = c3469y2.m6281b();
                            int size2 = list2.size();
                            StringBuilder sb22 = new StringBuilder();
                            int i142 = i11;
                            sb22.append("Episode export finished id=");
                            sb22.append(str27);
                            sb22.append(" file=");
                            sb22.append(m6280a22);
                            sb22.append(" uri=");
                            sb22.append(m6281b2);
                            sb22.append(" subtitles=");
                            sb22.append(size2);
                            c3057n02.m5415e(sb22.toString());
                            if (i142 == 0) {
                            }
                            c3303n02.f11870p = str27;
                            c3303n02.f11871q = context9;
                            c3303n02.f11872r = interfaceC3294L2;
                            c3303n02.f11873s = str25;
                            c3303n02.f11874t = file4;
                            c3303n02.f11875u = c3469y2;
                            c3355a17 = null;
                            c3303n02.f11876v = null;
                            c3303n02.f11877w = null;
                            c3303n02.f11869C = 7;
                            if (c3355a13.m5983f(context9, str27, z10, c3303n02) != enumC2975a) {
                            }
                        } catch (Throwable th28) {
                            th = th28;
                            context3 = context14;
                            file = file8;
                            interfaceC3294L2 = interfaceC3294L9;
                            str6 = "episode_exports";
                            str8 = str25;
                            obj3 = "downloadId";
                            c3355a1 = null;
                            str7 = str27;
                            m7903z = AbstractC4759u.m7903z(th);
                            Context context112222222222222222 = context3;
                            String str312222222222222222 = str7;
                            String str322222222222222222 = str8;
                            m1988a = C0914m.m1988a(m7903z);
                            if (m1988a != null) {
                            }
                            file.delete();
                            return m7903z;
                        }
                        break;
                    case 7:
                        c3469y22 = (C3469y2) c3303n02.f11875u;
                        file = (File) c3303n02.f11874t;
                        str8 = (String) c3303n02.f11873s;
                        interfaceC3294L2 = (InterfaceC3294L) c3303n02.f11872r;
                        context3 = (Context) c3303n02.f11871q;
                        str7 = (String) c3303n02.f11870p;
                        try {
                            AbstractC4759u.m7881Y(obj6);
                            str6 = "episode_exports";
                            obj3 = "downloadId";
                            c3355a17 = null;
                            m7903z = c3469y22.m6280a();
                            c3355a1 = c3355a17;
                        } catch (Throwable th29) {
                            th = th29;
                            str6 = "episode_exports";
                            obj3 = "downloadId";
                            c3355a1 = null;
                            m7903z = AbstractC4759u.m7903z(th);
                            Context context1122222222222222222 = context3;
                            String str3122222222222222222 = str7;
                            String str3222222222222222222 = str8;
                            m1988a = C0914m.m1988a(m7903z);
                            if (m1988a != null) {
                            }
                            file.delete();
                            return m7903z;
                        }
                        Context context11222222222222222222 = context3;
                        String str31222222222222222222 = str7;
                        String str32222222222222222222 = str8;
                        m1988a = C0914m.m1988a(m7903z);
                        if (m1988a != null) {
                        }
                        file.delete();
                        return m7903z;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c3303n0 = new C3303N0(this, abstractC3097c);
        C3303N0 c3303n022 = c3303n0;
        Object obj62 = c3303n022.f11867A;
        EnumC2975a enumC2975a22 = EnumC2975a.f10724m;
        i8 = c3303n022.f11869C;
        C3355a1 c3355a182 = f12085a;
        switch (i8) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|1|(2:3|(11:5|6|7|(1:(2:10|11)(2:38|39))(3:40|41|(1:43))|12|13|(1:15)|16|(1:18)|19|(2:21|22)(6:24|(1:36)|30|(1:32)(1:35)|33|34)))|46|6|7|(0)(0)|12|13|(0)|16|(0)|19|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x002c, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0052, code lost:
    
        r10 = p174U3.AbstractC4759u.m7903z(r6);
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5986m(Context context, C3374e0 c3374e0, File file, String str, AbstractC3097c abstractC3097c) {
        C3322S0 c3322s0;
        int i8;
        Throwable m1988a;
        C0911j c0911j;
        byte[] m5952k;
        if (abstractC3097c instanceof C3322S0) {
            c3322s0 = (C3322S0) abstractC3097c;
            int i9 = c3322s0.f11946t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c3322s0.f11946t = i9 - Integer.MIN_VALUE;
                Object obj = c3322s0.f11944r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c3322s0.f11946t;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c3322s0.f11942p = file;
                    c3322s0.f11943q = str;
                    c3322s0.f11946t = 1;
                    C10363e c10363e = AbstractC7655P.f31475a;
                    obj = AbstractC7635F.m13216H(AbstractC10217o.f43607a, new C3330U0(c3374e0, context, null), c3322s0);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = c3322s0.f11943q;
                    file = c3322s0.f11942p;
                    AbstractC4759u.m7881Y(obj);
                }
                Object m7903z = (C0911j) obj;
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    C3057n0.f11008a.m5419t("Episode export could not read source csd id=" + str, m1988a);
                }
                c0911j = (C0911j) (m7903z instanceof C0913l ? null : m7903z);
                if (c0911j != null) {
                    C3057n0.f11008a.m5415e("Episode export repair skipped id=" + str + " reason=no_source_parameter_sets");
                    return Boolean.FALSE;
                }
                byte[] bArr = (byte[]) c0911j.f3268m;
                byte[] bArr2 = (byte[]) c0911j.f3269n;
                Integer m5954m = AbstractC3351Z1.m5954m(file, bArr, bArr2);
                boolean m5955n = AbstractC3351Z1.m5955n(file, AbstractC3351Z1.m5945d(bArr, bArr2));
                boolean z8 = m5955n && (m5952k = AbstractC3351Z1.m5952k(file)) != null && AbstractC3351Z1.m5942a(m5952k);
                C3057n0 c3057n0 = C3057n0.f11008a;
                int length = bArr.length;
                int length2 = bArr2.length;
                int intValue = m5954m != null ? m5954m.intValue() : -1;
                StringBuilder m8450u = AbstractC5147m.m8450u("Episode export repaired video config id=", length, str, " spsBytes=", " ppsBytes=");
                AbstractC5147m.m8424C(m8450u, length2, " neutered=", intValue, " wroteConfig=");
                m8450u.append(m5955n);
                m8450u.append(" configured=");
                m8450u.append(z8);
                c3057n0.m5415e(m8450u.toString());
                return Boolean.valueOf(z8);
            }
        }
        c3322s0 = new C3322S0(this, abstractC3097c);
        Object obj2 = c3322s0.f11944r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c3322s0.f11946t;
        if (i8 != 0) {
        }
        Object m7903z2 = (C0911j) obj2;
        m1988a = C0914m.m1988a(m7903z2);
        if (m1988a != null) {
        }
        c0911j = (C0911j) (m7903z2 instanceof C0913l ? null : m7903z2);
        if (c0911j != null) {
        }
    }

    /* renamed from: n */
    public final void m5987n(Context context, String str, boolean z8) {
        Object obj;
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(str, "downloadId");
        Context applicationContext = context.getApplicationContext();
        AbstractC5444k.m9025e(applicationContext);
        m5984g(applicationContext);
        if (m5981r(applicationContext)) {
            m5980p(new C3365c1(str, EnumC3360b1.f12110p, null, null, AbstractC3656a.m6791P(EnumC3170a.f11422o0, new Object[0], null, null, AbstractC1125G.m2226e0(new C0911j("downloadId", str), new C0911j("stage", "request")), 6), 12));
            return;
        }
        InterfaceC3294L m5880b = C3306O.f11891a.m5880b(applicationContext);
        EnumC3170a m5875o = C3306O.m5875o(applicationContext, m5880b);
        if (m5875o != null) {
            m5980p(new C3365c1(str, EnumC3360b1.f12110p, null, null, AbstractC3656a.m6791P(m5875o, new Object[0], null, null, AbstractC1125G.m2226e0(new C0911j("downloadId", str), new C0911j("stage", "request"), new C0911j("location", C3306O.m5870g(applicationContext, m5880b))), 6), 12));
            return;
        }
        SharedPreferences sharedPreferences = applicationContext.getApplicationContext().getSharedPreferences("episode_exports", 0);
        Set<String> set = C1120B.f3914m;
        Set<String> stringSet = sharedPreferences.getStringSet("delete_after", set);
        if (stringSet != null) {
            set = stringSet;
        }
        sharedPreferences.edit().putStringSet("pending", AbstractC1130L.m2243V(m5975h(applicationContext), str)).putStringSet("delete_after", z8 ? AbstractC1130L.m2243V(set, str) : AbstractC1130L.m2240S(set, str)).putString("location:".concat(str), m5880b.mo5850a()).apply();
        m5980p(new C3365c1(str, EnumC3360b1.f12107m, null, null, null, 28));
        C3057n0.f11008a.m5415e("Episode export requested id=" + str + " deleteAppCopy=" + z8);
        Iterator it = ((Iterable) ((C9528m0) C3467y0.f12539a.m6270k(applicationContext).f40064m).getValue()).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (AbstractC5444k.m9023c(((C3374e0) obj).m6058c(), str)) {
                    break;
                }
            }
        }
        C3374e0 c3374e0 = (C3374e0) obj;
        if (c3374e0 == null || !c3374e0.m6065j()) {
            return;
        }
        C3333V.m5901a(applicationContext, str, false);
    }

    /* renamed from: q */
    public final C9497U m5988q(Context context) {
        m5984g(context);
        return f12089e;
    }
}
