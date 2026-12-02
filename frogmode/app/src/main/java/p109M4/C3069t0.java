package p109M4;

import android.content.Context;
import java.io.File;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p117N4.EnumC3170a;
import p140Q3.AbstractC3656a;
import p152R6.AbstractC4000l;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p302i7.C8383e;
import p340m7.AbstractC10217o;
import p357o7.C10363e;
import p357o7.ExecutorC10362d;

/* renamed from: M4.t0 */
/* loaded from: classes.dex */
public final class C3069t0 {

    /* renamed from: a */
    public static final C3069t0 f11055a = new C3069t0();

    /* renamed from: b */
    public static final AtomicBoolean f11056b = new AtomicBoolean(false);

    /* renamed from: a */
    public static final void m5424a(String str) {
        AbstractC3656a.m6785J(EnumC3170a.f11401V0, new Object[0], str, null, null, 12);
        throw null;
    }

    /* renamed from: b */
    public static void m5425b(Context context) {
        AbstractC5444k.m9028h(context, "context");
        File file = new File(context.getApplicationContext().getFilesDir(), "diagnostic_uploads");
        if (file.exists() && AbstractC4000l.m7145v0(file)) {
            C3057n0.f11008a.m5415e("Discarded legacy pending diagnostics");
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:(2:3|(11:5|6|7|(14:(1:(1:(14:12|13|14|15|16|17|18|19|(1:21)|23|24|25|26|27)(2:84|85))(8:86|87|88|89|90|91|(11:94|16|17|18|19|(0)|23|24|25|26|27)|93))(4:104|105|106|107)|103|59|60|(1:62)(1:77)|63|64|65|(1:67)|69|70|25|26|27)(2:126|(2:128|129)(21:130|131|132|134|135|136|137|138|139|140|141|142|143|144|145|146|147|148|149|150|(2:152|93)))|108|109|110|111|112|(4:114|90|91|(0))|93))|7|(0)(0)|108|109|110|111|112|(0)|93) */
    /* JADX WARN: Can't wrap try/catch for region: R(13:(1:(1:(14:12|13|14|15|16|17|18|19|(1:21)|23|24|25|26|27)(2:84|85))(8:86|87|88|89|90|91|(11:94|16|17|18|19|(0)|23|24|25|26|27)|93))(4:104|105|106|107)|59|60|(1:62)(1:77)|63|64|65|(1:67)|69|70|25|26|27) */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01b7, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0242, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0243, code lost:
    
        p174U3.AbstractC4759u.m7903z(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0230, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0231, code lost:
    
        p174U3.AbstractC4759u.m7903z(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x018e A[Catch: all -> 0x0192, TRY_LEAVE, TryCatch #22 {all -> 0x0192, blocks: (B:19:0x0188, B:21:0x018e), top: B:18:0x0188 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0256 A[Catch: all -> 0x025a, TRY_LEAVE, TryCatch #23 {all -> 0x025a, blocks: (B:43:0x0250, B:45:0x0256), top: B:42:0x0250 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x022c A[Catch: all -> 0x0230, TRY_LEAVE, TryCatch #7 {all -> 0x0230, blocks: (B:65:0x0226, B:67:0x022c), top: B:64:0x0226 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v15, types: [android.content.Context, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v28, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v32 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5427c(Context context, EnumC3025V enumC3025V, C3024U c3024u, AbstractC3097c abstractC3097c) {
        C3061p0 c3061p0;
        EnumC2975a enumC2975a;
        int i8;
        C5457x c5457x;
        Context context2;
        Throwable th;
        File file;
        EnumC3025V enumC3025V2;
        C3024U c3024u2;
        Context context3;
        char c6;
        EnumC3025V enumC3025V3;
        char c8;
        Object m13216H;
        C5457x c5457x2;
        Context context4;
        File file2;
        String str;
        C8383e c8383e;
        C3063q0 c3063q0;
        String str2;
        C3024U c3024u3;
        Object c3006c;
        File file3;
        File file4;
        ?? r3 = 2;
        try {
            if (abstractC3097c instanceof C3061p0) {
                c3061p0 = (C3061p0) abstractC3097c;
                int i9 = c3061p0.f11041x;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c3061p0.f11041x = i9 - Integer.MIN_VALUE;
                    Object obj = c3061p0.f11039v;
                    enumC2975a = EnumC2975a.f10724m;
                    i8 = c3061p0.f11041x;
                    AtomicBoolean atomicBoolean = f11056b;
                    ?? r11 = 3;
                    if (i8 == 0) {
                        try {
                            if (i8 != 1) {
                                if (i8 == 2) {
                                    file2 = (File) c3061p0.f11038u;
                                    c5457x2 = (C5457x) c3061p0.f11037t;
                                    context2 = (Context) c3061p0.f11036s;
                                    c3024u2 = (C3024U) c3061p0.f11035r;
                                    enumC3025V3 = (EnumC3025V) c3061p0.f11034q;
                                    context4 = (Context) c3061p0.f11033p;
                                    try {
                                        try {
                                            AbstractC4759u.m7881Y(obj);
                                            c6 = 1;
                                            c8 = 0;
                                            try {
                                                str = (String) obj;
                                                C10363e c10363e = AbstractC7655P.f31475a;
                                                c8383e = AbstractC10217o.f43607a.f36049r;
                                                c3063q0 = new C3063q0(context4, file2, null);
                                                c3061p0.f11033p = enumC3025V3;
                                                c3061p0.f11034q = c3024u2;
                                                c3061p0.f11035r = context2;
                                                c3061p0.f11036s = c5457x2;
                                                c3061p0.f11037t = file2;
                                                c3061p0.f11038u = str;
                                                c3061p0.f11041x = 3;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                c5457x = c5457x2;
                                            }
                                        } catch (CancellationException e3) {
                                            e = e3;
                                            c5457x = c5457x2;
                                            r11 = context2;
                                            throw e;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        c5457x = c5457x2;
                                    }
                                    if (AbstractC7635F.m13216H(c8383e, c3063q0, c3061p0) != enumC2975a) {
                                        str2 = str;
                                        c5457x = c5457x2;
                                        c3024u3 = c3024u2;
                                        C3057n0 c3057n0 = C3057n0.f11008a;
                                        C0911j c0911j = new C0911j("trigger", enumC3025V3.m5315a());
                                        C0911j c0911j2 = new C0911j("bytes", new Long(file2.length()));
                                        C0911j[] c0911jArr = new C0911j[2];
                                        c0911jArr[c8] = c0911j;
                                        c0911jArr[c6] = c0911j2;
                                        C3057n0.m5402f(c3057n0, "share", "report.share_sheet_opened", AbstractC1125G.m2226e0(c0911jArr), 8);
                                        c3006c = new C3008D(str2);
                                        file4 = (File) c5457x.f22113m;
                                        if (file4 != null) {
                                        }
                                        new File(context2.getCacheDir(), "diagnostic-submission").delete();
                                        atomicBoolean.set(false);
                                        return c3006c;
                                    }
                                    return enumC2975a;
                                }
                                if (i8 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                str2 = (String) c3061p0.f11038u;
                                file2 = (File) c3061p0.f11037t;
                                c5457x = (C5457x) c3061p0.f11036s;
                                r11 = (Context) c3061p0.f11035r;
                                c3024u3 = (C3024U) c3061p0.f11034q;
                                EnumC3025V enumC3025V4 = (EnumC3025V) c3061p0.f11033p;
                                try {
                                    AbstractC4759u.m7881Y(obj);
                                    context2 = r11;
                                    c6 = 1;
                                    c8 = 0;
                                    enumC3025V3 = enumC3025V4;
                                } catch (CancellationException e8) {
                                    e = e8;
                                    try {
                                        throw e;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        context2 = r11;
                                        try {
                                            file = (File) c5457x.f22113m;
                                            if (file != null) {
                                            }
                                        } catch (Throwable th5) {
                                            AbstractC4759u.m7903z(th5);
                                        }
                                        try {
                                            new File(context2.getCacheDir(), "diagnostic-submission").delete();
                                        } catch (Throwable th6) {
                                            AbstractC4759u.m7903z(th6);
                                        }
                                        atomicBoolean.set(false);
                                        throw th;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    context2 = r11;
                                    c3024u2 = c3024u3;
                                    c6 = 1;
                                    enumC3025V3 = enumC3025V4;
                                }
                                try {
                                    C3057n0 c3057n02 = C3057n0.f11008a;
                                    C0911j c0911j3 = new C0911j("trigger", enumC3025V3.m5315a());
                                    C0911j c0911j22 = new C0911j("bytes", new Long(file2.length()));
                                    C0911j[] c0911jArr2 = new C0911j[2];
                                    c0911jArr2[c8] = c0911j3;
                                    c0911jArr2[c6] = c0911j22;
                                    C3057n0.m5402f(c3057n02, "share", "report.share_sheet_opened", AbstractC1125G.m2226e0(c0911jArr2), 8);
                                    c3006c = new C3008D(str2);
                                    try {
                                        file4 = (File) c5457x.f22113m;
                                        if (file4 != null) {
                                            file4.delete();
                                        }
                                    } catch (Throwable th8) {
                                        AbstractC4759u.m7903z(th8);
                                    }
                                    try {
                                        new File(context2.getCacheDir(), "diagnostic-submission").delete();
                                    } catch (Throwable th9) {
                                        AbstractC4759u.m7903z(th9);
                                    }
                                } catch (CancellationException e9) {
                                    e = e9;
                                    r11 = context2;
                                    throw e;
                                } catch (Throwable th10) {
                                    th = th10;
                                    c3024u2 = c3024u3;
                                }
                                atomicBoolean.set(false);
                                return c3006c;
                            }
                            C5457x c5457x3 = (C5457x) c3061p0.f11037t;
                            Context context5 = (Context) c3061p0.f11036s;
                            C3024U c3024u4 = (C3024U) c3061p0.f11035r;
                            EnumC3025V enumC3025V5 = (EnumC3025V) c3061p0.f11034q;
                            Context context6 = (Context) c3061p0.f11033p;
                            try {
                                AbstractC4759u.m7881Y(obj);
                                enumC3025V2 = enumC3025V5;
                                context3 = context6;
                                c3024u2 = c3024u4;
                                r3 = c5457x3;
                                r11 = context5;
                            } catch (Throwable th11) {
                                th = th11;
                                c5457x = c5457x3;
                                c3024u2 = c3024u4;
                                context2 = context5;
                                enumC3025V3 = enumC3025V5;
                            }
                            EnumC3170a enumC3170a = EnumC3170a.f11399U0;
                            Object[] objArr = new Object[0];
                            C0911j c0911j4 = new C0911j("trigger", enumC3025V3.m5315a());
                            C0911j c0911j5 = new C0911j("hasScreenshot", Boolean.valueOf(c3024u2.m5314a() == null));
                            C0911j[] c0911jArr3 = new C0911j[2];
                            c0911jArr3[0] = c0911j4;
                            c0911jArr3[c6] = c0911j5;
                            c3006c = new C3006C(AbstractC3656a.m6793R(th, enumC3170a, objArr, AbstractC1125G.m2226e0(c0911jArr3)));
                            file3 = (File) c5457x.f22113m;
                            if (file3 != null) {
                                file3.delete();
                            }
                            new File(context2.getCacheDir(), "diagnostic-submission").delete();
                            atomicBoolean.set(false);
                            return c3006c;
                        } catch (Throwable th12) {
                            th = th12;
                            file = (File) c5457x.f22113m;
                            if (file != null) {
                                file.delete();
                            }
                            new File(context2.getCacheDir(), "diagnostic-submission").delete();
                            atomicBoolean.set(false);
                            throw th;
                        }
                        c6 = 1;
                    } else {
                        AbstractC4759u.m7881Y(obj);
                        if (!atomicBoolean.compareAndSet(false, true)) {
                            return C3004B.f10839a;
                        }
                        Context applicationContext = context.getApplicationContext();
                        C5457x c5457x4 = new C5457x();
                        try {
                            try {
                                ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                                try {
                                    try {
                                        C3065r0 c3065r0 = new C3065r0(applicationContext, c3024u, enumC3025V, c5457x4, null);
                                        r11 = applicationContext;
                                        r3 = c5457x4;
                                        context3 = context;
                                        try {
                                            c3061p0.f11033p = context3;
                                            enumC3025V2 = enumC3025V;
                                            try {
                                                c3061p0.f11034q = enumC3025V2;
                                                c3024u2 = c3024u;
                                                try {
                                                    c3061p0.f11035r = c3024u2;
                                                    c3061p0.f11036s = r11;
                                                    try {
                                                        c3061p0.f11037t = r3;
                                                        c3061p0.f11041x = 1;
                                                        obj = AbstractC7635F.m13216H(executorC10362d, c3065r0, c3061p0);
                                                        r3 = r3;
                                                        r11 = r11;
                                                        if (obj == enumC2975a) {
                                                            return enumC2975a;
                                                        }
                                                    } catch (Throwable th13) {
                                                        th = th13;
                                                        c6 = 1;
                                                        EnumC3025V enumC3025V6 = enumC3025V2;
                                                        context2 = r11;
                                                        enumC3025V3 = enumC3025V6;
                                                        c5457x = r3;
                                                        EnumC3170a enumC3170a2 = EnumC3170a.f11399U0;
                                                        Object[] objArr2 = new Object[0];
                                                        C0911j c0911j42 = new C0911j("trigger", enumC3025V3.m5315a());
                                                        C0911j c0911j52 = new C0911j("hasScreenshot", Boolean.valueOf(c3024u2.m5314a() == null));
                                                        C0911j[] c0911jArr32 = new C0911j[2];
                                                        c0911jArr32[0] = c0911j42;
                                                        c0911jArr32[c6] = c0911j52;
                                                        c3006c = new C3006C(AbstractC3656a.m6793R(th, enumC3170a2, objArr2, AbstractC1125G.m2226e0(c0911jArr32)));
                                                        file3 = (File) c5457x.f22113m;
                                                        if (file3 != null) {
                                                        }
                                                        new File(context2.getCacheDir(), "diagnostic-submission").delete();
                                                        atomicBoolean.set(false);
                                                        return c3006c;
                                                    }
                                                } catch (Throwable th14) {
                                                    th = th14;
                                                    c6 = 1;
                                                    EnumC3025V enumC3025V62 = enumC3025V2;
                                                    context2 = r11;
                                                    enumC3025V3 = enumC3025V62;
                                                    c5457x = r3;
                                                    EnumC3170a enumC3170a22 = EnumC3170a.f11399U0;
                                                    Object[] objArr22 = new Object[0];
                                                    C0911j c0911j422 = new C0911j("trigger", enumC3025V3.m5315a());
                                                    C0911j c0911j522 = new C0911j("hasScreenshot", Boolean.valueOf(c3024u2.m5314a() == null));
                                                    C0911j[] c0911jArr322 = new C0911j[2];
                                                    c0911jArr322[0] = c0911j422;
                                                    c0911jArr322[c6] = c0911j522;
                                                    c3006c = new C3006C(AbstractC3656a.m6793R(th, enumC3170a22, objArr22, AbstractC1125G.m2226e0(c0911jArr322)));
                                                    file3 = (File) c5457x.f22113m;
                                                    if (file3 != null) {
                                                    }
                                                    new File(context2.getCacheDir(), "diagnostic-submission").delete();
                                                    atomicBoolean.set(false);
                                                    return c3006c;
                                                }
                                            } catch (Throwable th15) {
                                                th = th15;
                                                c3024u2 = c3024u;
                                                c6 = 1;
                                                EnumC3025V enumC3025V622 = enumC3025V2;
                                                context2 = r11;
                                                enumC3025V3 = enumC3025V622;
                                                c5457x = r3;
                                                EnumC3170a enumC3170a222 = EnumC3170a.f11399U0;
                                                Object[] objArr222 = new Object[0];
                                                C0911j c0911j4222 = new C0911j("trigger", enumC3025V3.m5315a());
                                                C0911j c0911j5222 = new C0911j("hasScreenshot", Boolean.valueOf(c3024u2.m5314a() == null));
                                                C0911j[] c0911jArr3222 = new C0911j[2];
                                                c0911jArr3222[0] = c0911j4222;
                                                c0911jArr3222[c6] = c0911j5222;
                                                c3006c = new C3006C(AbstractC3656a.m6793R(th, enumC3170a222, objArr222, AbstractC1125G.m2226e0(c0911jArr3222)));
                                                file3 = (File) c5457x.f22113m;
                                                if (file3 != null) {
                                                }
                                                new File(context2.getCacheDir(), "diagnostic-submission").delete();
                                                atomicBoolean.set(false);
                                                return c3006c;
                                            }
                                        } catch (Throwable th16) {
                                            th = th16;
                                            enumC3025V2 = enumC3025V;
                                        }
                                    } catch (Throwable th17) {
                                        th = th17;
                                        r11 = applicationContext;
                                        c3024u2 = c3024u;
                                        enumC3025V2 = enumC3025V;
                                        r3 = c5457x4;
                                        c6 = 1;
                                        EnumC3025V enumC3025V6222 = enumC3025V2;
                                        context2 = r11;
                                        enumC3025V3 = enumC3025V6222;
                                        c5457x = r3;
                                        EnumC3170a enumC3170a2222 = EnumC3170a.f11399U0;
                                        Object[] objArr2222 = new Object[0];
                                        C0911j c0911j42222 = new C0911j("trigger", enumC3025V3.m5315a());
                                        C0911j c0911j52222 = new C0911j("hasScreenshot", Boolean.valueOf(c3024u2.m5314a() == null));
                                        C0911j[] c0911jArr32222 = new C0911j[2];
                                        c0911jArr32222[0] = c0911j42222;
                                        c0911jArr32222[c6] = c0911j52222;
                                        c3006c = new C3006C(AbstractC3656a.m6793R(th, enumC3170a2222, objArr2222, AbstractC1125G.m2226e0(c0911jArr32222)));
                                        file3 = (File) c5457x.f22113m;
                                        if (file3 != null) {
                                        }
                                        new File(context2.getCacheDir(), "diagnostic-submission").delete();
                                        atomicBoolean.set(false);
                                        return c3006c;
                                    }
                                } catch (Throwable th18) {
                                    th = th18;
                                    enumC3025V2 = enumC3025V;
                                    c3024u2 = c3024u;
                                    r11 = applicationContext;
                                }
                            } catch (Throwable th19) {
                                th = th19;
                                enumC3025V2 = enumC3025V;
                                c3024u2 = c3024u;
                                r11 = applicationContext;
                                r3 = c5457x4;
                            }
                        } catch (CancellationException e10) {
                            e = e10;
                            r11 = applicationContext;
                            r3 = c5457x4;
                            c5457x = r3;
                            throw e;
                        }
                    }
                    File file5 = (File) obj;
                    ExecutorC10362d executorC10362d2 = AbstractC7655P.f31476b;
                    c6 = 1;
                    C3067s0 c3067s0 = new C3067s0(r11, file5, null);
                    c3061p0.f11033p = context3;
                    c3061p0.f11034q = enumC3025V2;
                    c3061p0.f11035r = c3024u2;
                    c3061p0.f11036s = r11;
                    c3061p0.f11037t = r3;
                    c3061p0.f11038u = file5;
                    c8 = 0;
                    c3061p0.f11041x = 2;
                    m13216H = AbstractC7635F.m13216H(executorC10362d2, c3067s0, c3061p0);
                    if (m13216H != enumC2975a) {
                        Context context7 = context3;
                        c5457x2 = r3;
                        context4 = context7;
                        EnumC3025V enumC3025V7 = enumC3025V2;
                        context2 = r11;
                        enumC3025V3 = enumC3025V7;
                        file2 = file5;
                        obj = m13216H;
                        str = (String) obj;
                        C10363e c10363e2 = AbstractC7655P.f31475a;
                        c8383e = AbstractC10217o.f43607a.f36049r;
                        c3063q0 = new C3063q0(context4, file2, null);
                        c3061p0.f11033p = enumC3025V3;
                        c3061p0.f11034q = c3024u2;
                        c3061p0.f11035r = context2;
                        c3061p0.f11036s = c5457x2;
                        c3061p0.f11037t = file2;
                        c3061p0.f11038u = str;
                        c3061p0.f11041x = 3;
                        if (AbstractC7635F.m13216H(c8383e, c3063q0, c3061p0) != enumC2975a) {
                        }
                    }
                    return enumC2975a;
                }
            }
            if (i8 == 0) {
            }
            File file52 = (File) obj;
            ExecutorC10362d executorC10362d22 = AbstractC7655P.f31476b;
            c6 = 1;
            C3067s0 c3067s02 = new C3067s0(r11, file52, null);
            c3061p0.f11033p = context3;
            c3061p0.f11034q = enumC3025V2;
            c3061p0.f11035r = c3024u2;
            c3061p0.f11036s = r11;
            c3061p0.f11037t = r3;
            c3061p0.f11038u = file52;
            c8 = 0;
            c3061p0.f11041x = 2;
            m13216H = AbstractC7635F.m13216H(executorC10362d22, c3067s02, c3061p0);
            if (m13216H != enumC2975a) {
            }
            return enumC2975a;
        } catch (CancellationException e11) {
            e = e11;
        }
        c3061p0 = new C3061p0(this, abstractC3097c);
        Object obj2 = c3061p0.f11039v;
        enumC2975a = EnumC2975a.f10724m;
        i8 = c3061p0.f11041x;
        AtomicBoolean atomicBoolean2 = f11056b;
        ?? r112 = 3;
    }
}
