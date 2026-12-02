package p193W4;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import com.anilili.data.model.DiscoverFilters;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.chromium.net.UrlRequest;
import p005A4.C0154b;
import p005A4.C0162j;
import p008B.AbstractC0203L;
import p009B0.C0283N;
import p017C.C0396I;
import p017C.InterfaceC0425y;
import p026D.C0488K;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0913l;
import p041E6.C0914m;
import p043F.C0966e;
import p050F6.AbstractC1130L;
import p050F6.C1119A;
import p050F6.C1157z;
import p100L4.C2880c2;
import p100L4.EnumC2893g;
import p117N4.EnumC3170a;
import p129P.AbstractC3487a;
import p140Q3.AbstractC3656a;
import p141Q4.C3679c;
import p150R4.C3968w0;
import p174U3.AbstractC4759u;
import p174U3.C4757s;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p188W.C5089I;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p195W6.C5455v;
import p195W6.C5456w;
import p239b5.C6384e0;
import p257d5.C6871i;
import p260e.C6922j;
import p261e0.C6928a;
import p264e5.C6961I0;
import p264e5.C6987d0;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p273f5.AbstractC7277l1;
import p273f5.AbstractC7293r;
import p273f5.C7246b0;
import p273f5.C7303u0;
import p273f5.C7306v0;
import p273f5.EnumC7314y;
import p293h7.AbstractC7635F;
import p293h7.C7636F0;
import p293h7.InterfaceC7631D;
import p300i5.AbstractC8197p6;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p322k7.C9528m0;
import p329l5.C10056z5;
import p329l5.C9863e1;
import p340m7.C10207e;
import p350o0.C10333c;
import p396t3.C11122w;
import p422w6.C11835b;
import p423w7.C11862s;

/* renamed from: W4.M0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5284M0 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f21345m;

    /* renamed from: n */
    public final /* synthetic */ Object f21346n;

    /* renamed from: o */
    public final /* synthetic */ Object f21347o;

    /* renamed from: p */
    public final /* synthetic */ Object f21348p;

    /* renamed from: q */
    public final /* synthetic */ Object f21349q;

    /* renamed from: r */
    public final /* synthetic */ Object f21350r;

    /* renamed from: s */
    public final /* synthetic */ Object f21351s;

    public /* synthetic */ C5284M0(C0283N c0283n, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4) {
        this.f21345m = 9;
        this.f21348p = c0283n;
        this.f21346n = interfaceC5122Z;
        this.f21347o = interfaceC5122Z2;
        this.f21350r = c5130d0;
        this.f21349q = interfaceC5122Z3;
        this.f21351s = interfaceC5122Z4;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        Object m7903z;
        OutputStream openOutputStream;
        int i8 = 2;
        boolean z8 = false;
        Object obj2 = null;
        r5 = null;
        Integer num = null;
        switch (this.f21345m) {
            case 0:
                Context context = (Context) this.f21348p;
                List list = (List) this.f21350r;
                C6922j c6922j = (C6922j) this.f21351s;
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f21346n;
                InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) this.f21347o;
                InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) this.f21349q;
                C6871i c6871i = (C6871i) obj;
                AbstractC5444k.m9028h(c6871i, "entry");
                if (((Set) interfaceC5122Z.getValue()).contains(c6871i.f27510a)) {
                    C5417y c5417y = C5417y.f22035a;
                    String str = c6871i.f27510a;
                    synchronized (c5417y) {
                        AbstractC5444k.m9028h(context, "context");
                        AbstractC5444k.m9028h(str, "key");
                        c5417y.m8880a(context);
                        C4757s.m7851g(context).m7853c("manga-reminder:".concat(str));
                        C5417y.m8879c(context, AbstractC1130L.m2240S((Set) C5417y.f22036b.getValue(), str));
                    }
                } else {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (AbstractC5444k.m9023c(((C5318Y) next).m8811c(), c6871i.f27510a)) {
                                obj2 = next;
                            }
                        }
                    }
                    interfaceC5122Z2.setValue((C5318Y) obj2);
                    if (Build.VERSION.SDK_INT >= 33 && !((Boolean) interfaceC5122Z3.getValue()).booleanValue()) {
                        c6922j.m12217t0("android.permission.POST_NOTIFICATIONS");
                    }
                }
                return C0900B.f3255a;
            case 1:
                Uri uri = (Uri) obj;
                Boolean bool = Boolean.TRUE;
                ((InterfaceC5122Z) this.f21346n).setValue(bool);
                if (uri != null) {
                    InterfaceC5122Z interfaceC5122Z4 = (InterfaceC5122Z) this.f21347o;
                    interfaceC5122Z4.setValue(bool);
                    AbstractC7635F.m13243x((C10207e) this.f21350r, null, null, new C6384e0((Context) this.f21348p, uri, (InterfaceC5122Z) this.f21349q, (InterfaceC5122Z) this.f21351s, interfaceC5122Z4, null), 3);
                }
                return C0900B.f3255a;
            case 2:
                DiscoverFilters discoverFilters = (DiscoverFilters) obj;
                AbstractC5444k.m9028h(discoverFilters, "cartridge");
                C6961I0 c6961i0 = (C6961I0) this.f21348p;
                C7636F0 c7636f0 = c6961i0.f27918J;
                if (c7636f0 != null) {
                    c7636f0.mo13203c(null);
                }
                String studioName = discoverFilters.getStudioName();
                if (studioName == null) {
                    studioName = "";
                }
                c6961i0.m12249D(studioName);
                C1157z c1157z = C1157z.f3959m;
                C9528m0 c9528m0 = c6961i0.f27911C;
                c9528m0.getClass();
                c9528m0.m15773k(null, c1157z);
                Boolean bool2 = Boolean.FALSE;
                C9528m0 c9528m02 = c6961i0.f27913E;
                c9528m02.getClass();
                c9528m02.m15773k(null, bool2);
                c6961i0.m12258i();
                c6961i0.f27933m = null;
                c6961i0.m12254I(discoverFilters, 0L);
                AbstractC7635F.m13243x((InterfaceC7631D) this.f21350r, null, null, new C6987d0((C0488K) this.f21349q, null), 3);
                if (((C3679c) this.f21351s).m6847i()) {
                    InterfaceC5122Z interfaceC5122Z5 = (InterfaceC5122Z) this.f21346n;
                    Boolean bool3 = Boolean.TRUE;
                    interfaceC5122Z5.setValue(bool3);
                    ((InterfaceC5122Z) this.f21347o).setValue(bool3);
                }
                return C0900B.f3255a;
            case 3:
                Context context2 = (Context) this.f21348p;
                Uri uri2 = (Uri) obj;
                C5136g0 c5136g0 = (C5136g0) this.f21350r;
                C0162j c0162j = (C0162j) c5136g0.getValue();
                c5136g0.setValue(null);
                ((C5136g0) this.f21351s).setValue(Boolean.FALSE);
                C0900B c0900b = C0900B.f3255a;
                if (uri2 != null) {
                    C5136g0 c5136g02 = (C5136g0) this.f21346n;
                    C5136g0 c5136g03 = (C5136g0) this.f21347o;
                    if (c0162j == null) {
                        AbstractC7277l1.m12594p(c5136g02, true);
                        c5136g03.setValue("The backup was interrupted. Try again.");
                    } else {
                        try {
                            openOutputStream = context2.getContentResolver().openOutputStream(uri2);
                        } catch (Throwable th) {
                            m7903z = AbstractC4759u.m7903z(th);
                        }
                        if (openOutputStream == null) {
                            AbstractC3656a.m6785J(EnumC3170a.f11369F0, new Object[0], "The document picker returned a file nothing could be written to.", null, null, 12);
                            throw null;
                        }
                        try {
                            C11862s c11862s = C0154b.f562a;
                            byte[] bytes = C0154b.f562a.m19039c(C0162j.Companion.serializer(), c0162j).getBytes(AbstractC7034a.f28352a);
                            AbstractC5444k.m9027g(bytes, "getBytes(...)");
                            openOutputStream.write(bytes);
                            openOutputStream.close();
                            m7903z = c0900b;
                            if (!(m7903z instanceof C0913l)) {
                                AbstractC7277l1.m12594p(c5136g02, false);
                                c5136g03.setValue("Backed up " + c0162j.m375b() + (((Boolean) ((C5136g0) this.f21349q).getValue()).booleanValue() ? ", without the MyAnimeList sign-in" : ""));
                            }
                            Throwable m1988a = C0914m.m1988a(m7903z);
                            if (m1988a != null) {
                                AbstractC7277l1.m12594p(c5136g02, true);
                                c5136g03.setValue(AbstractC3656a.m6793R(m1988a, EnumC3170a.f11369F0, new Object[0], C1119A.f3913m).m5556e(null));
                            }
                        } finally {
                        }
                    }
                }
                return c0900b;
            case 4:
                EnumC2893g enumC2893g = (EnumC2893g) obj;
                AbstractC5444k.m9028h(enumC2893g, "source");
                int ordinal = enumC2893g.ordinal();
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) this.f21348p;
                if (ordinal != 0) {
                    C5136g0 c5136g04 = (C5136g0) this.f21349q;
                    if (ordinal == 1) {
                        List list2 = AbstractC7277l1.f29576a;
                        if (((String) ((InterfaceC5122Z) this.f21346n).getValue()) != null) {
                            C2880c2 c2880c2 = C2880c2.f10210a;
                            C2880c2.m5163f0(enumC2893g);
                            interfaceC5040a.mo15a();
                        } else {
                            c5136g04.setValue(EnumC7314y.f30041R);
                        }
                    } else {
                        if (ordinal != 2) {
                            throw new C0907f();
                        }
                        List list3 = AbstractC7277l1.f29576a;
                        if (((String) ((InterfaceC5122Z) this.f21347o).getValue()) != null) {
                            C2880c2 c2880c22 = C2880c2.f10210a;
                            C2880c2.m5163f0(enumC2893g);
                            interfaceC5040a.mo15a();
                        } else if (((C3679c) this.f21350r).m6847i()) {
                            c5136g04.setValue(EnumC7314y.f30042S);
                        } else {
                            interfaceC5040a.mo15a();
                            ((InterfaceC5040a) this.f21351s).mo15a();
                        }
                    }
                } else {
                    C2880c2 c2880c23 = C2880c2.f10210a;
                    C2880c2.m5163f0(enumC2893g);
                    interfaceC5040a.mo15a();
                }
                return C0900B.f3255a;
            case 5:
                InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y, "$this$settingsSection");
                AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(new C7306v0((InterfaceC5122Z) this.f21346n, (C5136g0) this.f21348p, 8), true, -1459722336), 3);
                AbstractC0203L.m501b(interfaceC0425y, "Frog Anime version", AbstractC7293r.f29898k, 2);
                AbstractC0203L.m501b(interfaceC0425y, "Send diagnostics", new C6928a(new C7246b0((C5136g0) this.f21350r, (C5136g0) this.f21351s, (C5136g0) this.f21347o, i8), true, 2114662104), 2);
                List list4 = AbstractC7277l1.f29576a;
                String str2 = (String) ((C5136g0) this.f21349q).getValue();
                if (str2 != null) {
                    AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(new C3968w0(str2, 15), true, -297444736), 3);
                }
                return C0900B.f3255a;
            case 6:
                InterfaceC0425y interfaceC0425y2 = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y2, "$this$settingsSection");
                C5136g0 c5136g05 = (C5136g0) this.f21348p;
                AbstractC0203L.m501b(interfaceC0425y2, "Enabled servers", new C6928a(new C7303u0((InterfaceC5122Z) this.f21346n, (InterfaceC5122Z) this.f21347o, c5136g05, i8), true, -900741274), 2);
                AbstractC0203L.m501b(interfaceC0425y2, "Server priority", new C6928a(new C7306v0((InterfaceC5122Z) this.f21349q, c5136g05, 22), true, 1121988637), 2);
                AbstractC0203L.m501b(interfaceC0425y2, "Preferred server languages", new C6928a(new C7306v0((InterfaceC5122Z) this.f21350r, c5136g05, 23), true, -1621324130), 2);
                AbstractC0203L.m501b(interfaceC0425y2, "DNS over HTTPS", new C6928a(new C7306v0((InterfaceC5122Z) this.f21351s, c5136g05, 24), true, -69669601), 2);
                return C0900B.f3255a;
            case 7:
                String str3 = (String) obj;
                AbstractC5444k.m9028h(str3, "typed");
                String m12332D1 = AbstractC7049p.m12332D1(7, str3);
                InterfaceC5122Z interfaceC5122Z6 = (InterfaceC5122Z) this.f21346n;
                interfaceC5122Z6.setValue(m12332D1);
                String str4 = (String) interfaceC5122Z6.getValue();
                AbstractC5444k.m9028h(str4, "text");
                String m12363l1 = AbstractC7049p.m12363l1(AbstractC7049p.m12333E1(str4).toString(), "#");
                if (m12363l1.length() == 6) {
                    int i9 = 0;
                    while (true) {
                        if (i9 < m12363l1.length()) {
                            char charAt = m12363l1.charAt(i9);
                            AbstractC3487a.m6356w(16);
                            int digit = Character.digit((int) charAt, 16);
                            Integer valueOf = Integer.valueOf(digit);
                            if (digit < 0) {
                                valueOf = null;
                            }
                            if (valueOf != null) {
                                i9++;
                            }
                        } else {
                            AbstractC3487a.m6356w(16);
                            num = Integer.valueOf(Integer.parseInt(m12363l1, 16) | (-16777216));
                        }
                    }
                }
                if (num == null && AbstractC7049p.m12338J1((String) interfaceC5122Z6.getValue(), '#').length() >= 6) {
                    z8 = true;
                }
                ((InterfaceC5122Z) this.f21347o).setValue(Boolean.valueOf(z8));
                if (num != null) {
                    C11835b c11835b = new C11835b(num.intValue());
                    ((C5130d0) this.f21348p).m8390g((int) c11835b.f50116b);
                    ((C5130d0) this.f21350r).m8390g(AbstractC3487a.m6301E((int) c11835b.f50117c, 10, 120));
                    ((C5130d0) this.f21351s).m8390g(AbstractC3487a.m6301E((int) c11835b.f50118d, 25, 90));
                    ((InterfaceC5122Z) this.f21349q).setValue(Boolean.TRUE);
                }
                return C0900B.f3255a;
            case 8:
                Boolean bool4 = (Boolean) obj;
                boolean booleanValue = bool4.booleanValue();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                C5132e0 c5132e0 = (C5132e0) this.f21350r;
                long m8391f = elapsedRealtime - c5132e0.m8391f();
                if (m8391f >= 200) {
                    C5130d0 c5130d0 = (C5130d0) this.f21351s;
                    int m8389f = c5130d0.m8389f();
                    c5130d0.m8390g((m8389f <= 0 || m8391f > 1200) ? 1 : m8389f + 1);
                    c5132e0.m8392g(elapsedRealtime);
                    ((C5136g0) this.f21346n).setValue(bool4);
                    long m13791n = AbstractC8197p6.m13791n(c5130d0.m8389f(), ((C5132e0) this.f21347o).m8391f());
                    if (!booleanValue) {
                        m13791n = -m13791n;
                    }
                    ((InterfaceC5042c) this.f21348p).mo350c(Long.valueOf(m13791n));
                    AbstractC5147m.m8423B((C5130d0) this.f21349q, 1);
                }
                return C0900B.f3255a;
            case 9:
                C10333c c10333c = (C10333c) obj;
                float f8 = AbstractC8197p6.f35031a;
                ((InterfaceC5040a) ((InterfaceC5122Z) this.f21346n).getValue()).mo15a();
                ((InterfaceC5122Z) this.f21347o).setValue(null);
                AbstractC8197p6.m13781d((C5130d0) this.f21350r, 0);
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) ((InterfaceC5122Z) this.f21349q).getValue();
                if (interfaceC5042c != null) {
                    interfaceC5042c.mo350c(Long.valueOf(AbstractC8197p6.m13789l(C10333c.m16533f(c10333c.f44133a), (int) (((C0283N) this.f21348p).f927I >> 32), ((Number) ((InterfaceC5122Z) this.f21351s).getValue()).longValue())));
                }
                return C0900B.f3255a;
            case 10:
                Uri uri3 = (Uri) obj;
                if (uri3 != null) {
                    AbstractC7635F.m13243x((C10207e) this.f21350r, null, null, new C9863e1((Context) this.f21348p, uri3, (C9132P2) this.f21351s, (C9181U7) this.f21347o, (InterfaceC5040a) this.f21349q, (InterfaceC5122Z) this.f21346n, null), 3);
                }
                return C0900B.f3255a;
            case 11:
                long longValue = ((Long) obj).longValue();
                InterfaceC5122Z interfaceC5122Z7 = (InterfaceC5122Z) this.f21346n;
                C11122w c11122w = (C11122w) interfaceC5122Z7.getValue();
                if (c11122w != null) {
                    String str5 = (String) this.f21348p;
                    if (AbstractC6577C.m11717e(str5, c11122w)) {
                        c11122w.mo5720l(longValue);
                    } else {
                        C5130d0 c5130d02 = (C5130d0) this.f21351s;
                        AbstractC6577C.m11718f((List) this.f21350r, (List) this.f21349q, interfaceC5122Z7, (InterfaceC5122Z) this.f21347o, str5, c5130d02, c5130d02.m8389f(), (r21 & 128) != 0 ? 0L : longValue, false);
                    }
                }
                return C0900B.f3255a;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                AbstractC5444k.m9028h((C5089I) obj, "$this$DisposableEffect");
                return new C10056z5((List) this.f21350r, (InterfaceC5122Z) this.f21346n, (C0396I) this.f21348p, (C0396I) this.f21351s, (C0966e) this.f21349q, (InterfaceC5122Z) this.f21347o);
            default:
                long longValue2 = ((Long) obj).longValue();
                C5456w c5456w = (C5456w) this.f21348p;
                long j8 = c5456w.f22112m;
                C5456w c5456w2 = (C5456w) this.f21350r;
                C5456w c5456w3 = (C5456w) this.f21351s;
                C5455v c5455v = (C5455v) this.f21346n;
                if (j8 != 0) {
                    long j9 = longValue2 - j8;
                    c5456w2.f22112m += j9;
                    if (j9 > c5456w3.f22112m) {
                        c5456w3.f22112m = j9;
                    }
                    c5455v.f22111m++;
                }
                c5456w.f22112m = longValue2;
                int i10 = c5455v.f22111m;
                if (i10 >= 60) {
                    ((C5130d0) this.f21347o).m8390g((int) ((i10 * 1.0E9d) / c5456w2.f22112m));
                    ((C5130d0) this.f21349q).m8390g((int) (c5456w3.f22112m / 1000000));
                    c5455v.f22111m = 0;
                    c5456w2.f22112m = 0L;
                    c5456w3.f22112m = 0L;
                }
                return C0900B.f3255a;
        }
    }

    public /* synthetic */ C5284M0(InterfaceC5040a interfaceC5040a, C3679c c3679c, InterfaceC5040a interfaceC5040a2, InterfaceC5122Z interfaceC5122Z, C5136g0 c5136g0, InterfaceC5122Z interfaceC5122Z2) {
        this.f21345m = 4;
        this.f21348p = interfaceC5040a;
        this.f21350r = c3679c;
        this.f21351s = interfaceC5040a2;
        this.f21346n = interfaceC5122Z;
        this.f21349q = c5136g0;
        this.f21347o = interfaceC5122Z2;
    }

    public /* synthetic */ C5284M0(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C5130d0 c5130d0, C5130d0 c5130d02, C5130d0 c5130d03, InterfaceC5122Z interfaceC5122Z3) {
        this.f21345m = 7;
        this.f21346n = interfaceC5122Z;
        this.f21347o = interfaceC5122Z2;
        this.f21348p = c5130d0;
        this.f21350r = c5130d02;
        this.f21351s = c5130d03;
        this.f21349q = interfaceC5122Z3;
    }

    public /* synthetic */ C5284M0(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C5136g0 c5136g0, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5) {
        this.f21345m = 6;
        this.f21346n = interfaceC5122Z;
        this.f21347o = interfaceC5122Z2;
        this.f21348p = c5136g0;
        this.f21349q = interfaceC5122Z3;
        this.f21350r = interfaceC5122Z4;
        this.f21351s = interfaceC5122Z5;
    }

    public /* synthetic */ C5284M0(InterfaceC5122Z interfaceC5122Z, C5136g0 c5136g0, C5136g0 c5136g02, C5136g0 c5136g03, C5136g0 c5136g04, C5136g0 c5136g05) {
        this.f21345m = 5;
        this.f21346n = interfaceC5122Z;
        this.f21348p = c5136g0;
        this.f21350r = c5136g02;
        this.f21351s = c5136g03;
        this.f21347o = c5136g04;
        this.f21349q = c5136g05;
    }

    public /* synthetic */ C5284M0(InterfaceC5122Z interfaceC5122Z, String str, C5130d0 c5130d0, List list, List list2, InterfaceC5122Z interfaceC5122Z2) {
        this.f21345m = 11;
        this.f21346n = interfaceC5122Z;
        this.f21348p = str;
        this.f21351s = c5130d0;
        this.f21350r = list;
        this.f21349q = list2;
        this.f21347o = interfaceC5122Z2;
    }

    public /* synthetic */ C5284M0(C5136g0 c5136g0, C5136g0 c5136g02, C5136g0 c5136g03, C5136g0 c5136g04, Context context, C5136g0 c5136g05) {
        this.f21345m = 3;
        this.f21350r = c5136g0;
        this.f21351s = c5136g02;
        this.f21346n = c5136g03;
        this.f21347o = c5136g04;
        this.f21348p = context;
        this.f21349q = c5136g05;
    }

    public /* synthetic */ C5284M0(C6961I0 c6961i0, InterfaceC7631D interfaceC7631D, C3679c c3679c, C0488K c0488k, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2) {
        this.f21345m = 2;
        this.f21348p = c6961i0;
        this.f21350r = interfaceC7631D;
        this.f21351s = c3679c;
        this.f21349q = c0488k;
        this.f21346n = interfaceC5122Z;
        this.f21347o = interfaceC5122Z2;
    }

    public /* synthetic */ C5284M0(Object obj, Object obj2, Object obj3, Object obj4, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, int i8) {
        this.f21345m = i8;
        this.f21348p = obj;
        this.f21350r = obj2;
        this.f21351s = obj3;
        this.f21346n = obj4;
        this.f21347o = interfaceC5122Z;
        this.f21349q = interfaceC5122Z2;
    }

    public /* synthetic */ C5284M0(List list, InterfaceC5122Z interfaceC5122Z, C0396I c0396i, C0396I c0396i2, C0966e c0966e, InterfaceC5122Z interfaceC5122Z2) {
        this.f21345m = 12;
        this.f21350r = list;
        this.f21346n = interfaceC5122Z;
        this.f21348p = c0396i;
        this.f21351s = c0396i2;
        this.f21349q = c0966e;
        this.f21347o = interfaceC5122Z2;
    }

    public /* synthetic */ C5284M0(C10207e c10207e, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, Context context, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4) {
        this.f21345m = 1;
        this.f21350r = c10207e;
        this.f21346n = interfaceC5122Z;
        this.f21347o = interfaceC5122Z2;
        this.f21348p = context;
        this.f21349q = interfaceC5122Z3;
        this.f21351s = interfaceC5122Z4;
    }

    public /* synthetic */ C5284M0(C10207e c10207e, Context context, C9132P2 c9132p2, C9181U7 c9181u7, InterfaceC5040a interfaceC5040a, InterfaceC5122Z interfaceC5122Z) {
        this.f21345m = 10;
        this.f21350r = c10207e;
        this.f21348p = context;
        this.f21351s = c9132p2;
        this.f21347o = c9181u7;
        this.f21349q = interfaceC5040a;
        this.f21346n = interfaceC5122Z;
    }
}
