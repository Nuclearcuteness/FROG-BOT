package p322k7;

import java.io.Serializable;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import p000A.C0003d;
import p041E6.C0900B;
import p070I0.C1656x1;
import p078J.C1862i0;
import p093K6.C2724k;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p095L.C2749b;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p247c4.C6494c;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7669a;
import p293h7.AbstractC7719z;
import p293h7.C7625A;
import p293h7.C7636F0;
import p293h7.C7720z0;
import p293h7.EnumC7633E;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7692l0;
import p300i5.AbstractC7972S3;
import p313j7.C8944b;
import p313j7.C8950h;
import p313j7.EnumC8943a;
import p313j7.InterfaceC8951i;
import p313j7.InterfaceC8962t;
import p329l5.C9920k4;
import p331l7.AbstractC10071c;
import p331l7.AbstractC10075g;
import p331l7.C10069a;
import p331l7.C10078j;
import p331l7.C10083o;
import p331l7.C10093y;
import p331l7.InterfaceC10091w;
import p340m7.C10225w;
import p349o.AbstractC10303E;

/* renamed from: k7.Z */
/* loaded from: classes.dex */
public abstract class AbstractC9502Z {

    /* renamed from: a */
    public static final C10225w f40084a = new C10225w("NO_VALUE");

    /* renamed from: b */
    public static final C10225w f40085b = new C10225w("NONE");

    /* renamed from: c */
    public static final C10225w f40086c = new C10225w("PENDING");

    /* renamed from: a */
    public static C9501Y m15747a(int i8, int i9, EnumC8943a enumC8943a) {
        int i10 = (i9 & 1) != 0 ? 0 : 1;
        if ((i9 & 2) != 0) {
            i8 = 0;
        }
        if ((i9 & 4) != 0) {
            enumC8943a = EnumC8943a.f37468m;
        }
        if (i10 < 0) {
            throw new IllegalArgumentException(AbstractC10303E.m16467u(i10, "replay cannot be negative, but was ").toString());
        }
        if (i8 < 0) {
            throw new IllegalArgumentException(AbstractC10303E.m16467u(i8, "extraBufferCapacity cannot be negative, but was ").toString());
        }
        if (i10 <= 0 && i8 <= 0 && enumC8943a != EnumC8943a.f37468m) {
            throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + enumC8943a).toString());
        }
        int i11 = i8 + i10;
        if (i11 < 0) {
            i11 = Integer.MAX_VALUE;
        }
        return new C9501Y(i10, i11, enumC8943a);
    }

    /* renamed from: b */
    public static final C9528m0 m15748b(Object obj) {
        if (obj == null) {
            obj = AbstractC10071c.f43196b;
        }
        return new C9528m0(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m15749c(C9532o0 c9532o0, InterfaceC5045f interfaceC5045f, Throwable th, AbstractC3097c abstractC3097c) {
        C9527m c9527m;
        int i8;
        try {
            if (abstractC3097c instanceof C9527m) {
                c9527m = (C9527m) abstractC3097c;
                int i9 = c9527m.f40142r;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c9527m.f40142r = i9 - Integer.MIN_VALUE;
                    Object obj = c9527m.f40141q;
                    Object obj2 = EnumC2975a.f10724m;
                    i8 = c9527m.f40142r;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        c9527m.f40140p = th;
                        c9527m.f40142r = 1;
                        if (interfaceC5045f.mo360e(c9532o0, th, c9527m) == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        th = c9527m.f40140p;
                        AbstractC4759u.m7881Y(obj);
                    }
                    return C0900B.f3255a;
                }
            }
            if (i8 != 0) {
            }
            return C0900B.f3255a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                AbstractC7972S3.m13597l(th2, th);
            }
            throw th2;
        }
        c9527m = new C9527m(abstractC3097c);
        Object obj3 = c9527m.f40141q;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c9527m.f40142r;
    }

    /* renamed from: d */
    public static final void m15750d(Object[] objArr, long j8, Object obj) {
        objArr[(objArr.length - 1) & ((int) j8)] = obj;
    }

    /* renamed from: e */
    public static InterfaceC9517h m15751e(InterfaceC9517h interfaceC9517h, int i8) {
        int i9;
        EnumC8943a enumC8943a = EnumC8943a.f37468m;
        if (i8 < 0 && i8 != -2 && i8 != -1) {
            throw new IllegalArgumentException(AbstractC10303E.m16467u(i8, "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was ").toString());
        }
        if (i8 == -1) {
            enumC8943a = EnumC8943a.f37469n;
            i9 = 0;
        } else {
            i9 = i8;
        }
        EnumC8943a enumC8943a2 = enumC8943a;
        return interfaceC9517h instanceof InterfaceC10091w ? AbstractC10071c.m16026b((InterfaceC10091w) interfaceC9517h, null, i9, enumC8943a2, 1) : new C10078j(interfaceC9517h, null, i9, enumC8943a2, 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0082 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable m15752f(InterfaceC9517h interfaceC9517h, InterfaceC9519i interfaceC9519i, AbstractC3097c abstractC3097c) {
        C9537t c9537t;
        int i8;
        C5457x c5457x;
        Throwable th;
        InterfaceC7692l0 interfaceC7692l0;
        CancellationException mo13200B;
        if (abstractC3097c instanceof C9537t) {
            c9537t = (C9537t) abstractC3097c;
            int i9 = c9537t.f40173r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9537t.f40173r = i9 - Integer.MIN_VALUE;
                Object obj = c9537t.f40172q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9537t.f40173r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C5457x c5457x2 = new C5457x();
                    try {
                        InterfaceC9519i c0003d = new C0003d(interfaceC9519i, 3, c5457x2);
                        c9537t.f40171p = c5457x2;
                        c9537t.f40173r = 1;
                        if (interfaceC9517h.mo5838b(c0003d, c9537t) == enumC2975a) {
                            return enumC2975a;
                        }
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        c5457x = c5457x2;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c5457x = c9537t.f40171p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                        return null;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                th = (Throwable) c5457x.f22113m;
                if (th != null || !th.equals(th)) {
                    InterfaceC2723j interfaceC2723j = c9537t.f11112n;
                    AbstractC5444k.m9025e(interfaceC2723j);
                    interfaceC7692l0 = (InterfaceC7692l0) interfaceC2723j.mo3363z(C7625A.f31439n);
                    if (interfaceC7692l0 != null || !interfaceC7692l0.isCancelled() || (mo13200B = interfaceC7692l0.mo13200B()) == null || !mo13200B.equals(th)) {
                        if (th != null) {
                            return th;
                        }
                        if (th instanceof CancellationException) {
                            AbstractC7972S3.m13597l(th, th);
                            throw th;
                        }
                        AbstractC7972S3.m13597l(th, th);
                        throw th;
                    }
                }
                throw th;
            }
        }
        c9537t = new C9537t(abstractC3097c);
        Object obj2 = c9537t.f40172q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9537t.f40173r;
        if (i8 != 0) {
        }
        th = (Throwable) c5457x.f22113m;
        if (th != null) {
        }
        InterfaceC2723j interfaceC2723j2 = c9537t.f11112n;
        AbstractC5444k.m9025e(interfaceC2723j2);
        interfaceC7692l0 = (InterfaceC7692l0) interfaceC2723j2.mo3363z(C7625A.f31439n);
        if (interfaceC7692l0 != null) {
        }
        if (th != null) {
        }
    }

    /* renamed from: g */
    public static final Object m15753g(InterfaceC9517h interfaceC9517h, InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        int i8 = AbstractC9479B.f40007a;
        Object mo5838b = m15751e(new C10083o(new C9478A(interfaceC5044e, null), interfaceC9517h, C2724k.f9706m, -2, EnumC8943a.f37468m), 0).mo5838b(C10093y.f43253m, interfaceC2717d);
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        C0900B c0900b = C0900B.f3255a;
        if (mo5838b != enumC2975a) {
            mo5838b = c0900b;
        }
        return mo5838b == enumC2975a ? mo5838b : c0900b;
    }

    /* renamed from: h */
    public static final InterfaceC9517h m15754h(InterfaceC9517h interfaceC9517h) {
        if (interfaceC9517h instanceof InterfaceC9524k0) {
            return interfaceC9517h;
        }
        if (!(interfaceC9517h instanceof C9515g)) {
            return new C9515g(interfaceC9517h);
        }
        ((C9515g) interfaceC9517h).getClass();
        return interfaceC9517h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0085, code lost:
    
        if (r2.mo2j(r10, r0) == r1) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0073 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #1 {all -> 0x0035, blocks: (B:12:0x002f, B:14:0x0056, B:20:0x006b, B:22:0x0073, B:32:0x0047, B:35:0x0052), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0085 -> B:13:0x0032). Please report as a decompilation issue!!! */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m15755i(InterfaceC9519i interfaceC9519i, InterfaceC8962t interfaceC8962t, boolean z8, InterfaceC2717d interfaceC2717d) {
        C9523k c9523k;
        int i8;
        C8944b it;
        C8944b c8944b;
        InterfaceC9519i interfaceC9519i2;
        Object m14912b;
        try {
            if (interfaceC2717d instanceof C9523k) {
                c9523k = (C9523k) interfaceC2717d;
                int i9 = c9523k.f40129u;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c9523k.f40129u = i9 - Integer.MIN_VALUE;
                    Object obj = c9523k.f40128t;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c9523k.f40129u;
                    CancellationException cancellationException = null;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        if (interfaceC9519i instanceof C9532o0) {
                            throw ((C9532o0) interfaceC9519i).f40153m;
                        }
                        it = interfaceC8962t.iterator();
                        c9523k.f40124p = interfaceC9519i;
                        c9523k.f40125q = interfaceC8962t;
                        c9523k.f40126r = it;
                        c9523k.f40127s = z8;
                        c9523k.f40129u = 1;
                        m14912b = it.m14912b(c9523k);
                        if (m14912b != enumC2975a) {
                        }
                    } else if (i8 == 1) {
                        z8 = c9523k.f40127s;
                        c8944b = c9523k.f40126r;
                        interfaceC8962t = c9523k.f40125q;
                        interfaceC9519i2 = c9523k.f40124p;
                        AbstractC4759u.m7881Y(obj);
                        if (((Boolean) obj).booleanValue()) {
                        }
                    } else {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        z8 = c9523k.f40127s;
                        c8944b = c9523k.f40126r;
                        interfaceC8962t = c9523k.f40125q;
                        interfaceC9519i2 = c9523k.f40124p;
                        AbstractC4759u.m7881Y(obj);
                        it = c8944b;
                        interfaceC9519i = interfaceC9519i2;
                        c9523k.f40124p = interfaceC9519i;
                        c9523k.f40125q = interfaceC8962t;
                        c9523k.f40126r = it;
                        c9523k.f40127s = z8;
                        c9523k.f40129u = 1;
                        m14912b = it.m14912b(c9523k);
                        if (m14912b != enumC2975a) {
                            return enumC2975a;
                        }
                        interfaceC9519i2 = interfaceC9519i;
                        c8944b = it;
                        obj = m14912b;
                        if (((Boolean) obj).booleanValue()) {
                            if (z8) {
                                interfaceC8962t.mo14929c(null);
                            }
                            return C0900B.f3255a;
                        }
                        Object m14913c = c8944b.m14913c();
                        c9523k.f40124p = interfaceC9519i2;
                        c9523k.f40125q = interfaceC8962t;
                        c9523k.f40126r = c8944b;
                        c9523k.f40127s = z8;
                        c9523k.f40129u = 2;
                    }
                }
            }
            if (i8 != 0) {
            }
        } finally {
        }
        c9523k = new C9523k(interfaceC2717d);
        Object obj2 = c9523k.f40128t;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9523k.f40129u;
        CancellationException cancellationException2 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0062 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m15756j(InterfaceC9517h interfaceC9517h, AbstractC3097c abstractC3097c) {
        C9481D c9481d;
        int i8;
        C10225w c10225w;
        C5457x c5457x;
        C10069a e3;
        C1656x1 c1656x1;
        Object obj;
        if (abstractC3097c instanceof C9481D) {
            c9481d = (C9481D) abstractC3097c;
            int i9 = c9481d.f40016s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9481d.f40016s = i9 - Integer.MIN_VALUE;
                Object obj2 = c9481d.f40015r;
                Object obj3 = EnumC2975a.f10724m;
                i8 = c9481d.f40016s;
                c10225w = AbstractC10071c.f43196b;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    C5457x c5457x2 = new C5457x();
                    c5457x2.f22113m = c10225w;
                    C1656x1 c1656x12 = new C1656x1(4, c5457x2);
                    try {
                        c9481d.f40013p = c5457x2;
                        c9481d.f40014q = c1656x12;
                        c9481d.f40016s = 1;
                        if (interfaceC9517h.mo5838b(c1656x12, c9481d) == obj3) {
                            return obj3;
                        }
                        c5457x = c5457x2;
                    } catch (C10069a e8) {
                        c5457x = c5457x2;
                        e3 = e8;
                        c1656x1 = c1656x12;
                        if (e3.f43190m != c1656x1) {
                            throw e3;
                        }
                        obj = c5457x.f22113m;
                        if (obj == c10225w) {
                        }
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c1656x1 = c9481d.f40014q;
                    c5457x = c9481d.f40013p;
                    try {
                        AbstractC4759u.m7881Y(obj2);
                    } catch (C10069a e9) {
                        e3 = e9;
                        if (e3.f43190m != c1656x1) {
                        }
                        obj = c5457x.f22113m;
                        if (obj == c10225w) {
                        }
                    }
                }
                obj = c5457x.f22113m;
                if (obj == c10225w) {
                    return obj;
                }
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        c9481d = new C9481D(abstractC3097c);
        Object obj22 = c9481d.f40015r;
        Object obj32 = EnumC2975a.f10724m;
        i8 = c9481d.f40016s;
        c10225w = AbstractC10071c.f43196b;
        if (i8 != 0) {
        }
        obj = c5457x.f22113m;
        if (obj == c10225w) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0068 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m15757k(InterfaceC9517h interfaceC9517h, InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        C9482E c9482e;
        int i8;
        C10225w c10225w;
        InterfaceC5044e interfaceC5044e2;
        C5457x c5457x;
        C10069a e3;
        C0003d c0003d;
        Object obj;
        if (interfaceC2717d instanceof C9482E) {
            c9482e = (C9482E) interfaceC2717d;
            int i9 = c9482e.f40021t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9482e.f40021t = i9 - Integer.MIN_VALUE;
                Object obj2 = c9482e.f40020s;
                Object obj3 = EnumC2975a.f10724m;
                i8 = c9482e.f40021t;
                c10225w = AbstractC10071c.f43196b;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    C5457x c5457x2 = new C5457x();
                    c5457x2.f22113m = c10225w;
                    C0003d c0003d2 = new C0003d(interfaceC5044e, 5, c5457x2);
                    try {
                        c9482e.f40017p = interfaceC5044e;
                        c9482e.f40018q = c5457x2;
                        c9482e.f40019r = c0003d2;
                        c9482e.f40021t = 1;
                        if (interfaceC9517h.mo5838b(c0003d2, c9482e) == obj3) {
                            return obj3;
                        }
                        interfaceC5044e2 = interfaceC5044e;
                        c5457x = c5457x2;
                    } catch (C10069a e8) {
                        interfaceC5044e2 = interfaceC5044e;
                        c5457x = c5457x2;
                        e3 = e8;
                        c0003d = c0003d2;
                        if (e3.f43190m != c0003d) {
                            throw e3;
                        }
                        obj = c5457x.f22113m;
                        if (obj == c10225w) {
                        }
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c0003d = c9482e.f40019r;
                    c5457x = c9482e.f40018q;
                    interfaceC5044e2 = c9482e.f40017p;
                    try {
                        AbstractC4759u.m7881Y(obj2);
                    } catch (C10069a e9) {
                        e3 = e9;
                        if (e3.f43190m != c0003d) {
                        }
                        obj = c5457x.f22113m;
                        if (obj == c10225w) {
                        }
                    }
                }
                obj = c5457x.f22113m;
                if (obj == c10225w) {
                    return obj;
                }
                throw new NoSuchElementException("Expected at least one element matching the predicate " + interfaceC5044e2);
            }
        }
        c9482e = new C9482E(interfaceC2717d);
        Object obj22 = c9482e.f40020s;
        Object obj32 = EnumC2975a.f10724m;
        i8 = c9482e.f40021t;
        c10225w = AbstractC10071c.f43196b;
        if (i8 != 0) {
        }
        obj = c5457x.f22113m;
        if (obj == c10225w) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m15758l(C9511e c9511e, AbstractC3097c abstractC3097c) {
        C9484G c9484g;
        int i8;
        C5457x c5457x;
        C10069a e3;
        C2749b c2749b;
        if (abstractC3097c instanceof C9484G) {
            c9484g = (C9484G) abstractC3097c;
            int i9 = c9484g.f40030s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9484g.f40030s = i9 - Integer.MIN_VALUE;
                Object obj = c9484g.f40029r;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c9484g.f40030s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C5457x c5457x2 = new C5457x();
                    C2749b c2749b2 = new C2749b(6, c5457x2);
                    try {
                        c9484g.f40027p = c5457x2;
                        c9484g.f40028q = c2749b2;
                        c9484g.f40030s = 1;
                        if (c9511e.mo5838b(c2749b2, c9484g) == obj2) {
                            return obj2;
                        }
                        c5457x = c5457x2;
                    } catch (C10069a e8) {
                        c5457x = c5457x2;
                        e3 = e8;
                        c2749b = c2749b2;
                        if (e3.f43190m != c2749b) {
                        }
                        return c5457x.f22113m;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c2749b = c9484g.f40028q;
                    c5457x = c9484g.f40027p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                    } catch (C10069a e9) {
                        e3 = e9;
                        if (e3.f43190m != c2749b) {
                            throw e3;
                        }
                        return c5457x.f22113m;
                    }
                }
                return c5457x.f22113m;
            }
        }
        c9484g = new C9484G(abstractC3097c);
        Object obj3 = c9484g.f40029r;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c9484g.f40030s;
        if (i8 != 0) {
        }
        return c5457x.f22113m;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m15759m(C9511e c9511e, C9920k4 c9920k4, AbstractC3097c abstractC3097c) {
        C9485H c9485h;
        int i8;
        C5457x c5457x;
        C10069a e3;
        C1862i0 c1862i0;
        if (abstractC3097c instanceof C9485H) {
            c9485h = (C9485H) abstractC3097c;
            int i9 = c9485h.f40034s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9485h.f40034s = i9 - Integer.MIN_VALUE;
                Object obj = c9485h.f40033r;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c9485h.f40034s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C5457x c5457x2 = new C5457x();
                    C1862i0 c1862i02 = new C1862i0(c9920k4, 8, c5457x2);
                    try {
                        c9485h.f40031p = c5457x2;
                        c9485h.f40032q = c1862i02;
                        c9485h.f40034s = 1;
                        if (c9511e.mo5838b(c1862i02, c9485h) == obj2) {
                            return obj2;
                        }
                        c5457x = c5457x2;
                    } catch (C10069a e8) {
                        c5457x = c5457x2;
                        e3 = e8;
                        c1862i0 = c1862i02;
                        if (e3.f43190m != c1862i0) {
                        }
                        return c5457x.f22113m;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c1862i0 = c9485h.f40032q;
                    c5457x = c9485h.f40031p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                    } catch (C10069a e9) {
                        e3 = e9;
                        if (e3.f43190m != c1862i0) {
                            throw e3;
                        }
                        return c5457x.f22113m;
                    }
                }
                return c5457x.f22113m;
            }
        }
        c9485h = new C9485H(abstractC3097c);
        Object obj3 = c9485h.f40033r;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c9485h.f40034s;
        if (i8 != 0) {
        }
        return c5457x.f22113m;
    }

    /* renamed from: n */
    public static final InterfaceC9517h m15760n(InterfaceC9517h interfaceC9517h, AbstractC7719z abstractC7719z) {
        if (abstractC7719z.mo3363z(C7625A.f31439n) == null) {
            return abstractC7719z.equals(C2724k.f9706m) ? interfaceC9517h : interfaceC9517h instanceof InterfaceC10091w ? AbstractC10071c.m16026b((InterfaceC10091w) interfaceC9517h, abstractC7719z, 0, null, 6) : new C10078j(interfaceC9517h, abstractC7719z, 0, null, 12);
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + abstractC7719z).toString());
    }

    /* renamed from: o */
    public static final InterfaceC9517h m15761o(InterfaceC9498V interfaceC9498V, InterfaceC2723j interfaceC2723j, int i8, EnumC8943a enumC8943a) {
        return ((i8 == 0 || i8 == -3) && enumC8943a == EnumC8943a.f37468m) ? interfaceC9498V : new C10078j(interfaceC9498V, interfaceC2723j, i8, enumC8943a);
    }

    /* renamed from: p */
    public static final C9497U m15762p(InterfaceC9517h interfaceC9517h, InterfaceC7631D interfaceC7631D, InterfaceC9510d0 interfaceC9510d0, Serializable serializable) {
        C6494c c6494c;
        AbstractC10075g abstractC10075g;
        InterfaceC9517h mo15768f;
        InterfaceC8951i.f37513i.getClass();
        C8950h c8950h = C8950h.f37511a;
        if (!(interfaceC9517h instanceof AbstractC10075g) || (mo15768f = (abstractC10075g = (AbstractC10075g) interfaceC9517h).mo15768f()) == null) {
            EnumC8943a enumC8943a = EnumC8943a.f37468m;
            c6494c = new C6494c(interfaceC9517h, C2724k.f9706m);
        } else {
            int i8 = abstractC10075g.f43206n;
            if (i8 == -3 || i8 == -2 || i8 == 0) {
                EnumC8943a enumC8943a2 = EnumC8943a.f37468m;
            }
            c6494c = new C6494c(mo15768f, abstractC10075g.f43205m);
        }
        C9528m0 m15748b = m15748b(serializable);
        EnumC7633E enumC7633E = interfaceC9510d0.equals(C9508c0.f40102a) ? EnumC7633E.f31443m : EnumC7633E.f31446p;
        C9488K c9488k = new C9488K(interfaceC9510d0, (InterfaceC9517h) c6494c.f26220m, m15748b, serializable, null);
        InterfaceC2723j m13244y = AbstractC7635F.m13244y(interfaceC7631D, (InterfaceC2723j) c6494c.f26221n);
        AbstractC7669a c7720z0 = enumC7633E == EnumC7633E.f31444n ? new C7720z0(m13244y, c9488k) : new C7636F0(m13244y, true);
        c7720z0.m13284p0(enumC7633E, c7720z0, c9488k);
        return new C9497U(m15748b);
    }
}
