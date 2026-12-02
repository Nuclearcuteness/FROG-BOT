package p437y4;

import android.content.Context;
import android.util.AtomicFile;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.Set;
import p041E6.C0900B;
import p041E6.C0913l;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.C1119A;
import p050F6.C1120B;
import p091K4.C2015B7;
import p091K4.C2029C7;
import p091K4.C2211P7;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7034a;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p333m0.AbstractC10108l;
import p340m7.C10207e;

/* renamed from: y4.f */
/* loaded from: classes.dex */
public final class C12201f {

    /* renamed from: a */
    public static final C12201f f51503a = new C12201f();

    /* renamed from: b */
    public static final C5136g0 f51504b;

    /* renamed from: c */
    public static final C5136g0 f51505c;

    /* renamed from: d */
    public static boolean f51506d;

    /* renamed from: e */
    public static final C10207e f51507e;

    static {
        C1120B c1120b = C1120B.f3914m;
        C5112U c5112u = C5112U.f20651r;
        f51504b = AbstractC5157r.m8564S(c1120b, c5112u);
        f51505c = AbstractC5157r.m8564S(C1119A.f3913m, c5112u);
        f51507e = AbstractC7635F.m13221b(AbstractC4759u.m7874R(AbstractC7635F.m13223d(), AbstractC7655P.f31476b));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|1|(2:3|(10:5|6|7|(1:(2:10|11)(2:23|24))(7:25|26|27|28|(2:34|(2:36|37)(1:38))|16|17)|12|13|14|15|16|17))|47|6|7|(0)(0)|12|13|14|15|16|17|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x002e, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00df, code lost:
    
        if ((r11 instanceof java.util.concurrent.CancellationException) == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e1, code lost:
    
        p109M4.C3057n0.f11008a.m5419t("DubIndex episodes refresh failed; keeping local copy", r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ea, code lost:
    
        throw r11;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m19381a(Context context, C2211P7 c2211p7, AbstractC3097c abstractC3097c) {
        C12195d c12195d;
        int i8;
        Object m7903z;
        AtomicFile atomicFile;
        FileOutputStream startWrite;
        try {
            if (abstractC3097c instanceof C12195d) {
                c12195d = (C12195d) abstractC3097c;
                int i9 = c12195d.f51474r;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c12195d.f51474r = i9 - Integer.MIN_VALUE;
                    Object obj = c12195d.f51473q;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c12195d.f51474r;
                    C0900B c0900b = C0900B.f3255a;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        AtomicFile atomicFile2 = new AtomicFile(new File(context.getFilesDir(), "dub-episodes-overlay.json"));
                        try {
                            byte[] readFully = atomicFile2.readFully();
                            AbstractC5444k.m9027g(readFully, "readFully(...)");
                            m7903z = AbstractC10108l.m16135n0(new String(readFully, AbstractC7034a.f28352a));
                        } catch (Throwable th) {
                            m7903z = AbstractC4759u.m7903z(th);
                        }
                        boolean z8 = m7903z instanceof C0913l;
                        long currentTimeMillis = System.currentTimeMillis() - atomicFile2.getBaseFile().lastModified();
                        if (z8 || 0 > currentTimeMillis || currentTimeMillis >= 86400000) {
                            c12195d.f51472p = atomicFile2;
                            c12195d.f51474r = 1;
                            c2211p7.getClass();
                            Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2015B7(c2211p7, null), c12195d);
                            if (m13216H == enumC2975a) {
                                return enumC2975a;
                            }
                            obj = m13216H;
                            atomicFile = atomicFile2;
                        }
                        return c0900b;
                    }
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    atomicFile = c12195d.f51472p;
                    AbstractC4759u.m7881Y(obj);
                    Map map = (Map) obj;
                    startWrite = atomicFile.startWrite();
                    AbstractC5444k.m9025e(startWrite);
                    byte[] bytes = AbstractC10108l.m16122Y(map).getBytes(AbstractC7034a.f28352a);
                    AbstractC5444k.m9027g(bytes, "getBytes(...)");
                    startWrite.write(bytes);
                    atomicFile.finishWrite(startWrite);
                    f51505c.setValue(map);
                    C3057n0.f11008a.m5415e("DubIndex episodes CDN loaded titles=" + map.size());
                    return c0900b;
                }
            }
            AbstractC5444k.m9025e(startWrite);
            byte[] bytes2 = AbstractC10108l.m16122Y(map).getBytes(AbstractC7034a.f28352a);
            AbstractC5444k.m9027g(bytes2, "getBytes(...)");
            startWrite.write(bytes2);
            atomicFile.finishWrite(startWrite);
            f51505c.setValue(map);
            C3057n0.f11008a.m5415e("DubIndex episodes CDN loaded titles=" + map.size());
            return c0900b;
        } catch (Throwable th2) {
            atomicFile.failWrite(startWrite);
            throw th2;
        }
        c12195d = new C12195d(abstractC3097c);
        Object obj2 = c12195d.f51473q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12195d.f51474r;
        C0900B c0900b2 = C0900B.f3255a;
        if (i8 != 0) {
        }
        Map map2 = (Map) obj2;
        startWrite = atomicFile.startWrite();
    }

    /* renamed from: b */
    public static Set m19382b() {
        return (Set) f51504b.getValue();
    }

    /* renamed from: c */
    public static boolean m19383c(int i8) {
        if (m19382b().contains(Integer.valueOf(i8))) {
            return true;
        }
        return ((Map) f51505c.getValue()).containsKey(Integer.valueOf(i8));
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19384d(Context context, C2211P7 c2211p7, AbstractC3097c abstractC3097c) {
        C12198e c12198e;
        EnumC2975a enumC2975a;
        int i8;
        Context context2;
        Object m13216H;
        Set set;
        Context context3;
        C2211P7 c2211p72 = c2211p7;
        if (abstractC3097c instanceof C12198e) {
            c12198e = (C12198e) abstractC3097c;
            int i9 = c12198e.f51488t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12198e.f51488t = i9 - Integer.MIN_VALUE;
                Object obj = c12198e.f51486r;
                enumC2975a = EnumC2975a.f10724m;
                i8 = c12198e.f51488t;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    Context applicationContext = context.getApplicationContext();
                    c12198e.f51484p = c2211p72;
                    c12198e.f51485q = applicationContext;
                    c12198e.f51488t = 1;
                    c2211p72.getClass();
                    Object m13216H2 = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2029C7(c2211p72, null), c12198e);
                    if (m13216H2 != enumC2975a) {
                        context2 = applicationContext;
                        obj = m13216H2;
                    }
                    return enumC2975a;
                }
                if (i8 != 1) {
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    set = (Set) c12198e.f51485q;
                    context3 = (Context) c12198e.f51484p;
                    AbstractC4759u.m7881Y(obj);
                    Map map = (Map) obj;
                    AbstractC5444k.m9025e(context3);
                    AtomicFile atomicFile = new AtomicFile(new File(context3.getFilesDir(), "dub-index-overlay.json"));
                    FileOutputStream startWrite = atomicFile.startWrite();
                    try {
                        AbstractC5444k.m9025e(startWrite);
                        String m2306R0 = AbstractC1147p.m2306R0(AbstractC1147p.m2323i1(set), ",", "[", "]", 0, null, null, 56);
                        Charset charset = AbstractC7034a.f28352a;
                        byte[] bytes = m2306R0.getBytes(charset);
                        AbstractC5444k.m9027g(bytes, "getBytes(...)");
                        startWrite.write(bytes);
                        atomicFile.finishWrite(startWrite);
                        atomicFile = new AtomicFile(new File(context3.getFilesDir(), "dub-episodes-overlay.json"));
                        startWrite = atomicFile.startWrite();
                        try {
                            AbstractC5444k.m9025e(startWrite);
                            byte[] bytes2 = AbstractC10108l.m16122Y(map).getBytes(charset);
                            AbstractC5444k.m9027g(bytes2, "getBytes(...)");
                            startWrite.write(bytes2);
                            atomicFile.finishWrite(startWrite);
                            f51504b.setValue(AbstractC1130L.m2242U(m19382b(), set));
                            f51505c.setValue(map);
                            C3057n0.f11008a.m5415e("DubIndex re-downloaded published=" + set.size() + " episodes=" + map.size());
                            return C0900B.f3255a;
                        } finally {
                        }
                    } finally {
                    }
                }
                Context context4 = (Context) c12198e.f51485q;
                C2211P7 c2211p73 = (C2211P7) c12198e.f51484p;
                AbstractC4759u.m7881Y(obj);
                context2 = context4;
                c2211p72 = c2211p73;
                Set set2 = (Set) obj;
                c12198e.f51484p = context2;
                c12198e.f51485q = set2;
                c12198e.f51488t = 2;
                c2211p72.getClass();
                m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2015B7(c2211p72, null), c12198e);
                if (m13216H != enumC2975a) {
                    obj = m13216H;
                    set = set2;
                    context3 = context2;
                    Map map2 = (Map) obj;
                    AbstractC5444k.m9025e(context3);
                    AtomicFile atomicFile2 = new AtomicFile(new File(context3.getFilesDir(), "dub-index-overlay.json"));
                    FileOutputStream startWrite2 = atomicFile2.startWrite();
                    AbstractC5444k.m9025e(startWrite2);
                    String m2306R02 = AbstractC1147p.m2306R0(AbstractC1147p.m2323i1(set), ",", "[", "]", 0, null, null, 56);
                    Charset charset2 = AbstractC7034a.f28352a;
                    byte[] bytes3 = m2306R02.getBytes(charset2);
                    AbstractC5444k.m9027g(bytes3, "getBytes(...)");
                    startWrite2.write(bytes3);
                    atomicFile2.finishWrite(startWrite2);
                    atomicFile2 = new AtomicFile(new File(context3.getFilesDir(), "dub-episodes-overlay.json"));
                    startWrite2 = atomicFile2.startWrite();
                    AbstractC5444k.m9025e(startWrite2);
                    byte[] bytes22 = AbstractC10108l.m16122Y(map2).getBytes(charset2);
                    AbstractC5444k.m9027g(bytes22, "getBytes(...)");
                    startWrite2.write(bytes22);
                    atomicFile2.finishWrite(startWrite2);
                    f51504b.setValue(AbstractC1130L.m2242U(m19382b(), set));
                    f51505c.setValue(map2);
                    C3057n0.f11008a.m5415e("DubIndex re-downloaded published=" + set.size() + " episodes=" + map2.size());
                    return C0900B.f3255a;
                }
                return enumC2975a;
            }
        }
        c12198e = new C12198e(this, abstractC3097c);
        Object obj2 = c12198e.f51486r;
        enumC2975a = EnumC2975a.f10724m;
        i8 = c12198e.f51488t;
        if (i8 != 0) {
        }
        Set set22 = (Set) obj2;
        c12198e.f51484p = context2;
        c12198e.f51485q = set22;
        c12198e.f51488t = 2;
        c2211p72.getClass();
        m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2015B7(c2211p72, null), c12198e);
        if (m13216H != enumC2975a) {
        }
        return enumC2975a;
    }
}
