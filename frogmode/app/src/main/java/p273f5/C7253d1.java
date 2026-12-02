package p273f5;

import android.content.Context;
import android.net.Uri;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import p039E4.C0819W;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1125G;
import p050F6.C1119A;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p195W6.AbstractC5444k;
import p228a5.C5935H0;
import p228a5.C5945M0;
import p228a5.C5946N;
import p228a5.EnumC5948O;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p357o7.ExecutorC10362d;

/* renamed from: f5.d1 */
/* loaded from: classes3.dex */
public final class C7253d1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f29489q;

    /* renamed from: r */
    public /* synthetic */ Object f29490r;

    /* renamed from: s */
    public final /* synthetic */ Context f29491s;

    /* renamed from: t */
    public final /* synthetic */ Uri f29492t;

    /* renamed from: u */
    public final /* synthetic */ C5945M0 f29493u;

    /* renamed from: v */
    public final /* synthetic */ C5136g0 f29494v;

    /* renamed from: w */
    public final /* synthetic */ C5136g0 f29495w;

    /* renamed from: x */
    public final /* synthetic */ C5136g0 f29496x;

    /* renamed from: y */
    public final /* synthetic */ C5136g0 f29497y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7253d1(Context context, Uri uri, C5945M0 c5945m0, C5136g0 c5136g0, C5136g0 c5136g02, C5136g0 c5136g03, C5136g0 c5136g04, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f29491s = context;
        this.f29492t = uri;
        this.f29493u = c5945m0;
        this.f29494v = c5136g0;
        this.f29495w = c5136g02;
        this.f29496x = c5136g03;
        this.f29497y = c5136g04;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7253d1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7253d1 c7253d1 = new C7253d1(this.f29491s, this.f29492t, this.f29493u, this.f29494v, this.f29495w, this.f29496x, this.f29497y, interfaceC2717d);
        c7253d1.f29490r = obj;
        return c7253d1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0192, code lost:
    
        if (r0 == r9) goto L70;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x029e A[Catch: all -> 0x022e, TryCatch #7 {all -> 0x022e, blocks: (B:67:0x020a, B:69:0x0218, B:71:0x021c, B:73:0x0222, B:74:0x0233, B:77:0x0253, B:52:0x0290, B:54:0x029e, B:56:0x02a2, B:58:0x02a8, B:59:0x02b4, B:60:0x02c7), top: B:2:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0218 A[Catch: all -> 0x022e, TryCatch #7 {all -> 0x022e, blocks: (B:67:0x020a, B:69:0x0218, B:71:0x021c, B:73:0x0222, B:74:0x0233, B:77:0x0253, B:52:0x0290, B:54:0x029e, B:56:0x02a2, B:58:0x02a8, B:59:0x02b4, B:60:0x02c7), top: B:2:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0251  */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [W.g0] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v27 */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        ?? r52;
        C5136g0 c5136g0;
        String str;
        Object obj2;
        C5136g0 c5136g02;
        String str2;
        Object obj3;
        Object obj4;
        String str3;
        Object obj5;
        C5946N c5946n;
        String str4;
        String message;
        Object obj6;
        EnumC5948O enumC5948O;
        String name;
        C5946N c5946n2;
        String str5;
        EnumC5948O enumC5948O2;
        String name2;
        Object m7903z;
        Long m12591n0;
        C3057n0 c3057n0;
        String str6;
        Uri uri = this.f29492t;
        Context context = this.f29491s;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f29489q;
        C5136g0 c5136g03 = this.f29497y;
        C5136g0 c5136g04 = this.f29495w;
        C5136g0 c5136g05 = this.f29494v;
        C5136g0 c5136g06 = this.f29496x;
        try {
            try {
                if (i8 != 0) {
                    try {
                    } catch (CancellationException e3) {
                        e = e3;
                        str = "reading";
                        str3 = "toLowerCase(...)";
                        obj5 = "stage";
                        C3057n0 c3057n02 = C3057n0.f11008a;
                        List list = AbstractC7277l1.f29576a;
                        c5946n2 = (C5946N) c5136g06.getValue();
                        if (c5946n2 != null) {
                        }
                        str5 = str;
                        C3057n0.m5402f(c3057n02, "mal_import", "ui.cancelled", AbstractC1125G.m2225d0(new C0911j(obj5, str5)), 8);
                        c5136g04.setValue("MyAnimeList import cancelled");
                        throw e;
                    } catch (Exception e8) {
                        e = e8;
                        c5136g0 = c5136g03;
                        str = "reading";
                        str2 = "toLowerCase(...)";
                        obj3 = "stage";
                        C3057n0 c3057n03 = C3057n0.f11008a;
                        List list2 = AbstractC7277l1.f29576a;
                        c5946n = (C5946N) c5136g06.getValue();
                        if (c5946n != null) {
                        }
                        str4 = str;
                        C0911j c0911j = new C0911j(obj3, str4);
                        C0911j c0911j2 = new C0911j("errorType", e.getClass().getSimpleName());
                        message = e.getMessage();
                        if (message == null) {
                        }
                        C3057n0.m5402f(c3057n03, "mal_import", "ui.failed", AbstractC1125G.m2226e0(c0911j, c0911j2, new C0911j("message", message)), 8);
                        obj6 = null;
                        c5136g04.setValue(AbstractC3656a.m6793R(e, EnumC3170a.f11373H0, new Object[0], C1119A.f3913m).m5556e(null));
                        c5136g06.setValue(null);
                        c5136g05.setValue(Boolean.FALSE);
                        c5136g0.setValue(obj6);
                        return C0900B.f3255a;
                    }
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                        obj4 = obj;
                        c5136g02 = c5136g03;
                        str = "reading";
                        str2 = "toLowerCase(...)";
                        obj3 = "stage";
                        C0819W c0819w = (C0819W) obj4;
                        StringBuilder sb = new StringBuilder();
                        sb.append("Imported " + c0819w.f2965b + " new anime");
                        int i9 = c0819w.f2966c;
                        if (i9 > 0) {
                            sb.append("; " + i9 + " already saved");
                        }
                        int i10 = c0819w.f2967d;
                        if (i10 > 0) {
                            sb.append("; " + i10 + " not found on AniList");
                        }
                        String sb2 = sb.toString();
                        List list3 = AbstractC7277l1.f29576a;
                        c5136g04.setValue(sb2);
                        obj6 = null;
                        c5136g06.setValue(null);
                        c5136g05.setValue(Boolean.FALSE);
                        c5136g0 = c5136g02;
                        c5136g0.setValue(obj6);
                        return C0900B.f3255a;
                    }
                    AbstractC4759u.m7881Y(obj);
                    obj2 = obj;
                    c5136g02 = c5136g03;
                    str = "reading";
                    str2 = "toLowerCase(...)";
                    obj3 = "stage";
                } else {
                    AbstractC4759u.m7881Y(obj);
                    List list4 = AbstractC7277l1.f29576a;
                    c5136g05.setValue(Boolean.TRUE);
                    c5136g04.setValue(null);
                    str = "reading";
                    c5136g06.setValue(new C5946N(EnumC5948O.f23530m, 0, 0));
                    try {
                        m7903z = context.getContentResolver().getType(uri);
                    } catch (Throwable th) {
                        try {
                            try {
                                m7903z = AbstractC4759u.m7903z(th);
                            } catch (Exception e9) {
                                e = e9;
                                c5136g0 = c5136g03;
                                str2 = "toLowerCase(...)";
                                obj3 = "stage";
                                C3057n0 c3057n032 = C3057n0.f11008a;
                                List list22 = AbstractC7277l1.f29576a;
                                c5946n = (C5946N) c5136g06.getValue();
                                if (c5946n != null || (enumC5948O = c5946n.f23525a) == null || (name = enumC5948O.name()) == null) {
                                    str4 = str;
                                } else {
                                    str4 = name.toLowerCase(Locale.ROOT);
                                    AbstractC5444k.m9027g(str4, str2);
                                }
                                C0911j c0911j3 = new C0911j(obj3, str4);
                                C0911j c0911j22 = new C0911j("errorType", e.getClass().getSimpleName());
                                message = e.getMessage();
                                if (message == null) {
                                    message = "none";
                                }
                                C3057n0.m5402f(c3057n032, "mal_import", "ui.failed", AbstractC1125G.m2226e0(c0911j3, c0911j22, new C0911j("message", message)), 8);
                                obj6 = null;
                                c5136g04.setValue(AbstractC3656a.m6793R(e, EnumC3170a.f11373H0, new Object[0], C1119A.f3913m).m5556e(null));
                                c5136g06.setValue(null);
                                c5136g05.setValue(Boolean.FALSE);
                                c5136g0.setValue(obj6);
                                return C0900B.f3255a;
                            }
                        } catch (CancellationException e10) {
                            e = e10;
                            str3 = "toLowerCase(...)";
                            obj5 = "stage";
                            C3057n0 c3057n022 = C3057n0.f11008a;
                            List list5 = AbstractC7277l1.f29576a;
                            c5946n2 = (C5946N) c5136g06.getValue();
                            if (c5946n2 != null) {
                            }
                            str5 = str;
                            C3057n0.m5402f(c3057n022, "mal_import", "ui.cancelled", AbstractC1125G.m2225d0(new C0911j(obj5, str5)), 8);
                            c5136g04.setValue("MyAnimeList import cancelled");
                            throw e;
                        }
                    }
                    try {
                        if (m7903z instanceof C0913l) {
                            m7903z = null;
                        }
                        String str7 = (String) m7903z;
                        m12591n0 = AbstractC7277l1.m12591n0(context, uri);
                        c3057n0 = C3057n0.f11008a;
                        if (str7 == null) {
                            obj3 = "stage";
                            str6 = "unknown";
                        } else {
                            obj3 = "stage";
                            str6 = str7;
                        }
                        str2 = "toLowerCase(...)";
                    } catch (CancellationException e11) {
                        e = e11;
                        str2 = "toLowerCase(...)";
                        obj3 = "stage";
                    }
                    try {
                        c5136g02 = c5136g03;
                        try {
                            try {
                                C3057n0.m5402f(c3057n0, "mal_import", "picker.file_selected", AbstractC1125G.m2226e0(new C0911j("mimeType", str6), new C0911j("reportedBytes", new Long(m12591n0 != null ? m12591n0.longValue() : -1L))), 8);
                                if (m12591n0 != null) {
                                    try {
                                        if (m12591n0.longValue() > 16777216) {
                                            AbstractC3656a.m6785J(EnumC3170a.f11373H0, new Object[0], "The chosen file is " + (m12591n0.longValue() / 1048576) + " MB, past the 16 MB safety limit for an export.", null, null, 12);
                                            throw null;
                                        }
                                    } catch (CancellationException e12) {
                                        e = e12;
                                        obj5 = obj3;
                                        str3 = str2;
                                        C3057n0 c3057n0222 = C3057n0.f11008a;
                                        List list52 = AbstractC7277l1.f29576a;
                                        c5946n2 = (C5946N) c5136g06.getValue();
                                        if (c5946n2 != null) {
                                        }
                                        str5 = str;
                                        C3057n0.m5402f(c3057n0222, "mal_import", "ui.cancelled", AbstractC1125G.m2225d0(new C0911j(obj5, str5)), 8);
                                        c5136g04.setValue("MyAnimeList import cancelled");
                                        throw e;
                                    }
                                }
                                ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                                C7250c1 c7250c1 = new C7250c1(context, uri, null);
                                this.f29489q = 1;
                                obj2 = AbstractC7635F.m13216H(executorC10362d, c7250c1, this);
                                if (obj2 == enumC2975a) {
                                    return enumC2975a;
                                }
                            } catch (CancellationException e13) {
                                e = e13;
                                obj5 = obj3;
                                str3 = str2;
                                C3057n0 c3057n02222 = C3057n0.f11008a;
                                List list522 = AbstractC7277l1.f29576a;
                                c5946n2 = (C5946N) c5136g06.getValue();
                                if (c5946n2 != null || (enumC5948O2 = c5946n2.f23525a) == null || (name2 = enumC5948O2.name()) == null) {
                                    str5 = str;
                                } else {
                                    str5 = name2.toLowerCase(Locale.ROOT);
                                    AbstractC5444k.m9027g(str5, str3);
                                }
                                C3057n0.m5402f(c3057n02222, "mal_import", "ui.cancelled", AbstractC1125G.m2225d0(new C0911j(obj5, str5)), 8);
                                c5136g04.setValue("MyAnimeList import cancelled");
                                throw e;
                            }
                        } catch (Exception e14) {
                            e = e14;
                            c5136g0 = c5136g02;
                            C3057n0 c3057n0322 = C3057n0.f11008a;
                            List list222 = AbstractC7277l1.f29576a;
                            c5946n = (C5946N) c5136g06.getValue();
                            if (c5946n != null) {
                            }
                            str4 = str;
                            C0911j c0911j32 = new C0911j(obj3, str4);
                            C0911j c0911j222 = new C0911j("errorType", e.getClass().getSimpleName());
                            message = e.getMessage();
                            if (message == null) {
                            }
                            C3057n0.m5402f(c3057n0322, "mal_import", "ui.failed", AbstractC1125G.m2226e0(c0911j32, c0911j222, new C0911j("message", message)), 8);
                            obj6 = null;
                            c5136g04.setValue(AbstractC3656a.m6793R(e, EnumC3170a.f11373H0, new Object[0], C1119A.f3913m).m5556e(null));
                            c5136g06.setValue(null);
                            c5136g05.setValue(Boolean.FALSE);
                            c5136g0.setValue(obj6);
                            return C0900B.f3255a;
                        } catch (Throwable th2) {
                            th = th2;
                            r52 = c5136g02;
                            List list6 = AbstractC7277l1.f29576a;
                            c5136g06.setValue(null);
                            c5136g05.setValue(Boolean.FALSE);
                            r52.setValue(null);
                            throw th;
                        }
                    } catch (CancellationException e15) {
                        e = e15;
                        obj5 = obj3;
                        str3 = str2;
                        C3057n0 c3057n022222 = C3057n0.f11008a;
                        List list5222 = AbstractC7277l1.f29576a;
                        c5946n2 = (C5946N) c5136g06.getValue();
                        if (c5946n2 != null) {
                        }
                        str5 = str;
                        C3057n0.m5402f(c3057n022222, "mal_import", "ui.cancelled", AbstractC1125G.m2225d0(new C0911j(obj5, str5)), 8);
                        c5136g04.setValue("MyAnimeList import cancelled");
                        throw e;
                    } catch (Exception e16) {
                        e = e16;
                        c5136g0 = c5136g03;
                    }
                }
                byte[] bArr = (byte[]) obj2;
                C3057n0.m5402f(C3057n0.f11008a, "mal_import", "picker.file_read", AbstractC1125G.m2225d0(new C0911j("actualBytes", new Integer(bArr.length))), 8);
                C5945M0 c5945m0 = this.f29493u;
                C7261g0 c7261g0 = new C7261g0(c5136g06, 1);
                this.f29489q = 2;
                obj4 = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C5935H0(bArr, c7261g0, c5945m0, null), this);
            } catch (Throwable th3) {
                th = th3;
                r52 = uri;
            }
        } catch (Throwable th4) {
            th = th4;
            r52 = c5136g03;
        }
    }
}
