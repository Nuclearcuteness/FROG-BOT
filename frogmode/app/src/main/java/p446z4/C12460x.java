package p446z4;

import android.content.Context;
import com.anilili.MiruroApp;
import p041E6.C0900B;
import p041E6.C0913l;
import p091K4.C2254S9;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p117N4.EnumC3170a;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p247c4.C6491A;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p357o7.ExecutorC10362d;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;
import p413v6.C11553f;
import p423w7.C11862s;

/* renamed from: z4.x */
/* loaded from: classes.dex */
public final class C12460x {

    /* renamed from: a */
    public static final C12460x f52493a = new C12460x();

    /* renamed from: b */
    public static final C11862s f52494b = AbstractC10102f.m16041H(new C11553f(25));

    /* renamed from: c */
    public static final C10725c f52495c = new C10725c();

    /* renamed from: d */
    public static C6491A f52496d;

    /* renamed from: e */
    public static C2254S9 f52497e;

    /* renamed from: f */
    public static volatile C12405A f52498f;

    /* renamed from: g */
    public static final C9528m0 f52499g;

    /* renamed from: h */
    public static final C9497U f52500h;

    /* renamed from: i */
    public static final C9528m0 f52501i;

    /* renamed from: j */
    public static final C9497U f52502j;

    static {
        C9528m0 m15748b = AbstractC9502Z.m15748b(Boolean.FALSE);
        f52499g = m15748b;
        f52500h = new C9497U(m15748b);
        C9528m0 m15748b2 = AbstractC9502Z.m15748b(null);
        f52501i = m15748b2;
        f52502j = new C9497U(m15748b2);
    }

    /* renamed from: b */
    public static C9497U m19694b() {
        return f52502j;
    }

    /* renamed from: c */
    public static void m19695c(MiruroApp miruroApp, C2254S9 c2254s9) {
        Object m7903z;
        C12405A c12405a;
        f52497e = c2254s9;
        Context applicationContext = miruroApp.getApplicationContext();
        AbstractC5444k.m9027g(applicationContext, "getApplicationContext(...)");
        C6491A c6491a = new C6491A(applicationContext, "opensubtitles_credentials_v1");
        f52496d = c6491a;
        String m11275I = c6491a.m11275I();
        if (m11275I != null) {
            try {
                m7903z = (C12405A) f52494b.m19038b(m11275I, C12405A.Companion.serializer());
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (m7903z instanceof C0913l) {
                m7903z = null;
            }
            c12405a = (C12405A) m7903z;
        } else {
            c12405a = null;
        }
        f52498f = c12405a;
        C9528m0 c9528m0 = f52501i;
        C12405A c12405a2 = f52498f;
        c9528m0.m15772i(c12405a2 != null ? c12405a2.m19651a() : null);
        AbstractC10303E.m16443G(f52498f != null, f52499g, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x005b, code lost:
    
        if (r9.m17199d(r0) == r1) goto L39;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0062 A[Catch: all -> 0x0095, TryCatch #0 {all -> 0x0095, blocks: (B:26:0x005e, B:28:0x0062, B:31:0x006a, B:34:0x0070, B:38:0x009a, B:39:0x009d), top: B:25:0x005e }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009a A[Catch: all -> 0x0095, TRY_ENTER, TryCatch #0 {all -> 0x0095, blocks: (B:26:0x005e, B:28:0x0062, B:31:0x006a, B:34:0x0070, B:38:0x009a, B:39:0x009d), top: B:25:0x005e }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Type inference failed for: r2v5, types: [q7.a] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19696a(AbstractC3097c abstractC3097c) {
        C12454r c12454r;
        int i8;
        C10725c c10725c;
        InterfaceC10723a interfaceC10723a;
        Throwable th;
        C2254S9 c2254s9;
        try {
            if (abstractC3097c instanceof C12454r) {
                c12454r = (C12454r) abstractC3097c;
                int i9 = c12454r.f52476s;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c12454r.f52476s = i9 - Integer.MIN_VALUE;
                    Object obj = c12454r.f52474q;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c12454r.f52476s;
                    boolean z8 = true;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        C2254S9 c2254s92 = f52497e;
                        if (c2254s92 == null) {
                            AbstractC5444k.m9032l("client");
                            throw null;
                        }
                        if (c2254s92.m4408b()) {
                            return Boolean.TRUE;
                        }
                        c10725c = f52495c;
                        c12454r.f52473p = c10725c;
                        c12454r.f52476s = 1;
                    } else {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC10723a = c12454r.f52473p;
                            try {
                                AbstractC4759u.m7881Y(obj);
                                z8 = ((Boolean) obj).booleanValue();
                                Boolean valueOf = Boolean.valueOf(z8);
                                ((C10725c) interfaceC10723a).m17201f(null);
                                return valueOf;
                            } catch (Throwable th2) {
                                th = th2;
                                ((C10725c) interfaceC10723a).m17201f(null);
                                throw th;
                            }
                        }
                        ?? r22 = c12454r.f52473p;
                        AbstractC4759u.m7881Y(obj);
                        c10725c = r22;
                    }
                    c2254s9 = f52497e;
                    if (c2254s9 != null) {
                        AbstractC5444k.m9032l("client");
                        throw null;
                    }
                    if (!c2254s9.m4408b()) {
                        C12405A c12405a = f52498f;
                        if (c12405a != null) {
                            ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                            C12455s c12455s = new C12455s(c12405a, null);
                            c12454r.f52473p = c10725c;
                            c12454r.f52476s = 2;
                            Object m13216H = AbstractC7635F.m13216H(executorC10362d, c12455s, c12454r);
                            if (m13216H != enumC2975a) {
                                interfaceC10723a = c10725c;
                                obj = m13216H;
                                z8 = ((Boolean) obj).booleanValue();
                                Boolean valueOf2 = Boolean.valueOf(z8);
                                ((C10725c) interfaceC10723a).m17201f(null);
                                return valueOf2;
                            }
                            return enumC2975a;
                        }
                        z8 = false;
                    }
                    interfaceC10723a = c10725c;
                    Boolean valueOf22 = Boolean.valueOf(z8);
                    ((C10725c) interfaceC10723a).m17201f(null);
                    return valueOf22;
                }
            }
            c2254s9 = f52497e;
            if (c2254s9 != null) {
            }
        } catch (Throwable th3) {
            interfaceC10723a = c10725c;
            th = th3;
            ((C10725c) interfaceC10723a).m17201f(null);
            throw th;
        }
        c12454r = new C12454r(this, abstractC3097c);
        Object obj2 = c12454r.f52474q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12454r.f52476s;
        boolean z82 = true;
        if (i8 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19697d(String str, String str2, AbstractC3097c abstractC3097c) {
        C12456t c12456t;
        int i8;
        String obj;
        C6491A c6491a;
        if (abstractC3097c instanceof C12456t) {
            c12456t = (C12456t) abstractC3097c;
            int i9 = c12456t.f52483t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12456t.f52483t = i9 - Integer.MIN_VALUE;
                Object obj2 = c12456t.f52481r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12456t.f52483t;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    obj = AbstractC7049p.m12333E1(str).toString();
                    if (AbstractC7049p.m12354c1(obj)) {
                        throw new IllegalArgumentException("Enter your OpenSubtitles username.");
                    }
                    if (AbstractC7049p.m12354c1(str2)) {
                        throw new IllegalArgumentException("Enter your OpenSubtitles password.");
                    }
                    ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                    C12457u c12457u = new C12457u(obj, str2, null);
                    c12456t.f52479p = str2;
                    c12456t.f52480q = obj;
                    c12456t.f52483t = 1;
                    if (AbstractC7635F.m13216H(executorC10362d, c12457u, c12456t) == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = c12456t.f52480q;
                    str2 = c12456t.f52479p;
                    AbstractC4759u.m7881Y(obj2);
                }
                C12405A c12405a = new C12405A(obj, str2);
                c6491a = f52496d;
                if (c6491a != null) {
                    AbstractC5444k.m9032l("credentialStore");
                    throw null;
                }
                c6491a.m11282S(f52494b.m19039c(C12405A.Companion.serializer(), c12405a));
                f52498f = c12405a;
                C9528m0 c9528m0 = f52501i;
                c9528m0.getClass();
                c9528m0.m15773k(null, obj);
                C9528m0 c9528m02 = f52499g;
                Boolean bool = Boolean.TRUE;
                c9528m02.getClass();
                c9528m02.m15773k(null, bool);
                C3057n0.f11008a.m5415e("OpenSubtitles account connected");
                return C0900B.f3255a;
            }
        }
        c12456t = new C12456t(this, abstractC3097c);
        Object obj22 = c12456t.f52481r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12456t.f52483t;
        if (i8 != 0) {
        }
        C12405A c12405a2 = new C12405A(obj, str2);
        c6491a = f52496d;
        if (c6491a != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0043, code lost:
    
        if (r11 == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19698e(InterfaceC5040a interfaceC5040a, AbstractC3097c abstractC3097c) {
        C12458v c12458v;
        Object obj;
        int i8;
        if (abstractC3097c instanceof C12458v) {
            c12458v = (C12458v) abstractC3097c;
            int i9 = c12458v.f52489s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12458v.f52489s = i9 - Integer.MIN_VALUE;
                obj = c12458v.f52487q;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c12458v.f52489s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c12458v.f52486p = interfaceC5040a;
                    c12458v.f52489s = 1;
                    obj = m19696a(c12458v);
                } else {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    }
                    interfaceC5040a = c12458v.f52486p;
                    AbstractC4759u.m7881Y(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    AbstractC3656a.m6785J(EnumC3170a.f11409b0, new Object[0], "No OpenSubtitles session could be established for this request.", null, null, 12);
                    throw null;
                }
                ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                C12459w c12459w = new C12459w(interfaceC5040a, null);
                c12458v.f52486p = null;
                c12458v.f52489s = 2;
                Object m13216H = AbstractC7635F.m13216H(executorC10362d, c12459w, c12458v);
                return m13216H == obj2 ? obj2 : m13216H;
            }
        }
        c12458v = new C12458v(this, abstractC3097c);
        obj = c12458v.f52487q;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c12458v.f52489s;
        if (i8 != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }
}
