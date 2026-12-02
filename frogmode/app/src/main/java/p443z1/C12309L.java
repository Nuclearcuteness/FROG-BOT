package p443z1;

import java.util.List;
import p002A1.C0027a;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
import p041E6.C0914m;
import p041E6.C0916o;
import p091K4.C2491k1;
import p091K4.C2619t3;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p195W6.C5455v;
import p195W6.C5457x;
import p210Y3.C5755l;
import p247c4.C6502k;
import p247c4.C6507p;
import p293h7.AbstractC7635F;
import p293h7.C7636F0;
import p293h7.C7703r;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7701q;
import p300i5.AbstractC7972S3;
import p322k7.InterfaceC9517h;
import p375q7.C10725c;
import p408v0.C11424c;
import p442z0.AbstractC12295c;

/* renamed from: z1.L */
/* loaded from: classes.dex */
public final class C12309L implements InterfaceC12339i {

    /* renamed from: m */
    public final C12313P f52018m;

    /* renamed from: n */
    public final C0027a f52019n;

    /* renamed from: o */
    public final InterfaceC7631D f52020o;

    /* renamed from: r */
    public int f52023r;

    /* renamed from: s */
    public C7636F0 f52024s;

    /* renamed from: u */
    public final C6507p f52026u;

    /* renamed from: x */
    public final C6502k f52029x;

    /* renamed from: p */
    public final C5755l f52021p = new C5755l(new C12352t(this, null));

    /* renamed from: q */
    public final C10725c f52022q = new C10725c();

    /* renamed from: t */
    public final C12325b f52025t = new C12325b(1);

    /* renamed from: v */
    public final C0916o f52027v = AbstractC12295c.m19507B(new C12346n(this, 1));

    /* renamed from: w */
    public final C0916o f52028w = AbstractC12295c.m19507B(new C12346n(this, 0));

    public C12309L(C12313P c12313p, List list, C0027a c0027a, InterfaceC7631D interfaceC7631D) {
        this.f52018m = c12313p;
        this.f52019n = c0027a;
        this.f52020o = interfaceC7631D;
        this.f52026u = new C6507p(this, list);
        this.f52029x = new C6502k(interfaceC7631D, new C11424c(5, this), new C12306I(this, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0053 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:12:0x004b, B:14:0x0053, B:16:0x0057, B:17:0x005a), top: B:11:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m19550a(C12309L c12309l, AbstractC3097c abstractC3097c) {
        C12353u c12353u;
        int i8;
        C10725c c10725c;
        int i9;
        c12309l.getClass();
        try {
            if (abstractC3097c instanceof C12353u) {
                c12353u = (C12353u) abstractC3097c;
                int i10 = c12353u.f52160t;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c12353u.f52160t = i10 - Integer.MIN_VALUE;
                    Object obj = c12353u.f52158r;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c12353u.f52160t;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        c12353u.f52156p = c12309l;
                        c10725c = c12309l.f52022q;
                        c12353u.f52157q = c10725c;
                        c12353u.f52160t = 1;
                        if (c10725c.m17199d(c12353u) == enumC2975a) {
                            return enumC2975a;
                        }
                    } else {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C10725c c10725c2 = c12353u.f52157q;
                        C12309L c12309l2 = c12353u.f52156p;
                        AbstractC4759u.m7881Y(obj);
                        c10725c = c10725c2;
                        c12309l = c12309l2;
                    }
                    i9 = c12309l.f52023r - 1;
                    c12309l.f52023r = i9;
                    if (i9 == 0) {
                        C7636F0 c7636f0 = c12309l.f52024s;
                        if (c7636f0 != null) {
                            c7636f0.mo13203c(null);
                        }
                        c12309l.f52024s = null;
                    }
                    c10725c.m17201f(null);
                    return C0900B.f3255a;
                }
            }
            i9 = c12309l.f52023r - 1;
            c12309l.f52023r = i9;
            if (i9 == 0) {
            }
            c10725c.m17201f(null);
            return C0900B.f3255a;
        } catch (Throwable th) {
            c10725c.m17201f(null);
            throw th;
        }
        c12353u = new C12353u(c12309l, abstractC3097c);
        Object obj2 = c12353u.f52158r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12353u.f52160t;
        if (i8 != 0) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|(7:55|(1:(1:(1:59)(2:61|62))(3:63|64|65))(1:66)|60|17|(1:19)(1:23)|20|21)(5:8|9|10|(3:12|13|14)(3:30|(1:32)(1:53)|(2:34|(2:36|(1:38))(2:45|46))(2:47|(2:49|50)(2:51|52)))|24)|39|40|41))|68|6|(0)(0)|39|40|41|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0079, code lost:
    
        if (r9 == r1) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x007c, code lost:
    
        r8 = r11;
        r11 = r9;
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00bd, code lost:
    
        if (r9 != r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c0, code lost:
    
        r9 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0027 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0055  */
    /* JADX WARN: Type inference failed for: r2v3, types: [M6.i, V6.e] */
    /* JADX WARN: Type inference failed for: r2v9, types: [M6.i, V6.e] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m19551b(C12309L c12309l, C12320X c12320x, AbstractC3097c abstractC3097c) {
        C12354v c12354v;
        int i8;
        InterfaceC7701q interfaceC7701q;
        C7703r c7703r;
        C12309L c12309l2;
        Object m19568b;
        InterfaceC7701q interfaceC7701q2;
        Throwable m1988a;
        c12309l.getClass();
        if (abstractC3097c instanceof C12354v) {
            c12354v = (C12354v) abstractC3097c;
            int i9 = c12354v.f52166u;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12354v.f52166u = i9 - Integer.MIN_VALUE;
                Object obj = c12354v.f52164s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12354v.f52166u;
                boolean z8 = true;
                if (i8 == 0) {
                    try {
                        if (i8 == 1) {
                            interfaceC7701q = (InterfaceC7701q) c12354v.f52161p;
                        } else if (i8 == 2) {
                            C7703r c7703r2 = c12354v.f52163r;
                            C12309L c12309l3 = c12354v.f52162q;
                            C12320X c12320x2 = (C12320X) c12354v.f52161p;
                            AbstractC4759u.m7881Y(obj);
                            c7703r = c7703r2;
                            c12309l2 = c12309l3;
                            c12320x = c12320x2;
                        } else {
                            if (i8 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC7701q = (InterfaceC7701q) c12354v.f52161p;
                        }
                        AbstractC4759u.m7881Y(obj);
                        interfaceC7701q2 = interfaceC7701q;
                    } catch (Throwable th) {
                        th = th;
                        obj = AbstractC4759u.m7903z(th);
                        interfaceC7701q2 = c12309l;
                        m1988a = C0914m.m1988a(obj);
                        C7703r c7703r3 = (C7703r) interfaceC7701q2;
                        if (m1988a == null) {
                        }
                        return C0900B.f3255a;
                    }
                    m1988a = C0914m.m1988a(obj);
                    C7703r c7703r32 = (C7703r) interfaceC7701q2;
                    if (m1988a == null) {
                        c7703r32.m13344c0(obj);
                    } else {
                        c7703r32.m13318n0(m1988a);
                    }
                    return C0900B.f3255a;
                }
                AbstractC4759u.m7881Y(obj);
                c7703r = c12320x.f52067b;
                try {
                    AbstractC12334f0 m19565b = c12309l.f52025t.m19565b();
                    if (m19565b instanceof C12331e) {
                        ?? r22 = c12320x.f52066a;
                        InterfaceC2723j interfaceC2723j = c12320x.f52069d;
                        c12354v.f52161p = c7703r;
                        c12354v.f52166u = 1;
                        try {
                            m19568b = c12309l.m19555g().m19568b(new C12304G(c12309l, interfaceC2723j, r22, null), c12354v);
                        } catch (Throwable th2) {
                            th = th2;
                            th = th;
                            c12309l = c7703r;
                            obj = AbstractC4759u.m7903z(th);
                            interfaceC7701q2 = c12309l;
                            m1988a = C0914m.m1988a(obj);
                            C7703r c7703r322 = (C7703r) interfaceC7701q2;
                            if (m1988a == null) {
                            }
                            return C0900B.f3255a;
                        }
                    } else {
                        if (!(m19565b instanceof C12321Y)) {
                            z8 = m19565b instanceof C12336g0;
                        }
                        if (!z8) {
                            if (m19565b instanceof C12319W) {
                                throw ((C12319W) m19565b).f52065b;
                            }
                            throw new C0907f();
                        }
                        if (m19565b != c12320x.f52068c) {
                            AbstractC5444k.m9026f(m19565b, "null cannot be cast to non-null type androidx.datastore.core.ReadException<T of androidx.datastore.core.DataStoreImpl.handleUpdate$lambda$2>");
                            throw ((C12321Y) m19565b).f52070b;
                        }
                        c12354v.f52161p = c12320x;
                        c12354v.f52162q = c12309l;
                        c12354v.f52163r = c7703r;
                        c12354v.f52166u = 2;
                        Object m19556h = c12309l.m19556h(c12354v);
                        c12309l2 = c12309l;
                        if (m19556h == enumC2975a) {
                        }
                    }
                    return enumC2975a;
                } catch (Throwable th3) {
                    th = th3;
                    c12309l = c7703r;
                    obj = AbstractC4759u.m7903z(th);
                    interfaceC7701q2 = c12309l;
                    m1988a = C0914m.m1988a(obj);
                    C7703r c7703r3222 = (C7703r) interfaceC7701q2;
                    if (m1988a == null) {
                    }
                    return C0900B.f3255a;
                }
                ?? r23 = c12320x.f52066a;
                InterfaceC2723j interfaceC2723j2 = c12320x.f52069d;
                c12354v.f52161p = c7703r;
                c12354v.f52162q = null;
                c12354v.f52163r = null;
                c12354v.f52166u = 3;
                m19568b = c12309l2.m19555g().m19568b(new C12304G(c12309l2, interfaceC2723j2, r23, null), c12354v);
            }
        }
        c12354v = new C12354v(c12309l, abstractC3097c);
        Object obj2 = c12354v.f52164s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12354v.f52166u;
        boolean z82 = true;
        if (i8 == 0) {
        }
        ?? r232 = c12320x.f52066a;
        InterfaceC2723j interfaceC2723j22 = c12320x.f52069d;
        c12354v.f52161p = c7703r;
        c12354v.f52162q = null;
        c12354v.f52163r = null;
        c12354v.f52166u = 3;
        m19568b = c12309l2.m19555g().m19568b(new C12304G(c12309l2, interfaceC2723j22, r232, null), c12354v);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0052 A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {all -> 0x0061, blocks: (B:12:0x004b, B:14:0x0052), top: B:11:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m19552c(C12309L c12309l, AbstractC3097c abstractC3097c) {
        C12355w c12355w;
        int i8;
        C10725c c10725c;
        int i9;
        c12309l.getClass();
        try {
            if (abstractC3097c instanceof C12355w) {
                c12355w = (C12355w) abstractC3097c;
                int i10 = c12355w.f52171t;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c12355w.f52171t = i10 - Integer.MIN_VALUE;
                    Object obj = c12355w.f52169r;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c12355w.f52171t;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        c12355w.f52167p = c12309l;
                        c10725c = c12309l.f52022q;
                        c12355w.f52168q = c10725c;
                        c12355w.f52171t = 1;
                        if (c10725c.m17199d(c12355w) == enumC2975a) {
                            return enumC2975a;
                        }
                    } else {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C10725c c10725c2 = c12355w.f52168q;
                        C12309L c12309l2 = c12355w.f52167p;
                        AbstractC4759u.m7881Y(obj);
                        c10725c = c10725c2;
                        c12309l = c12309l2;
                    }
                    i9 = c12309l.f52023r + 1;
                    c12309l.f52023r = i9;
                    if (i9 == 1) {
                        c12309l.f52024s = AbstractC7635F.m13243x(c12309l.f52020o, null, null, new C12356x(c12309l, null), 3);
                    }
                    c10725c.m17201f(null);
                    return C0900B.f3255a;
                }
            }
            i9 = c12309l.f52023r + 1;
            c12309l.f52023r = i9;
            if (i9 == 1) {
            }
            c10725c.m17201f(null);
            return C0900B.f3255a;
        } catch (Throwable th) {
            c10725c.m17201f(null);
            throw th;
        }
        c12355w = new C12355w(c12309l, abstractC3097c);
        Object obj2 = c12355w.f52169r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12355w.f52171t;
        if (i8 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m19553e(C12309L c12309l, boolean z8, InterfaceC2717d interfaceC2717d) {
        C12358z c12358z;
        EnumC2975a enumC2975a;
        int i8;
        C12309L c12309l2;
        AbstractC12334f0 abstractC12334f0;
        boolean z9;
        C12309L c12309l3;
        C0911j c0911j;
        c12309l.getClass();
        if (interfaceC2717d instanceof C12358z) {
            c12358z = (C12358z) interfaceC2717d;
            int i9 = c12358z.f52184u;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12358z.f52184u = i9 - Integer.MIN_VALUE;
                Object obj = c12358z.f52182s;
                enumC2975a = EnumC2975a.f10724m;
                i8 = c12358z.f52184u;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    AbstractC12334f0 m19565b = c12309l.f52025t.m19565b();
                    if (m19565b instanceof C12336g0) {
                        throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                    }
                    C12332e0 m19555g = c12309l.m19555g();
                    c12358z.f52179p = c12309l;
                    c12358z.f52180q = m19565b;
                    c12358z.f52181r = z8;
                    c12358z.f52184u = 1;
                    Integer m19567a = m19555g.m19567a();
                    if (m19567a != enumC2975a) {
                        c12309l2 = c12309l;
                        abstractC12334f0 = m19565b;
                        obj = m19567a;
                    }
                    return enumC2975a;
                }
                if (i8 != 1) {
                    if (i8 == 2) {
                        c12309l3 = c12358z.f52179p;
                        AbstractC4759u.m7881Y(obj);
                        c0911j = (C0911j) obj;
                        AbstractC12334f0 abstractC12334f02 = (AbstractC12334f0) c0911j.f3268m;
                        if (((Boolean) c0911j.f3269n).booleanValue()) {
                        }
                        return abstractC12334f02;
                    }
                    if (i8 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c12309l3 = c12358z.f52179p;
                    AbstractC4759u.m7881Y(obj);
                    c0911j = (C0911j) obj;
                    AbstractC12334f0 abstractC12334f022 = (AbstractC12334f0) c0911j.f3268m;
                    if (((Boolean) c0911j.f3269n).booleanValue()) {
                        c12309l3.f52025t.m19566c(abstractC12334f022);
                    }
                    return abstractC12334f022;
                }
                z8 = c12358z.f52181r;
                abstractC12334f0 = c12358z.f52180q;
                c12309l2 = c12358z.f52179p;
                AbstractC4759u.m7881Y(obj);
                int intValue = ((Number) obj).intValue();
                z9 = abstractC12334f0 instanceof C12331e;
                int i10 = !z9 ? abstractC12334f0.f52098a : -1;
                if (!z9 && intValue == i10) {
                    return abstractC12334f0;
                }
                InterfaceC2717d interfaceC2717d2 = null;
                if (z8) {
                    C12332e0 m19555g2 = c12309l2.m19555g();
                    C12298A c12298a = new C12298A(c12309l2, i10, null);
                    c12358z.f52179p = c12309l2;
                    c12358z.f52180q = null;
                    c12358z.f52184u = 3;
                    obj = m19555g2.m19569c(c12298a, c12358z);
                    if (obj != enumC2975a) {
                        c12309l3 = c12309l2;
                        c0911j = (C0911j) obj;
                        AbstractC12334f0 abstractC12334f0222 = (AbstractC12334f0) c0911j.f3268m;
                        if (((Boolean) c0911j.f3269n).booleanValue()) {
                        }
                        return abstractC12334f0222;
                    }
                } else {
                    C12332e0 m19555g3 = c12309l2.m19555g();
                    C2619t3 c2619t3 = new C2619t3(c12309l2, interfaceC2717d2, 8);
                    c12358z.f52179p = c12309l2;
                    c12358z.f52180q = null;
                    c12358z.f52184u = 2;
                    obj = m19555g3.m19568b(c2619t3, c12358z);
                    if (obj != enumC2975a) {
                        c12309l3 = c12309l2;
                        c0911j = (C0911j) obj;
                        AbstractC12334f0 abstractC12334f02222 = (AbstractC12334f0) c0911j.f3268m;
                        if (((Boolean) c0911j.f3269n).booleanValue()) {
                        }
                        return abstractC12334f02222;
                    }
                }
                return enumC2975a;
            }
        }
        c12358z = new C12358z(c12309l, interfaceC2717d);
        Object obj2 = c12358z.f52182s;
        enumC2975a = EnumC2975a.f10724m;
        i8 = c12358z.f52184u;
        if (i8 != 0) {
        }
        int intValue2 = ((Number) obj2).intValue();
        z9 = abstractC12334f0 instanceof C12331e;
        if (!z9) {
        }
        if (!z9) {
        }
        InterfaceC2717d interfaceC2717d22 = null;
        if (z8) {
        }
        return enumC2975a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0141, code lost:
    
        if (r10 != r1) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00eb A[Catch: d -> 0x00ac, TryCatch #3 {d -> 0x00ac, blocks: (B:36:0x00a7, B:37:0x0144, B:40:0x00b5, B:41:0x0127, B:54:0x00d2, B:56:0x00eb, B:57:0x00ef, B:62:0x00db, B:65:0x0115), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m19554f(C12309L c12309l, boolean z8, AbstractC3097c abstractC3097c) {
        C12299B c12299b;
        Integer m19567a;
        Object obj;
        C12309L c12309l2;
        int i8;
        C12329d c12329d;
        Object m19568b;
        C5455v c5455v;
        C5457x c5457x;
        c12309l.getClass();
        try {
            if (abstractC3097c instanceof C12299B) {
                c12299b = (C12299B) abstractC3097c;
                int i9 = c12299b.f51979x;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c12299b.f51979x = i9 - Integer.MIN_VALUE;
                    Object obj2 = c12299b.f51977v;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    InterfaceC2717d interfaceC2717d = null;
                    switch (c12299b.f51979x) {
                        case 0:
                            AbstractC4759u.m7881Y(obj2);
                            if (!z8) {
                                C12332e0 m19555g = c12309l.m19555g();
                                c12299b.f51971p = c12309l;
                                c12299b.f51975t = z8;
                                c12299b.f51979x = 3;
                                obj2 = m19555g.m19567a();
                                if (obj2 == enumC2975a) {
                                }
                                int intValue = ((Number) obj2).intValue();
                                C12332e0 m19555g2 = c12309l.m19555g();
                                C12300C c12300c = new C12300C(c12309l, intValue, null);
                                c12299b.f51971p = c12309l;
                                c12299b.f51975t = z8;
                                c12299b.f51979x = 4;
                                obj2 = m19555g2.m19569c(c12300c, c12299b);
                                break;
                            } else {
                                c12299b.f51971p = c12309l;
                                c12299b.f51975t = z8;
                                c12299b.f51979x = 1;
                                obj2 = c12309l.m19557i(c12299b);
                                if (obj2 == enumC2975a) {
                                }
                                int hashCode = obj2 != null ? obj2.hashCode() : 0;
                                C12332e0 m19555g3 = c12309l.m19555g();
                                c12299b.f51971p = c12309l;
                                c12299b.f51972q = obj2;
                                c12299b.f51975t = z8;
                                c12299b.f51976u = hashCode;
                                c12299b.f51979x = 2;
                                m19567a = m19555g3.m19567a();
                                if (m19567a != enumC2975a) {
                                    obj = obj2;
                                    obj2 = m19567a;
                                    c12309l2 = c12309l;
                                    i8 = hashCode;
                                    return new C12331e(obj, i8, ((Number) obj2).intValue());
                                }
                            }
                            return enumC2975a;
                        case 1:
                            z8 = c12299b.f51975t;
                            c12309l = (C12309L) c12299b.f51971p;
                            AbstractC4759u.m7881Y(obj2);
                            if (obj2 != null) {
                            }
                            C12332e0 m19555g32 = c12309l.m19555g();
                            c12299b.f51971p = c12309l;
                            c12299b.f51972q = obj2;
                            c12299b.f51975t = z8;
                            c12299b.f51976u = hashCode;
                            c12299b.f51979x = 2;
                            m19567a = m19555g32.m19567a();
                            if (m19567a != enumC2975a) {
                            }
                            return enumC2975a;
                        case 2:
                            i8 = c12299b.f51976u;
                            z8 = c12299b.f51975t;
                            obj = c12299b.f51972q;
                            c12309l2 = (C12309L) c12299b.f51971p;
                            try {
                                AbstractC4759u.m7881Y(obj2);
                                return new C12331e(obj, i8, ((Number) obj2).intValue());
                            } catch (C12329d e3) {
                                e = e3;
                                c12309l = c12309l2;
                                C5457x c5457x2 = new C5457x();
                                C0027a c0027a = c12309l.f52019n;
                                c12299b.f51971p = c12309l;
                                c12299b.f51972q = e;
                                c12299b.f51973r = c5457x2;
                                c12299b.f51974s = c5457x2;
                                c12299b.f51975t = z8;
                                c12299b.f51979x = 5;
                                throw e;
                            }
                        case 3:
                            z8 = c12299b.f51975t;
                            c12309l = (C12309L) c12299b.f51971p;
                            AbstractC4759u.m7881Y(obj2);
                            int intValue2 = ((Number) obj2).intValue();
                            C12332e0 m19555g22 = c12309l.m19555g();
                            C12300C c12300c2 = new C12300C(c12309l, intValue2, null);
                            c12299b.f51971p = c12309l;
                            c12299b.f51975t = z8;
                            c12299b.f51979x = 4;
                            obj2 = m19555g22.m19569c(c12300c2, c12299b);
                            break;
                        case 4:
                            boolean z9 = c12299b.f51975t;
                            AbstractC4759u.m7881Y(obj2);
                            return (C12331e) obj2;
                        case 5:
                            boolean z10 = c12299b.f51975t;
                            C5457x c5457x3 = c12299b.f51974s;
                            C5457x c5457x4 = (C5457x) c12299b.f51973r;
                            C12329d c12329d2 = (C12329d) c12299b.f51972q;
                            C12309L c12309l3 = (C12309L) c12299b.f51971p;
                            AbstractC4759u.m7881Y(obj2);
                            c5457x3.f22113m = obj2;
                            C5455v c5455v2 = new C5455v();
                            try {
                                C12301D c12301d = new C12301D(c5457x4, c12309l3, c5455v2, null);
                                c12299b.f51971p = c12329d2;
                                c12299b.f51972q = c5457x4;
                                c12299b.f51973r = c5455v2;
                                c12299b.f51974s = null;
                                c12299b.f51979x = 6;
                                if (z10) {
                                    c12309l3.getClass();
                                    m19568b = c12301d.mo350c(c12299b);
                                } else {
                                    m19568b = c12309l3.m19555g().m19568b(new C2491k1(c12301d, interfaceC2717d, 10), c12299b);
                                }
                                if (m19568b != enumC2975a) {
                                    c5455v = c5455v2;
                                    c5457x = c5457x4;
                                    Object obj3 = c5457x.f22113m;
                                    return new C12331e(obj3, obj3 != null ? obj3.hashCode() : 0, c5455v.f22111m);
                                }
                                return enumC2975a;
                            } catch (Throwable th) {
                                th = th;
                                c12329d = c12329d2;
                                AbstractC7972S3.m13597l(c12329d, th);
                                throw c12329d;
                            }
                        case 6:
                            c5455v = (C5455v) c12299b.f51973r;
                            c5457x = (C5457x) c12299b.f51972q;
                            c12329d = (C12329d) c12299b.f51971p;
                            try {
                                AbstractC4759u.m7881Y(obj2);
                                Object obj32 = c5457x.f22113m;
                                return new C12331e(obj32, obj32 != null ? obj32.hashCode() : 0, c5455v.f22111m);
                            } catch (Throwable th2) {
                                th = th2;
                                AbstractC7972S3.m13597l(c12329d, th);
                                throw c12329d;
                            }
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            }
            switch (c12299b.f51979x) {
            }
        } catch (C12329d e8) {
            e = e8;
        }
        c12299b = new C12299B(c12309l, abstractC3097c);
        Object obj22 = c12299b.f51977v;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        InterfaceC2717d interfaceC2717d2 = null;
    }

    @Override // p443z1.InterfaceC12339i
    /* renamed from: d */
    public final Object mo728d(InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        C12342j0 c12342j0 = (C12342j0) interfaceC2717d.mo620h().mo3363z(C12340i0.f52111m);
        if (c12342j0 != null) {
            c12342j0.m19570a(this);
        }
        return AbstractC7635F.m13216H(new C12342j0(c12342j0, this), new C12305H(this, interfaceC5044e, null), interfaceC2717d);
    }

    /* renamed from: g */
    public final C12332e0 m19555g() {
        return (C12332e0) this.f52028w.getValue();
    }

    @Override // p443z1.InterfaceC12339i
    public final InterfaceC9517h getData() {
        return this.f52021p;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0063, code lost:
    
        if (r4.m11388t(r0) != r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19556h(AbstractC3097c abstractC3097c) {
        C12357y c12357y;
        int i8;
        C12309L c12309l;
        int intValue;
        int i9;
        Throwable th;
        C12309L c12309l2;
        try {
            if (abstractC3097c instanceof C12357y) {
                c12357y = (C12357y) abstractC3097c;
                int i10 = c12357y.f52178t;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c12357y.f52178t = i10 - Integer.MIN_VALUE;
                    Object obj = c12357y.f52176r;
                    Object obj2 = EnumC2975a.f10724m;
                    i8 = c12357y.f52178t;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        C12332e0 m19555g = m19555g();
                        c12357y.f52174p = this;
                        c12357y.f52178t = 1;
                        obj = m19555g.m19567a();
                        if (obj != obj2) {
                            c12309l = this;
                        }
                        return obj2;
                    }
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i9 = c12357y.f52175q;
                        c12309l2 = c12357y.f52174p;
                        try {
                            AbstractC4759u.m7881Y(obj);
                            return C0900B.f3255a;
                        } catch (Throwable th2) {
                            th = th2;
                            c12309l2.f52025t.m19566c(new C12321Y(i9, th));
                            throw th;
                        }
                    }
                    c12309l = c12357y.f52174p;
                    AbstractC4759u.m7881Y(obj);
                    intValue = ((Number) obj).intValue();
                    C6507p c6507p = c12309l.f52026u;
                    c12357y.f52174p = c12309l;
                    c12357y.f52175q = intValue;
                    c12357y.f52178t = 2;
                }
            }
            C6507p c6507p2 = c12309l.f52026u;
            c12357y.f52174p = c12309l;
            c12357y.f52175q = intValue;
            c12357y.f52178t = 2;
        } catch (Throwable th3) {
            i9 = intValue;
            th = th3;
            c12309l2 = c12309l;
            c12309l2.f52025t.m19566c(new C12321Y(i9, th));
            throw th;
        }
        c12357y = new C12357y(this, abstractC3097c);
        Object obj3 = c12357y.f52176r;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c12357y.f52178t;
        if (i8 != 0) {
        }
        intValue = ((Number) obj3).intValue();
    }

    /* renamed from: i */
    public final Object m19557i(AbstractC3097c abstractC3097c) {
        return ((C12316T) this.f52027v.getValue()).m19560a(new C12350r(3, (InterfaceC2717d) null), abstractC3097c);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19558j(Object obj, boolean z8, AbstractC3097c abstractC3097c) {
        C12307J c12307j;
        int i8;
        C5455v c5455v;
        if (abstractC3097c instanceof C12307J) {
            c12307j = (C12307J) abstractC3097c;
            int i9 = c12307j.f52010s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12307j.f52010s = i9 - Integer.MIN_VALUE;
                Object obj2 = c12307j.f52008q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12307j.f52010s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    C5455v c5455v2 = new C5455v();
                    C12316T c12316t = (C12316T) this.f52027v.getValue();
                    C12308K c12308k = new C12308K(c5455v2, this, obj, z8, null);
                    c12307j.f52007p = c5455v2;
                    c12307j.f52010s = 1;
                    if (c12316t.m19561b(c12308k, c12307j) == enumC2975a) {
                        return enumC2975a;
                    }
                    c5455v = c5455v2;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c5455v = c12307j.f52007p;
                    AbstractC4759u.m7881Y(obj2);
                }
                return new Integer(c5455v.f22111m);
            }
        }
        c12307j = new C12307J(this, abstractC3097c);
        Object obj22 = c12307j.f52008q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12307j.f52010s;
        if (i8 != 0) {
        }
        return new Integer(c5455v.f22111m);
    }
}
