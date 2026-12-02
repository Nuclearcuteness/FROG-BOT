package p125O4;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1148q;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p129P.AbstractC3488b;
import p140Q3.AbstractC3656a;
import p152R6.AbstractC4000l;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p222a.AbstractC5852a;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.C7625A;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7692l0;
import p449z7.AbstractC12477K;
import p449z7.C12472F;
import p449z7.C12476J;

/* renamed from: O4.t0 */
/* loaded from: classes3.dex */
public final class C3447t0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f12443q;

    /* renamed from: r */
    public final /* synthetic */ C3389h0 f12444r;

    /* renamed from: s */
    public final /* synthetic */ String f12445s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3447t0(C3389h0 c3389h0, String str, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f12444r = c3389h0;
        this.f12445s = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C3447t0 c3447t0 = (C3447t0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c3447t0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3447t0 c3447t0 = new C3447t0(this.f12444r, this.f12445s, interfaceC2717d);
        c3447t0.f12443q = obj;
        return c3447t0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x0155, code lost:
    
        throw new java.io.IOException("Subtitle HTTP " + r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:56:0x022e A[Catch: all -> 0x0272, TryCatch #1 {all -> 0x0272, blocks: (B:3:0x0011, B:4:0x0024, B:7:0x002c, B:14:0x0046, B:53:0x0224, B:54:0x0228, B:56:0x022e, B:58:0x0235, B:62:0x0276), top: B:2:0x0011 }] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        File file;
        C3389h0 c3389h0;
        Throwable m1988a;
        String str;
        C3414m0 c3414m0;
        C7625A c7625a = C7625A.f31439n;
        InterfaceC2723j interfaceC2723j = this.f11112n;
        String str2 = this.f12445s;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        try {
            C3467y0 c3467y0 = C3467y0.f12539a;
            File m6252A = C3467y0.m6252A();
            m6252A.mkdirs();
            C3389h0 c3389h02 = this.f12444r;
            Iterator it = c3389h02.f12246o.iterator();
            loop0: while (true) {
                boolean hasNext = it.hasNext();
                Object obj2 = C0900B.f3255a;
                if (!hasNext) {
                    AbstractC5444k.m9025e(interfaceC2723j);
                    InterfaceC7692l0 interfaceC7692l0 = (InterfaceC7692l0) interfaceC2723j.mo3363z(c7625a);
                    if (interfaceC7692l0 != null) {
                        C3467y0.f12553o.remove(str2, interfaceC7692l0);
                    }
                    C3467y0 c3467y02 = C3467y0.f12539a;
                    C3467y0.m6266u();
                    return obj2;
                }
                C3414m0 c3414m02 = (C3414m0) it.next();
                String str3 = c3414m02.f12325d;
                String str4 = c3414m02.f12323b;
                String str5 = c3414m02.f12324c;
                if (str3 == null) {
                    file = m6252A;
                    c3389h0 = c3389h02;
                } else {
                    File file2 = new File(m6252A, str3);
                    File file3 = new File(m6252A, str3 + ".part");
                    try {
                        str = C3467y0.f12563y;
                    } catch (Throwable th) {
                        th = th;
                        file = m6252A;
                    }
                    if (str == null) {
                        AbstractC5444k.m9032l("userAgent");
                        throw null;
                    }
                    List m5807f0 = AbstractC3265D2.m5807f0(c3389h02, c3414m02, str);
                    int i8 = 0;
                    boolean z8 = false;
                    for (Object obj3 : m5807f0) {
                        int i9 = i8 + 1;
                        if (i8 < 0) {
                            AbstractC1148q.m2353p0();
                            throw null;
                        }
                        Map map = (Map) obj3;
                        if (z8) {
                            c3414m0 = c3414m02;
                            file = m6252A;
                            c3389h0 = c3389h02;
                        } else {
                            C12472F c12472f = new C12472F();
                            file = m6252A;
                            try {
                                c12472f.m19719i(c3414m02.f12322a);
                                Iterator it2 = map.entrySet().iterator();
                                while (it2.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it2.next();
                                    c12472f.m19715e((String) entry.getKey(), (String) entry.getValue());
                                    it2 = it2;
                                    c3414m02 = c3414m02;
                                }
                                c3414m0 = c3414m02;
                                C12476J m2010f = C3467y0.f12564z.m19710b(c12472f.m19712b()).m2010f();
                                int i10 = m2010f.f52603p;
                                try {
                                    if (m2010f.m19739e()) {
                                        c3389h0 = c3389h02;
                                        AbstractC12477K abstractC12477K = m2010f.f52606s;
                                        if (abstractC12477K == null) {
                                            throw new IOException("Subtitle response was empty");
                                        }
                                        FileOutputStream fileOutputStream = new FileOutputStream(file3);
                                        try {
                                            InputStream m19742b = abstractC12477K.m19742b();
                                            try {
                                                AbstractC5852a.m9683v(m19742b, fileOutputStream);
                                                m19742b.close();
                                                fileOutputStream.close();
                                                z8 = true;
                                            } catch (Throwable th2) {
                                                try {
                                                    throw th2;
                                                } catch (Throwable th3) {
                                                    AbstractC3488b.m6408s(m19742b, th2);
                                                    throw th3;
                                                }
                                            }
                                        } finally {
                                        }
                                    } else {
                                        c3389h0 = c3389h02;
                                        try {
                                            if (!AbstractC1130L.m2244W(new Integer(401), new Integer(403)).contains(new Integer(i10)) || i8 >= AbstractC1148q.m2344g0(m5807f0)) {
                                                break loop0;
                                            }
                                            C3057n0.f11008a.m5415e("Episode subtitle retrying minimal headers id=" + str2 + " language=" + str5 + " http=" + i10);
                                        } catch (Throwable th4) {
                                            th = th4;
                                            Throwable th5 = th;
                                            try {
                                                throw th5;
                                            } catch (Throwable th6) {
                                                AbstractC3488b.m6408s(m2010f, th5);
                                                throw th6;
                                            }
                                        }
                                    }
                                    try {
                                        m2010f.close();
                                    } catch (Throwable th7) {
                                        th = th7;
                                        obj2 = AbstractC4759u.m7903z(th);
                                        m1988a = C0914m.m1988a(obj2);
                                        if (m1988a != null) {
                                        }
                                        c3389h02 = c3389h0;
                                        m6252A = file;
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    c3389h0 = c3389h02;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                c3389h0 = c3389h02;
                                obj2 = AbstractC4759u.m7903z(th);
                                m1988a = C0914m.m1988a(obj2);
                                if (m1988a != null) {
                                }
                                c3389h02 = c3389h0;
                                m6252A = file;
                            }
                        }
                        c3389h02 = c3389h0;
                        i8 = i9;
                        m6252A = file;
                        c3414m02 = c3414m0;
                    }
                    file = m6252A;
                    c3389h0 = c3389h02;
                    if (!z8) {
                        throw new IOException("Subtitle request was rejected");
                    }
                    AbstractC5444k.m9025e(interfaceC2723j);
                    AbstractC7635F.m13232m(interfaceC2723j);
                    if (file2.exists() && !file2.delete()) {
                        throw new IOException("Could not replace subtitle file");
                    }
                    if (!file3.renameTo(file2)) {
                        AbstractC4000l.m7144u0(file3, file2);
                        file3.delete();
                    }
                    C3057n0.f11008a.m5415e("Episode subtitle downloaded id=" + str2 + " language=" + str5 + " label=" + AbstractC7049p.m12332D1(48, str4));
                    m1988a = C0914m.m1988a(obj2);
                    if (m1988a != null) {
                        file3.delete();
                        if (m1988a instanceof CancellationException) {
                            throw m1988a;
                        }
                        AbstractC3656a.m6791P(EnumC3170a.f11416i0, new Object[0], null, m1988a, AbstractC1125G.m2226e0(new C0911j("downloadId", str2), new C0911j("language", str5), new C0911j("label", AbstractC7049p.m12332D1(48, str4))), 2);
                        c3389h02 = c3389h0;
                        m6252A = file;
                    }
                }
                c3389h02 = c3389h0;
                m6252A = file;
            }
        } finally {
            AbstractC5444k.m9025e(interfaceC2723j);
            InterfaceC7692l0 interfaceC7692l02 = (InterfaceC7692l0) interfaceC2723j.mo3363z(c7625a);
            if (interfaceC7692l02 != null) {
                C3467y0.f12553o.remove(str2, interfaceC7692l02);
            }
            C3467y0 c3467y03 = C3467y0.f12539a;
            C3467y0.m6266u();
        }
    }
}
