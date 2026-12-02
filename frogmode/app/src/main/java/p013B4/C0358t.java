package p013B4;

import android.app.ActivityManager;
import android.content.Context;
import android.os.SystemClock;
import com.anilili.MiruroApp;
import java.io.File;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlinx.serialization.KSerializer;
import p041E6.C0900B;
import p041E6.C0916o;
import p050F6.AbstractC1145n;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p266e7.AbstractC7034a;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7636F0;
import p333m0.AbstractC10102f;
import p340m7.C10207e;
import p357o7.ExecutorC10362d;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;
import p395t2.AbstractC10980c;
import p423w7.C11862s;
import p442z0.AbstractC12295c;

/* renamed from: B4.t */
/* loaded from: classes.dex */
public final class C0358t {

    /* renamed from: a */
    public final C11862s f1220a;

    /* renamed from: b */
    public final Context f1221b;

    /* renamed from: c */
    public final C0916o f1222c = AbstractC12295c.m19507B(new C0339a(0, this));

    /* renamed from: d */
    public final C10207e f1223d = AbstractC7635F.m13221b(AbstractC4759u.m7874R(AbstractC7635F.m13223d(), AbstractC7655P.f31476b));

    /* renamed from: e */
    public final InterfaceC10723a[] f1224e;

    /* renamed from: f */
    public final int f1225f;

    /* renamed from: g */
    public final long f1226g;

    /* renamed from: h */
    public final int f1227h;

    /* renamed from: i */
    public final LinkedHashMap f1228i;

    /* renamed from: j */
    public long f1229j;

    /* renamed from: k */
    public final LinkedHashMap f1230k;

    /* renamed from: l */
    public C7636F0 f1231l;

    /* renamed from: m */
    public final C10725c f1232m;

    /* renamed from: n */
    public Long f1233n;

    /* renamed from: o */
    public int f1234o;

    public C0358t(MiruroApp miruroApp, C11862s c11862s) {
        this.f1220a = c11862s;
        this.f1221b = miruroApp.getApplicationContext();
        InterfaceC10723a[] interfaceC10723aArr = new InterfaceC10723a[64];
        for (int i8 = 0; i8 < 64; i8++) {
            interfaceC10723aArr[i8] = new C10725c();
        }
        this.f1224e = interfaceC10723aArr;
        Object systemService = this.f1221b.getSystemService("activity");
        AbstractC5444k.m9026f(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        boolean isLowRamDevice = ((ActivityManager) systemService).isLowRamDevice();
        boolean z8 = AbstractC10102f.f43275g;
        int i9 = (z8 || isLowRamDevice) ? 40 : 150;
        this.f1225f = i9;
        long j8 = (z8 || isLowRamDevice) ? 2097152L : 8388608L;
        this.f1226g = j8;
        int i10 = isLowRamDevice ? 300 : 800;
        this.f1227h = i10;
        this.f1228i = new LinkedHashMap(i9, 0.75f, true);
        this.f1230k = new LinkedHashMap();
        this.f1232m = new C10725c();
        C3057n0.f11008a.m5415e("AppCache file store memoryEntries=" + i9 + " memoryBytes=" + j8 + " diskEntries=" + i10 + " lowRam=" + isLowRamDevice + " tv=" + AbstractC10102f.f43275g);
        AbstractC7635F.m13243x(this.f1223d, null, null, new C0341c(this, null), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m852a(AbstractC3097c abstractC3097c) {
        C0342d c0342d;
        int i8;
        if (abstractC3097c instanceof C0342d) {
            c0342d = (C0342d) abstractC3097c;
            int i9 = c0342d.f1142r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c0342d.f1142r = i9 - Integer.MIN_VALUE;
                Object obj = c0342d.f1140p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c0342d.f1142r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    synchronized (this.f1228i) {
                        this.f1228i.clear();
                        this.f1229j = 0L;
                    }
                    synchronized (this.f1230k) {
                        this.f1230k.clear();
                    }
                    ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                    C0343e c0343e = new C0343e(this, null);
                    c0342d.f1142r = 1;
                    if (AbstractC7635F.m13216H(executorC10362d, c0343e, c0342d) == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                C3057n0.f11008a.m5415e("AppCache cleared");
                return C0900B.f3255a;
            }
        }
        c0342d = new C0342d(this, abstractC3097c);
        Object obj2 = c0342d.f1140p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c0342d.f1142r;
        if (i8 != 0) {
        }
        C3057n0.f11008a.m5415e("AppCache cleared");
        return C0900B.f3255a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m853b(C0359u c0359u, KSerializer kSerializer, AbstractC3097c abstractC3097c) {
        C0344f c0344f;
        int i8;
        if (abstractC3097c instanceof C0344f) {
            c0344f = (C0344f) abstractC3097c;
            int i9 = c0344f.f1147s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c0344f.f1147s = i9 - Integer.MIN_VALUE;
                Object obj = c0344f.f1145q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c0344f.f1147s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    try {
                        return this.f1220a.m19038b(AbstractC4759u.m7861C(c0359u.f1236b), kSerializer);
                    } catch (Exception unused) {
                        ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                        C0345g c0345g = new C0345g(this, c0359u, null);
                        c0344f.f1144p = c0359u;
                        c0344f.f1147s = 1;
                        if (AbstractC7635F.m13216H(executorC10362d, c0345g, c0344f) == enumC2975a) {
                            return enumC2975a;
                        }
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c0359u = c0344f.f1144p;
                    AbstractC4759u.m7881Y(obj);
                }
                String str = c0359u.f1235a;
                synchronized (this.f1228i) {
                    C0359u c0359u2 = (C0359u) this.f1228i.remove(str);
                    if (c0359u2 != null) {
                        this.f1229j -= AbstractC5779a.m9590h(c0359u2);
                    }
                }
                return null;
            }
        }
        c0344f = new C0344f(this, abstractC3097c);
        Object obj2 = c0344f.f1145q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c0344f.f1147s;
        if (i8 != 0) {
        }
        String str2 = c0359u.f1235a;
        synchronized (this.f1228i) {
        }
    }

    /* renamed from: c */
    public final File m854c(String str) {
        File m855d = m855d();
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = str.getBytes(AbstractC7034a.f28352a);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        byte[] digest = messageDigest.digest(bytes);
        AbstractC5444k.m9027g(digest, "digest(...)");
        return new File(m855d, AbstractC5147m.m8442m(AbstractC1145n.m2280n0(digest, "", new C0340b(1), 30), ".cache"));
    }

    /* renamed from: d */
    public final File m855d() {
        return (File) this.f1222c.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0076 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m856e(String str, KSerializer kSerializer, AbstractC3097c abstractC3097c) {
        C0347i c0347i;
        Object obj;
        int i8;
        KSerializer kSerializer2;
        long j8;
        C0359u c0359u;
        Object m853b;
        C0359u c0359u2;
        if (abstractC3097c instanceof C0347i) {
            c0347i = (C0347i) abstractC3097c;
            int i9 = c0347i.f1155t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c0347i.f1155t = i9 - Integer.MIN_VALUE;
                Object obj2 = c0347i.f1153r;
                obj = EnumC2975a.f10724m;
                i8 = c0347i.f1155t;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    long currentTimeMillis = System.currentTimeMillis();
                    c0347i.f1151p = kSerializer;
                    c0347i.f1152q = currentTimeMillis;
                    c0347i.f1155t = 1;
                    obj2 = m861k(str, c0347i);
                    if (obj2 != obj) {
                        kSerializer2 = kSerializer;
                        j8 = currentTimeMillis;
                    }
                    return obj;
                }
                if (i8 != 1) {
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j8 = c0347i.f1152q;
                    c0359u2 = (C0359u) c0347i.f1151p;
                    AbstractC4759u.m7881Y(obj2);
                    if (obj2 != null) {
                        return null;
                    }
                    m863m(c0359u2, j8);
                    return obj2;
                }
                j8 = c0347i.f1152q;
                kSerializer2 = (KSerializer) c0347i.f1151p;
                AbstractC4759u.m7881Y(obj2);
                c0359u = (C0359u) obj2;
                if (c0359u != null || j8 > c0359u.f1238d) {
                    return null;
                }
                c0347i.f1151p = c0359u;
                c0347i.f1152q = j8;
                c0347i.f1155t = 2;
                m853b = m853b(c0359u, kSerializer2, c0347i);
                if (m853b != obj) {
                    c0359u2 = c0359u;
                    obj2 = m853b;
                    if (obj2 != null) {
                    }
                }
                return obj;
            }
        }
        c0347i = new C0347i(this, abstractC3097c);
        Object obj22 = c0347i.f1153r;
        obj = EnumC2975a.f10724m;
        i8 = c0347i.f1155t;
        if (i8 != 0) {
        }
        c0359u = (C0359u) obj22;
        if (c0359u != null) {
            return null;
        }
        c0347i.f1151p = c0359u;
        c0347i.f1152q = j8;
        c0347i.f1155t = 2;
        m853b = m853b(c0359u, kSerializer2, c0347i);
        if (m853b != obj) {
        }
        return obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0166, code lost:
    
        if (((java.lang.Boolean) r14.mo3i(r5, new java.lang.Long(r7))).booleanValue() == true) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0176, code lost:
    
        if ((r11 - r7) >= r13.longValue()) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x014a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0182 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x018d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x019f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0205 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0206 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m857f(String str, KSerializer kSerializer, long j8, long j9, boolean z8, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5044e interfaceC5044e, Long l8, InterfaceC5042c interfaceC5042c3, InterfaceC2717d interfaceC2717d) {
        C0348j c0348j;
        int i8;
        InterfaceC5042c interfaceC5042c4;
        long j10;
        boolean z9;
        Object obj;
        long j11;
        InterfaceC5042c interfaceC5042c5;
        InterfaceC5042c interfaceC5042c6;
        InterfaceC5044e interfaceC5044e2;
        Long l9;
        long j12;
        C0359u c0359u;
        KSerializer kSerializer2;
        long j13;
        long j14;
        String str2;
        long j15;
        InterfaceC5042c interfaceC5042c7;
        Object obj2;
        InterfaceC5042c interfaceC5042c8;
        InterfaceC5044e interfaceC5044e3;
        KSerializer kSerializer3;
        InterfaceC5042c interfaceC5042c9;
        InterfaceC5042c interfaceC5042c10;
        boolean z10;
        Object obj3;
        C0358t c0358t = this;
        String str3 = str;
        if (interfaceC2717d instanceof C0348j) {
            c0348j = (C0348j) interfaceC2717d;
            int i9 = c0348j.f1159D;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c0348j.f1159D = i9 - Integer.MIN_VALUE;
                Object obj4 = c0348j.f1157B;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c0348j.f1159D;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj4);
                    long currentTimeMillis = System.currentTimeMillis();
                    c0348j.f1160p = str3;
                    c0348j.f1161q = kSerializer;
                    c0348j.f1162r = interfaceC5042c;
                    interfaceC5042c4 = interfaceC5042c2;
                    c0348j.f1163s = interfaceC5042c4;
                    c0348j.f1164t = interfaceC5044e;
                    c0348j.f1165u = l8;
                    c0348j.f1166v = interfaceC5042c3;
                    j10 = j8;
                    c0348j.f1168x = j10;
                    c0348j.f1169y = j9;
                    z9 = z8;
                    c0348j.f1156A = z9;
                    c0348j.f1170z = currentTimeMillis;
                    c0348j.f1159D = 1;
                    Object m861k = c0358t.m861k(str3, c0348j);
                    if (m861k != enumC2975a) {
                        obj = m861k;
                        j11 = currentTimeMillis;
                        interfaceC5042c5 = interfaceC5042c3;
                        interfaceC5042c6 = interfaceC5042c;
                        interfaceC5044e2 = interfaceC5044e;
                        l9 = l8;
                        j12 = j9;
                    }
                }
                if (i8 == 1) {
                    long j16 = c0348j.f1170z;
                    boolean z11 = c0348j.f1156A;
                    j12 = c0348j.f1169y;
                    j10 = c0348j.f1168x;
                    InterfaceC5042c interfaceC5042c11 = c0348j.f1166v;
                    l9 = c0348j.f1165u;
                    interfaceC5044e2 = c0348j.f1164t;
                    InterfaceC5042c interfaceC5042c12 = c0348j.f1163s;
                    interfaceC5042c6 = c0348j.f1162r;
                    kSerializer = c0348j.f1161q;
                    str3 = (String) c0348j.f1160p;
                    AbstractC4759u.m7881Y(obj4);
                    obj = obj4;
                    j11 = j16;
                    interfaceC5042c5 = interfaceC5042c11;
                    interfaceC5042c4 = interfaceC5042c12;
                    z9 = z11;
                } else {
                    if (i8 == 2) {
                        long j17 = c0348j.f1170z;
                        boolean z12 = c0348j.f1156A;
                        long j18 = c0348j.f1169y;
                        long j19 = c0348j.f1168x;
                        C0359u c0359u2 = c0348j.f1167w;
                        InterfaceC5042c interfaceC5042c13 = c0348j.f1166v;
                        Long l10 = c0348j.f1165u;
                        interfaceC5044e3 = c0348j.f1164t;
                        InterfaceC5042c interfaceC5042c14 = c0348j.f1163s;
                        InterfaceC5042c interfaceC5042c15 = c0348j.f1162r;
                        KSerializer kSerializer4 = c0348j.f1161q;
                        str2 = (String) c0348j.f1160p;
                        AbstractC4759u.m7881Y(obj4);
                        j13 = j18;
                        j14 = j19;
                        z9 = z12;
                        l9 = l10;
                        j15 = j17;
                        c0359u = c0359u2;
                        interfaceC5042c8 = interfaceC5042c14;
                        obj2 = obj4;
                        interfaceC5042c7 = interfaceC5042c13;
                        interfaceC5042c6 = interfaceC5042c15;
                        kSerializer2 = kSerializer4;
                        interfaceC5044e2 = interfaceC5044e3;
                        interfaceC5042c4 = interfaceC5042c8;
                        if (c0359u != null || obj2 == null) {
                            kSerializer3 = kSerializer2;
                            interfaceC5042c9 = interfaceC5042c4;
                            interfaceC5042c10 = interfaceC5042c6;
                        } else {
                            interfaceC5042c9 = interfaceC5042c4;
                            interfaceC5042c10 = interfaceC5042c6;
                            long j20 = c0359u.f1237c;
                            if (interfaceC5044e2 != null) {
                                kSerializer3 = kSerializer2;
                                z10 = true;
                            } else {
                                kSerializer3 = kSerializer2;
                                z10 = true;
                            }
                            if (l9 != null) {
                            }
                        }
                        z10 = false;
                        if (z10 && !z9) {
                            AbstractC10980c.m17938t("AppCache refetching outdated value key=", str2, C3057n0.f11008a);
                        }
                        if (z9 && !z10 && c0359u != null && obj2 != null && j15 <= c0359u.f1238d) {
                            c0358t.m863m(c0359u, j15);
                            return obj2;
                        }
                        if (z9 && !z10 && c0359u != null && obj2 != null && j15 <= c0359u.f1238d + j13) {
                            c0358t.m863m(c0359u, j15);
                            AbstractC7635F.m13243x(c0358t.f1223d, null, null, new C0349k(c0358t, str2, kSerializer3, j14, interfaceC5042c10, interfaceC5042c9, interfaceC5044e2, interfaceC5042c7, null), 3);
                            return obj2;
                        }
                        KSerializer kSerializer5 = kSerializer3;
                        InterfaceC5042c interfaceC5042c16 = interfaceC5042c10;
                        InterfaceC5042c interfaceC5042c17 = interfaceC5042c9;
                        InterfaceC5044e interfaceC5044e4 = interfaceC5044e2;
                        try {
                            c0348j.f1160p = obj2;
                            c0348j.f1161q = null;
                            c0348j.f1162r = null;
                            c0348j.f1163s = null;
                            c0348j.f1164t = null;
                            c0348j.f1165u = null;
                            c0348j.f1166v = null;
                            c0348j.f1167w = null;
                            c0348j.f1159D = 3;
                            boolean z13 = z9;
                            long j21 = j14;
                            Object m862l = c0358t.m862l(str2, kSerializer5, j21, z13, interfaceC5042c16, interfaceC5042c17, interfaceC5044e4, l9, interfaceC5042c7, c0348j);
                            return m862l == enumC2975a ? enumC2975a : m862l;
                        } catch (Exception e3) {
                            e = e3;
                            obj3 = obj2;
                            if (!(e instanceof CancellationException)) {
                                throw e;
                            }
                            if (obj3 != null) {
                                return obj3;
                            }
                            throw e;
                        }
                    }
                    if (i8 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj3 = c0348j.f1160p;
                    try {
                        AbstractC4759u.m7881Y(obj4);
                        return obj4;
                    } catch (Exception e8) {
                        e = e8;
                        if (!(e instanceof CancellationException)) {
                        }
                    }
                }
                KSerializer kSerializer6 = kSerializer;
                c0359u = (C0359u) obj;
                if (c0359u == null) {
                    c0348j.f1160p = str3;
                    String str4 = str3;
                    c0348j.f1161q = kSerializer6;
                    c0348j.f1162r = interfaceC5042c6;
                    c0348j.f1163s = interfaceC5042c4;
                    c0348j.f1164t = interfaceC5044e2;
                    c0348j.f1165u = l9;
                    c0348j.f1166v = interfaceC5042c5;
                    c0348j.f1167w = c0359u;
                    c0348j.f1168x = j10;
                    c0348j.f1169y = j12;
                    c0348j.f1156A = z9;
                    c0348j.f1170z = j11;
                    c0348j.f1159D = 2;
                    long j22 = j11;
                    c0358t = this;
                    Object m853b = c0358t.m853b(c0359u, kSerializer6, c0348j);
                    if (m853b != enumC2975a) {
                        j13 = j12;
                        j14 = j10;
                        j15 = j22;
                        interfaceC5042c7 = interfaceC5042c5;
                        interfaceC5042c8 = interfaceC5042c4;
                        interfaceC5044e3 = interfaceC5044e2;
                        obj2 = m853b;
                        kSerializer2 = kSerializer6;
                        str2 = str4;
                        interfaceC5044e2 = interfaceC5044e3;
                        interfaceC5042c4 = interfaceC5042c8;
                        if (c0359u != null) {
                        }
                        kSerializer3 = kSerializer2;
                        interfaceC5042c9 = interfaceC5042c4;
                        interfaceC5042c10 = interfaceC5042c6;
                        z10 = false;
                        if (z10) {
                            AbstractC10980c.m17938t("AppCache refetching outdated value key=", str2, C3057n0.f11008a);
                        }
                        if (z9) {
                        }
                        if (z9) {
                        }
                        KSerializer kSerializer52 = kSerializer3;
                        InterfaceC5042c interfaceC5042c162 = interfaceC5042c10;
                        InterfaceC5042c interfaceC5042c172 = interfaceC5042c9;
                        InterfaceC5044e interfaceC5044e42 = interfaceC5044e2;
                        c0348j.f1160p = obj2;
                        c0348j.f1161q = null;
                        c0348j.f1162r = null;
                        c0348j.f1163s = null;
                        c0348j.f1164t = null;
                        c0348j.f1165u = null;
                        c0348j.f1166v = null;
                        c0348j.f1167w = null;
                        c0348j.f1159D = 3;
                        boolean z132 = z9;
                        long j212 = j14;
                        Object m862l2 = c0358t.m862l(str2, kSerializer52, j212, z132, interfaceC5042c162, interfaceC5042c172, interfaceC5044e42, l9, interfaceC5042c7, c0348j);
                        if (m862l2 == enumC2975a) {
                        }
                    }
                }
                long j23 = j11;
                c0358t = this;
                kSerializer2 = kSerializer6;
                j13 = j12;
                j14 = j10;
                str2 = str3;
                j15 = j23;
                interfaceC5042c7 = interfaceC5042c5;
                obj2 = null;
                if (c0359u != null) {
                }
                kSerializer3 = kSerializer2;
                interfaceC5042c9 = interfaceC5042c4;
                interfaceC5042c10 = interfaceC5042c6;
                z10 = false;
                if (z10) {
                }
                if (z9) {
                }
                if (z9) {
                }
                KSerializer kSerializer522 = kSerializer3;
                InterfaceC5042c interfaceC5042c1622 = interfaceC5042c10;
                InterfaceC5042c interfaceC5042c1722 = interfaceC5042c9;
                InterfaceC5044e interfaceC5044e422 = interfaceC5044e2;
                c0348j.f1160p = obj2;
                c0348j.f1161q = null;
                c0348j.f1162r = null;
                c0348j.f1163s = null;
                c0348j.f1164t = null;
                c0348j.f1165u = null;
                c0348j.f1166v = null;
                c0348j.f1167w = null;
                c0348j.f1159D = 3;
                boolean z1322 = z9;
                long j2122 = j14;
                Object m862l22 = c0358t.m862l(str2, kSerializer522, j2122, z1322, interfaceC5042c1622, interfaceC5042c1722, interfaceC5044e422, l9, interfaceC5042c7, c0348j);
                if (m862l22 == enumC2975a) {
                }
            }
        }
        c0348j = new C0348j(c0358t, interfaceC2717d);
        Object obj42 = c0348j.f1157B;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c0348j.f1159D;
        if (i8 != 0) {
        }
        KSerializer kSerializer62 = kSerializer;
        c0359u = (C0359u) obj;
        if (c0359u == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m858h(int i8, long j8, AbstractC3097c abstractC3097c) {
        C0350l c0350l;
        EnumC2975a enumC2975a;
        int i9;
        long j9;
        int i10;
        InterfaceC10723a interfaceC10723a;
        InterfaceC10723a interfaceC10723a2;
        Long l8;
        ExecutorC10362d executorC10362d;
        C0351m c0351m;
        long j10;
        try {
            if (abstractC3097c instanceof C0350l) {
                c0350l = (C0350l) abstractC3097c;
                int i11 = c0350l.f1185u;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    c0350l.f1185u = i11 - Integer.MIN_VALUE;
                    Object obj = c0350l.f1183s;
                    enumC2975a = EnumC2975a.f10724m;
                    i9 = c0350l.f1185u;
                    if (i9 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        C10725c c10725c = this.f1232m;
                        c0350l.f1182r = c10725c;
                        j9 = j8;
                        c0350l.f1180p = j9;
                        i10 = i8;
                        c0350l.f1181q = i10;
                        c0350l.f1185u = 1;
                        if (c10725c.m17199d(c0350l) != enumC2975a) {
                            interfaceC10723a = c10725c;
                        }
                        return enumC2975a;
                    }
                    if (i9 != 1) {
                        if (i9 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j10 = c0350l.f1180p;
                        interfaceC10723a2 = c0350l.f1182r;
                        try {
                            AbstractC4759u.m7881Y(obj);
                            this.f1233n = new Long(j10);
                            this.f1234o = 0;
                            C0900B c0900b = C0900B.f3255a;
                            ((C10725c) interfaceC10723a2).m17201f(null);
                            return c0900b;
                        } catch (Throwable th) {
                            th = th;
                            ((C10725c) interfaceC10723a2).m17201f(null);
                            throw th;
                        }
                    }
                    i10 = c0350l.f1181q;
                    j9 = c0350l.f1180p;
                    interfaceC10723a = c0350l.f1182r;
                    AbstractC4759u.m7881Y(obj);
                    this.f1234o += i10;
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    l8 = this.f1233n;
                    if (l8 != null && elapsedRealtime - l8.longValue() < 60000 && this.f1234o < 32) {
                        interfaceC10723a2 = interfaceC10723a;
                        C0900B c0900b2 = C0900B.f3255a;
                        ((C10725c) interfaceC10723a2).m17201f(null);
                        return c0900b2;
                    }
                    executorC10362d = AbstractC7655P.f31476b;
                    c0351m = new C0351m(this, j9, null);
                    c0350l.f1182r = interfaceC10723a;
                    c0350l.f1180p = elapsedRealtime;
                    c0350l.f1185u = 2;
                    if (AbstractC7635F.m13216H(executorC10362d, c0351m, c0350l) != enumC2975a) {
                        interfaceC10723a2 = interfaceC10723a;
                        j10 = elapsedRealtime;
                        this.f1233n = new Long(j10);
                        this.f1234o = 0;
                        C0900B c0900b22 = C0900B.f3255a;
                        ((C10725c) interfaceC10723a2).m17201f(null);
                        return c0900b22;
                    }
                    return enumC2975a;
                }
            }
            this.f1234o += i10;
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            l8 = this.f1233n;
            if (l8 != null) {
                interfaceC10723a2 = interfaceC10723a;
                C0900B c0900b222 = C0900B.f3255a;
                ((C10725c) interfaceC10723a2).m17201f(null);
                return c0900b222;
            }
            executorC10362d = AbstractC7655P.f31476b;
            c0351m = new C0351m(this, j9, null);
            c0350l.f1182r = interfaceC10723a;
            c0350l.f1180p = elapsedRealtime2;
            c0350l.f1185u = 2;
            if (AbstractC7635F.m13216H(executorC10362d, c0351m, c0350l) != enumC2975a) {
            }
            return enumC2975a;
        } catch (Throwable th2) {
            th = th2;
            interfaceC10723a2 = interfaceC10723a;
            ((C10725c) interfaceC10723a2).m17201f(null);
            throw th;
        }
        c0350l = new C0350l(this, abstractC3097c);
        Object obj2 = c0350l.f1183s;
        enumC2975a = EnumC2975a.f10724m;
        i9 = c0350l.f1185u;
        if (i9 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00a8 -> B:16:0x00ae). Please report as a decompilation issue!!! */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m859i(Map map, long j8, AbstractC3097c abstractC3097c) {
        C0352n c0352n;
        int i8;
        Iterator it;
        long j9;
        Map map2;
        long j10;
        if (abstractC3097c instanceof C0352n) {
            c0352n = (C0352n) abstractC3097c;
            int i9 = c0352n.f1196w;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c0352n.f1196w = i9 - Integer.MIN_VALUE;
                Object obj = c0352n.f1194u;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c0352n.f1196w;
                C0900B c0900b = C0900B.f3255a;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    long currentTimeMillis = System.currentTimeMillis();
                    it = map.entrySet().iterator();
                    j9 = currentTimeMillis;
                    map2 = map;
                    j10 = j8;
                    if (it.hasNext()) {
                    }
                    return obj2;
                }
                if (i8 != 1) {
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return c0900b;
                }
                long j11 = c0352n.f1193t;
                long j12 = c0352n.f1192s;
                C0359u c0359u = c0352n.f1191r;
                Iterator it2 = c0352n.f1190q;
                Map map3 = c0352n.f1189p;
                AbstractC4759u.m7881Y(obj);
                long j13 = j11;
                j10 = j12;
                map2 = map3;
                m860j(c0359u);
                it = it2;
                j9 = j13;
                if (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    C0359u c0359u2 = new C0359u(j9, j9 + j10, j9, (String) entry.getKey(), AbstractC4759u.m7863E((String) entry.getValue()));
                    c0352n.f1189p = map2;
                    c0352n.f1190q = it;
                    c0352n.f1191r = c0359u2;
                    c0352n.f1192s = j10;
                    c0352n.f1193t = j9;
                    c0352n.f1196w = 1;
                    if (AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C0357s(this, c0359u2, null), c0352n) != obj2) {
                        it2 = it;
                        c0359u = c0359u2;
                        j13 = j9;
                        m860j(c0359u);
                        it = it2;
                        j9 = j13;
                        if (it.hasNext()) {
                            if (!map2.isEmpty()) {
                                int size = map2.size();
                                c0352n.f1189p = null;
                                c0352n.f1190q = null;
                                c0352n.f1191r = null;
                                c0352n.f1196w = 2;
                                if (m858h(size, j9, c0352n) == obj2) {
                                }
                            }
                            return c0900b;
                        }
                    }
                }
                return obj2;
            }
        }
        c0352n = new C0352n(this, abstractC3097c);
        Object obj3 = c0352n.f1194u;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c0352n.f1196w;
        C0900B c0900b2 = C0900B.f3255a;
        if (i8 != 0) {
        }
    }

    /* renamed from: j */
    public final void m860j(C0359u c0359u) {
        synchronized (this.f1228i) {
            try {
                C0359u c0359u2 = (C0359u) this.f1228i.remove(c0359u.f1235a);
                if (c0359u2 != null) {
                    this.f1229j -= AbstractC5779a.m9590h(c0359u2);
                }
                this.f1228i.put(c0359u.f1235a, c0359u);
                this.f1229j += AbstractC5779a.m9590h(c0359u);
                Iterator it = this.f1228i.entrySet().iterator();
                while (true) {
                    if ((this.f1228i.size() > this.f1225f || this.f1229j > this.f1226g) && it.hasNext()) {
                        Object next = it.next();
                        AbstractC5444k.m9027g(next, "next(...)");
                        long j8 = this.f1229j;
                        Object value = ((Map.Entry) next).getValue();
                        AbstractC5444k.m9027g(value, "<get-value>(...)");
                        this.f1229j = j8 - AbstractC5779a.m9590h((C0359u) value);
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0056 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m861k(String str, AbstractC3097c abstractC3097c) {
        C0353o c0353o;
        int i8;
        C0359u c0359u;
        C0359u c0359u2;
        if (abstractC3097c instanceof C0353o) {
            c0353o = (C0353o) abstractC3097c;
            int i9 = c0353o.f1199r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c0353o.f1199r = i9 - Integer.MIN_VALUE;
                Object obj = c0353o.f1197p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c0353o.f1199r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    synchronized (this.f1228i) {
                        c0359u = (C0359u) this.f1228i.get(str);
                    }
                    if (c0359u != null) {
                        return c0359u;
                    }
                    ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                    C0354p c0354p = new C0354p(this, str, null);
                    c0353o.f1199r = 1;
                    obj = AbstractC7635F.m13216H(executorC10362d, c0354p, c0353o);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                c0359u2 = (C0359u) obj;
                if (c0359u2 != null) {
                    return null;
                }
                m860j(c0359u2);
                return c0359u2;
            }
        }
        c0353o = new C0353o(this, abstractC3097c);
        Object obj2 = c0353o.f1197p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c0353o.f1199r;
        if (i8 != 0) {
        }
        c0359u2 = (C0359u) obj2;
        if (c0359u2 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0284 A[Catch: all -> 0x003c, TryCatch #4 {all -> 0x003c, blocks: (B:13:0x0037, B:27:0x0278, B:29:0x0284, B:31:0x029b, B:36:0x02b3, B:37:0x02d6, B:57:0x0252, B:74:0x01c5, B:77:0x01cd, B:80:0x01d7, B:83:0x01e8), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /* JADX WARN: Type inference failed for: r6v0, types: [int] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m862l(String str, KSerializer kSerializer, long j8, boolean z8, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5044e interfaceC5044e, Long l8, InterfaceC5042c interfaceC5042c3, AbstractC3097c abstractC3097c) {
        C0355q c0355q;
        ?? r62;
        KSerializer kSerializer2;
        InterfaceC5042c interfaceC5042c4;
        InterfaceC5042c interfaceC5042c5;
        InterfaceC5044e interfaceC5044e2;
        Long l9;
        InterfaceC5042c interfaceC5042c6;
        long j9;
        Object obj;
        boolean z9;
        String str2;
        String str3;
        String str4;
        Object m861k;
        Long l10;
        InterfaceC5042c interfaceC5042c7;
        boolean z10;
        Object obj2;
        InterfaceC5042c interfaceC5042c8;
        Object obj3;
        InterfaceC5042c interfaceC5042c9;
        long j10;
        C0359u c0359u;
        KSerializer kSerializer3;
        String str5;
        InterfaceC5042c interfaceC5042c10;
        long j11;
        C0359u c0359u2;
        InterfaceC5042c interfaceC5042c11;
        long j12;
        InterfaceC5042c interfaceC5042c12;
        long j13;
        InterfaceC5042c interfaceC5042c13;
        InterfaceC5042c interfaceC5042c14;
        Object obj4;
        long j14;
        C0359u c0359u3;
        Object obj5;
        long j15;
        Object obj6;
        Object obj7;
        Object obj8 = "AppCache skipped storing degraded value key=";
        try {
            try {
                try {
                    if (abstractC3097c instanceof C0355q) {
                        c0355q = (C0355q) abstractC3097c;
                        int i8 = c0355q.f1204C;
                        if ((i8 & Integer.MIN_VALUE) != 0) {
                            c0355q.f1204C = i8 - Integer.MIN_VALUE;
                            Object obj9 = c0355q.f1202A;
                            Object obj10 = EnumC2975a.f10724m;
                            r62 = c0355q.f1204C;
                            switch (r62) {
                                case 0:
                                    AbstractC4759u.m7881Y(obj9);
                                    int hashCode = str.hashCode() & Integer.MAX_VALUE;
                                    InterfaceC10723a[] interfaceC10723aArr = this.f1224e;
                                    InterfaceC10723a interfaceC10723a = interfaceC10723aArr[hashCode % interfaceC10723aArr.length];
                                    c0355q.f1205p = str;
                                    kSerializer2 = kSerializer;
                                    c0355q.f1206q = kSerializer2;
                                    interfaceC5042c4 = interfaceC5042c;
                                    c0355q.f1207r = interfaceC5042c4;
                                    interfaceC5042c5 = interfaceC5042c2;
                                    c0355q.f1208s = interfaceC5042c5;
                                    interfaceC5044e2 = interfaceC5044e;
                                    c0355q.f1209t = interfaceC5044e2;
                                    l9 = l8;
                                    c0355q.f1210u = l9;
                                    interfaceC5042c6 = interfaceC5042c3;
                                    c0355q.f1211v = interfaceC5042c6;
                                    c0355q.f1212w = interfaceC10723a;
                                    j9 = j8;
                                    c0355q.f1213x = j9;
                                    c0355q.f1215z = z8;
                                    c0355q.f1204C = 1;
                                    C10725c c10725c = (C10725c) interfaceC10723a;
                                    if (c10725c.m17199d(c0355q) != obj10) {
                                        obj = c10725c;
                                        z9 = z8;
                                        str2 = str;
                                        str3 = "AppCache shortened lifetime key=";
                                        str4 = "AppCache skipped storing degraded value key=";
                                        long currentTimeMillis = System.currentTimeMillis();
                                        c0355q.f1205p = str2;
                                        c0355q.f1206q = kSerializer2;
                                        c0355q.f1207r = interfaceC5042c4;
                                        c0355q.f1208s = interfaceC5042c5;
                                        c0355q.f1209t = interfaceC5044e2;
                                        c0355q.f1210u = l9;
                                        c0355q.f1211v = interfaceC5042c6;
                                        c0355q.f1212w = obj;
                                        c0355q.f1213x = j9;
                                        c0355q.f1215z = z9;
                                        c0355q.f1214y = currentTimeMillis;
                                        boolean z11 = z9;
                                        c0355q.f1204C = 2;
                                        m861k = m861k(str2, c0355q);
                                        if (m861k != obj10) {
                                            InterfaceC5042c interfaceC5042c15 = interfaceC5042c6;
                                            l10 = l9;
                                            interfaceC5042c7 = interfaceC5042c15;
                                            z10 = z11;
                                            obj2 = m861k;
                                            interfaceC5042c8 = interfaceC5042c5;
                                            obj3 = obj;
                                            interfaceC5042c9 = interfaceC5042c4;
                                            j10 = currentTimeMillis;
                                            c0359u = (C0359u) obj2;
                                            if (!z10 && c0359u != null) {
                                                j11 = j10;
                                                if (j11 <= c0359u.f1238d || (l10 != null && j11 - c0359u.f1237c >= l10.longValue())) {
                                                    j10 = j11;
                                                }
                                                c0355q.f1205p = str2;
                                                c0355q.f1206q = kSerializer2;
                                                c0355q.f1207r = interfaceC5042c9;
                                                c0355q.f1208s = interfaceC5042c8;
                                                c0355q.f1209t = interfaceC5044e2;
                                                c0355q.f1210u = interfaceC5042c7;
                                                c0355q.f1211v = obj3;
                                                c0355q.f1212w = c0359u;
                                                c0355q.f1213x = j9;
                                                j10 = j11;
                                                c0355q.f1214y = j10;
                                                c0355q.f1204C = 3;
                                                Object m853b = m853b(c0359u, kSerializer2, c0355q);
                                                if (m853b != obj10) {
                                                    interfaceC5042c10 = interfaceC5042c8;
                                                    obj9 = m853b;
                                                    InterfaceC5042c interfaceC5042c16 = interfaceC5042c7;
                                                    c0359u2 = c0359u;
                                                    interfaceC5042c11 = interfaceC5042c16;
                                                    if (obj9 == null) {
                                                        if (interfaceC5044e2 != null) {
                                                            interfaceC5042c14 = interfaceC5042c11;
                                                            obj4 = obj3;
                                                            try {
                                                                if (((Boolean) interfaceC5044e2.mo3i(obj9, new Long(c0359u2.f1237c))).booleanValue()) {
                                                                    obj9 = null;
                                                                }
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                obj8 = obj4;
                                                                ((C10725c) obj8).m17201f(null);
                                                                throw th;
                                                            }
                                                        } else {
                                                            interfaceC5042c14 = interfaceC5042c11;
                                                            obj4 = obj3;
                                                        }
                                                        if (obj9 != null) {
                                                            obj3 = obj4;
                                                            ((C10725c) obj3).m17201f(null);
                                                            return obj9;
                                                        }
                                                    } else {
                                                        interfaceC5042c14 = interfaceC5042c11;
                                                        obj4 = obj3;
                                                    }
                                                    String str6 = str2;
                                                    kSerializer3 = kSerializer2;
                                                    str5 = str6;
                                                    obj3 = obj4;
                                                    interfaceC5042c7 = interfaceC5042c14;
                                                    j12 = j10;
                                                    c0355q.f1205p = str5;
                                                    c0355q.f1206q = kSerializer3;
                                                    c0355q.f1207r = interfaceC5042c9;
                                                    c0355q.f1208s = interfaceC5042c10;
                                                    c0355q.f1209t = obj3;
                                                    c0355q.f1210u = null;
                                                    c0355q.f1211v = null;
                                                    c0355q.f1212w = null;
                                                    c0355q.f1213x = j9;
                                                    c0355q.f1214y = j12;
                                                    c0355q.f1204C = 4;
                                                    obj9 = interfaceC5042c7.mo350c(c0355q);
                                                    if (obj9 == obj10) {
                                                        long j16 = j9;
                                                        interfaceC5042c12 = interfaceC5042c10;
                                                        j13 = j16;
                                                        interfaceC5042c13 = interfaceC5042c9;
                                                        if (((Boolean) interfaceC5042c13.mo350c(obj9)).booleanValue()) {
                                                            C3057n0.f11008a.m5415e(str4 + str5);
                                                            ((C10725c) obj3).m17201f(null);
                                                            return obj9;
                                                        }
                                                        if (interfaceC5042c12 != null) {
                                                            j14 = ((Number) interfaceC5042c12.mo350c(obj9)).longValue();
                                                            if (j14 < 0) {
                                                                j14 = 0;
                                                            }
                                                        } else {
                                                            j14 = j13;
                                                        }
                                                        if (j14 != j13) {
                                                            C3057n0.f11008a.m5415e(str3 + str5 + " ttlMs=" + j14 + " fullTtlMs=" + j13);
                                                        }
                                                        c0359u3 = new C0359u(j12, j14 + j12, j12, str5, AbstractC4759u.m7863E(this.f1220a.m19039c(kSerializer3, obj9)));
                                                        c0355q.f1205p = obj3;
                                                        c0355q.f1206q = obj9;
                                                        c0355q.f1207r = c0359u3;
                                                        c0355q.f1208s = null;
                                                        c0355q.f1209t = null;
                                                        c0355q.f1213x = j12;
                                                        c0355q.f1204C = 5;
                                                        if (AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C0357s(this, c0359u3, null), c0355q) != obj10) {
                                                            obj5 = obj3;
                                                            j15 = j12;
                                                            obj6 = obj9;
                                                            m860j(c0359u3);
                                                            c0355q.f1205p = obj5;
                                                            c0355q.f1206q = obj6;
                                                            c0355q.f1207r = null;
                                                            c0355q.f1204C = 6;
                                                            if (m858h(1, j15, c0355q) != obj10) {
                                                                obj7 = obj6;
                                                                obj3 = obj5;
                                                                obj9 = obj7;
                                                                ((C10725c) obj3).m17201f(null);
                                                                return obj9;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            String str7 = str2;
                                            kSerializer3 = kSerializer2;
                                            str5 = str7;
                                            interfaceC5042c10 = interfaceC5042c8;
                                            j12 = j10;
                                            c0355q.f1205p = str5;
                                            c0355q.f1206q = kSerializer3;
                                            c0355q.f1207r = interfaceC5042c9;
                                            c0355q.f1208s = interfaceC5042c10;
                                            c0355q.f1209t = obj3;
                                            c0355q.f1210u = null;
                                            c0355q.f1211v = null;
                                            c0355q.f1212w = null;
                                            c0355q.f1213x = j9;
                                            c0355q.f1214y = j12;
                                            c0355q.f1204C = 4;
                                            obj9 = interfaceC5042c7.mo350c(c0355q);
                                            if (obj9 == obj10) {
                                            }
                                        }
                                    }
                                    return obj10;
                                case 1:
                                    z9 = c0355q.f1215z;
                                    long j17 = c0355q.f1213x;
                                    Object obj11 = (InterfaceC10723a) c0355q.f1212w;
                                    InterfaceC5042c interfaceC5042c17 = (InterfaceC5042c) c0355q.f1211v;
                                    Long l11 = (Long) c0355q.f1210u;
                                    InterfaceC5044e interfaceC5044e3 = (InterfaceC5044e) c0355q.f1209t;
                                    InterfaceC5042c interfaceC5042c18 = c0355q.f1208s;
                                    InterfaceC5042c interfaceC5042c19 = (InterfaceC5042c) c0355q.f1207r;
                                    KSerializer kSerializer4 = (KSerializer) c0355q.f1206q;
                                    str2 = (String) c0355q.f1205p;
                                    AbstractC4759u.m7881Y(obj9);
                                    interfaceC5042c6 = interfaceC5042c17;
                                    interfaceC5042c5 = interfaceC5042c18;
                                    l9 = l11;
                                    interfaceC5044e2 = interfaceC5044e3;
                                    obj = obj11;
                                    interfaceC5042c4 = interfaceC5042c19;
                                    kSerializer2 = kSerializer4;
                                    j9 = j17;
                                    str3 = "AppCache shortened lifetime key=";
                                    str4 = "AppCache skipped storing degraded value key=";
                                    long currentTimeMillis2 = System.currentTimeMillis();
                                    c0355q.f1205p = str2;
                                    c0355q.f1206q = kSerializer2;
                                    c0355q.f1207r = interfaceC5042c4;
                                    c0355q.f1208s = interfaceC5042c5;
                                    c0355q.f1209t = interfaceC5044e2;
                                    c0355q.f1210u = l9;
                                    c0355q.f1211v = interfaceC5042c6;
                                    c0355q.f1212w = obj;
                                    c0355q.f1213x = j9;
                                    c0355q.f1215z = z9;
                                    c0355q.f1214y = currentTimeMillis2;
                                    boolean z112 = z9;
                                    c0355q.f1204C = 2;
                                    m861k = m861k(str2, c0355q);
                                    if (m861k != obj10) {
                                    }
                                    return obj10;
                                case 2:
                                    long j18 = c0355q.f1214y;
                                    boolean z12 = c0355q.f1215z;
                                    long j19 = c0355q.f1213x;
                                    Object obj12 = (InterfaceC10723a) c0355q.f1212w;
                                    interfaceC5042c7 = (InterfaceC5042c) c0355q.f1211v;
                                    l10 = (Long) c0355q.f1210u;
                                    InterfaceC5044e interfaceC5044e4 = (InterfaceC5044e) c0355q.f1209t;
                                    InterfaceC5042c interfaceC5042c20 = c0355q.f1208s;
                                    InterfaceC5042c interfaceC5042c21 = (InterfaceC5042c) c0355q.f1207r;
                                    KSerializer kSerializer5 = (KSerializer) c0355q.f1206q;
                                    String str8 = (String) c0355q.f1205p;
                                    AbstractC4759u.m7881Y(obj9);
                                    str4 = "AppCache skipped storing degraded value key=";
                                    obj3 = obj12;
                                    interfaceC5044e2 = interfaceC5044e4;
                                    z10 = z12;
                                    obj2 = obj9;
                                    str3 = "AppCache shortened lifetime key=";
                                    kSerializer2 = kSerializer5;
                                    interfaceC5042c9 = interfaceC5042c21;
                                    str2 = str8;
                                    interfaceC5042c8 = interfaceC5042c20;
                                    j9 = j19;
                                    j10 = j18;
                                    c0359u = (C0359u) obj2;
                                    if (!z10) {
                                        j11 = j10;
                                        if (j11 <= c0359u.f1238d) {
                                            break;
                                        }
                                        j10 = j11;
                                    }
                                    String str72 = str2;
                                    kSerializer3 = kSerializer2;
                                    str5 = str72;
                                    interfaceC5042c10 = interfaceC5042c8;
                                    j12 = j10;
                                    c0355q.f1205p = str5;
                                    c0355q.f1206q = kSerializer3;
                                    c0355q.f1207r = interfaceC5042c9;
                                    c0355q.f1208s = interfaceC5042c10;
                                    c0355q.f1209t = obj3;
                                    c0355q.f1210u = null;
                                    c0355q.f1211v = null;
                                    c0355q.f1212w = null;
                                    c0355q.f1213x = j9;
                                    c0355q.f1214y = j12;
                                    c0355q.f1204C = 4;
                                    obj9 = interfaceC5042c7.mo350c(c0355q);
                                    if (obj9 == obj10) {
                                    }
                                    break;
                                case 3:
                                    long j20 = c0355q.f1214y;
                                    long j21 = c0355q.f1213x;
                                    c0359u2 = (C0359u) c0355q.f1212w;
                                    Object obj13 = (InterfaceC10723a) c0355q.f1211v;
                                    InterfaceC5042c interfaceC5042c22 = (InterfaceC5042c) c0355q.f1210u;
                                    InterfaceC5044e interfaceC5044e5 = (InterfaceC5044e) c0355q.f1209t;
                                    InterfaceC5042c interfaceC5042c23 = c0355q.f1208s;
                                    InterfaceC5042c interfaceC5042c24 = (InterfaceC5042c) c0355q.f1207r;
                                    KSerializer kSerializer6 = (KSerializer) c0355q.f1206q;
                                    String str9 = (String) c0355q.f1205p;
                                    try {
                                        AbstractC4759u.m7881Y(obj9);
                                        str4 = "AppCache skipped storing degraded value key=";
                                        obj3 = obj13;
                                        interfaceC5042c10 = interfaceC5042c23;
                                        str2 = str9;
                                        obj9 = obj9;
                                        str3 = "AppCache shortened lifetime key=";
                                        interfaceC5042c11 = interfaceC5042c22;
                                        kSerializer2 = kSerializer6;
                                        interfaceC5042c9 = interfaceC5042c24;
                                        interfaceC5044e2 = interfaceC5044e5;
                                        j10 = j20;
                                        j9 = j21;
                                        if (obj9 == null) {
                                        }
                                        String str62 = str2;
                                        kSerializer3 = kSerializer2;
                                        str5 = str62;
                                        obj3 = obj4;
                                        interfaceC5042c7 = interfaceC5042c14;
                                        j12 = j10;
                                        c0355q.f1205p = str5;
                                        c0355q.f1206q = kSerializer3;
                                        c0355q.f1207r = interfaceC5042c9;
                                        c0355q.f1208s = interfaceC5042c10;
                                        c0355q.f1209t = obj3;
                                        c0355q.f1210u = null;
                                        c0355q.f1211v = null;
                                        c0355q.f1212w = null;
                                        c0355q.f1213x = j9;
                                        c0355q.f1214y = j12;
                                        c0355q.f1204C = 4;
                                        obj9 = interfaceC5042c7.mo350c(c0355q);
                                        if (obj9 == obj10) {
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        obj8 = obj13;
                                        ((C10725c) obj8).m17201f(null);
                                        throw th;
                                    }
                                    break;
                                case 4:
                                    j12 = c0355q.f1214y;
                                    j13 = c0355q.f1213x;
                                    Object obj14 = (InterfaceC10723a) c0355q.f1209t;
                                    interfaceC5042c12 = c0355q.f1208s;
                                    interfaceC5042c13 = (InterfaceC5042c) c0355q.f1207r;
                                    kSerializer3 = (KSerializer) c0355q.f1206q;
                                    str5 = (String) c0355q.f1205p;
                                    AbstractC4759u.m7881Y(obj9);
                                    str3 = "AppCache shortened lifetime key=";
                                    str4 = "AppCache skipped storing degraded value key=";
                                    obj3 = obj14;
                                    if (((Boolean) interfaceC5042c13.mo350c(obj9)).booleanValue()) {
                                    }
                                    break;
                                case 5:
                                    j15 = c0355q.f1213x;
                                    c0359u3 = (C0359u) c0355q.f1207r;
                                    obj6 = c0355q.f1206q;
                                    obj5 = (InterfaceC10723a) c0355q.f1205p;
                                    AbstractC4759u.m7881Y(obj9);
                                    m860j(c0359u3);
                                    c0355q.f1205p = obj5;
                                    c0355q.f1206q = obj6;
                                    c0355q.f1207r = null;
                                    c0355q.f1204C = 6;
                                    if (m858h(1, j15, c0355q) != obj10) {
                                    }
                                    return obj10;
                                case 6:
                                    obj7 = c0355q.f1206q;
                                    obj3 = (InterfaceC10723a) c0355q.f1205p;
                                    AbstractC4759u.m7881Y(obj9);
                                    obj9 = obj7;
                                    ((C10725c) obj3).m17201f(null);
                                    return obj9;
                                default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        }
                    }
                    switch (r62) {
                    }
                } catch (Throwable th3) {
                    th = th3;
                    obj8 = obj5;
                }
            } catch (Throwable th4) {
                th = th4;
                obj8 = r62;
            }
        } catch (Throwable th5) {
            th = th5;
        }
        c0355q = new C0355q(this, abstractC3097c);
        Object obj92 = c0355q.f1202A;
        Object obj102 = EnumC2975a.f10724m;
        r62 = c0355q.f1204C;
    }

    /* renamed from: m */
    public final void m863m(C0359u c0359u, long j8) {
        String str = c0359u.f1235a;
        String str2 = c0359u.f1236b;
        long j9 = c0359u.f1237c;
        long j10 = c0359u.f1238d;
        AbstractC5444k.m9028h(str, "key");
        AbstractC5444k.m9028h(str2, "payload");
        m860j(new C0359u(j9, j10, j8, str, str2));
        synchronized (this.f1230k) {
            try {
                this.f1230k.put(c0359u.f1235a, Long.valueOf(j8));
                C7636F0 c7636f0 = this.f1231l;
                if (c7636f0 == null || !c7636f0.mo13202b()) {
                    this.f1231l = AbstractC7635F.m13243x(this.f1223d, null, null, new C0356r(this, null), 3);
                }
            } finally {
            }
        }
    }
}
