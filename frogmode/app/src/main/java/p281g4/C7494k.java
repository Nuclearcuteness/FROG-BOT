package p281g4;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import p009B0.C0307x;
import p028D1.C0540l;
import p041E6.C0907f;
import p041E6.C0911j;
import p041E6.C0916o;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p106M1.AbstractC2997b;
import p111M6.AbstractC3097c;
import p137Q0.C3636q;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p247c4.C6505n;
import p290h4.C7576g;
import p290h4.C7583n;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.AbstractC7719z;
import p293h7.C7640H0;
import p293h7.InterfaceC7692l0;
import p299i4.C7780c;
import p328l4.C9575a;
import p328l4.C9583i;
import p333m0.AbstractC10102f;
import p337m4.C10155i;
import p340m7.AbstractC10217o;
import p340m7.C10207e;
import p346n4.C10292a;
import p346n4.C10294c;
import p354o4.C10349a;
import p357o7.C10363e;
import p363p4.C10617e;
import p380r4.AbstractC10782i;
import p380r4.C10775b;
import p380r4.C10777d;
import p380r4.C10780g;
import p380r4.C10781h;
import p380r4.C10783j;
import p380r4.C10784k;
import p380r4.C10785l;
import p380r4.C10789p;
import p389s4.C10886h;
import p389s4.InterfaceC10887i;
import p412v4.AbstractC11537c;
import p412v4.C11542h;
import p412v4.ComponentCallbacks2C11545k;
import p449z7.C12505z;

/* renamed from: g4.k */
/* loaded from: classes.dex */
public final class C7494k {

    /* renamed from: a */
    public final Context f30908a;

    /* renamed from: b */
    public final C10775b f30909b;

    /* renamed from: c */
    public final C0916o f30910c;

    /* renamed from: d */
    public final C0916o f30911d;

    /* renamed from: e */
    public final C11542h f30912e;

    /* renamed from: f */
    public final C10207e f30913f;

    /* renamed from: g */
    public final C6505n f30914g;

    /* renamed from: h */
    public final C7485b f30915h;

    /* renamed from: i */
    public final ArrayList f30916i;

    public C7494k(Context context, C10775b c10775b, C0916o c0916o, C0916o c0916o2, C0916o c0916o3, C7485b c7485b, C11542h c11542h) {
        int i8 = 3;
        int i9 = 4;
        int i10 = 5;
        int i11 = 0;
        this.f30908a = context;
        this.f30909b = c10775b;
        this.f30910c = c0916o;
        this.f30911d = c0916o2;
        this.f30912e = c11542h;
        C7640H0 m13223d = AbstractC7635F.m13223d();
        C10363e c10363e = AbstractC7655P.f31475a;
        this.f30913f = AbstractC7635F.m13221b(AbstractC4759u.m7874R(m13223d, AbstractC10217o.f43607a.f36049r).mo3362t(new C7493j(this)));
        ComponentCallbacks2C11545k componentCallbacks2C11545k = new ComponentCallbacks2C11545k(this);
        C6505n c6505n = new C6505n(this, componentCallbacks2C11545k);
        this.f30914g = c6505n;
        C3636q c3636q = new C3636q(c7485b);
        c3636q.m6767e(new C10349a(2), C12505z.class);
        c3636q.m6767e(new C10349a(i10), String.class);
        c3636q.m6767e(new C10349a(1), Uri.class);
        c3636q.m6767e(new C10349a(i9), Uri.class);
        c3636q.m6767e(new C10349a(i8), Integer.class);
        c3636q.m6767e(new C10349a(i11), byte[].class);
        C10294c c10294c = new C10294c();
        ArrayList arrayList = (ArrayList) c3636q.f13181b;
        arrayList.add(new C0911j(c10294c, Uri.class));
        arrayList.add(new C0911j(new C10292a(c11542h.f49132a), File.class));
        c3636q.m6766d(new C9583i(c0916o3, c0916o2, c11542h.f49134c), Uri.class);
        c3636q.m6766d(new C9575a(i10), File.class);
        c3636q.m6766d(new C9575a(i11), Uri.class);
        c3636q.m6766d(new C9575a(i8), Uri.class);
        c3636q.m6766d(new C9575a(6), Uri.class);
        c3636q.m6766d(new C9575a(i9), Drawable.class);
        c3636q.m6766d(new C9575a(1), Bitmap.class);
        c3636q.m6766d(new C9575a(2), ByteBuffer.class);
        C7780c c7780c = new C7780c(c11542h.f49135d, c11542h.f49136e);
        ArrayList arrayList2 = (ArrayList) c3636q.f13183d;
        arrayList2.add(c7780c);
        List m16035C0 = AbstractC10102f.m16035C0((ArrayList) c3636q.f13184e);
        this.f30915h = new C7485b(m16035C0, AbstractC10102f.m16035C0((ArrayList) c3636q.f13180a), AbstractC10102f.m16035C0(arrayList), AbstractC10102f.m16035C0((ArrayList) c3636q.f13182c), AbstractC10102f.m16035C0(arrayList2));
        this.f30916i = AbstractC1147p.m2318d1(m16035C0, new C10155i(this, componentCallbacks2C11545k, c6505n));
        new AtomicBoolean(false);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:0|1|(2:3|(11:5|6|(4:(1:(1:(10:11|12|13|14|15|16|17|(2:19|20)(2:24|(2:26|27)(3:28|29|30))|21|22)(2:51|52))(13:53|54|55|56|57|58|59|60|61|62|63|(7:66|15|16|17|(0)(0)|21|22)|65))(4:77|78|79|80)|34|35|(3:37|38|39)(2:40|41))(6:100|101|102|103|104|(3:106|(3:108|109|110)|113)(2:114|115))|81|82|(1:84)|85|(3:87|(1:89)(1:91)|90)|92|(9:94|57|58|59|60|61|62|63|(0))|65))|121|6|(0)(0)|81|82|(0)|85|(0)|92|(0)|65|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x00bd, code lost:
    
        if (p244c1.AbstractC6463r.m11204x(r14, r0) == r1) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0179, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x013c A[Catch: all -> 0x0152, TRY_LEAVE, TryCatch #2 {all -> 0x0152, blocks: (B:16:0x0136, B:19:0x013c, B:24:0x0155, B:26:0x0159, B:28:0x016a, B:30:0x016f), top: B:15:0x0136 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0155 A[Catch: all -> 0x0152, TRY_ENTER, TryCatch #2 {all -> 0x0152, blocks: (B:16:0x0136, B:19:0x013c, B:24:0x0155, B:26:0x0159, B:28:0x016a, B:30:0x016f), top: B:15:0x0136 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0185 A[Catch: all -> 0x0199, TRY_LEAVE, TryCatch #7 {all -> 0x0199, blocks: (B:35:0x0181, B:37:0x0185, B:40:0x019c, B:41:0x01a5), top: B:34:0x0181 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x019c A[Catch: all -> 0x0199, TRY_ENTER, TryCatch #7 {all -> 0x0199, blocks: (B:35:0x0181, B:37:0x0185, B:40:0x019c, B:41:0x01a5), top: B:34:0x0181 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00d5 A[Catch: all -> 0x0179, TryCatch #6 {all -> 0x0179, blocks: (B:82:0x00cb, B:84:0x00d5, B:85:0x00d8, B:87:0x00e2, B:89:0x00ea, B:90:0x00f0, B:92:0x00f6), top: B:81:0x00cb }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e2 A[Catch: all -> 0x0179, TryCatch #6 {all -> 0x0179, blocks: (B:82:0x00cb, B:84:0x00d5, B:85:0x00d8, B:87:0x00e2, B:89:0x00ea, B:90:0x00f0, B:92:0x00f6), top: B:81:0x00cb }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m13008a(C7494k c7494k, C10781h c10781h, int i8, AbstractC3097c abstractC3097c) {
        C7491h c7491h;
        EnumC2975a enumC2975a;
        int i9;
        C10781h m17337a;
        C7486c c7486c;
        Throwable th;
        C0540l c0540l;
        C0307x c0307x;
        Object mo8661i;
        C7494k c7494k2;
        C10781h c10781h2;
        C7486c c7486c2;
        Bitmap bitmap;
        AbstractC10782i abstractC10782i;
        c7494k.getClass();
        if (abstractC3097c instanceof C7491h) {
            c7491h = (C7491h) abstractC3097c;
            int i10 = c7491h.f30900w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c7491h.f30900w = i10 - Integer.MIN_VALUE;
                Object obj = c7491h.f30898u;
                enumC2975a = EnumC2975a.f10724m;
                i9 = c7491h.f30900w;
                if (i9 == 0) {
                    if (i9 == 1) {
                        C7486c c7486c3 = c7491h.f30896s;
                        m17337a = c7491h.f30895r;
                        c0540l = c7491h.f30894q;
                        C7494k c7494k3 = c7491h.f30893p;
                        try {
                            AbstractC4759u.m7881Y(obj);
                            c7486c = c7486c3;
                            c7494k = c7494k3;
                        } catch (Throwable th2) {
                            th = th2;
                            c7486c = c7486c3;
                            c7494k = c7494k3;
                        }
                    } else if (i9 == 2) {
                        Bitmap bitmap2 = c7491h.f30897t;
                        C7486c c7486c4 = c7491h.f30896s;
                        C10781h c10781h3 = c7491h.f30895r;
                        C0540l c0540l2 = c7491h.f30894q;
                        C7494k c7494k4 = c7491h.f30893p;
                        try {
                            AbstractC4759u.m7881Y(obj);
                            bitmap = bitmap2;
                            c7486c2 = c7486c4;
                            c10781h2 = c10781h3;
                            c0540l = c0540l2;
                            c7494k2 = c7494k4;
                            try {
                                C10886h c10886h = (C10886h) obj;
                                c7486c2.getClass();
                            } catch (Throwable th3) {
                                th = th3;
                            }
                            try {
                                AbstractC7719z abstractC7719z = c10781h2.f45923s;
                                C7492i c7492i = new C7492i(c10781h2, c7494k2, c10886h, c7486c2, bitmap, null);
                                c7491h.f30893p = c7494k2;
                                c7491h.f30894q = c0540l;
                                c7491h.f30895r = c10781h2;
                                c7491h.f30896s = c7486c2;
                                c7491h.f30897t = null;
                                c7491h.f30900w = 3;
                                obj = AbstractC7635F.m13216H(abstractC7719z, c7492i, c7491h);
                                if (obj != enumC2975a) {
                                    m17337a = c10781h2;
                                    c7494k = c7494k2;
                                    abstractC10782i = (AbstractC10782i) obj;
                                    if (!(abstractC10782i instanceof C10789p)) {
                                    }
                                    return abstractC10782i;
                                }
                                return enumC2975a;
                            } catch (Throwable th4) {
                                th = th4;
                                m17337a = c10781h2;
                                c7494k = c7494k2;
                                c7486c = c7486c2;
                                if (!(th instanceof CancellationException)) {
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            c7494k = c7494k4;
                            c7486c = c7486c4;
                            m17337a = c10781h3;
                            c0540l = c0540l2;
                        }
                    } else {
                        if (i9 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C7486c c7486c5 = c7491h.f30896s;
                        m17337a = c7491h.f30895r;
                        c0540l = c7491h.f30894q;
                        C7494k c7494k5 = c7491h.f30893p;
                        try {
                            AbstractC4759u.m7881Y(obj);
                            c7486c2 = c7486c5;
                            c7494k = c7494k5;
                            try {
                                abstractC10782i = (AbstractC10782i) obj;
                            } catch (Throwable th6) {
                                th = th6;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            c7486c = c7486c5;
                            c7494k = c7494k5;
                        }
                        try {
                            if (!(abstractC10782i instanceof C10789p)) {
                                C10789p c10789p = (C10789p) abstractC10782i;
                                C0307x c0307x2 = m17337a.f45907c;
                                c7494k.getClass();
                                C10781h c10781h4 = c10789p.f45952b;
                                c7486c2.getClass();
                                c10781h4.getClass();
                            } else {
                                if (!(abstractC10782i instanceof C10777d)) {
                                    throw new C0907f();
                                }
                                C10777d c10777d = (C10777d) abstractC10782i;
                                C0307x c0307x3 = m17337a.f45907c;
                                c7494k.getClass();
                                m13009d(c10777d, c0307x3, c7486c2);
                            }
                            return abstractC10782i;
                        } catch (Throwable th8) {
                            th = th8;
                            c7486c = c7486c2;
                            if (!(th instanceof CancellationException)) {
                            }
                        }
                    }
                    try {
                        if (!(th instanceof CancellationException)) {
                            c7494k.getClass();
                            c7486c.getClass();
                            m17337a.getClass();
                            throw th;
                        }
                        c7494k.f30914g.getClass();
                        C10777d m11353h = C6505n.m11353h(m17337a, th);
                        m13009d(m11353h, m17337a.f45907c, c7486c);
                        c0540l.f1905n.mo5286e(c0540l);
                        return m11353h;
                    } finally {
                        c0540l.f1905n.mo5286e(c0540l);
                    }
                }
                AbstractC4759u.m7881Y(obj);
                InterfaceC2723j interfaceC2723j = c7491h.f11112n;
                AbstractC5444k.m9025e(interfaceC2723j);
                InterfaceC7692l0 m13238s = AbstractC7635F.m13238s(interfaceC2723j);
                c7494k.f30914g.getClass();
                AbstractC2997b abstractC2997b = c10781h.f45927w;
                C0540l c0540l3 = new C0540l(abstractC2997b, m13238s);
                C10780g m17339a = C10781h.m17339a(c10781h);
                m17339a.f45882b = c7494k.f30909b;
                m17339a.f45902v = null;
                m17337a = m17339a.m17337a();
                c7486c = C7486c.f30884a;
                try {
                } catch (Throwable th9) {
                    th = th9;
                }
                try {
                    if (m17337a.f45906b == C10783j.f45931a) {
                        throw new C10784k();
                    }
                    abstractC2997b.mo5282a(c0540l3);
                    if (i8 == 0) {
                        AbstractC2997b abstractC2997b2 = m17337a.f45927w;
                        c7491h.f30893p = c7494k;
                        c7491h.f30894q = c0540l3;
                        c7491h.f30895r = m17337a;
                        c7491h.f30896s = c7486c;
                        c7491h.f30900w = 1;
                    }
                    c0540l = c0540l3;
                } catch (Throwable th10) {
                    th = th10;
                    c0540l = c0540l3;
                    if (!(th instanceof CancellationException)) {
                    }
                }
                if (((C10617e) c7494k.f30910c.getValue()) != null) {
                    m17337a.getClass();
                }
                Drawable drawable = m17337a.f45904B.f45863j;
                C10775b c10775b = AbstractC11537c.f49122a;
                c0307x = m17337a.f45907c;
                if (c0307x != null) {
                    C7583n c7583n = (C7583n) c0307x.f990n;
                    c7583n.m13181l(new C7576g(drawable != null ? c7583n.m13180k(drawable) : null));
                }
                c7486c.getClass();
                InterfaceC10887i interfaceC10887i = m17337a.f45928x;
                c7491h.f30893p = c7494k;
                c7491h.f30894q = c0540l;
                c7491h.f30895r = m17337a;
                c7491h.f30896s = c7486c;
                c7491h.f30897t = null;
                c7491h.f30900w = 2;
                mo8661i = interfaceC10887i.mo8661i(c7491h);
                if (mo8661i != enumC2975a) {
                    c7494k2 = c7494k;
                    c10781h2 = m17337a;
                    c7486c2 = c7486c;
                    obj = mo8661i;
                    bitmap = null;
                    C10886h c10886h2 = (C10886h) obj;
                    c7486c2.getClass();
                    AbstractC7719z abstractC7719z2 = c10781h2.f45923s;
                    C7492i c7492i2 = new C7492i(c10781h2, c7494k2, c10886h2, c7486c2, bitmap, null);
                    c7491h.f30893p = c7494k2;
                    c7491h.f30894q = c0540l;
                    c7491h.f30895r = c10781h2;
                    c7491h.f30896s = c7486c2;
                    c7491h.f30897t = null;
                    c7491h.f30900w = 3;
                    obj = AbstractC7635F.m13216H(abstractC7719z2, c7492i2, c7491h);
                    if (obj != enumC2975a) {
                    }
                }
                return enumC2975a;
            }
        }
        c7491h = new C7491h(c7494k, abstractC3097c);
        Object obj2 = c7491h.f30898u;
        enumC2975a = EnumC2975a.f10724m;
        i9 = c7491h.f30900w;
        if (i9 == 0) {
        }
        if (((C10617e) c7494k.f30910c.getValue()) != null) {
        }
        Drawable drawable2 = m17337a.f45904B.f45863j;
        C10775b c10775b2 = AbstractC11537c.f49122a;
        c0307x = m17337a.f45907c;
        if (c0307x != null) {
        }
        c7486c.getClass();
        InterfaceC10887i interfaceC10887i2 = m17337a.f45928x;
        c7491h.f30893p = c7494k;
        c7491h.f30894q = c0540l;
        c7491h.f30895r = m17337a;
        c7491h.f30896s = c7486c;
        c7491h.f30897t = null;
        c7491h.f30900w = 2;
        mo8661i = interfaceC10887i2.mo8661i(c7491h);
        if (mo8661i != enumC2975a) {
        }
        return enumC2975a;
    }

    /* renamed from: d */
    public static void m13009d(C10777d c10777d, C0307x c0307x, C7486c c7486c) {
        C10781h mo17336b = c10777d.mo17336b();
        c7486c.getClass();
        mo17336b.getClass();
    }

    /* renamed from: b */
    public final C10785l m13010b(C10781h c10781h) {
        return new C10785l(AbstractC7635F.m13224e(this.f30913f, null, null, new C7489f(this, c10781h, null), 3));
    }

    /* renamed from: c */
    public final Object m13011c(C10781h c10781h, AbstractC3097c abstractC3097c) {
        C10363e c10363e = AbstractC7655P.f31475a;
        return AbstractC7635F.m13216H(AbstractC10217o.f43607a.f36049r, new C7490g(this, c10781h, null), abstractC3097c);
    }
}
