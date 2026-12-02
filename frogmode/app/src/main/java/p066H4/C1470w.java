package p066H4;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import p005A4.C0153a;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p091K4.C2148L0;
import p091K4.C2379c1;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;
import p414v7.C11588d;
import p423w7.C11862s;

/* renamed from: H4.w */
/* loaded from: classes3.dex */
public final class C1470w {

    /* renamed from: a */
    public static final C1470w f5136a = new C1470w();

    /* renamed from: b */
    public static final C11862s f5137b = AbstractC10102f.m16041H(new C0153a(22));

    /* renamed from: c */
    public static final C11588d f5138c = AbstractC10108l.m16108K(C1450c.Companion.serializer());

    /* renamed from: d */
    public static final C10725c f5139d = new C10725c();

    /* renamed from: e */
    public static final C9528m0 f5140e;

    /* renamed from: f */
    public static final C9497U f5141f;

    static {
        C9528m0 m15748b = AbstractC9502Z.m15748b(C1157z.f3959m);
        f5140e = m15748b;
        f5141f = new C9497U(m15748b);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:0|1|(2:3|(11:5|6|7|(1:(1:(11:11|12|13|14|(2:17|15)|18|19|(1:21)|23|24|25)(2:32|33))(1:34))(3:77|(1:79)|50)|35|36|(8:57|58|(1:60)(1:69)|61|(1:63)|64|(1:66)|67)|38|(1:40)(1:56)|41|(3:45|46|(3:48|(9:51|14|(1:15)|18|19|(0)|23|24|25)|50)(2:52|53))(4:44|23|24|25)))|81|6|7|(0)(0)|35|36|(0)|38|(0)(0)|41|(0)|45|46|(0)(0)|(1:(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:0|1|(11:(2:3|(11:5|6|7|(1:(1:(11:11|12|13|14|(2:17|15)|18|19|(1:21)|23|24|25)(2:32|33))(1:34))(3:77|(1:79)|50)|35|36|(8:57|58|(1:60)(1:69)|61|(1:63)|64|(1:66)|67)|38|(1:40)(1:56)|41|(3:45|46|(3:48|(9:51|14|(1:15)|18|19|(0)|23|24|25)|50)(2:52|53))(4:44|23|24|25)))|35|36|(0)|38|(0)(0)|41|(0)|45|46|(0)(0))|81|6|7|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0151, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x014f, code lost:
    
        r1 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0044, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0114 A[Catch: all -> 0x0044, Exception -> 0x0047, LOOP:0: B:15:0x010e->B:17:0x0114, LOOP_END, TryCatch #0 {all -> 0x0044, blocks: (B:13:0x003f, B:14:0x00fd, B:15:0x010e, B:17:0x0114, B:19:0x012b, B:21:0x0131, B:23:0x0164, B:28:0x0159, B:30:0x015d, B:31:0x016c), top: B:7:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0131 A[Catch: all -> 0x0044, Exception -> 0x0047, TRY_LEAVE, TryCatch #0 {all -> 0x0044, blocks: (B:13:0x003f, B:14:0x00fd, B:15:0x010e, B:17:0x0114, B:19:0x012b, B:21:0x0131, B:23:0x0164, B:28:0x0159, B:30:0x015d, B:31:0x016c), top: B:7:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x015d A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:13:0x003f, B:14:0x00fd, B:15:0x010e, B:17:0x0114, B:19:0x012b, B:21:0x0131, B:23:0x0164, B:28:0x0159, B:30:0x015d, B:31:0x016c), top: B:7:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x016c A[Catch: all -> 0x0044, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0044, blocks: (B:13:0x003f, B:14:0x00fd, B:15:0x010e, B:17:0x0114, B:19:0x012b, B:21:0x0131, B:23:0x0164, B:28:0x0159, B:30:0x015d, B:31:0x016c), top: B:7:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e5 A[Catch: all -> 0x00b6, Exception -> 0x0151, TRY_LEAVE, TryCatch #1 {all -> 0x00b6, blocks: (B:36:0x0074, B:61:0x00a0, B:64:0x00a5, B:66:0x00a9, B:67:0x00af, B:38:0x00b8, B:41:0x00cf, B:46:0x00e1, B:48:0x00e5, B:52:0x0153, B:53:0x0158, B:71:0x009c, B:58:0x008b, B:60:0x0091), top: B:35:0x0074, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0153 A[Catch: all -> 0x00b6, Exception -> 0x0151, TRY_ENTER, TryCatch #1 {all -> 0x00b6, blocks: (B:36:0x0074, B:61:0x00a0, B:64:0x00a5, B:66:0x00a9, B:67:0x00af, B:38:0x00b8, B:41:0x00cf, B:46:0x00e1, B:48:0x00e5, B:52:0x0153, B:53:0x0158, B:71:0x009c, B:58:0x008b, B:60:0x0091), top: B:35:0x0074, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x008b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [H4.v, K6.d] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, q7.c] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m3160a(Context context, AbstractC3097c abstractC3097c) {
        ?? r12;
        int i8;
        C9528m0 c9528m0;
        Context context2;
        InterfaceC10723a interfaceC10723a;
        SharedPreferences sharedPreferences;
        Object m7903z;
        InterfaceC10723a interfaceC10723a2;
        C2379c1 c2379c1;
        SharedPreferences sharedPreferences2;
        ArrayList arrayList;
        try {
            if (abstractC3097c instanceof C1469v) {
                C1469v c1469v = (C1469v) abstractC3097c;
                int i9 = c1469v.f5135t;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c1469v.f5135t = i9 - Integer.MIN_VALUE;
                    r12 = c1469v;
                    Object obj = r12.f5133r;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = r12.f5135t;
                    C11588d c11588d = f5138c;
                    C11862s c11862s = f5137b;
                    c9528m0 = f5140e;
                    boolean z8 = true;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        r12.f5131p = context;
                        ?? r42 = f5139d;
                        r12.f5132q = r42;
                        r12.f5135t = 1;
                        if (r42.m17199d(r12) != enumC2975a) {
                            context2 = context;
                            interfaceC10723a = r42;
                        }
                        return enumC2975a;
                    }
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        sharedPreferences2 = (SharedPreferences) r12.f5132q;
                        interfaceC10723a2 = (InterfaceC10723a) r12.f5131p;
                        try {
                            AbstractC4759u.m7881Y(obj);
                            Iterable<C0911j> iterable = (Iterable) obj;
                            arrayList = new ArrayList(AbstractC1149r.m2354q0(iterable, 10));
                            for (C0911j c0911j : iterable) {
                                arrayList.add(new C1450c((String) c0911j.f3268m, (String) c0911j.f3269n));
                            }
                            if (!arrayList.isEmpty()) {
                                c9528m0.getClass();
                                c9528m0.m15773k(null, arrayList);
                                sharedPreferences2.edit().putString("list", c11862s.m19039c(c11588d, arrayList)).putLong("fetched_at", System.currentTimeMillis()).apply();
                            }
                        } catch (Exception e3) {
                            e = e3;
                            if (!(e instanceof CancellationException)) {
                                throw e;
                            }
                            C3057n0.f11008a.m5419t("Profile avatars fetch failed", e);
                            C0900B c0900b = C0900B.f3255a;
                            ((C10725c) interfaceC10723a2).m17201f(null);
                            return c0900b;
                        }
                        C0900B c0900b2 = C0900B.f3255a;
                        ((C10725c) interfaceC10723a2).m17201f(null);
                        return c0900b2;
                    }
                    InterfaceC10723a interfaceC10723a3 = (InterfaceC10723a) r12.f5132q;
                    context2 = (Context) r12.f5131p;
                    AbstractC4759u.m7881Y(obj);
                    interfaceC10723a = interfaceC10723a3;
                    sharedPreferences = context2.getApplicationContext().getSharedPreferences("anilili_profile_avatars", 0);
                    if (((List) c9528m0.getValue()).isEmpty()) {
                        try {
                            String string = sharedPreferences.getString("list", null);
                            m7903z = string != null ? (List) c11862s.m19038b(string, c11588d) : null;
                        } catch (Throwable th) {
                            m7903z = AbstractC4759u.m7903z(th);
                        }
                        if (m7903z instanceof C0913l) {
                            m7903z = null;
                        }
                        Object obj2 = (List) m7903z;
                        if (obj2 == null) {
                            obj2 = C1157z.f3959m;
                        }
                        c9528m0.getClass();
                        c9528m0.m15773k(null, obj2);
                    }
                    if (System.currentTimeMillis() - sharedPreferences.getLong("fetched_at", 0L) < 604800000) {
                        z8 = false;
                    }
                    if (((Collection) c9528m0.getValue()).isEmpty() && z8) {
                        interfaceC10723a2 = interfaceC10723a;
                        C0900B c0900b22 = C0900B.f3255a;
                        ((C10725c) interfaceC10723a2).m17201f(null);
                        return c0900b22;
                    }
                    c2379c1 = AbstractC10102f.f43272d;
                    if (c2379c1 != null) {
                        AbstractC5444k.m9032l("aniList");
                        throw null;
                    }
                    r12.f5131p = interfaceC10723a;
                    r12.f5132q = sharedPreferences;
                    r12.f5135t = 2;
                    Set set = C2379c1.f8572o;
                    obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2148L0(c2379c1, null), r12);
                    if (obj != enumC2975a) {
                        interfaceC10723a2 = interfaceC10723a;
                        sharedPreferences2 = sharedPreferences;
                        Iterable<C0911j> iterable2 = (Iterable) obj;
                        arrayList = new ArrayList(AbstractC1149r.m2354q0(iterable2, 10));
                        while (r0.hasNext()) {
                        }
                        if (!arrayList.isEmpty()) {
                        }
                        C0900B c0900b222 = C0900B.f3255a;
                        ((C10725c) interfaceC10723a2).m17201f(null);
                        return c0900b222;
                    }
                    return enumC2975a;
                }
            }
            sharedPreferences = context2.getApplicationContext().getSharedPreferences("anilili_profile_avatars", 0);
            if (((List) c9528m0.getValue()).isEmpty()) {
            }
            if (System.currentTimeMillis() - sharedPreferences.getLong("fetched_at", 0L) < 604800000) {
            }
            if (((Collection) c9528m0.getValue()).isEmpty()) {
            }
            c2379c1 = AbstractC10102f.f43272d;
            if (c2379c1 != null) {
            }
        } catch (Throwable th2) {
            th = th2;
            r12 = interfaceC10723a;
            ((C10725c) r12).m17201f(null);
            throw th;
        }
        r12 = new C1469v(this, abstractC3097c);
        Object obj3 = r12.f5133r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = r12.f5135t;
        C11588d c11588d2 = f5138c;
        C11862s c11862s2 = f5137b;
        c9528m0 = f5140e;
        boolean z82 = true;
        if (i8 != 0) {
        }
    }
}
