package p159S4;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.PowerManager;
import android.os.SystemClock;
import android.widget.Toast;
import androidx.work.impl.foreground.SystemForegroundService;
import com.anilili.data.model.EpisodeItem;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import org.chromium.net.UrlRequest;
import p017C.C0404d;
import p039E4.AbstractC0802E;
import p039E4.C0799B;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p044F0.InterfaceC1041r;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.C1120B;
import p058G5.AbstractC1302e;
import p066H4.C1447I;
import p066H4.C1453f;
import p100L4.EnumC2893g;
import p117N4.EnumC3170a;
import p125O4.C3356a2;
import p129P.AbstractC3487a;
import p140Q3.AbstractC3656a;
import p141Q4.C3679c;
import p166T3.C4511l;
import p166T3.C4521v;
import p167T4.AbstractC4582z;
import p174U3.AbstractC4759u;
import p174U3.C4737J;
import p174U3.C4743e;
import p175U4.AbstractC4775K;
import p184V4.C4977g;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5147m;
import p188W.C5128c0;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p193W4.C5379n2;
import p193W4.C5411w;
import p193W4.EnumC5375m2;
import p195W6.AbstractC5444k;
import p238b4.C6346a;
import p247c4.AbstractC6513v;
import p247c4.C6503l;
import p247c4.C6510s;
import p256d4.AbstractC6846m;
import p256d4.C6850q;
import p260e.C6922j;
import p264e5.AbstractC7027x0;
import p264e5.C6982b;
import p264e5.C6996i;
import p264e5.C6998j;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p273f5.AbstractC7277l1;
import p273f5.C7307v1;
import p273f5.EnumC7314y;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7692l0;
import p300i5.AbstractC8276x5;
import p300i5.C8047a6;
import p307j1.AbstractC8901m;
import p320k5.C9051G2;
import p320k5.C9060H2;
import p320k5.C9099L5;
import p320k5.C9117N5;
import p320k5.C9137P7;
import p320k5.C9167T2;
import p320k5.C9181U7;
import p320k5.C9193W1;
import p320k5.C9203X2;
import p320k5.C9261d3;
import p320k5.C9370o4;
import p320k5.C9379p4;
import p320k5.C9402s0;
import p320k5.C9462y6;
import p320k5.EnumC9062H4;
import p329l5.AbstractC9761T2;
import p329l5.C10044y2;
import p329l5.C9613C6;
import p329l5.C9676J6;
import p329l5.C9717O2;
import p329l5.C9768U0;
import p329l5.C9990s2;
import p340m7.C10207e;
import p395t2.AbstractC10980c;
import p396t3.C11122w;
import p407v.C11363c;
import p415w.C11633D0;
import p425x0.C11885b;
import p425x0.InterfaceC11884a;
import p442z0.AbstractC12295c;

/* renamed from: S4.D1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4066D1 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f14900m;

    /* renamed from: n */
    public final /* synthetic */ Object f14901n;

    /* renamed from: o */
    public final /* synthetic */ Object f14902o;

    /* renamed from: p */
    public final /* synthetic */ Object f14903p;

    /* renamed from: q */
    public final /* synthetic */ Object f14904q;

    public /* synthetic */ C4066D1(C0404d c0404d, C5136g0 c5136g0, C5136g0 c5136g02, C6922j c6922j, C5136g0 c5136g03) {
        this.f14900m = 11;
        this.f14901n = c5136g0;
        this.f14902o = c5136g02;
        this.f14903p = c6922j;
        this.f14904q = c5136g03;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        Object m7903z;
        Object m7903z2;
        Object m7903z3;
        String host;
        Object m7903z4;
        String host2;
        int i8 = 2;
        int i9 = 0;
        int i10 = 3;
        String str = null;
        switch (this.f14900m) {
            case 0:
                C0799B c0799b = (C0799B) this.f14901n;
                InterfaceC5046g interfaceC5046g = (InterfaceC5046g) this.f14902o;
                C4148g c4148g = (C4148g) this.f14903p;
                if (c0799b != null) {
                    interfaceC5046g.mo358l(Integer.valueOf(c4148g.f15387h), c0799b.f2866f, c0799b.f2867g, AbstractC0802E.m1836b(c0799b.f2864d));
                } else {
                    List list = (List) this.f14904q;
                    if (!list.isEmpty()) {
                        interfaceC5046g.mo358l(Integer.valueOf(c4148g.f15387h), "auto", c4148g.f15382c.getApi(), ((EpisodeItem) AbstractC1147p.m2299K0(list)).getDisplayNumber());
                    }
                }
                return C0900B.f3255a;
            case 1:
                float f8 = AbstractC4582z.f17788a;
                InterfaceC1041r interfaceC1041r = (InterfaceC1041r) ((InterfaceC5122Z) this.f14902o).getValue();
                InterfaceC1041r interfaceC1041r2 = (InterfaceC1041r) ((InterfaceC5122Z) this.f14903p).getValue();
                int m8389f = ((C5130d0) this.f14904q).m8389f();
                if (interfaceC1041r == null || interfaceC1041r2 == null || m8389f <= 0 || !interfaceC1041r.mo2095u() || !interfaceC1041r2.mo2095u()) {
                    return null;
                }
                C11633D0 c11633d0 = (C11633D0) this.f14901n;
                if (c11633d0.f49304d.m8389f() == Integer.MAX_VALUE) {
                    return null;
                }
                return Integer.valueOf(AbstractC3487a.m6301E((c11633d0.f49301a.m8389f() + ((int) interfaceC1041r.mo2082A(interfaceC1041r2, false).f44138d)) - m8389f, 0, c11633d0.f49304d.m8389f()));
            case 2:
                ArrayList arrayList = (ArrayList) this.f14901n;
                int size = arrayList.size();
                while (i9 < size) {
                    Object obj = arrayList.get(i9);
                    i9++;
                    AbstractC4775K.m7915l((C3356a2) obj, (Context) this.f14902o);
                }
                ((InterfaceC5122Z) this.f14903p).setValue(C1120B.f3914m);
                ((InterfaceC5122Z) this.f14904q).setValue(Boolean.FALSE);
                return C0900B.f3255a;
            case 3:
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f14902o;
                C4977g c4977g = (C4977g) interfaceC5122Z.getValue();
                if (c4977g != null) {
                    ((InterfaceC5042c) this.f14901n).mo350c(c4977g);
                }
                ((InterfaceC5122Z) this.f14903p).setValue(null);
                AbstractC1302e.m2728h((C5128c0) this.f14904q, 0.0f);
                interfaceC5122Z.setValue(null);
                return C0900B.f3255a;
            case 4:
                InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) this.f14902o;
                if (((C5411w) interfaceC5122Z2.getValue()) != null) {
                    interfaceC5122Z2.setValue(null);
                } else {
                    InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) this.f14903p;
                    if (((C5379n2) interfaceC5122Z3.getValue()) != null) {
                        interfaceC5122Z3.setValue(null);
                    } else {
                        InterfaceC5122Z interfaceC5122Z4 = (InterfaceC5122Z) this.f14904q;
                        EnumC5375m2 enumC5375m2 = (EnumC5375m2) interfaceC5122Z4.getValue();
                        EnumC5375m2 enumC5375m22 = EnumC5375m2.f21811m;
                        if (enumC5375m2 != enumC5375m22) {
                            interfaceC5122Z4.setValue(enumC5375m22);
                        } else {
                            ((InterfaceC5040a) this.f14901n).mo15a();
                        }
                    }
                }
                return C0900B.f3255a;
            case 5:
                InterfaceC5122Z interfaceC5122Z5 = (InterfaceC5122Z) this.f14902o;
                List m2296H0 = AbstractC1147p.m2296H0((List) interfaceC5122Z5.getValue(), 1);
                boolean isEmpty = m2296H0.isEmpty();
                int i11 = ((C5379n2) this.f14901n).f21844a;
                if (isEmpty) {
                    List list2 = (List) ((InterfaceC5122Z) this.f14903p).getValue();
                    AbstractC5444k.m9028h(list2, "<this>");
                    m2296H0 = AbstractC1147p.m2335u1(list2);
                    Collections.shuffle(m2296H0);
                    if (((ArrayList) m2296H0).size() > 1 && ((C5379n2) AbstractC1147p.m2299K0(m2296H0)).f21844a == i11) {
                        m2296H0 = AbstractC1147p.m2318d1(AbstractC1147p.m2296H0(m2296H0, 1), AbstractC1147p.m2299K0(m2296H0));
                    }
                }
                interfaceC5122Z5.setValue(m2296H0);
                if (((List) interfaceC5122Z5.getValue()).size() == 1 && ((C5379n2) AbstractC1147p.m2299K0((List) interfaceC5122Z5.getValue())).f21844a == i11) {
                    ((InterfaceC5122Z) this.f14904q).setValue(Boolean.FALSE);
                }
                return C0900B.f3255a;
            case 6:
                InterfaceC5122Z interfaceC5122Z6 = (InterfaceC5122Z) this.f14903p;
                if (!AbstractC7049p.m12354c1((String) interfaceC5122Z6.getValue())) {
                    C1447I c1447i = C1447I.f5064a;
                    C1447I.m3149l(C1453f.m3151a((C1453f) this.f14901n, AbstractC7049p.m12333E1((String) interfaceC5122Z6.getValue()).toString(), (String) ((InterfaceC5122Z) this.f14904q).getValue(), null, 121));
                    ((InterfaceC5040a) this.f14902o).mo15a();
                }
                return C0900B.f3255a;
            case 7:
                C6850q c6850q = (C6850q) this.f14901n;
                UUID uuid = (UUID) this.f14902o;
                C4511l c4511l = (C4511l) this.f14903p;
                Context context = (Context) this.f14904q;
                c6850q.getClass();
                String uuid2 = uuid.toString();
                C6510s m11448j = c6850q.f27401c.m11448j(uuid2);
                if (m11448j == null || m11448j.f26275b.m7548a()) {
                    throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                }
                C4743e c4743e = c6850q.f27400b;
                synchronized (c4743e.f18780k) {
                    try {
                        C4521v.m7575e().m7581f(C4743e.f18769l, "Moving WorkSpec (" + uuid2 + ") to the foreground");
                        C4737J c4737j = (C4737J) c4743e.f18776g.remove(uuid2);
                        if (c4737j != null) {
                            if (c4743e.f18770a == null) {
                                PowerManager.WakeLock m12166a = AbstractC6846m.m12166a(c4743e.f18771b, "ProcessorForegroundLck");
                                c4743e.f18770a = m12166a;
                                m12166a.acquire();
                            }
                            c4743e.f18775f.put(uuid2, c4737j);
                            Intent m10944b = C6346a.m10944b(c4743e.f18771b, AbstractC3487a.m6309N(c4737j.f18740a), c4511l);
                            Context context2 = c4743e.f18771b;
                            if (Build.VERSION.SDK_INT >= 26) {
                                AbstractC8901m.m14833q(context2, m10944b);
                            } else {
                                context2.startService(m10944b);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                C6503l m6309N = AbstractC3487a.m6309N(m11448j);
                String str2 = C6346a.f25641v;
                Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
                intent.setAction("ACTION_NOTIFY");
                intent.putExtra("KEY_NOTIFICATION_ID", c4511l.f17457a);
                intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", c4511l.f17458b);
                intent.putExtra("KEY_NOTIFICATION", c4511l.f17459c);
                intent.putExtra("KEY_WORKSPEC_ID", m6309N.f26241a);
                intent.putExtra("KEY_GENERATION", m6309N.f26242b);
                context.startService(intent);
                return null;
            case 8:
                InterfaceC5122Z interfaceC5122Z7 = (InterfaceC5122Z) this.f14903p;
                List list3 = (List) interfaceC5122Z7.getValue();
                C6996i c6996i = (C6996i) this.f14902o;
                C6998j c6998j = (C6998j) this.f14901n;
                c6998j.getClass();
                AbstractC5444k.m9028h(list3, "current");
                String str3 = c6996i.f28178a;
                AbstractC5444k.m9028h(str3, "id");
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list3) {
                    if (!AbstractC5444k.m9023c(((C6996i) obj2).f28178a, str3)) {
                        arrayList2.add(obj2);
                    }
                }
                c6998j.m12284a(arrayList2);
                interfaceC5122Z7.setValue(arrayList2);
                ((InterfaceC5122Z) this.f14904q).setValue(null);
                return C0900B.f3255a;
            case 9:
                InterfaceC5122Z interfaceC5122Z8 = (InterfaceC5122Z) this.f14904q;
                float f9 = AbstractC7027x0.f28337a;
                interfaceC5122Z8.setValue(Boolean.FALSE);
                String str4 = ((C6982b) this.f14901n).f28045a;
                if (!str4.equals((String) this.f14902o)) {
                    ((InterfaceC5042c) this.f14903p).mo350c(str4);
                }
                return C0900B.f3255a;
            case 10:
                List list4 = AbstractC7277l1.f29576a;
                EnumC2893g enumC2893g = (EnumC2893g) ((InterfaceC5122Z) this.f14903p).getValue();
                EnumC2893g enumC2893g2 = EnumC2893g.f10410r;
                C5136g0 c5136g0 = (C5136g0) this.f14904q;
                if (enumC2893g == enumC2893g2) {
                    c5136g0.setValue(EnumC7314y.f30041R);
                } else if (((C3679c) this.f14901n).m6847i()) {
                    c5136g0.setValue(EnumC7314y.f30042S);
                } else {
                    ((InterfaceC5040a) this.f14902o).mo15a();
                }
                return C0900B.f3255a;
            case 11:
                C6922j c6922j = (C6922j) this.f14903p;
                List list5 = AbstractC7277l1.f29576a;
                boolean booleanValue = ((Boolean) ((C5136g0) this.f14901n).getValue()).booleanValue();
                C0900B c0900b = C0900B.f3255a;
                if (booleanValue) {
                    InterfaceC7692l0 interfaceC7692l0 = (InterfaceC7692l0) ((C5136g0) this.f14902o).getValue();
                    if (interfaceC7692l0 != null) {
                        interfaceC7692l0.mo13203c(null);
                    }
                } else {
                    try {
                        c6922j.m12217t0(new String[]{"text/xml", "application/xml", "application/gzip", "application/octet-stream", "*/*"});
                        m7903z = c0900b;
                    } catch (Throwable th2) {
                        m7903z = AbstractC4759u.m7903z(th2);
                    }
                    Throwable m1988a = C0914m.m1988a(m7903z);
                    if (m1988a != null) {
                        ((C5136g0) this.f14904q).setValue(AbstractC3656a.m6791P(EnumC3170a.f11379K0, new Object[0], null, m1988a, null, 10).m5556e(null));
                    }
                }
                return c0900b;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                ((InterfaceC5122Z) this.f14902o).setValue(Boolean.FALSE);
                AbstractC7635F.m13243x((C10207e) this.f14901n, null, null, new C7307v1((Context) this.f14903p, (InterfaceC5122Z) this.f14904q, null), 3);
                return C0900B.f3255a;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return AbstractC6513v.m11401F(((C5132e0) this.f14903p).m8391f(), ((C5132e0) this.f14904q).m8391f(), (Long) this.f14901n, (Long) this.f14902o);
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                AbstractC8276x5.m13804L((Context) this.f14901n, (C11122w) this.f14902o, (C8047a6) this.f14903p);
                AbstractC8276x5.m13832g0((String) this.f14904q, true);
                return C0900B.f3255a;
            case AbstractC12295c.f51960e /* 15 */:
                C6922j c6922j2 = (C6922j) this.f14902o;
                C0900B c0900b2 = C0900B.f3255a;
                C5136g0 c5136g02 = (C5136g0) this.f14901n;
                List list6 = AbstractC8276x5.f35673a;
                c5136g02.setValue(Boolean.FALSE);
                try {
                    c6922j2.m12217t0(new String[]{"text/*", "application/x-subrip", "application/ttml+xml", "application/octet-stream"});
                    m7903z2 = c0900b2;
                } catch (Throwable th3) {
                    m7903z2 = AbstractC4759u.m7903z(th3);
                }
                Throwable m1988a2 = C0914m.m1988a(m7903z2);
                if (m1988a2 != null) {
                    Toast.makeText((Context) this.f14903p, AbstractC3656a.m6791P(EnumC3170a.f11404X, new Object[0], null, m1988a2, null, 10).m5556e(null), 1).show();
                    ((InterfaceC5040a) this.f14904q).mo15a();
                }
                return c0900b2;
            case 16:
                if (((List) this.f14904q).isEmpty()) {
                    AbstractC10980c.m17936r((C5130d0) this.f14902o, 1);
                } else {
                    AbstractC7635F.m13243x((C10207e) this.f14901n, null, null, new C9768U0((C9193W1) this.f14903p, null), 3);
                }
                return C0900B.f3255a;
            case 17:
                ((InterfaceC5122Z) this.f14901n).setValue(Boolean.FALSE);
                C5130d0 c5130d0 = (C5130d0) this.f14902o;
                if (c5130d0.m8389f() >= AbstractC1148q.m2344g0((List) this.f14904q)) {
                    ((InterfaceC5122Z) this.f14903p).setValue(Boolean.TRUE);
                    return C0900B.f3255a;
                }
                int m8389f2 = c5130d0.m8389f();
                c5130d0.m8390g(1 + m8389f2);
                return Integer.valueOf(m8389f2);
            case 18:
                AbstractC7635F.m13243x((InterfaceC7631D) this.f14901n, null, null, new C9717O2((C11363c) this.f14902o, 900.0f, (C9181U7) this.f14903p, (InterfaceC5122Z) this.f14904q, null), 3);
                return C0900B.f3255a;
            case 19:
                C9379p4 c9379p4 = C9379p4.f39575a;
                List list7 = AbstractC9761T2.f41287a;
                InterfaceC5122Z interfaceC5122Z9 = (InterfaceC5122Z) this.f14902o;
                String str5 = (String) interfaceC5122Z9.getValue();
                InterfaceC5122Z interfaceC5122Z10 = (InterfaceC5122Z) this.f14903p;
                String str6 = (String) interfaceC5122Z10.getValue();
                AbstractC5444k.m9028h(str5, "name");
                AbstractC5444k.m9028h(str6, "rawUrl");
                String obj3 = AbstractC7049p.m12333E1(str6).toString();
                try {
                    m7903z3 = new URI(obj3);
                } catch (Throwable th4) {
                    m7903z3 = AbstractC4759u.m7903z(th4);
                }
                if (m7903z3 instanceof C0913l) {
                    m7903z3 = null;
                }
                URI uri = (URI) m7903z3;
                if (uri == null) {
                    str = "Enter a valid HTTPS playlist URL.";
                } else if (!AbstractC5444k.m9023c(uri.getScheme(), "https") || (host = uri.getHost()) == null || AbstractC7049p.m12354c1(host)) {
                    str = "Playlists must use HTTPS.";
                } else {
                    List list8 = C9379p4.f39580f;
                    if (!(list8 instanceof Collection) || !list8.isEmpty()) {
                        Iterator it = list8.iterator();
                        while (it.hasNext()) {
                            if (AbstractC7056w.m12384B0(((C9370o4) it.next()).f39537c, obj3, true)) {
                                str = "That playlist is already installed.";
                            }
                        }
                    }
                    String obj4 = AbstractC7049p.m12333E1(str5).toString();
                    if (AbstractC7049p.m12354c1(obj4)) {
                        String host3 = uri.getHost();
                        AbstractC5444k.m9027g(host3, "getHost(...)");
                        obj4 = AbstractC7049p.m12363l1(host3, "www.");
                    }
                    String str7 = obj4;
                    String lowerCase = obj3.toLowerCase(Locale.ROOT);
                    AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                    String m6337i0 = AbstractC3487a.m6337i0(lowerCase.hashCode(), 16);
                    String m8427F = AbstractC5147m.m8427F("custom-", m6337i0);
                    while (true) {
                        ArrayList m2317c1 = AbstractC1147p.m2317c1(C9379p4.f39576b, C9379p4.f39580f);
                        if (!m2317c1.isEmpty()) {
                            int size2 = m2317c1.size();
                            int i12 = 0;
                            while (i12 < size2) {
                                Object obj5 = m2317c1.get(i12);
                                i12++;
                                if (AbstractC5444k.m9023c(((C9370o4) obj5).f39535a, m8427F)) {
                                    break;
                                }
                            }
                        }
                        m8427F = "custom-" + m6337i0 + "-" + i8;
                        i8++;
                    }
                    C9379p4.f39580f = AbstractC1147p.m2318d1(C9379p4.f39580f, new C9370o4(m8427F, 16, str7, obj3, "Custom"));
                    C9379p4.f39581g = AbstractC1130L.m2240S(C9379p4.f39581g, m8427F);
                    C9379p4.m15603g();
                }
                ((InterfaceC5122Z) this.f14904q).setValue(str == null ? "Source installed and added to Live TV." : str);
                if (str == null) {
                    interfaceC5122Z9.setValue("");
                    interfaceC5122Z10.setValue("");
                    ((C9181U7) this.f14901n).f38640b.m15353w(false);
                }
                return C0900B.f3255a;
            case 20:
                List list9 = AbstractC9761T2.f41287a;
                InterfaceC5122Z interfaceC5122Z11 = (InterfaceC5122Z) this.f14902o;
                if (!((Boolean) interfaceC5122Z11.getValue()).booleanValue()) {
                    AbstractC7635F.m13243x((C10207e) this.f14901n, null, null, new C10044y2(interfaceC5122Z11, (InterfaceC5122Z) this.f14903p, (InterfaceC5122Z) this.f14904q, null), 3);
                }
                return C0900B.f3255a;
            case 21:
                C9117N5 c9117n5 = C9117N5.f38291a;
                List list10 = AbstractC9761T2.f41287a;
                InterfaceC5122Z interfaceC5122Z12 = (InterfaceC5122Z) this.f14902o;
                String str8 = (String) interfaceC5122Z12.getValue();
                InterfaceC5122Z interfaceC5122Z13 = (InterfaceC5122Z) this.f14903p;
                String str9 = (String) interfaceC5122Z13.getValue();
                AbstractC5444k.m9028h(str8, "name");
                AbstractC5444k.m9028h(str9, "rawTemplate");
                EnumC9062H4 enumC9062H4 = (EnumC9062H4) this.f14901n;
                EnumC9062H4 enumC9062H42 = EnumC9062H4.f37939t;
                if (enumC9062H4 == enumC9062H42 || enumC9062H4 == EnumC9062H4.f37940u) {
                    String obj6 = AbstractC7049p.m12333E1(str9).toString();
                    if (AbstractC7049p.m12340O0(obj6, "{tmdb}", false) || AbstractC7049p.m12340O0(obj6, "{imdb}", false)) {
                        try {
                            m7903z4 = new URI(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(obj6, "{tmdb}", "1", false), "{imdb}", "tt0000001", false), "{season}", "1", false), "{episode}", "1", false), "{type}", enumC9062H4 == enumC9062H42 ? "movie" : "tv", false));
                        } catch (Throwable th5) {
                            m7903z4 = AbstractC4759u.m7903z(th5);
                        }
                        if (m7903z4 instanceof C0913l) {
                            m7903z4 = null;
                        }
                        URI uri2 = (URI) m7903z4;
                        if (uri2 == null) {
                            str = "Enter a valid HTTPS URL template.";
                        } else if (!AbstractC1130L.m2244W("https", "rtsp").contains(uri2.getScheme()) || (host2 = uri2.getHost()) == null || AbstractC7049p.m12354c1(host2)) {
                            str = "Use HTTPS for media or API links, or RTSP for a direct stream.";
                        } else {
                            List<C9099L5> list11 = C9117N5.f38296f;
                            if (!(list11 instanceof Collection) || !list11.isEmpty()) {
                                for (C9099L5 c9099l5 : list11) {
                                    if (c9099l5.f38187e == enumC9062H4 && c9099l5.f38186d.equalsIgnoreCase(obj6)) {
                                        str = "That source is already installed.";
                                    }
                                }
                            }
                            String obj7 = AbstractC7049p.m12333E1(str8).toString();
                            if (AbstractC7049p.m12354c1(obj7)) {
                                String host4 = uri2.getHost();
                                AbstractC5444k.m9027g(host4, "getHost(...)");
                                obj7 = AbstractC7049p.m12363l1(host4, "www.");
                            }
                            String str10 = obj7;
                            String lowerCase2 = (enumC9062H4 + "|" + obj6).toLowerCase(Locale.ROOT);
                            AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
                            String m6337i02 = AbstractC3487a.m6337i0(lowerCase2.hashCode(), 16);
                            String m8427F2 = AbstractC5147m.m8427F("custom-", m6337i02);
                            while (C9117N5.m15258b(m8427F2) != null) {
                                m8427F2 = "custom-" + m6337i02 + "-" + i8;
                                i8++;
                            }
                            C9117N5.f38296f = AbstractC1147p.m2318d1(C9117N5.f38296f, new C9099L5(m8427F2, str10, "template", obj6, enumC9062H4, null, false, false, 448));
                            C9117N5.f38299i = AbstractC1130L.m2240S(C9117N5.f38299i, m8427F2);
                            C9117N5.m15263h();
                        }
                    } else {
                        str = "Include {tmdb} or {imdb} for the title ID.";
                    }
                } else {
                    str = "Movie/TV templates only work in Movies or TV.";
                }
                ((InterfaceC5122Z) this.f14904q).setValue(str == null ? "Source installed and added to native playback." : str);
                if (str == null) {
                    interfaceC5122Z12.setValue("");
                    interfaceC5122Z13.setValue("");
                }
                return C0900B.f3255a;
            case 22:
                C9402s0 c9402s0 = (C9402s0) this.f14901n;
                EnumC9062H4 enumC9062H43 = (EnumC9062H4) this.f14902o;
                if (!c9402s0.m15633c().f37887c) {
                    List list12 = c9402s0.m15633c().f37885a;
                    C9060H2 c9060h2 = c9402s0.f39688g;
                    c9060h2.getClass();
                    AbstractC5444k.m9028h(list12, "order");
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it2 = list12.iterator();
                    while (true) {
                        boolean hasNext = it2.hasNext();
                        List list13 = C9060H2.f37922b;
                        if (hasNext) {
                            Object next = it2.next();
                            if (list13.contains((EnumC9062H4) next)) {
                                arrayList3.add(next);
                            }
                        } else if (arrayList3.equals(list13)) {
                            ArrayList arrayList4 = C9060H2.f37923c;
                            int i13 = enumC9062H43 == ((EnumC9062H4) arrayList4.get(c9060h2.f37924a)) ? c9060h2.f37924a + 1 : enumC9062H43 == AbstractC1147p.m2299K0(arrayList4) ? 1 : 0;
                            c9060h2.f37924a = i13;
                            if (i13 == arrayList4.size()) {
                                c9060h2.f37924a = 0;
                                C9051G2 m15633c = c9402s0.m15633c();
                                if (!m15633c.f37887c) {
                                    List list14 = m15633c.f37885a;
                                    EnumC9062H4 enumC9062H44 = EnumC9062H4.f37942w;
                                    m15633c = new C9051G2(AbstractC1147p.m2318d1(list14, enumC9062H44), AbstractC1130L.m2240S(m15633c.f37886b, enumC9062H44), true);
                                }
                                c9402s0.f39687f.setValue(m15633c);
                                c9402s0.m15641k();
                                ((C11885b) ((InterfaceC11884a) this.f14903p)).m19065a(0);
                                Toast.makeText((Context) this.f14904q, "FrogMode 6 unlocked!", 0).show();
                            }
                        } else {
                            c9060h2.f37924a = 0;
                        }
                    }
                }
                return C0900B.f3255a;
            case 23:
                InterfaceC5122Z interfaceC5122Z14 = (InterfaceC5122Z) this.f14903p;
                ((C9261d3) this.f14901n).m15404a((String) interfaceC5122Z14.getValue(), (C9137P7) this.f14902o);
                interfaceC5122Z14.setValue("");
                ((InterfaceC5122Z) this.f14904q).setValue(Boolean.FALSE);
                return C0900B.f3255a;
            case 24:
                ((C9261d3) this.f14901n).m15407d(new C9990s2(i10, (InterfaceC5122Z) this.f14903p), ((C9203X2) this.f14902o).f38788a);
                ((InterfaceC5122Z) this.f14904q).setValue(Boolean.FALSE);
                return C0900B.f3255a;
            case 25:
                AbstractC7635F.m13243x((C10207e) this.f14901n, null, null, new C9613C6((Context) this.f14902o, (C9462y6) this.f14903p, (C9181U7) this.f14904q, null), 3);
                return C0900B.f3255a;
            case 26:
                AbstractC7635F.m13243x((C10207e) this.f14901n, null, null, new C9676J6((C9167T2) this.f14902o, (InterfaceC5122Z) this.f14903p, (C5130d0) this.f14904q, null), 3);
                return C0900B.f3255a;
            case 27:
                long uptimeMillis = SystemClock.uptimeMillis();
                C5132e0 c5132e0 = (C5132e0) this.f14903p;
                long m8391f = uptimeMillis - c5132e0.m8391f();
                C5130d0 c5130d02 = (C5130d0) this.f14904q;
                c5130d02.m8390g(m8391f < 500 ? 1 + c5130d02.m8389f() : 1);
                c5132e0.m8392g(uptimeMillis);
                if (c5130d02.m8389f() >= 3) {
                    c5130d02.m8390g(0);
                    ((C11885b) ((InterfaceC11884a) this.f14901n)).m19065a(0);
                    ((InterfaceC5040a) this.f14902o).mo15a();
                }
                return C0900B.f3255a;
            default:
                ((InterfaceC5122Z) this.f14904q).setValue(Boolean.FALSE);
                EnumC9062H4 enumC9062H45 = ((C9181U7) this.f14902o).f38639a;
                EnumC9062H4 enumC9062H46 = (EnumC9062H4) this.f14901n;
                if (enumC9062H46 != enumC9062H45) {
                    ((C9402s0) this.f14903p).m15644n(enumC9062H46);
                }
                return C0900B.f3255a;
        }
    }

    public /* synthetic */ C4066D1(Object obj, Object obj2, Object obj3, Object obj4, int i8) {
        this.f14900m = i8;
        this.f14901n = obj;
        this.f14902o = obj2;
        this.f14903p = obj3;
        this.f14904q = obj4;
    }

    public /* synthetic */ C4066D1(List list, Object obj, C5130d0 c5130d0, Object obj2, int i8) {
        this.f14900m = i8;
        this.f14904q = list;
        this.f14901n = obj;
        this.f14902o = c5130d0;
        this.f14903p = obj2;
    }
}
