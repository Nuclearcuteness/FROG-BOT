package p328l4;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import android.os.NetworkOnMainThreadException;
import android.webkit.MimeTypeMap;
import java.io.IOException;
import java.util.Map;
import p009B0.C0307x;
import p025C7.C0471c;
import p041E6.C0899A;
import p041E6.C0916o;
import p042E7.C0937j;
import p068H7.C1497g;
import p091K4.C2393d1;
import p093K6.InterfaceC2717d;
import p100L4.C2792A;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p136P7.AbstractC3580b;
import p136P7.AbstractC3594p;
import p136P7.C3565A;
import p136P7.C3567C;
import p136P7.C3569E;
import p136P7.C3591m;
import p136P7.InterfaceC3590l;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p293h7.C7691l;
import p299i4.C7790m;
import p299i4.C7793p;
import p299i4.EnumC7783f;
import p300i5.AbstractC7972S3;
import p310j4.C8933c;
import p310j4.C8936f;
import p310j4.C8937g;
import p310j4.C8938h;
import p316k1.AbstractC8970b;
import p372q4.C10700b;
import p372q4.C10701c;
import p372q4.C10702d;
import p380r4.C10786m;
import p380r4.EnumC10774a;
import p412v4.AbstractC11539e;
import p449z7.AbstractC12477K;
import p449z7.C12468B;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12475I;
import p449z7.C12476J;
import p449z7.C12487h;
import p449z7.InterfaceC12488i;

/* renamed from: l4.l */
/* loaded from: classes.dex */
public final class C9586l implements InterfaceC9581g {

    /* renamed from: f */
    public static final C12487h f40400f = new C12487h(true, true, -1, -1, false, false, false, -1, -1, false, false, false, null);

    /* renamed from: g */
    public static final C12487h f40401g = new C12487h(true, false, -1, -1, false, false, false, -1, -1, true, false, false, null);

    /* renamed from: a */
    public final String f40402a;

    /* renamed from: b */
    public final C10786m f40403b;

    /* renamed from: c */
    public final C0916o f40404c;

    /* renamed from: d */
    public final C0916o f40405d;

    /* renamed from: e */
    public final boolean f40406e;

    public C9586l(String str, C10786m c10786m, C0916o c0916o, C0916o c0916o2, boolean z8) {
        this.f40402a = str;
        this.f40403b = c10786m;
        this.f40404c = c0916o;
        this.f40405d = c0916o2;
        this.f40406e = z8;
    }

    /* renamed from: d */
    public static String m15893d(String str, C12468B c12468b) {
        String m18814b;
        String str2 = c12468b != null ? c12468b.f52510a : null;
        if ((str2 == null || AbstractC7056w.m12391I0(str2, "text/plain", false)) && (m18814b = AbstractC11539e.m18814b(MimeTypeMap.getSingleton(), str)) != null) {
            return m18814b;
        }
        if (str2 != null) {
            return AbstractC7049p.m12376y1(';', str2, str2);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0128 A[Catch: Exception -> 0x0051, TryCatch #5 {Exception -> 0x0051, blocks: (B:43:0x004c, B:44:0x014c, B:46:0x0219, B:47:0x021e, B:87:0x0091, B:89:0x009d, B:92:0x00ca, B:94:0x00ce, B:98:0x00e7, B:101:0x0136, B:105:0x0101, B:107:0x010d, B:108:0x0116, B:110:0x00b0, B:112:0x00ba, B:114:0x0120, B:115:0x0127, B:116:0x0128), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x01d9 A[Catch: Exception -> 0x0202, TryCatch #4 {Exception -> 0x0202, blocks: (B:17:0x01d3, B:19:0x01d9, B:21:0x01f9, B:22:0x01fe, B:25:0x01fc, B:26:0x0207, B:27:0x020c), top: B:16:0x01d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0207 A[Catch: Exception -> 0x0202, TryCatch #4 {Exception -> 0x0202, blocks: (B:17:0x01d3, B:19:0x01d9, B:21:0x01f9, B:22:0x01fe, B:25:0x01fc, B:26:0x0207, B:27:0x020c), top: B:16:0x01d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0219 A[Catch: Exception -> 0x0051, TRY_ENTER, TryCatch #5 {Exception -> 0x0051, blocks: (B:43:0x004c, B:44:0x014c, B:46:0x0219, B:47:0x021e, B:87:0x0091, B:89:0x009d, B:92:0x00ca, B:94:0x00ce, B:98:0x00e7, B:101:0x0136, B:105:0x0101, B:107:0x010d, B:108:0x0116, B:110:0x00b0, B:112:0x00ba, B:114:0x0120, B:115:0x0127, B:116:0x0128), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0154 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0091 A[Catch: Exception -> 0x0051, TRY_ENTER, TryCatch #5 {Exception -> 0x0051, blocks: (B:43:0x004c, B:44:0x014c, B:46:0x0219, B:47:0x021e, B:87:0x0091, B:89:0x009d, B:92:0x00ca, B:94:0x00ce, B:98:0x00e7, B:101:0x0136, B:105:0x0101, B:107:0x010d, B:108:0x0116, B:110:0x00b0, B:112:0x00ba, B:114:0x0120, B:115:0x0127, B:116:0x0128), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /* JADX WARN: Type inference failed for: r0v11, types: [E6.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6, types: [E6.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r4v6, types: [E6.g, java.lang.Object] */
    @Override // p328l4.InterfaceC9581g
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo15889a(InterfaceC2717d interfaceC2717d) {
        C9585k c9585k;
        ?? r3;
        C8937g c8937g;
        C10702d m17188a;
        C10702d c10702d;
        C9586l c9586l;
        C10700b c10700b;
        C8938h c8938h;
        AbstractC12477K abstractC12477K;
        C12476J c12476j;
        Exception e3;
        C8937g c8937g2;
        C8937g m15899h;
        String str;
        C9586l c9586l2;
        C12476J c12476j2;
        AbstractC12477K abstractC12477K2;
        try {
            if (interfaceC2717d instanceof C9585k) {
                c9585k = (C9585k) interfaceC2717d;
                int i8 = c9585k.f40399u;
                if ((i8 & Integer.MIN_VALUE) != 0) {
                    c9585k.f40399u = i8 - Integer.MIN_VALUE;
                    Object obj = c9585k.f40397s;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    r3 = c9585k.f40399u;
                    if (r3 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        C10786m c10786m = this.f40403b;
                        boolean z8 = c10786m.f45946n.f45852m;
                        String str2 = this.f40402a;
                        if (z8 && (c8938h = (C8938h) this.f40405d.getValue()) != null) {
                            String str3 = c10786m.f45941i;
                            if (str3 == null) {
                                str3 = str2;
                            }
                            C3591m c3591m = C3591m.f12992p;
                            C8933c m14898e = c8938h.f37464b.m14898e(C2792A.m5107l(str3).mo6593d("SHA-256").mo6595f());
                            if (m14898e != null) {
                                c8937g = new C8937g(m14898e, 0);
                                if (c8937g == null) {
                                    AbstractC3594p m15895c = m15895c();
                                    C8933c c8933c = (C8933c) c8937g.f37462n;
                                    if (c8933c.f37440n) {
                                        throw new IllegalStateException("snapshot is closed");
                                    }
                                    Long l8 = m15895c.m6682e((C3565A) c8933c.f37439m.f37432c.get(0)).f13002d;
                                    if (l8 != null && l8.longValue() == 0) {
                                        return new C9587m(m15898g(c8937g), m15893d(str2, null), EnumC7783f.f31901o);
                                    }
                                    if (!this.f40406e) {
                                        C7790m m15898g = m15898g(c8937g);
                                        C10700b m15897f = m15897f(c8937g);
                                        return new C9587m(m15898g, m15893d(str2, m15897f != null ? (C12468B) m15897f.f45583b.getValue() : null), EnumC7783f.f31901o);
                                    }
                                    m17188a = new C10701c(m15896e(), m15897f(c8937g)).m17188a();
                                    if (m17188a.f45599a == null && (c10700b = m17188a.f45600b) != null) {
                                        return new C9587m(m15898g(c8937g), m15893d(str2, (C12468B) c10700b.f45583b.getValue()), EnumC7783f.f31901o);
                                    }
                                } else {
                                    m17188a = new C10701c(m15896e(), null).m17188a();
                                }
                                c10702d = m17188a;
                                C1497g c1497g = c10702d.f45599a;
                                AbstractC5444k.m9025e(c1497g);
                                c9585k.f40394p = this;
                                c9585k.f40395q = c8937g;
                                c9585k.f40396r = c10702d;
                                c9585k.f40399u = 1;
                                obj = m15894b(c1497g, c9585k);
                                if (obj != enumC2975a) {
                                    return enumC2975a;
                                }
                                c9586l = this;
                            }
                        }
                        c8937g = null;
                        if (c8937g == null) {
                        }
                        c10702d = m17188a;
                        C1497g c1497g2 = c10702d.f45599a;
                        AbstractC5444k.m9025e(c1497g2);
                        c9585k.f40394p = this;
                        c9585k.f40395q = c8937g;
                        c9585k.f40396r = c10702d;
                        c9585k.f40399u = 1;
                        obj = m15894b(c1497g2, c9585k);
                        if (obj != enumC2975a) {
                        }
                    } else {
                        if (r3 != 1) {
                            if (r3 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            c12476j = (C12476J) c9585k.f40396r;
                            c8937g2 = c9585k.f40395q;
                            c9586l2 = c9585k.f40394p;
                            try {
                                AbstractC4759u.m7881Y(obj);
                                c12476j2 = (C12476J) obj;
                            } catch (Exception e8) {
                                e3 = e8;
                                try {
                                    AbstractC11539e.m18813a(c12476j);
                                    throw e3;
                                } catch (Exception e9) {
                                    e = e9;
                                    r3 = c8937g2;
                                    if (r3 != 0) {
                                        AbstractC11539e.m18813a(r3);
                                    }
                                    throw e;
                                }
                            }
                            try {
                                Bitmap.Config[] configArr = AbstractC11539e.f49124a;
                                abstractC12477K2 = c12476j2.f52606s;
                                if (abstractC12477K2 != null) {
                                    throw new IllegalStateException("response body == null");
                                }
                                c9586l2.getClass();
                                InterfaceC3590l mo2384l = abstractC12477K2.mo2384l();
                                Context context = c9586l2.f40403b.f45933a;
                                return new C9587m(new C7793p(mo2384l, null), m15893d(c9586l2.f40402a, abstractC12477K2.mo2383i()), c12476j2.f52607t != null ? EnumC7783f.f31902p : EnumC7783f.f31901o);
                            } catch (Exception e10) {
                                c12476j = c12476j2;
                                e3 = e10;
                                AbstractC11539e.m18813a(c12476j);
                                throw e3;
                            }
                        }
                        c10702d = (C10702d) c9585k.f40396r;
                        c8937g = c9585k.f40395q;
                        c9586l = c9585k.f40394p;
                        AbstractC4759u.m7881Y(obj);
                    }
                    C12476J c12476j3 = (C12476J) obj;
                    Bitmap.Config[] configArr2 = AbstractC11539e.f49124a;
                    abstractC12477K = c12476j3.f52606s;
                    if (abstractC12477K != null) {
                        throw new IllegalStateException("response body == null");
                    }
                    try {
                        m15899h = c9586l.m15899h(c8937g, c10702d.f45599a, c12476j3, c10702d.f45600b);
                        str = c9586l.f40402a;
                    } catch (Exception e11) {
                        c12476j = c12476j3;
                        e3 = e11;
                        c8937g2 = c8937g;
                    }
                    try {
                        if (m15899h != null) {
                            C7790m m15898g2 = c9586l.m15898g(m15899h);
                            C10700b m15897f2 = c9586l.m15897f(m15899h);
                            return new C9587m(m15898g2, m15893d(str, m15897f2 != null ? (C12468B) m15897f2.f45583b.getValue() : null), EnumC7783f.f31902p);
                        }
                        if (abstractC12477K.mo2384l().mo6574j(1L)) {
                            InterfaceC3590l mo2384l2 = abstractC12477K.mo2384l();
                            Context context2 = c9586l.f40403b.f45933a;
                            return new C9587m(new C7793p(mo2384l2, null), m15893d(str, abstractC12477K.mo2383i()), c12476j3.f52607t != null ? EnumC7783f.f31902p : EnumC7783f.f31901o);
                        }
                        AbstractC11539e.m18813a(c12476j3);
                        C1497g m15896e = c9586l.m15896e();
                        c9585k.f40394p = c9586l;
                        c9585k.f40395q = m15899h;
                        c9585k.f40396r = c12476j3;
                        c9585k.f40399u = 2;
                        Object m15894b = c9586l.m15894b(m15896e, c9585k);
                        if (m15894b != enumC2975a) {
                            c8937g2 = m15899h;
                            c12476j = c12476j3;
                            obj = m15894b;
                            c9586l2 = c9586l;
                            c12476j2 = (C12476J) obj;
                            Bitmap.Config[] configArr3 = AbstractC11539e.f49124a;
                            abstractC12477K2 = c12476j2.f52606s;
                            if (abstractC12477K2 != null) {
                            }
                        }
                        return enumC2975a;
                    } catch (Exception e12) {
                        c8937g2 = m15899h;
                        c12476j = c12476j3;
                        e3 = e12;
                        AbstractC11539e.m18813a(c12476j);
                        throw e3;
                    }
                }
            }
            if (r3 != 0) {
            }
            C12476J c12476j32 = (C12476J) obj;
            Bitmap.Config[] configArr22 = AbstractC11539e.f49124a;
            abstractC12477K = c12476j32.f52606s;
            if (abstractC12477K != null) {
            }
        } catch (Exception e13) {
            e = e13;
        }
        c9585k = new C9585k(this, (AbstractC3097c) interfaceC2717d);
        Object obj2 = c9585k.f40397s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        r3 = c9585k.f40399u;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15894b(C1497g c1497g, AbstractC3097c abstractC3097c) {
        C9584j c9584j;
        int i8;
        C12476J m2010f;
        int i9 = 1;
        if (abstractC3097c instanceof C9584j) {
            c9584j = (C9584j) abstractC3097c;
            int i10 = c9584j.f40393r;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9584j.f40393r = i10 - Integer.MIN_VALUE;
                Object obj = c9584j.f40391p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9584j.f40393r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    Bitmap.Config[] configArr = AbstractC11539e.f49124a;
                    boolean m9023c = AbstractC5444k.m9023c(Looper.myLooper(), Looper.getMainLooper());
                    C0916o c0916o = this.f40404c;
                    if (m9023c) {
                        if (this.f40403b.f45947o.f45852m) {
                            throw new NetworkOnMainThreadException();
                        }
                        m2010f = ((C12470D) ((InterfaceC12488i) c0916o.getValue())).m19710b(c1497g).m2010f();
                        if (!m2010f.m19739e() || m2010f.f52603p == 304) {
                            return m2010f;
                        }
                        AbstractC12477K abstractC12477K = m2010f.f52606s;
                        if (abstractC12477K != null) {
                            AbstractC11539e.m18813a(abstractC12477K);
                        }
                        throw new C0899A(m2010f);
                    }
                    C0937j m19710b = ((C12470D) ((InterfaceC12488i) c0916o.getValue())).m19710b(c1497g);
                    c9584j.f40393r = 1;
                    C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(c9584j));
                    c7691l.m13310u();
                    C2393d1 c2393d1 = new C2393d1(m19710b, c7691l, i9);
                    m19710b.m2009e(c2393d1);
                    c7691l.m13312w(c2393d1);
                    obj = c7691l.m13309t();
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                m2010f = (C12476J) obj;
                if (m2010f.m19739e()) {
                }
                return m2010f;
            }
        }
        c9584j = new C9584j(this, abstractC3097c);
        Object obj2 = c9584j.f40391p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9584j.f40393r;
        if (i8 != 0) {
        }
        m2010f = (C12476J) obj2;
        if (m2010f.m19739e()) {
        }
        return m2010f;
    }

    /* renamed from: c */
    public final AbstractC3594p m15895c() {
        Object value = this.f40405d.getValue();
        AbstractC5444k.m9025e(value);
        return ((C8938h) value).f37463a;
    }

    /* renamed from: e */
    public final C1497g m15896e() {
        C12472F c12472f = new C12472F();
        c12472f.m19719i(this.f40402a);
        C10786m c10786m = this.f40403b;
        c12472f.m19716f(c10786m.f45942j);
        for (Map.Entry entry : c10786m.f45943k.f45959a.entrySet()) {
            Object key = entry.getKey();
            AbstractC5444k.m9026f(key, "null cannot be cast to non-null type java.lang.Class<kotlin.Any>");
            c12472f.m19718h((Class) key, entry.getValue());
        }
        EnumC10774a enumC10774a = c10786m.f45946n;
        boolean z8 = enumC10774a.f45852m;
        boolean z9 = c10786m.f45947o.f45852m;
        if (!z9 && z8) {
            c12472f.m19713c(C12487h.f52656o);
        } else if (!z9 || z8) {
            if (!z9 && !z8) {
                c12472f.m19713c(f40401g);
            }
        } else if (enumC10774a.f45853n) {
            c12472f.m19713c(C12487h.f52655n);
        } else {
            c12472f.m19713c(f40400f);
        }
        return c12472f.m19712b();
    }

    /* renamed from: f */
    public final C10700b m15897f(C8937g c8937g) {
        Throwable th;
        C10700b c10700b;
        try {
            AbstractC3594p m15895c = m15895c();
            C8933c c8933c = (C8933c) c8937g.f37462n;
            if (c8933c.f37440n) {
                throw new IllegalStateException("snapshot is closed");
            }
            C3569E m6625c = AbstractC3580b.m6625c(m15895c.mo6621i((C3565A) c8933c.f37439m.f37432c.get(0)));
            try {
                c10700b = new C10700b(m6625c);
                try {
                    m6625c.close();
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                try {
                    m6625c.close();
                } catch (Throwable th4) {
                    AbstractC7972S3.m13597l(th3, th4);
                }
                th = th3;
                c10700b = null;
            }
            if (th == null) {
                return c10700b;
            }
            throw th;
        } catch (IOException unused) {
            return null;
        }
    }

    /* renamed from: g */
    public final C7790m m15898g(C8937g c8937g) {
        C8933c c8933c = (C8933c) c8937g.f37462n;
        if (c8933c.f37440n) {
            throw new IllegalStateException("snapshot is closed");
        }
        C3565A c3565a = (C3565A) c8933c.f37439m.f37432c.get(1);
        AbstractC3594p m15895c = m15895c();
        String str = this.f40403b.f45941i;
        if (str == null) {
            str = this.f40402a;
        }
        return new C7790m(c3565a, m15895c, str, c8937g);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0084  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C8937g m15899h(C8937g c8937g, C1497g c1497g, C12476J c12476j, C10700b c10700b) {
        C0307x c0307x;
        Throwable th;
        C0471c m14897c;
        int i8 = 16;
        Throwable th2 = null;
        if (!this.f40403b.f45946n.f45853n || (this.f40406e && (c1497g.m3220f().f52658b || c12476j.m19738b().f52658b || AbstractC5444k.m9023c(c12476j.f52605r.m19768a("Vary"), "*")))) {
            if (c8937g != null) {
                AbstractC11539e.m18813a(c8937g);
            }
        } else if (c8937g != null) {
            C8933c c8933c = (C8933c) c8937g.f37462n;
            C8936f c8936f = c8933c.f37441o;
            synchronized (c8936f) {
                c8933c.close();
                m14897c = c8936f.m14897c(c8933c.f37439m.f37430a);
            }
            if (m14897c != null) {
                c0307x = new C0307x(i8, m14897c);
                if (c0307x != null) {
                    try {
                        try {
                            if (c12476j.f52603p != 304 || c10700b == null) {
                                C3567C m6624b = AbstractC3580b.m6624b(m15895c().mo6620h(((C0471c) c0307x.f990n).m1183e(0)));
                                try {
                                    new C10700b(c12476j).m17187a(m6624b);
                                    try {
                                        m6624b.close();
                                        th = null;
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                } catch (Throwable th4) {
                                    try {
                                        m6624b.close();
                                    } catch (Throwable th5) {
                                        AbstractC7972S3.m13597l(th4, th5);
                                    }
                                    th = th4;
                                }
                                if (th != null) {
                                    throw th;
                                }
                                C3567C m6624b2 = AbstractC3580b.m6624b(m15895c().mo6620h(((C0471c) c0307x.f990n).m1183e(1)));
                                try {
                                    AbstractC12477K abstractC12477K = c12476j.f52606s;
                                    AbstractC5444k.m9025e(abstractC12477K);
                                    abstractC12477K.mo2384l().mo6563D(m6624b2);
                                    try {
                                        m6624b2.close();
                                    } catch (Throwable th6) {
                                        th2 = th6;
                                    }
                                } catch (Throwable th7) {
                                    th2 = th7;
                                    try {
                                        m6624b2.close();
                                    } catch (Throwable th8) {
                                        AbstractC7972S3.m13597l(th2, th8);
                                    }
                                }
                                if (th2 != null) {
                                    throw th2;
                                }
                            } else {
                                C12475I m19740i = c12476j.m19740i();
                                m19740i.m19736c(AbstractC8970b.m15027l(c10700b.f45587f, c12476j.f52605r));
                                C12476J m19735a = m19740i.m19735a();
                                C3567C m6624b3 = AbstractC3580b.m6624b(m15895c().mo6620h(((C0471c) c0307x.f990n).m1183e(0)));
                                try {
                                    new C10700b(m19735a).m17187a(m6624b3);
                                    try {
                                        m6624b3.close();
                                    } catch (Throwable th9) {
                                        th2 = th9;
                                    }
                                } catch (Throwable th10) {
                                    th2 = th10;
                                    try {
                                        m6624b3.close();
                                    } catch (Throwable th11) {
                                        AbstractC7972S3.m13597l(th2, th11);
                                    }
                                }
                                if (th2 != null) {
                                    throw th2;
                                }
                            }
                            C8937g m740s = c0307x.m740s();
                            AbstractC11539e.m18813a(c12476j);
                            return m740s;
                        } catch (Exception e3) {
                            Bitmap.Config[] configArr = AbstractC11539e.f49124a;
                            try {
                                ((C0471c) c0307x.f990n).m1181c(false);
                            } catch (Exception unused) {
                            }
                            throw e3;
                        }
                    } catch (Throwable th12) {
                        AbstractC11539e.m18813a(c12476j);
                        throw th12;
                    }
                }
            }
            c0307x = null;
            if (c0307x != null) {
            }
        } else {
            C8938h c8938h = (C8938h) this.f40405d.getValue();
            if (c8938h != null) {
                String str = this.f40403b.f45941i;
                if (str == null) {
                    str = this.f40402a;
                }
                C8936f c8936f2 = c8938h.f37464b;
                C3591m c3591m = C3591m.f12992p;
                C0471c m14897c2 = c8936f2.m14897c(C2792A.m5107l(str).mo6593d("SHA-256").mo6595f());
                if (m14897c2 != null) {
                    c0307x = new C0307x(i8, m14897c2);
                    if (c0307x != null) {
                    }
                }
            }
            c0307x = null;
            if (c0307x != null) {
            }
        }
        return null;
    }
}
