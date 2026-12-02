package p125O4;

import android.content.Context;
import android.net.Uri;
import com.anilili.data.model.StreamItem;
import java.net.URI;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import p005A4.C0158f;
import p041E6.C0900B;
import p041E6.C0916o;
import p050F6.AbstractC1147p;
import p091K4.C1995A1;
import p091K4.C2294V9;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p129P.AbstractC3489c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p225a2.C5889m;
import p236b2.C6319e;
import p236b2.C6327m;
import p259d7.AbstractC6904o;
import p259d7.C6897h;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p301i6.AbstractC8318Q;
import p320k5.AbstractC9053G4;
import p361p2.AbstractC10575p;
import p361p2.C10568i;
import p361p2.C10571l;
import p361p2.C10572m;
import p361p2.C10573n;
import p361p2.C10574o;
import p375q7.C10730h;
import p442z0.AbstractC12295c;
import p449z7.C12470D;
import p449z7.C12472F;

/* renamed from: O4.q3 */
/* loaded from: classes3.dex */
public final class C3437q3 {

    /* renamed from: a */
    public static final C3437q3 f12417a = new C3437q3();

    /* renamed from: b */
    public static final C10730h f12418b = new C10730h(1);

    /* renamed from: c */
    public static final C0916o f12419c = AbstractC12295c.m19507B(new C2294V9(22));

    /* JADX WARN: Removed duplicated region for block: B:110:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x029b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m6227a(Context context, String str, Map map, long j8, C6319e c6319e, AbstractC3097c abstractC3097c) {
        C3417m3 c3417m3;
        int i8;
        C6319e c6319e2;
        long j9;
        Context context2;
        C3392h3 c3392h3;
        C5457x c5457x;
        Object next;
        C0900B c0900b;
        Object next2;
        long j10;
        Map map2;
        C6319e c6319e3;
        C5457x c5457x2;
        C3392h3 c3392h32;
        C3392h3 c3392h33;
        C10571l c10571l;
        long j11;
        Context context3;
        C5457x c5457x3;
        Map map3;
        C6319e c6319e4;
        C10571l c10571l2;
        C3392h3 c3392h34;
        Map map4;
        Map map5;
        Map map6 = map;
        if (abstractC3097c instanceof C3417m3) {
            c3417m3 = (C3417m3) abstractC3097c;
            int i9 = c3417m3.f12347y;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c3417m3.f12347y = i9 - Integer.MIN_VALUE;
                Object obj = c3417m3.f12346x;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c3417m3.f12347y;
                C0900B c0900b2 = C0900B.f3255a;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c3417m3.f12338p = context;
                    c3417m3.f12339q = map6;
                    c6319e2 = c6319e;
                    c3417m3.f12340r = c6319e2;
                    j9 = j8;
                    c3417m3.f12345w = j9;
                    c3417m3.f12347y = 1;
                    Object m6230d = m6230d(str, map6, c3417m3);
                    if (m6230d != enumC2975a) {
                        context2 = context;
                        obj = m6230d;
                    }
                }
                if (i8 == 1) {
                    j9 = c3417m3.f12345w;
                    C6319e c6319e5 = c3417m3.f12340r;
                    Map map7 = c3417m3.f12339q;
                    context2 = c3417m3.f12338p;
                    AbstractC4759u.m7881Y(obj);
                    c6319e2 = c6319e5;
                    map6 = map7;
                } else {
                    if (i8 == 2) {
                        j10 = c3417m3.f12345w;
                        c5457x2 = (C5457x) c3417m3.f12342t;
                        c3392h32 = (C3392h3) c3417m3.f12341s;
                        c6319e3 = c3417m3.f12340r;
                        map2 = c3417m3.f12339q;
                        context2 = c3417m3.f12338p;
                        AbstractC4759u.m7881Y(obj);
                        c0900b = c0900b2;
                        c3392h3 = (C3392h3) obj;
                        if (c3392h3 != null) {
                            return c0900b;
                        }
                        C6319e c6319e6 = c6319e3;
                        c3392h33 = c3392h32;
                        c6319e2 = c6319e6;
                        c5457x = c5457x2;
                        map6 = map2;
                        AbstractC10575p abstractC10575p = c3392h3.f12259d;
                        c10571l = !(abstractC10575p instanceof C10571l) ? (C10571l) abstractC10575p : null;
                        if (c10571l != null || !c10571l.f44836o || c10571l.f44839r.isEmpty()) {
                            return c0900b;
                        }
                        c3417m3.f12338p = context2;
                        c3417m3.f12339q = map6;
                        c3417m3.f12340r = c6319e2;
                        c3417m3.f12341s = c3392h33;
                        c3417m3.f12342t = c5457x;
                        c3417m3.f12343u = c3392h3;
                        c3417m3.f12344v = c10571l;
                        c3417m3.f12345w = j10;
                        c3417m3.f12347y = 3;
                        if (m6231e(context2, c3392h33, c3417m3) != enumC2975a) {
                            j11 = j10;
                            context3 = context2;
                            c5457x3 = c5457x;
                            map3 = map6;
                            c6319e4 = c6319e2;
                            c10571l2 = c10571l;
                            c3392h34 = c3392h3;
                            if (c3392h34 == c3392h33) {
                            }
                        }
                    }
                    if (i8 != 3) {
                        if (i8 != 4) {
                            if (i8 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AbstractC4759u.m7881Y(obj);
                            return c0900b2;
                        }
                        j11 = c3417m3.f12345w;
                        c10571l2 = (C10571l) c3417m3.f12343u;
                        c3392h34 = (C3392h3) c3417m3.f12342t;
                        c5457x3 = (C5457x) c3417m3.f12341s;
                        c6319e4 = c3417m3.f12340r;
                        map5 = c3417m3.f12339q;
                        context3 = c3417m3.f12338p;
                        AbstractC4759u.m7881Y(obj);
                        c0900b = c0900b2;
                        map4 = map5;
                        C3427o3 c3427o3 = new C3427o3(c5457x3, c3392h34, c10571l2, j11, c6319e4, map4, context3, null);
                        c3417m3.f12338p = null;
                        c3417m3.f12339q = null;
                        c3417m3.f12340r = null;
                        c3417m3.f12341s = null;
                        c3417m3.f12342t = null;
                        c3417m3.f12343u = null;
                        c3417m3.f12344v = null;
                        c3417m3.f12347y = 5;
                        return AbstractC7635F.m13230k(c3427o3, c3417m3) == enumC2975a ? enumC2975a : c0900b;
                    }
                    long j12 = c3417m3.f12345w;
                    c10571l2 = c3417m3.f12344v;
                    c3392h34 = (C3392h3) c3417m3.f12343u;
                    C5457x c5457x4 = (C5457x) c3417m3.f12342t;
                    c3392h33 = (C3392h3) c3417m3.f12341s;
                    C6319e c6319e7 = c3417m3.f12340r;
                    map3 = c3417m3.f12339q;
                    Context context4 = c3417m3.f12338p;
                    AbstractC4759u.m7881Y(obj);
                    c0900b = c0900b2;
                    j11 = j12;
                    c5457x3 = c5457x4;
                    c6319e4 = c6319e7;
                    context3 = context4;
                    if (c3392h34 == c3392h33) {
                        c3417m3.f12338p = context3;
                        c3417m3.f12339q = map3;
                        c3417m3.f12340r = c6319e4;
                        c3417m3.f12341s = c5457x3;
                        c3417m3.f12342t = c3392h34;
                        c3417m3.f12343u = c10571l2;
                        c3417m3.f12344v = null;
                        c3417m3.f12345w = j11;
                        c3417m3.f12347y = 4;
                        if (m6231e(context3, c3392h34, c3417m3) != enumC2975a) {
                            map5 = map3;
                            map4 = map5;
                            C3427o3 c3427o32 = new C3427o3(c5457x3, c3392h34, c10571l2, j11, c6319e4, map4, context3, null);
                            c3417m3.f12338p = null;
                            c3417m3.f12339q = null;
                            c3417m3.f12340r = null;
                            c3417m3.f12341s = null;
                            c3417m3.f12342t = null;
                            c3417m3.f12343u = null;
                            c3417m3.f12344v = null;
                            c3417m3.f12347y = 5;
                            if (AbstractC7635F.m13230k(c3427o32, c3417m3) == enumC2975a) {
                            }
                        }
                    }
                    map4 = map3;
                    C3427o3 c3427o322 = new C3427o3(c5457x3, c3392h34, c10571l2, j11, c6319e4, map4, context3, null);
                    c3417m3.f12338p = null;
                    c3417m3.f12339q = null;
                    c3417m3.f12340r = null;
                    c3417m3.f12341s = null;
                    c3417m3.f12342t = null;
                    c3417m3.f12343u = null;
                    c3417m3.f12344v = null;
                    c3417m3.f12347y = 5;
                    if (AbstractC7635F.m13230k(c3427o322, c3417m3) == enumC2975a) {
                    }
                }
                c3392h3 = (C3392h3) obj;
                if (c3392h3 != null) {
                    c5457x = new C5457x();
                    AbstractC10575p abstractC10575p2 = c3392h3.f12259d;
                    if (abstractC10575p2 instanceof C10571l) {
                        c0900b = c0900b2;
                        j10 = j9;
                        c3392h33 = c3392h3;
                        AbstractC10575p abstractC10575p3 = c3392h3.f12259d;
                        if (!(abstractC10575p3 instanceof C10571l)) {
                        }
                        if (c10571l != null) {
                            return c0900b;
                        }
                        c3417m3.f12338p = context2;
                        c3417m3.f12339q = map6;
                        c3417m3.f12340r = c6319e2;
                        c3417m3.f12341s = c3392h33;
                        c3417m3.f12342t = c5457x;
                        c3417m3.f12343u = c3392h3;
                        c3417m3.f12344v = c10571l;
                        c3417m3.f12345w = j10;
                        c3417m3.f12347y = 3;
                        if (m6231e(context2, c3392h33, c3417m3) != enumC2975a) {
                        }
                    }
                    if (abstractC10575p2 instanceof C10574o) {
                        C10574o c10574o = (C10574o) abstractC10575p2;
                        List list = c10574o.f44857e;
                        AbstractC5444k.m9027g(list, "variants");
                        Iterator it = list.iterator();
                        if (it.hasNext()) {
                            next = it.next();
                            if (it.hasNext()) {
                                Integer num = new Integer(((C10573n) next).f44850b.f18560j);
                                if (num.intValue() <= 0) {
                                    num = null;
                                }
                                Integer num2 = new Integer(num != null ? num.intValue() : Integer.MAX_VALUE);
                                while (true) {
                                    Object next3 = it.next();
                                    c0900b = c0900b2;
                                    Integer num3 = new Integer(((C10573n) next3).f44850b.f18560j);
                                    if (num3.intValue() <= 0) {
                                        num3 = null;
                                    }
                                    Integer num4 = new Integer(num3 != null ? num3.intValue() : Integer.MAX_VALUE);
                                    if (num2.compareTo(num4) > 0) {
                                        next = next3;
                                        num2 = num4;
                                    }
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    c0900b2 = c0900b;
                                }
                            } else {
                                c0900b = c0900b2;
                            }
                        } else {
                            c0900b = c0900b2;
                            next = null;
                        }
                        C10573n c10573n = (C10573n) next;
                        if (c10573n == null) {
                            return c0900b;
                        }
                        List list2 = c10574o.f44858f;
                        AbstractC5444k.m9027g(list2, "audios");
                        C6897h c6897h = new C6897h(AbstractC6904o.m12205r0(AbstractC1147p.m2292D0(list2), new C0158f(19, c10573n)));
                        if (c6897h.hasNext()) {
                            next2 = c6897h.next();
                            if (c6897h.hasNext()) {
                                Integer num5 = new Integer(((C10572m) next2).f44846b.f18555e & 1);
                                do {
                                    Object next4 = c6897h.next();
                                    Integer num6 = new Integer(((C10572m) next4).f44846b.f18555e & 1);
                                    if (num5.compareTo(num6) < 0) {
                                        next2 = next4;
                                        num5 = num6;
                                    }
                                } while (c6897h.hasNext());
                            }
                        } else {
                            next2 = null;
                        }
                        C10572m c10572m = (C10572m) next2;
                        c5457x.f22113m = c10572m != null ? c10572m.f44845a.toString() : null;
                        String uri = c10573n.f44849a.toString();
                        AbstractC5444k.m9027g(uri, "toString(...)");
                        c3417m3.f12338p = context2;
                        c3417m3.f12339q = map6;
                        c3417m3.f12340r = c6319e2;
                        c3417m3.f12341s = c3392h3;
                        c3417m3.f12342t = c5457x;
                        c3417m3.f12345w = j9;
                        c3417m3.f12347y = 2;
                        Object m6230d2 = m6230d(uri, map6, c3417m3);
                        if (m6230d2 != enumC2975a) {
                            j10 = j9;
                            map2 = map6;
                            c6319e3 = c6319e2;
                            c5457x2 = c5457x;
                            c3392h32 = c3392h3;
                            obj = m6230d2;
                            c3392h3 = (C3392h3) obj;
                            if (c3392h3 != null) {
                            }
                        }
                    }
                }
                return c0900b2;
            }
        }
        c3417m3 = new C3417m3(abstractC3097c);
        Object obj2 = c3417m3.f12346x;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c3417m3.f12347y;
        C0900B c0900b22 = C0900B.f3255a;
        if (i8 != 0) {
        }
        c3392h3 = (C3392h3) obj2;
        if (c3392h3 != null) {
        }
        return c0900b22;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0154, code lost:
    
        if (m6229c(r5, r0, r1.f44817u, r6, null, r11) == r3) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v9, types: [O4.h3, b2.e, p2.i] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m6228b(C3392h3 c3392h3, C10571l c10571l, long j8, C6319e c6319e, long j9, AbstractC3097c abstractC3097c) {
        C3432p3 c3432p3;
        int i8;
        Object obj;
        C10568i c10568i;
        long j10;
        ?? r22;
        C6319e c6319e2;
        long j11;
        boolean z8;
        C10568i c10568i2;
        Long l8;
        C3392h3 c3392h32 = c3392h3;
        if (abstractC3097c instanceof C3432p3) {
            c3432p3 = (C3432p3) abstractC3097c;
            int i9 = c3432p3.f12410u;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c3432p3.f12410u = i9 - Integer.MIN_VALUE;
                C3432p3 c3432p32 = c3432p3;
                Object obj2 = c3432p32.f12409t;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c3432p32.f12410u;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    long j12 = (j8 < 0 ? 0L : j8) * 1000;
                    AbstractC8318Q abstractC8318Q = c10571l.f44839r;
                    AbstractC5444k.m9027g(abstractC8318Q, "segments");
                    ListIterator listIterator = abstractC8318Q.listIterator(abstractC8318Q.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            obj = null;
                            break;
                        }
                        obj = listIterator.previous();
                        long j13 = j12;
                        if (((C10568i) obj).f44813q <= j13) {
                            break;
                        }
                        j12 = j13;
                    }
                    C10568i c10568i3 = (C10568i) obj;
                    if (c10568i3 == null) {
                        AbstractC8318Q abstractC8318Q2 = c10571l.f44839r;
                        AbstractC5444k.m9027g(abstractC8318Q2, "segments");
                        Object m2299K0 = AbstractC1147p.m2299K0(abstractC8318Q2);
                        AbstractC5444k.m9027g(m2299K0, "first(...)");
                        c10568i = (C10568i) m2299K0;
                    } else {
                        c10568i = c10568i3;
                    }
                    C10568i c10568i4 = c10568i.f44810n;
                    if (c10568i4 != null) {
                        String uri = new URI(c3392h32.f12257b).resolve(c10568i4.f44809m).toString();
                        AbstractC5444k.m9027g(uri, "toString(...)");
                        Long l9 = new Long(c10568i4.f44818v);
                        if (l9.longValue() <= 0) {
                            l9 = null;
                        }
                        long j14 = 262144;
                        if (l9 != null) {
                            long longValue = l9.longValue();
                            if (longValue <= 262144) {
                                j14 = longValue;
                            }
                        }
                        c3432p32.f12405p = c3392h32;
                        c3432p32.f12406q = c6319e;
                        c3432p32.f12407r = c10568i;
                        j10 = 0;
                        c3432p32.f12408s = j9;
                        c3432p32.f12410u = 1;
                        long j15 = c10568i4.f44817u;
                        z8 = false;
                        if (m6229c(c6319e, uri, j15, j14, null, c3432p32) != enumC2975a) {
                            c6319e2 = c6319e;
                            j11 = j9;
                            c10568i2 = c10568i;
                        }
                        return enumC2975a;
                    }
                    j10 = 0;
                    r22 = 0;
                    c6319e2 = c6319e;
                    j11 = j9;
                    String uri2 = new URI(c3392h32.f12257b).resolve(c10568i.f44809m).toString();
                    AbstractC5444k.m9027g(uri2, "toString(...)");
                    l8 = new Long(c10568i.f44818v);
                    if (l8.longValue() <= j10) {
                        l8 = r22;
                    }
                    if (l8 != null) {
                        long longValue2 = l8.longValue();
                        if (longValue2 <= j11) {
                            j11 = longValue2;
                        }
                    }
                    c3432p32.f12405p = r22;
                    c3432p32.f12406q = r22;
                    c3432p32.f12407r = r22;
                    c3432p32.f12410u = 2;
                } else {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj2);
                        return C0900B.f3255a;
                    }
                    long j16 = c3432p32.f12408s;
                    c10568i2 = c3432p32.f12407r;
                    c6319e2 = c3432p32.f12406q;
                    C3392h3 c3392h33 = c3432p32.f12405p;
                    AbstractC4759u.m7881Y(obj2);
                    c3392h32 = c3392h33;
                    j11 = j16;
                    j10 = 0;
                    z8 = false;
                }
                c10568i = c10568i2;
                r22 = z8;
                String uri22 = new URI(c3392h32.f12257b).resolve(c10568i.f44809m).toString();
                AbstractC5444k.m9027g(uri22, "toString(...)");
                l8 = new Long(c10568i.f44818v);
                if (l8.longValue() <= j10) {
                }
                if (l8 != null) {
                }
                c3432p32.f12405p = r22;
                c3432p32.f12406q = r22;
                c3432p32.f12407r = r22;
                c3432p32.f12410u = 2;
            }
        }
        c3432p3 = new C3432p3(abstractC3097c);
        C3432p3 c3432p322 = c3432p3;
        Object obj22 = c3432p322.f12409t;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c3432p322.f12410u;
        if (i8 != 0) {
        }
        c10568i = c10568i2;
        r22 = z8;
        String uri222 = new URI(c3392h32.f12257b).resolve(c10568i.f44809m).toString();
        AbstractC5444k.m9027g(uri222, "toString(...)");
        l8 = new Long(c10568i.f44818v);
        if (l8.longValue() <= j10) {
        }
        if (l8 != null) {
        }
        c3432p322.f12405p = r22;
        c3432p322.f12406q = r22;
        c3432p322.f12407r = r22;
        c3432p322.f12410u = 2;
    }

    /* renamed from: c */
    public static Object m6229c(final C6319e c6319e, final String str, final long j8, final long j9, final String str2, AbstractC3097c abstractC3097c) {
        Object m13210B;
        return (AbstractC7056w.m12391I0(str, "https://", true) && (m13210B = AbstractC7635F.m13210B(AbstractC7655P.f31476b, new InterfaceC5040a() { // from class: O4.g3
            @Override // p186V6.InterfaceC5040a
            /* renamed from: a */
            public final Object mo15a() {
                Map map = Collections.EMPTY_MAP;
                Uri parse = Uri.parse(str);
                AbstractC3489c.m6428H(parse, "The uri must be set.");
                new C6327m(c6319e.mo254d(), new C5889m(parse, 0L, 1, null, map, j8, j9, str2, 0), null, null).m10894a();
                return C0900B.f3255a;
            }
        }, abstractC3097c)) == EnumC2975a.f10724m) ? m13210B : C0900B.f3255a;
    }

    /* renamed from: d */
    public static Object m6230d(String str, Map map, AbstractC3097c abstractC3097c) {
        if (!AbstractC7056w.m12391I0(str, "https://", true)) {
            return null;
        }
        C12472F c12472f = new C12472F();
        c12472f.m19719i(str);
        for (Map.Entry entry : map.entrySet()) {
            c12472f.m19715e((String) entry.getKey(), (String) entry.getValue());
        }
        return AbstractC9053G4.m15176g((C12470D) f12419c.getValue(), c12472f.m19712b(), new C1995A1(str, 10), abstractC3097c);
    }

    /* renamed from: e */
    public static Object m6231e(Context context, C3392h3 c3392h3, AbstractC3097c abstractC3097c) {
        Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C3397i3(context, c3392h3, null), abstractC3097c);
        return m13216H == EnumC2975a.f10724m ? m13216H : C0900B.f3255a;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|7|(1:(1:10)(2:15|16))(3:17|(2:23|(1:25))|26)|11|12))|31|6|7|(0)(0)|11|12|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x002b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006b, code lost:
    
        throw r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m6232f(Context context, StreamItem streamItem, long j8, AbstractC3097c abstractC3097c) {
        C3402j3 c3402j3;
        int i8;
        if (abstractC3097c instanceof C3402j3) {
            c3402j3 = (C3402j3) abstractC3097c;
            int i9 = c3402j3.f12298r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c3402j3.f12298r = i9 - Integer.MIN_VALUE;
                Object obj = c3402j3.f12296p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c3402j3.f12298r;
                C0900B c0900b = C0900B.f3255a;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C3335V1 c3335v1 = C3335V1.f11987a;
                    if (C3335V1.m5906d() && !streamItem.isEmbed() && AbstractC7056w.m12391I0(streamItem.getUrl(), "https://", true)) {
                        C3412l3 c3412l3 = new C3412l3(streamItem, context, j8, null);
                        c3402j3.f12298r = 1;
                        obj = AbstractC7635F.m13218J(6000L, c3412l3, c3402j3);
                        if (obj == enumC2975a) {
                            return enumC2975a;
                        }
                    }
                    return c0900b;
                }
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                return c0900b;
            }
        }
        c3402j3 = new C3402j3(this, abstractC3097c);
        Object obj2 = c3402j3.f12296p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c3402j3.f12298r;
        C0900B c0900b2 = C0900B.f3255a;
        if (i8 != 0) {
        }
        return c0900b2;
    }
}
