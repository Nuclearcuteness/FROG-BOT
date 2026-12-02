package p091K4;

import com.anilili.MiruroApp;
import com.anilili.data.model.Media;
import com.anilili.data.model.SourcesResult;
import com.anilili.data.model.StreamItem;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p005A4.AbstractC0165m;
import p013B4.C0340b;
import p013B4.C0358t;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1120B;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p222a.AbstractC5852a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p333m0.AbstractC10108l;
import p340m7.C10207e;
import p349o.AbstractC10303E;
import p414v7.C11588d;
import p423w7.C11862s;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;

/* renamed from: K4.X5 */
/* loaded from: classes.dex */
public final class C2316X5 {

    /* renamed from: a */
    public final MiruroApp f8374a;

    /* renamed from: b */
    public final C12470D f8375b;

    /* renamed from: c */
    public final C11862s f8376c;

    /* renamed from: d */
    public final C0358t f8377d;

    /* renamed from: e */
    public volatile List f8378e;

    /* renamed from: f */
    public final C10207e f8379f = AbstractC7635F.m13221b(AbstractC4759u.m7874R(AbstractC7635F.m13223d(), AbstractC7655P.f31476b));

    /* renamed from: g */
    public final AtomicBoolean f8380g = new AtomicBoolean(false);

    public C2316X5(MiruroApp miruroApp, C12470D c12470d, C11862s c11862s, C0358t c0358t) {
        this.f8374a = miruroApp;
        this.f8375b = c12470d;
        this.f8376c = c11862s;
        this.f8377d = c0358t;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:0|1|(2:3|(13:5|6|7|(1:(1:10)(2:46|47))(3:48|49|(1:51))|11|12|(1:14)|15|(1:17)|18|19|20|(8:22|(1:24)|(1:26)|27|(1:29)(1:34)|30|31|32)(2:35|36)))|54|6|7|(0)(0)|11|12|(0)|15|(0)|18|19|20|(0)(0)|(2:(0)|(1:41))) */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x002e, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x004b, code lost:
    
        r9 = p174U3.AbstractC4759u.m7903z(r9);
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a5 A[Catch: all -> 0x00ae, TryCatch #1 {all -> 0x00ae, blocks: (B:20:0x009f, B:22:0x00a5, B:24:0x00a9, B:27:0x00b4, B:30:0x00c4, B:35:0x00df, B:36:0x00f6), top: B:19:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00df A[Catch: all -> 0x00ae, TRY_ENTER, TryCatch #1 {all -> 0x00ae, blocks: (B:20:0x009f, B:22:0x00a5, B:24:0x00a9, B:27:0x00b4, B:30:0x00c4, B:35:0x00df, B:36:0x00f6), top: B:19:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m4449a(C2316X5 c2316x5, AbstractC3097c abstractC3097c) {
        C2250S5 c2250s5;
        int i8;
        Object m7903z;
        C2705z5 c2705z5;
        C12476J m2010f;
        c2316x5.getClass();
        try {
            if (abstractC3097c instanceof C2250S5) {
                c2250s5 = (C2250S5) abstractC3097c;
                int i9 = c2250s5.f8159r;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c2250s5.f8159r = i9 - Integer.MIN_VALUE;
                    Object obj = c2250s5.f8157p;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c2250s5.f8159r;
                    boolean z8 = true;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        C2153L5 c2153l5 = C2153L5.f7809a;
                        c2250s5.f8159r = 1;
                        obj = c2153l5.m4298d(20000L, c2250s5);
                        if (obj == enumC2975a) {
                            return enumC2975a;
                        }
                    } else {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                    }
                    m7903z = (C2705z5) obj;
                    if (m7903z instanceof C0913l) {
                        m7903z = null;
                    }
                    c2705z5 = (C2705z5) m7903z;
                    C12472F c12472f = new C12472F();
                    c12472f.m19719i("https://guest.freeanimehentai.net/api/v11/search_hvs");
                    c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 10; K) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/130.0.0.0 Mobile Safari/537.36");
                    c12472f.m19715e("Referer", "https://hanime.tv/");
                    c12472f.m19715e("Origin", "https://hanime.tv");
                    c12472f.m19715e("X-Signature-Version", "web2");
                    if (c2705z5 != null) {
                        c12472f.m19715e("X-Time", c2705z5.m4904c());
                        c12472f.m19715e("X-Signature", c2705z5.m4903b());
                    }
                    m2010f = c2316x5.f8375b.m19710b(c12472f.m19712b()).m2010f();
                    if (m2010f.m19739e()) {
                        throw new IllegalStateException(("hanime catalogue HTTP " + m2010f.f52603p).toString());
                    }
                    AbstractC12477K abstractC12477K = m2010f.f52606s;
                    String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                    if (m19744m == null) {
                        m19744m = "";
                    }
                    List m4369k = AbstractC2209P5.m4369k(m19744m, c2316x5.f8376c);
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    int size = m4369k.size();
                    if (c2705z5 == null) {
                        z8 = false;
                    }
                    c3057n0.m5415e("Hanime catalogue downloaded entries=" + size + " signed=" + z8);
                    m2010f.close();
                    return m4369k;
                }
            }
            if (m2010f.m19739e()) {
            }
        } finally {
        }
        c2250s5 = new C2250S5(c2316x5, abstractC3097c);
        Object obj2 = c2250s5.f8157p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2250s5.f8159r;
        boolean z82 = true;
        if (i8 != 0) {
        }
        m7903z = (C2705z5) obj2;
        if (m7903z instanceof C0913l) {
        }
        c2705z5 = (C2705z5) m7903z;
        C12472F c12472f2 = new C12472F();
        c12472f2.m19719i("https://guest.freeanimehentai.net/api/v11/search_hvs");
        c12472f2.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 10; K) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/130.0.0.0 Mobile Safari/537.36");
        c12472f2.m19715e("Referer", "https://hanime.tv/");
        c12472f2.m19715e("Origin", "https://hanime.tv");
        c12472f2.m19715e("X-Signature-Version", "web2");
        if (c2705z5 != null) {
        }
        m2010f = c2316x5.f8375b.m19710b(c12472f2.m19712b()).m2010f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0059, code lost:
    
        if (r6 != null) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0061 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4450b(AbstractC3097c abstractC3097c) {
        C2223Q5 c2223q5;
        int i8;
        List list;
        Object m7903z;
        if (abstractC3097c instanceof C2223Q5) {
            c2223q5 = (C2223Q5) abstractC3097c;
            int i9 = c2223q5.f8079r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2223q5.f8079r = i9 - Integer.MIN_VALUE;
                Object obj = c2223q5.f8077p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2223q5.f8079r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C0358t c0358t = this.f8377d;
                    C11588d m16108K = AbstractC10108l.m16108K(C2370b6.Companion.serializer());
                    c2223q5.f8079r = 1;
                    obj = c0358t.m856e("hanime-catalogue", m16108K, c2223q5);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                list = (List) obj;
                if (list != null) {
                    if (list.isEmpty()) {
                        list = null;
                    }
                }
                list = this.f8378e;
                if (list == null) {
                    try {
                        InputStream open = this.f8374a.getAssets().open("hanime-catalogue.json");
                        try {
                            C11862s c11862s = this.f8376c;
                            C11588d m16108K2 = AbstractC10108l.m16108K(C2370b6.Companion.serializer());
                            AbstractC5444k.m9025e(open);
                            m7903z = (List) c11862s.m19038b(AbstractC7056w.m12397z0(AbstractC5852a.m9651N(open)), m16108K2);
                            open.close();
                        } finally {
                        }
                    } catch (Throwable th) {
                        m7903z = AbstractC4759u.m7903z(th);
                    }
                    Throwable m1988a = C0914m.m1988a(m7903z);
                    if (m1988a != null) {
                        C3057n0.f11008a.m5419t("Hanime bundled catalogue unreadable", m1988a);
                    }
                    C1157z c1157z = C1157z.f3959m;
                    if (m7903z instanceof C0913l) {
                        m7903z = c1157z;
                    }
                    List list2 = (List) m7903z;
                    AbstractC10303E.m16439C("Hanime bundled catalogue loaded entries=", list2.size(), C3057n0.f11008a);
                    this.f8378e = list2;
                    list = list2;
                }
                if (this.f8380g.compareAndSet(false, true)) {
                    AbstractC7635F.m13243x(this.f8379f, null, null, new C2236R5(this, null), 3);
                }
                return list;
            }
        }
        c2223q5 = new C2223Q5(this, abstractC3097c);
        Object obj2 = c2223q5.f8077p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2223q5.f8079r;
        if (i8 != 0) {
        }
        list = (List) obj2;
        if (list != null) {
        }
        list = this.f8378e;
        if (list == null) {
        }
        if (this.f8380g.compareAndSet(false, true)) {
        }
        return list;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4451c(Media media, AbstractC3097c abstractC3097c) {
        C2264T5 c2264t5;
        int i8;
        List list;
        if (abstractC3097c instanceof C2264T5) {
            c2264t5 = (C2264T5) abstractC3097c;
            int i9 = c2264t5.f8220r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2264t5.f8220r = i9 - Integer.MIN_VALUE;
                Object obj = c2264t5.f8218p;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c2264t5.f8220r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c2264t5.f8220r = 1;
                    obj = m4453e(media, c2264t5);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                list = (List) obj;
                if (!list.isEmpty()) {
                    throw new IllegalStateException("hanime has no match for this title");
                }
                List list2 = list;
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(new Integer(((C2370b6) it.next()).m4499a()));
                }
                return new C2328Y4(AbstractC1147p.m2337w1(arrayList), C1120B.f3914m);
            }
        }
        c2264t5 = new C2264T5(this, abstractC3097c);
        Object obj3 = c2264t5.f8218p;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c2264t5.f8220r;
        if (i8 != 0) {
        }
        list = (List) obj3;
        if (!list.isEmpty()) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|1|(2:3|(10:5|6|7|8|(1:(1:11)(2:20|21))(3:22|23|(1:25))|12|13|(1:15)|16|17))|29|6|7|8|(0)(0)|12|13|(0)|16|17) */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0029, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0063, code lost:
    
        r15 = p174U3.AbstractC4759u.m7903z(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0034  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4452d(AbstractC3097c abstractC3097c) {
        C2277U5 c2277u5;
        int i8;
        Throwable m1988a;
        if (abstractC3097c instanceof C2277U5) {
            c2277u5 = (C2277U5) abstractC3097c;
            int i9 = c2277u5.f8254r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2277u5.f8254r = i9 - Integer.MIN_VALUE;
                C2277U5 c2277u52 = c2277u5;
                Object obj = c2277u52.f8252p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2277u52.f8254r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C0358t c0358t = this.f8377d;
                    C11588d m16108K = AbstractC10108l.m16108K(C2370b6.Companion.serializer());
                    C2491k1 c2491k1 = new C2491k1(this, (InterfaceC2717d) null, 1);
                    c2277u52.f8254r = 1;
                    obj = c0358t.m857f("hanime-catalogue", m16108K, 86400000L, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : false, (r29 & 32) != 0 ? new C0340b(0) : null, (r29 & 64) != 0 ? null : null, (r29 & 128) != 0 ? null : null, (r29 & 256) != 0 ? null : null, c2491k1, c2277u52);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                Object m7903z = (List) obj;
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    C3057n0.f11008a.m5419t("Hanime catalogue refresh failed", m1988a);
                }
                return C0900B.f3255a;
            }
        }
        c2277u5 = new C2277U5(this, abstractC3097c);
        C2277U5 c2277u522 = c2277u5;
        Object obj2 = c2277u522.f8252p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2277u522.f8254r;
        if (i8 != 0) {
        }
        Object m7903z2 = (List) obj2;
        m1988a = C0914m.m1988a(m7903z2);
        if (m1988a != null) {
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:53|54))(3:55|56|(1:58))|12|13|(2:15|(4:17|(2:18|(2:20|(2:22|23)(1:41))(1:42))|24|(1:26)(5:28|(4:31|(3:33|34|35)(1:37)|36|29)|38|39|40))(3:43|(1:45)|(1:49)(2:47|48)))(2:50|51)))|61|6|7|(0)(0)|12|13|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0029, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0044, code lost:
    
        r7 = p174U3.AbstractC4759u.m7903z(r7);
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4453e(Media media, AbstractC3097c abstractC3097c) {
        C2290V5 c2290v5;
        int i8;
        Throwable m1988a;
        if (abstractC3097c instanceof C2290V5) {
            c2290v5 = (C2290V5) abstractC3097c;
            int i9 = c2290v5.f8290s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2290v5.f8290s = i9 - Integer.MIN_VALUE;
                Object obj = c2290v5.f8288q;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c2290v5.f8290s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c2290v5.f8287p = media;
                    c2290v5.f8290s = 1;
                    obj = m4450b(c2290v5);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    media = c2290v5.f8287p;
                    AbstractC4759u.m7881Y(obj);
                }
                Object m7903z = (List) obj;
                m1988a = C0914m.m1988a(m7903z);
                C1157z c1157z = C1157z.f3959m;
                if (m1988a == null) {
                    C3057n0.f11008a.m5419t("Hanime catalogue unavailable", m1988a);
                    return c1157z;
                }
                List list = (List) m7903z;
                if (!AbstractC2209P5.m4366h(media.getId())) {
                    C2329Y5 m4367i = AbstractC2209P5.m4367i(list, media);
                    r2 = m4367i != null ? m4367i.m4472a() : null;
                    return r2 == null ? c1157z : r2;
                }
                int m4364f = AbstractC2209P5.m4364f(media.getId());
                List list2 = list;
                Iterator it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((C2370b6) next).m4500b() == m4364f) {
                        r2 = next;
                        break;
                    }
                }
                C2370b6 c2370b6 = (C2370b6) r2;
                if (c2370b6 == null) {
                    return c1157z;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list2) {
                    if (((C2370b6) obj3).m4501c().equals(c2370b6.m4501c())) {
                        arrayList.add(obj3);
                    }
                }
                return AbstractC1147p.m2324j1(arrayList, new C2133K(22));
            }
        }
        c2290v5 = new C2290V5(this, abstractC3097c);
        Object obj4 = c2290v5.f8288q;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c2290v5.f8290s;
        if (i8 != 0) {
        }
        Object m7903z2 = (List) obj4;
        m1988a = C0914m.m1988a(m7903z2);
        C1157z c1157z2 = C1157z.f3959m;
        if (m1988a == null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0054, code lost:
    
        if (r4 == r3) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0071 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4454f(Media media, int i8, AbstractC3097c abstractC3097c) {
        C2303W5 c2303w5;
        int i9;
        int i10;
        Object m4453e;
        Iterator it;
        Object obj;
        C2370b6 c2370b6;
        int i11;
        C2370b6 c2370b62;
        List list;
        if (abstractC3097c instanceof C2303W5) {
            c2303w5 = (C2303W5) abstractC3097c;
            int i12 = c2303w5.f8352t;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c2303w5.f8352t = i12 - Integer.MIN_VALUE;
                Object obj2 = c2303w5.f8350r;
                Object obj3 = EnumC2975a.f10724m;
                i9 = c2303w5.f8352t;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    i10 = i8;
                    c2303w5.f8348p = i10;
                    c2303w5.f8352t = 1;
                    m4453e = m4453e(media, c2303w5);
                } else {
                    if (i9 != 1) {
                        if (i9 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i11 = c2303w5.f8348p;
                        c2370b62 = c2303w5.f8349q;
                        AbstractC4759u.m7881Y(obj2);
                        list = (List) obj2;
                        if (!list.isEmpty()) {
                            throw new IllegalStateException(("hanime did not return a stream for " + c2370b62.m4502d()).toString());
                        }
                        List<C2027C5> list2 = list;
                        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
                        for (C2027C5 c2027c5 : list2) {
                            String m8427F = AbstractC5147m.m8427F("https://hanime.tv", c2027c5.m4201c());
                            String m4200b = c2027c5.m4200b();
                            if (AbstractC7049p.m12354c1(m4200b)) {
                                m4200b = "hanime";
                            }
                            arrayList.add(new StreamItem(m8427F, "hls", m4200b, null, "https://hanime.tv/", true, c2027c5.m4202d(), c2027c5.m4199a(), null, null, false, 0L, null, null, 16128, null));
                        }
                        C3057n0 c3057n0 = C3057n0.f11008a;
                        String m4502d = c2370b62.m4502d();
                        int size = arrayList.size();
                        StringBuilder m8450u = AbstractC5147m.m8450u("Hanime resolved slug=", i11, m4502d, " episode=", " rungs=");
                        m8450u.append(size);
                        c3057n0.m5415e(m8450u.toString());
                        return new SourcesResult(AbstractC2209P5.m4371m(arrayList), C1157z.f3959m, null, null, 0L, 16, null);
                    }
                    int i13 = c2303w5.f8348p;
                    AbstractC4759u.m7881Y(obj2);
                    m4453e = obj2;
                    i10 = i13;
                }
                it = ((Iterable) m4453e).iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (((C2370b6) obj).m4499a() == i10) {
                        break;
                    }
                }
                c2370b6 = (C2370b6) obj;
                if (c2370b6 != null) {
                    throw new IllegalStateException(AbstractC0165m.m414z("hanime episode ", i10, " is not in the catalogue"));
                }
                C2153L5 c2153l5 = C2153L5.f7809a;
                String m4502d2 = c2370b6.m4502d();
                c2303w5.f8349q = c2370b6;
                c2303w5.f8348p = i10;
                c2303w5.f8352t = 2;
                Object m4299e = c2153l5.m4299e(m4502d2, 25000L, c2303w5);
                if (m4299e != obj3) {
                    i11 = i10;
                    obj2 = m4299e;
                    c2370b62 = c2370b6;
                    list = (List) obj2;
                    if (!list.isEmpty()) {
                    }
                }
                return obj3;
            }
        }
        c2303w5 = new C2303W5(this, abstractC3097c);
        Object obj22 = c2303w5.f8350r;
        Object obj32 = EnumC2975a.f10724m;
        i9 = c2303w5.f8352t;
        if (i9 != 0) {
        }
        it = ((Iterable) m4453e).iterator();
        while (true) {
            if (it.hasNext()) {
            }
        }
        c2370b6 = (C2370b6) obj;
        if (c2370b6 != null) {
        }
    }
}
