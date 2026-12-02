package p125O4;

import android.content.Context;
import com.anilili.data.model.Category;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.EpisodesResult;
import com.anilili.data.model.PipeModelsKt;
import com.anilili.data.model.SkipTimes;
import com.anilili.data.model.SourceVariant;
import com.anilili.data.model.StreamItem;
import com.anilili.data.model.SubtitleItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p009B0.C0275F;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1120B;
import p050F6.C1144m;
import p050F6.C1157z;
import p059G6.C1332j;
import p091K4.C2679x7;
import p100L4.C2880c2;
import p100L4.EnumC2932r;
import p100L4.EnumC2935s;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p117N4.EnumC3170a;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;
import p259d7.C6898i;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7636F0;
import p293h7.C7691l;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p340m7.AbstractC10217o;
import p340m7.C10207e;
import p349o.AbstractC10303E;
import p357o7.C10363e;
import p437y4.C12130F;
import p437y4.C12133G;
import p437y4.C12221l1;
import p442z0.AbstractC12295c;

/* renamed from: O4.A */
/* loaded from: classes.dex */
public final class C3250A {

    /* renamed from: a */
    public static final C3250A f11730a = new C3250A();

    /* renamed from: b */
    public static final C10207e f11731b = AbstractC7635F.m13221b(AbstractC4759u.m7874R(AbstractC7635F.m13223d(), AbstractC7655P.f31476b));

    /* renamed from: c */
    public static final C1144m f11732c = new C1144m();

    /* renamed from: d */
    public static C3371d2 f11733d;

    /* renamed from: e */
    public static C7636F0 f11734e;

    /* renamed from: f */
    public static volatile Context f11735f;

    /* renamed from: g */
    public static final C9528m0 f11736g;

    /* renamed from: h */
    public static final C9497U f11737h;

    /* renamed from: i */
    public static final C9528m0 f11738i;

    /* renamed from: j */
    public static final C9497U f11739j;

    /* renamed from: k */
    public static final List f11740k;

    static {
        C9528m0 m15748b = AbstractC9502Z.m15748b(null);
        f11736g = m15748b;
        f11737h = new C9497U(m15748b);
        C9528m0 m15748b2 = AbstractC9502Z.m15748b(C1120B.f3914m);
        f11738i = m15748b2;
        f11739j = new C9497U(m15748b2);
        f11740k = AbstractC1148q.m2345h0(5, 10, 25);
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x01a4, code lost:
    
        if (r0 == p102L6.EnumC2975a.f10724m) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01b7, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(1200, r2) != r3) goto L14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x004c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x01b7 -> B:12:0x0031). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m5751a(AbstractC3097c abstractC3097c) {
        C3438r c3438r;
        int i8;
        Context context;
        Context context2;
        C3371d2 c3371d2;
        Boolean bool;
        int i9;
        InterfaceC5042c m6036m;
        Object obj;
        C3418n c3418n;
        C1144m c1144m;
        C3371d2 c3371d22;
        List m2332r1;
        int i10 = 1;
        if (abstractC3097c instanceof C3438r) {
            c3438r = (C3438r) abstractC3097c;
            int i11 = c3438r.f12423s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3438r.f12423s = i11 - Integer.MIN_VALUE;
                Object obj2 = c3438r.f12422r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c3438r.f12423s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    Context context3 = f11735f;
                    if (context3 == null) {
                        return C0900B.f3255a;
                    }
                    context = context3;
                    c1144m = f11732c;
                    synchronized (c1144m) {
                    }
                } else {
                    if (i8 == 1) {
                        c3371d2 = c3438r.f12421q;
                        context = c3438r.f12420p;
                        AbstractC4759u.m7881Y(obj2);
                        bool = (Boolean) obj2;
                        if (bool == null) {
                        }
                        c3438r.f12420p = context;
                        c3438r.f12421q = null;
                        c3438r.f12423s = 2;
                        if (i9 == 0) {
                        }
                        if (c3371d2.m6029f()) {
                        }
                        m6036m = c3371d2.m6036m();
                        if (m6036m != null) {
                        }
                        obj = C0900B.f3255a;
                        if (obj != enumC2975a) {
                        }
                        return enumC2975a;
                    }
                    if (i8 != 2) {
                        if (i8 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        context2 = c3438r.f12420p;
                        AbstractC4759u.m7881Y(obj2);
                        context = context2;
                        i10 = 1;
                        c1144m = f11732c;
                        synchronized (c1144m) {
                            f11733d = (C3371d2) c1144m.m2258t();
                            m5759j();
                            c3371d22 = f11733d;
                        }
                        if (c3371d22 == null) {
                            return C0900B.f3255a;
                        }
                        Object obj3 = AbstractC3349Z.f12051a;
                        if (!AbstractC3349Z.m5940d(context, c3371d22.m6038o().f10607o)) {
                            C3057n0.f11008a.m5415e("Download queue stopped: out of space");
                            synchronized (c1144m) {
                                m2332r1 = AbstractC1147p.m2332r1(c1144m);
                                c1144m.clear();
                                f11733d = null;
                                m5759j();
                            }
                            C9528m0 c9528m0 = f11736g;
                            C3418n c3418n2 = (C3418n) c9528m0.getValue();
                            c9528m0.m15772i(c3418n2 != null ? C3418n.m6099a(c3418n2, 0, 0, null, EnumC3413m.f12319p, 15) : null);
                            m5756f(AbstractC1147p.m2318d1(m2332r1, c3371d22), EnumC3380f1.f12205o);
                            return C0900B.f3255a;
                        }
                        if (c3371d22.m6029f()) {
                            C9528m0 c9528m02 = f11736g;
                            C3418n c3418n3 = (C3418n) c9528m02.getValue();
                            c9528m02.m15772i(c3418n3 != null ? C3418n.m6099a(c3418n3, 0, 0, c3371d22.m6031h().getDisplayNumber(), null, 47) : null);
                        }
                        C3442s c3442s = new C3442s(context, c3371d22, null);
                        c3438r.f12420p = context;
                        c3438r.f12421q = c3371d22;
                        c3438r.f12423s = i10;
                        Object m13218J = AbstractC7635F.m13218J(300000L, c3442s, c3438r);
                        if (m13218J != enumC2975a) {
                            c3371d2 = c3371d22;
                            obj2 = m13218J;
                            bool = (Boolean) obj2;
                            if (bool == null) {
                                i9 = bool.booleanValue();
                            } else {
                                AbstractC0165m.m381D("Episode download gave up after 300s id=", c3371d2.m6030g(), " episode=", c3371d2.m6031h().getDisplayNumber(), C3057n0.f11008a);
                                i9 = 0;
                            }
                            c3438r.f12420p = context;
                            c3438r.f12421q = null;
                            c3438r.f12423s = 2;
                            EnumC3380f1 enumC3380f1 = i9 == 0 ? EnumC3380f1.f12203m : EnumC3380f1.f12204n;
                            if (c3371d2.m6029f()) {
                                C9528m0 c9528m03 = f11736g;
                                C3418n c3418n4 = (C3418n) c9528m03.getValue();
                                if (c3418n4 != null) {
                                    int m6103e = c3418n4.m6103e() + i9;
                                    int m6101c = c3418n4.m6101c() + (i9 ^ i10);
                                    boolean z8 = m6103e + m6101c >= c3418n4.m6104f();
                                    if (z8) {
                                        C3057n0.f11008a.m5415e("Bulk download finished queued=" + m6103e + " failed=" + m6101c);
                                    }
                                    c3418n = C3418n.m6099a(c3418n4, m6103e, m6101c, z8 ? null : c3418n4.m6100b(), z8 ? EnumC3413m.f12317n : c3418n4.m6102d(), 3);
                                } else {
                                    c3418n = null;
                                }
                                c9528m03.m15772i(c3418n);
                            }
                            m6036m = c3371d2.m6036m();
                            if (m6036m != null) {
                                C10363e c10363e = AbstractC7655P.f31475a;
                                obj = AbstractC7635F.m13216H(AbstractC10217o.f43607a, new C3454v(m6036m, enumC3380f1, null), c3438r);
                            }
                            obj = C0900B.f3255a;
                            if (obj != enumC2975a) {
                                context2 = context;
                                c3438r.f12420p = context2;
                                c3438r.f12423s = 3;
                            }
                        }
                        return enumC2975a;
                    }
                    context2 = c3438r.f12420p;
                    AbstractC4759u.m7881Y(obj2);
                    c3438r.f12420p = context2;
                    c3438r.f12423s = 3;
                }
            }
        }
        c3438r = new C3438r(abstractC3097c);
        Object obj22 = c3438r.f12422r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c3438r.f12423s;
        if (i8 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0141 -> B:11:0x0042). Please report as a decompilation issue!!! */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m5752b(Context context, C3371d2 c3371d2, AbstractC3097c abstractC3097c) {
        C3450u c3450u;
        int i8;
        Context context2;
        int i9;
        int i10;
        int i11;
        int i12;
        C3450u c3450u2;
        Set set;
        C3371d2 c3371d22;
        Context context3;
        C3371d2 c3371d23;
        Set set2;
        int i13;
        int i14;
        int i15;
        C3428p c3428p;
        C3250A c3250a = f11730a;
        if (abstractC3097c instanceof C3450u) {
            c3450u = (C3450u) abstractC3097c;
            int i16 = c3450u.f12457x;
            if ((i16 & Integer.MIN_VALUE) != 0) {
                c3450u.f12457x = i16 - Integer.MIN_VALUE;
                Object obj = c3450u.f12456w;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c3450u.f12457x;
                int i17 = 2;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    Set m2336v1 = AbstractC1147p.m2336v1(c3371d2.m6032i());
                    context2 = context;
                    Iterable<C3374e0> iterable = (Iterable) ((C9528m0) C3467y0.f12539a.m6270k(context2).f40064m).getValue();
                    if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                        for (C3374e0 c3374e0 : iterable) {
                            if (AbstractC5444k.m9023c(c3374e0.m6058c(), c3371d2.m6030g()) && c3374e0.m6065j()) {
                                i9 = 1;
                                break;
                            }
                        }
                    }
                    i9 = 0;
                    i10 = i9;
                    i11 = 0;
                    i12 = 0;
                    c3450u2 = c3450u;
                    set = m2336v1;
                    c3371d22 = c3371d2;
                    if (i12 < 3) {
                    }
                } else {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i18 = c3450u.f12455v;
                        i14 = c3450u.f12454u;
                        i13 = c3450u.f12453t;
                        C3428p c3428p2 = c3450u.f12452s;
                        Set set3 = c3450u.f12451r;
                        C3371d2 c3371d24 = c3450u.f12450q;
                        context3 = c3450u.f12449p;
                        AbstractC4759u.m7881Y(obj);
                        int i19 = i18;
                        c3450u2 = c3450u;
                        set = set3;
                        c3371d23 = c3371d24;
                        int i20 = i13;
                        i10 = i14;
                        context2 = context3;
                        if (!((Boolean) obj).booleanValue()) {
                            String m6030g = c3371d23.m6030g();
                            boolean z8 = i10 != 0;
                            EnumC2932r enumC2932r = (EnumC2932r) ((C9528m0) C2880c2.f10117H1.f40064m).getValue();
                            if (enumC2932r.m5223c()) {
                                C3355a1.f12085a.m5987n(context2, m6030g, (enumC2932r.m5222b() || z8) ? false : true);
                            }
                            return Boolean.TRUE;
                        }
                        set.add(c3428p2.m6111a().m6083k());
                        i11 = i19;
                        c3371d22 = c3371d23;
                        i12 = i20;
                        i17 = 2;
                        if (i12 < 3) {
                            return Boolean.FALSE;
                        }
                        int i21 = i12 + 1;
                        c3450u2.f12449p = context2;
                        c3450u2.f12450q = c3371d22;
                        c3450u2.f12451r = set;
                        c3450u2.f12452s = null;
                        c3450u2.f12453t = i21;
                        c3450u2.f12454u = i10;
                        c3450u2.f12455v = i11;
                        c3450u2.f12457x = 1;
                        Object m5760g = c3250a.m5760g(context2, c3371d22, set, c3450u2);
                        if (m5760g != enumC2975a) {
                            int i22 = i11;
                            set2 = set;
                            c3450u = c3450u2;
                            i15 = i22;
                            context3 = context2;
                            i14 = i10;
                            i13 = i21;
                            c3371d23 = c3371d22;
                            obj = m5760g;
                            c3428p = (C3428p) obj;
                            if (c3428p == null) {
                                return Boolean.FALSE;
                            }
                            if (i15 == 0) {
                                InterfaceC5040a m6026c = c3371d23.m6026c();
                                if (m6026c != null) {
                                    m6026c.mo15a();
                                }
                                i15 = 1;
                            }
                            EnumC2935s m6038o = c3371d23.m6038o();
                            c3450u.f12449p = context3;
                            c3450u.f12450q = c3371d23;
                            c3450u.f12451r = set2;
                            c3450u.f12452s = c3428p;
                            c3450u.f12453t = i13;
                            c3450u.f12454u = i14;
                            c3450u.f12455v = i15;
                            c3450u.f12457x = i17;
                            C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(c3450u));
                            c7691l.m13310u();
                            C3467y0.f12539a.m6271l(context3, c3428p.m6111a(), c3428p.m6112b(), m6038o, new C0275F(1, c7691l));
                            Object m13309t = c7691l.m13309t();
                            EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                            if (m13309t != enumC2975a) {
                                Set set4 = set2;
                                c3428p2 = c3428p;
                                obj = m13309t;
                                i19 = i15;
                                c3450u2 = c3450u;
                                set = set4;
                                int i202 = i13;
                                i10 = i14;
                                context2 = context3;
                                if (!((Boolean) obj).booleanValue()) {
                                }
                            }
                        }
                        return enumC2975a;
                    }
                    i15 = c3450u.f12455v;
                    i14 = c3450u.f12454u;
                    i13 = c3450u.f12453t;
                    set2 = c3450u.f12451r;
                    c3371d23 = c3450u.f12450q;
                    Context context4 = c3450u.f12449p;
                    AbstractC4759u.m7881Y(obj);
                    context3 = context4;
                    c3428p = (C3428p) obj;
                    if (c3428p == null) {
                    }
                }
            }
        }
        c3450u = new C3450u(abstractC3097c);
        Object obj2 = c3450u.f12456w;
        EnumC2975a enumC2975a3 = EnumC2975a.f10724m;
        i8 = c3450u.f12457x;
        int i172 = 2;
        if (i8 != 0) {
        }
    }

    /* renamed from: c */
    public static void m5753c() {
        synchronized (f11732c) {
            if (f11734e != null) {
                return;
            }
            f11734e = AbstractC7635F.m13243x(f11731b, null, null, new C3446t(), 3);
        }
    }

    /* renamed from: d */
    public static List m5754d(List list, int i8, String str, Double d8, Set set) {
        AbstractC5444k.m9028h(list, "episodes");
        AbstractC5444k.m9028h(str, "category");
        AbstractC5444k.m9028h(set, "alreadyHave");
        return AbstractC6904o.m12199B0(new C6898i(AbstractC6904o.m12205r0(AbstractC1147p.m2292D0(list), new C2679x7(1, d8)), false, new C3423o(set, i8, str, 0)));
    }

    /* renamed from: e */
    public static List m5755e(boolean z8, List list) {
        List m2332r1;
        C1144m c1144m = f11732c;
        synchronized (c1144m) {
            try {
                m2332r1 = z8 ? AbstractC1147p.m2332r1(c1144m) : C1157z.f3959m;
                if (z8) {
                    c1144m.clear();
                }
                c1144m.addAll(list);
                m5759j();
            } catch (Throwable th) {
                throw th;
            }
        }
        return m2332r1;
    }

    /* renamed from: f */
    public static void m5756f(List list, EnumC3380f1 enumC3380f1) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC5042c m6036m = ((C3371d2) it.next()).m6036m();
            if (m6036m != null) {
                arrayList.add(m6036m);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        AbstractC7635F.m13243x(f11731b, AbstractC10217o.f43607a, null, new C3458w(arrayList, enumC3380f1, null), 2);
    }

    /* renamed from: h */
    public static void m5757h(Context context, C3389h0 c3389h0, Set set, String str, int i8) {
        Context applicationContext = context.getApplicationContext();
        f11735f = applicationContext;
        C3467y0 c3467y0 = C3467y0.f12539a;
        AbstractC7635F.m13243x(f11731b, null, null, new C3470z(c3389h0, C3467y0.m6264o(c3389h0.m6077e(), c3389h0.m6074b(), c3389h0.m6078f()), str, set, i8, applicationContext, null), 3);
    }

    /* renamed from: i */
    public static void m5758i(Context context, int i8, String str, String str2, Category category, String str3, SourceVariant sourceVariant, List list, EpisodesResult episodesResult, EnumC2935s enumC2935s, boolean z8, boolean z9) {
        String str4 = str;
        EnumC2935s enumC2935s2 = enumC2935s;
        boolean z10 = z8;
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(str4, "seriesTitle");
        Category category2 = category;
        AbstractC5444k.m9028h(category2, "category");
        String str5 = str3;
        AbstractC5444k.m9028h(str5, "preferredProvider");
        AbstractC5444k.m9028h(sourceVariant, "variant");
        AbstractC5444k.m9028h(list, "episodes");
        EpisodesResult episodesResult2 = episodesResult;
        AbstractC5444k.m9028h(episodesResult2, "catalog");
        AbstractC5444k.m9028h(enumC2935s2, "quality");
        if (list.isEmpty()) {
            return;
        }
        f11735f = context.getApplicationContext();
        C9528m0 c9528m0 = f11736g;
        C3418n c3418n = new C3418n(str4, list.size());
        c9528m0.getClass();
        c9528m0.m15773k(null, c3418n);
        C3057n0 c3057n0 = C3057n0.f11008a;
        int size = list.size();
        String api = category2.getApi();
        String str6 = enumC2935s2.f10606n;
        StringBuilder m517r = AbstractC0203L.m517r(i8, size, "Bulk download start id=", " episodes=", " category=");
        AbstractC0203L.m525z(m517r, api, " quality=", str6, " matchQuality=");
        m517r.append(z10);
        m517r.append(" hardSubsOnly=");
        boolean z11 = z9;
        m517r.append(z11);
        c3057n0.m5415e(m517r.toString());
        List list2 = list;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new C3371d2(i8, str4, str2, category2, str5, sourceVariant, (EpisodeItem) it.next(), episodesResult2, enumC2935s2, true, z11, z10 && enumC2935s2.f10607o != null, null, 0, null, null, 61440));
            str4 = str;
            category2 = category;
            str5 = str3;
            episodesResult2 = episodesResult;
            enumC2935s2 = enumC2935s;
            z10 = z8;
            z11 = z9;
            arrayList = arrayList2;
        }
        m5756f(m5755e(true, arrayList), EnumC3380f1.f12206p);
        m5753c();
    }

    /* renamed from: j */
    public static void m5759j() {
        C1332j c1332j = new C1332j();
        C3371d2 c3371d2 = f11733d;
        if (c3371d2 != null) {
            c1332j.add(c3371d2.m6030g());
        }
        Iterator it = f11732c.iterator();
        while (it.hasNext()) {
            c1332j.add(((C3371d2) it.next()).m6030g());
        }
        f11738i.m15772i(AbstractC12295c.m19531h(c1332j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Type inference failed for: r4v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v19, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x01f1 -> B:26:0x00c5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x0352 -> B:11:0x035d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x040c -> B:25:0x0412). Please report as a decompilation issue!!! */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5760g(Context context, C3371d2 c3371d2, Set set, AbstractC3097c abstractC3097c) {
        C3462x c3462x;
        int i8;
        char c6;
        char c8;
        Set set2;
        Set m5829u;
        Context context2;
        C3462x c3462x2;
        boolean z8;
        long j8;
        ArrayList arrayList;
        C3371d2 c3371d22;
        Context context3;
        Set set3;
        C12130F m19367b;
        C12221l1 c12221l1;
        if (abstractC3097c instanceof C3462x) {
            c3462x = (C3462x) abstractC3097c;
            int i9 = c3462x.f12499A;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c3462x.f12499A = i9 - Integer.MIN_VALUE;
                Object obj = c3462x.f12509y;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c3462x.f12499A;
                String str = " id=";
                if (i8 != 0) {
                    c6 = 4;
                    c8 = 2;
                    AbstractC4759u.m7881Y(obj);
                    Set m2336v1 = AbstractC1147p.m2336v1(set);
                    ArrayList arrayList2 = new ArrayList();
                    long currentTimeMillis = System.currentTimeMillis() + 90000;
                    boolean m5806f = AbstractC3265D2.m5806f(c3371d2.m6028e(), c3371d2.m6034k());
                    set2 = m2336v1;
                    m5829u = m5806f ? AbstractC3265D2.m5829u(c3371d2.m6027d()) : C1120B.f3914m;
                    context2 = context;
                    c3462x2 = c3462x;
                    z8 = m5806f;
                    j8 = currentTimeMillis;
                    arrayList = arrayList2;
                    c3371d22 = c3371d2;
                    c12221l1 = AbstractC10102f.f43269a;
                    if (c12221l1 == null) {
                    }
                } else if (i8 == 1) {
                    c6 = 4;
                    c8 = 2;
                    boolean z9 = c3462x.f12508x;
                    long j9 = c3462x.f12507w;
                    Set set4 = c3462x.f12504t;
                    List list = c3462x.f12503s;
                    set3 = c3462x.f12502r;
                    C3371d2 c3371d23 = c3462x.f12501q;
                    context3 = c3462x.f12500p;
                    AbstractC4759u.m7881Y(obj);
                    m5829u = set4;
                    j8 = j9;
                    arrayList = list;
                    c3462x2 = c3462x;
                    z8 = z9;
                    c3371d22 = c3371d23;
                    m19367b = ((C12133G) obj).m19367b();
                    if (m19367b == null) {
                    }
                } else {
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z10 = c3462x.f12508x;
                    long j10 = c3462x.f12507w;
                    C3428p c3428p = c3462x.f12506v;
                    m19367b = c3462x.f12505u;
                    Set set5 = c3462x.f12504t;
                    List list2 = c3462x.f12503s;
                    Set set6 = c3462x.f12502r;
                    C3371d2 c3371d24 = c3462x.f12501q;
                    Context context4 = c3462x.f12500p;
                    AbstractC4759u.m7881Y(obj);
                    String str2 = " id=";
                    ArrayList arrayList3 = list2;
                    List list3 = (List) obj;
                    if (list3.isEmpty() && AbstractC3265D2.m5771B(list3, c3371d24.m6038o())) {
                        if (!arrayList3.isEmpty()) {
                            C3057n0 c3057n0 = C3057n0.f11008a;
                            String str3 = c3371d24.m6038o().f10606n;
                            String m6030g = c3371d24.m6030g();
                            String m6083k = ((C3428p) AbstractC1147p.m2299K0(arrayList3)).m6111a().m6083k();
                            String m19363a = m19367b.m19363a();
                            StringBuilder m519t = AbstractC0203L.m519t("Episode download switched server for ", str3, str2, m6030g, " from=");
                            AbstractC0203L.m525z(m519t, m6083k, " to=", m19363a, " offered=");
                            m519t.append(list3);
                            c3057n0.m5415e(m519t.toString());
                        }
                        return c3428p;
                    }
                    String str4 = str2;
                    Set set7 = set5;
                    arrayList3.add(c3428p);
                    C3057n0 c3057n02 = C3057n0.f11008a;
                    String str5 = c3371d24.m6038o().f10606n;
                    Set set8 = set6;
                    String m6030g2 = c3371d24.m6030g();
                    C3371d2 c3371d25 = c3371d24;
                    String m19363a2 = m19367b.m19363a();
                    ArrayList arrayList4 = arrayList3;
                    StringBuilder m519t2 = AbstractC0203L.m519t("Episode download server misses ", str5, str4, m6030g2, " provider=");
                    m519t2.append(m19363a2);
                    m519t2.append(" offered=");
                    m519t2.append(list3);
                    c3057n02.m5415e(m519t2.toString());
                    if (arrayList4.size() <= 4 || System.currentTimeMillis() > j10) {
                        return AbstractC1147p.m2299K0(arrayList4);
                    }
                    boolean z11 = z10;
                    c3462x2 = c3462x;
                    z8 = z11;
                    m5829u = set7;
                    c3371d22 = c3371d25;
                    context2 = context4;
                    j8 = j10;
                    set3 = set8;
                    set3.add(m19367b.m19363a());
                    str = str4;
                    set2 = set3;
                    arrayList = arrayList4;
                    c6 = 4;
                    c8 = 2;
                    c12221l1 = AbstractC10102f.f43269a;
                    if (c12221l1 == null) {
                        int m6024a = c3371d22.m6024a();
                        double number = c3371d22.m6031h().getNumber();
                        String m6037n = c3371d22.m6037n();
                        Category m6028e = c3371d22.m6028e();
                        SourceVariant m6040q = c3371d22.m6040q();
                        EpisodesResult m6027d = c3371d22.m6027d();
                        c3462x2.f12500p = context2;
                        c3462x2.f12501q = c3371d22;
                        c3462x2.f12502r = set2;
                        c3462x2.f12503s = arrayList;
                        c3462x2.f12504t = m5829u;
                        c3462x2.f12505u = null;
                        c3462x2.f12506v = null;
                        c3462x2.f12507w = j8;
                        c3462x2.f12508x = z8;
                        c3462x2.f12499A = 1;
                        C3462x c3462x3 = c3462x2;
                        Object m19390P = C12221l1.m19390P(c12221l1, m6024a, number, m6037n, m6028e, m6040q, m6027d, set2, m5829u, 0, false, null, c3462x3, 7936);
                        if (m19390P != enumC2975a) {
                            context3 = context2;
                            obj = m19390P;
                            set3 = set2;
                            c3462x2 = c3462x3;
                            m19367b = ((C12133G) obj).m19367b();
                            if (m19367b == null) {
                                C3428p c3428p2 = (C3428p) AbstractC1147p.m2301M0(arrayList);
                                if (c3428p2 != null) {
                                    AbstractC10303E.m16442F(AbstractC0203L.m519t("Episode download found no server with ", c3371d22.m6038o().f10606n, str, c3371d22.m6030g(), " keeping="), c3428p2.m6111a().m6083k(), C3057n0.f11008a);
                                    return c3428p2;
                                }
                                C0911j c0911j = new C0911j("anilistId", new Integer(c3371d22.m6024a()));
                                C0911j c0911j2 = new C0911j("episode", c3371d22.m6031h().getDisplayNumber());
                                C0911j c0911j3 = new C0911j("category", c3371d22.m6028e().getApi());
                                C0911j c0911j4 = new C0911j("variant", c3371d22.m6040q().getRoute());
                                C0911j c0911j5 = new C0911j("excludedProviders", AbstractC1147p.m2306R0(set3, ",", null, null, 0, null, null, 62));
                                C0911j c0911j6 = new C0911j("hardSubsOnly", Boolean.valueOf(z8));
                                C0911j[] c0911jArr = new C0911j[6];
                                c0911jArr[0] = c0911j;
                                c0911jArr[1] = c0911j2;
                                c0911jArr[c8] = c0911j3;
                                c0911jArr[3] = c0911j4;
                                c0911jArr[c6] = c0911j5;
                                c0911jArr[5] = c0911j6;
                                AbstractC3656a.m6791P(EnumC3170a.f11374I, new Object[0], null, null, AbstractC1125G.m2226e0(c0911jArr), 6);
                                return null;
                            }
                            if (!z8 || AbstractC3265D2.m5824p(m19367b.m19365c(), m19367b.m19364b().getSubtitles())) {
                                ArrayList arrayList5 = arrayList;
                                str2 = str;
                                StreamItem m5828t = AbstractC3265D2.m5828t(m19367b.m19363a(), m19367b.m19364b(), c3371d22.m6038o());
                                if (m5828t != null) {
                                    int m6024a2 = c3371d22.m6024a();
                                    String m6039p = c3371d22.m6039p();
                                    String displayNumber = c3371d22.m6031h().getDisplayNumber();
                                    String title = c3371d22.m6031h().getTitle();
                                    boolean filler = c3371d22.m6031h().getFiller();
                                    String m6025b = c3371d22.m6025b();
                                    String m19363a3 = m19367b.m19363a();
                                    String api = c3371d22.m6028e().getApi();
                                    String route = m19367b.m19365c().getRoute();
                                    boolean m6034k = c3371d22.m6034k();
                                    String referer = m5828t.getReferer();
                                    Map<String, String> headers = m5828t.getHeaders();
                                    List<SubtitleItem> subtitles = m19367b.m19364b().getSubtitles();
                                    ArrayList arrayList6 = new ArrayList(AbstractC1149r.m2354q0(subtitles, 10));
                                    for (SubtitleItem subtitleItem : subtitles) {
                                        arrayList6.add(new C3414m0(subtitleItem.getUrl(), subtitleItem.getLabel(), subtitleItem.getLanguage(), subtitleItem.getReferer(), subtitleItem.getHeaders(), subtitleItem.getMimeType(), 8));
                                    }
                                    SkipTimes skip = m19367b.m19364b().getSkip();
                                    c3428p = new C3428p(m5828t, new C3389h0(m6024a2, m6039p, displayNumber, title, filler, m6025b, m19363a3, api, null, route, m6034k, referer, headers, arrayList6, AbstractC1147p.m2332r1(AbstractC1130L.m2243V(set3, m19367b.m19363a())), AbstractC5444k.m9023c(m19367b.m19363a(), c3371d22.m6037n()) ? c3371d22.m6033j() : 0, (skip == null || !PipeModelsKt.hasUsableWindow(skip)) ? null : skip, 237824));
                                    if (!c3371d22.m6035l()) {
                                        return c3428p;
                                    }
                                    C3333V c3333v = C3333V.f11981a;
                                    List<StreamItem> streams = m19367b.m19364b().getStreams();
                                    c3462x2.f12500p = context3;
                                    c3462x2.f12501q = c3371d22;
                                    c3462x2.f12502r = set3;
                                    c3462x2.f12503s = arrayList5;
                                    c3462x2.f12504t = m5829u;
                                    c3462x2.f12505u = m19367b;
                                    c3462x2.f12506v = c3428p;
                                    c3462x2.f12507w = j8;
                                    c3462x2.f12508x = z8;
                                    c3462x2.f12499A = 2;
                                    obj = c3333v.m5903c(context3, m5828t, streams, c3462x2);
                                    if (obj != enumC2975a) {
                                        C3462x c3462x4 = c3462x2;
                                        z10 = z8;
                                        c3462x = c3462x4;
                                        set6 = set3;
                                        context4 = context3;
                                        j10 = j8;
                                        arrayList3 = arrayList5;
                                        c3371d24 = c3371d22;
                                        set5 = m5829u;
                                        List list32 = (List) obj;
                                        if (list32.isEmpty()) {
                                        }
                                        String str42 = str2;
                                        Set set72 = set5;
                                        arrayList3.add(c3428p);
                                        C3057n0 c3057n022 = C3057n0.f11008a;
                                        String str52 = c3371d24.m6038o().f10606n;
                                        Set set82 = set6;
                                        String m6030g22 = c3371d24.m6030g();
                                        C3371d2 c3371d252 = c3371d24;
                                        String m19363a22 = m19367b.m19363a();
                                        ArrayList arrayList42 = arrayList3;
                                        StringBuilder m519t22 = AbstractC0203L.m519t("Episode download server misses ", str52, str42, m6030g22, " provider=");
                                        m519t22.append(m19363a22);
                                        m519t22.append(" offered=");
                                        m519t22.append(list32);
                                        c3057n022.m5415e(m519t22.toString());
                                        if (arrayList42.size() <= 4) {
                                        }
                                        return AbstractC1147p.m2299K0(arrayList42);
                                    }
                                } else {
                                    str42 = str2;
                                    arrayList42 = arrayList5;
                                    context2 = context3;
                                    set3.add(m19367b.m19363a());
                                    str = str42;
                                    set2 = set3;
                                    arrayList = arrayList42;
                                    c6 = 4;
                                    c8 = 2;
                                    c12221l1 = AbstractC10102f.f43269a;
                                    if (c12221l1 == null) {
                                        AbstractC5444k.m9032l("repository");
                                        throw null;
                                    }
                                }
                            } else {
                                C3057n0 c3057n03 = C3057n0.f11008a;
                                String m6030g3 = c3371d22.m6030g();
                                String m19363a4 = m19367b.m19363a();
                                ArrayList arrayList7 = arrayList;
                                String route2 = m19367b.m19365c().getRoute();
                                StringBuilder m519t3 = AbstractC0203L.m519t("Episode download skipped a soft-sub server id=", m6030g3, " provider=", m19363a4, " variant=");
                                m519t3.append(route2);
                                c3057n03.m5415e(m519t3.toString());
                                set3.add(m19367b.m19363a());
                                arrayList = arrayList7;
                                set2 = set3;
                                context2 = context3;
                                str = str;
                                c12221l1 = AbstractC10102f.f43269a;
                                if (c12221l1 == null) {
                                }
                            }
                        }
                        return enumC2975a;
                    }
                }
            }
        }
        c3462x = new C3462x(this, abstractC3097c);
        Object obj2 = c3462x.f12509y;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c3462x.f12499A;
        String str6 = " id=";
        if (i8 != 0) {
        }
    }
}
