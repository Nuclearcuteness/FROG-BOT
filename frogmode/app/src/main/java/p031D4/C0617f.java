package p031D4;

import java.util.Iterator;
import java.util.List;
import p050F6.AbstractC1148q;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p304j$.util.concurrent.ConcurrentHashMap;
import p449z7.C12470D;

/* renamed from: D4.f */
/* loaded from: classes.dex */
public final class C0617f {

    /* renamed from: d */
    public static volatile boolean f2194d;

    /* renamed from: a */
    public static final C0617f f2191a = new C0617f();

    /* renamed from: b */
    public static final ConcurrentHashMap f2192b = new ConcurrentHashMap();

    /* renamed from: c */
    public static final ConcurrentHashMap f2193c = new ConcurrentHashMap();

    /* renamed from: e */
    public static final List f2195e = AbstractC1148q.m2345h0("https://cdn.discordapp.com/", "https://media.discordapp.net/");

    /* JADX WARN: Removed duplicated region for block: B:12:0x005a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m1469a(String str, C12470D c12470d, AbstractC3097c abstractC3097c) {
        C0613b c0613b;
        Object obj;
        int i8;
        if (abstractC3097c instanceof C0613b) {
            c0613b = (C0613b) abstractC3097c;
            int i9 = c0613b.f2180s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c0613b.f2180s = i9 - Integer.MIN_VALUE;
                obj = c0613b.f2178q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c0613b.f2180s;
                ConcurrentHashMap concurrentHashMap = f2193c;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    String str2 = (String) concurrentHashMap.get(str);
                    if (str2 != null) {
                        return str2;
                    }
                    c0613b.f2177p = str;
                    c0613b.f2180s = 1;
                    obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C0614c(c12470d, null), c0613b);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = c0613b.f2177p;
                    AbstractC4759u.m7881Y(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    return null;
                }
                return concurrentHashMap.get(str);
            }
        }
        c0613b = new C0613b(this, abstractC3097c);
        obj = c0613b.f2178q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c0613b.f2180s;
        ConcurrentHashMap concurrentHashMap2 = f2193c;
        if (i8 != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m1470b(String str, String str2, C12470D c12470d, AbstractC3097c abstractC3097c) {
        C0616e c0616e;
        int i8;
        String obj;
        Object obj2;
        String str3;
        String str4;
        if (abstractC3097c instanceof C0616e) {
            c0616e = (C0616e) abstractC3097c;
            int i9 = c0616e.f2190s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c0616e.f2190s = i9 - Integer.MIN_VALUE;
                Object obj3 = c0616e.f2188q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c0616e.f2190s;
                ConcurrentHashMap concurrentHashMap = f2192b;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj3);
                    if (str2 != null && (obj = AbstractC7049p.m12333E1(str2).toString()) != null) {
                        if (obj.length() <= 0) {
                            obj = null;
                        }
                        if (obj != null) {
                            if (!AbstractC7056w.m12391I0(obj, "http://", false) && !AbstractC7056w.m12391I0(obj, "https://", false)) {
                                return obj;
                            }
                            Iterator it = f2195e.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    obj2 = null;
                                    break;
                                }
                                obj2 = it.next();
                                if (AbstractC7056w.m12391I0(obj, (String) obj2, false)) {
                                    break;
                                }
                            }
                            String str5 = (String) obj2;
                            if (str5 != null) {
                                return "mp:".concat(AbstractC7049p.m12363l1(obj, str5));
                            }
                            String str6 = (String) concurrentHashMap.get(obj);
                            if (str6 != null) {
                                return "mp:".concat(str6);
                            }
                            c0616e.f2187p = obj;
                            c0616e.f2190s = 1;
                            obj3 = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C0615d(obj, str, c12470d, null), c0616e);
                            if (obj3 == enumC2975a) {
                                return enumC2975a;
                            }
                            str3 = obj;
                        }
                    }
                    return null;
                }
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str3 = c0616e.f2187p;
                AbstractC4759u.m7881Y(obj3);
                str4 = (String) obj3;
                if (str4 != null) {
                    concurrentHashMap.put(str3, str4);
                    return "mp:".concat(str4);
                }
                return null;
            }
        }
        c0616e = new C0616e(this, abstractC3097c);
        Object obj32 = c0616e.f2188q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c0616e.f2190s;
        ConcurrentHashMap concurrentHashMap2 = f2192b;
        if (i8 != 0) {
        }
        str4 = (String) obj32;
        if (str4 != null) {
        }
        return null;
    }
}
