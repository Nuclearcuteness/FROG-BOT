package p366p7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.chromium.net.C10375b;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.C7691l;
import p293h7.C7712v0;
import p293h7.C7714w0;
import p293h7.C7716x0;
import p293h7.InterfaceC7659R0;
import p293h7.InterfaceC7687j;
import p293h7.InterfaceC7689k;
import p313j7.C8947e;
import p340m7.AbstractC10223u;
import p340m7.C10225w;

/* renamed from: p7.c */
/* loaded from: classes3.dex */
public final class C10649c implements InterfaceC7687j, InterfaceC10650d, InterfaceC7659R0 {

    /* renamed from: r */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f45384r = AtomicReferenceFieldUpdater.newUpdater(C10649c.class, Object.class, "state$volatile");

    /* renamed from: m */
    public final InterfaceC2723j f45385m;

    /* renamed from: o */
    public Object f45387o;
    private volatile /* synthetic */ Object state$volatile = AbstractC10651e.f45390a;

    /* renamed from: n */
    public ArrayList f45386n = new ArrayList(2);

    /* renamed from: p */
    public int f45388p = -1;

    /* renamed from: q */
    public Object f45389q = AbstractC10651e.f45393d;

    public C10649c(InterfaceC2723j interfaceC2723j) {
        this.f45385m = interfaceC2723j;
    }

    @Override // p293h7.InterfaceC7659R0
    /* renamed from: a */
    public final void mo13271a(AbstractC10223u abstractC10223u, int i8) {
        this.f45387o = abstractC10223u;
        this.f45388p = i8;
    }

    /* renamed from: b */
    public final Object m17138b(AbstractC3097c abstractC3097c) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f45384r;
        Object obj = atomicReferenceFieldUpdater.get(this);
        AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation.ClauseData<R of kotlinx.coroutines.selects.SelectImplementation>");
        C10647a c10647a = (C10647a) obj;
        Object obj2 = this.f45389q;
        ArrayList arrayList = this.f45386n;
        if (arrayList != null) {
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj3 = arrayList.get(i8);
                i8++;
                C10647a c10647a2 = (C10647a) obj3;
                if (c10647a2 != c10647a) {
                    c10647a2.m17137a();
                }
            }
            atomicReferenceFieldUpdater.set(this, AbstractC10651e.f45391b);
            this.f45389q = AbstractC10651e.f45393d;
            this.f45386n = null;
        }
        C7714w0.f31558u.mo360e(c10647a.f45375a, null, obj2);
        return c10647a.f45376b.mo3i(obj2, abstractC3097c);
    }

    @Override // p293h7.InterfaceC7687j
    /* renamed from: c */
    public final void mo13290c(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f45384r;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == AbstractC10651e.f45391b) {
                return;
            }
            C10225w c10225w = AbstractC10651e.f45392c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c10225w)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            ArrayList arrayList = this.f45386n;
            if (arrayList == null) {
                return;
            }
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj2 = arrayList.get(i8);
                i8++;
                ((C10647a) obj2).m17137a();
            }
            this.f45389q = AbstractC10651e.f45393d;
            this.f45386n = null;
            return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00be A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00bf A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m17139d(AbstractC3097c abstractC3097c) {
        C10648b c10648b;
        int i8;
        Object obj;
        C10649c c10649c;
        if (abstractC3097c instanceof C10648b) {
            c10648b = (C10648b) abstractC3097c;
            int i9 = c10648b.f45383s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c10648b.f45383s = i9 - Integer.MIN_VALUE;
                Object obj2 = c10648b.f45381q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c10648b.f45383s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    c10648b.f45380p = this;
                    c10648b.f45383s = 1;
                    C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(c10648b));
                    c7691l.m13310u();
                    loop0: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f45384r;
                        Object obj3 = atomicReferenceFieldUpdater.get(this);
                        C10225w c10225w = AbstractC10651e.f45390a;
                        obj = C0900B.f3255a;
                        if (obj3 == c10225w) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, c7691l)) {
                                if (atomicReferenceFieldUpdater.get(this) != obj3) {
                                    break;
                                }
                            }
                            c7691l.m13313y(this);
                            break loop0;
                        }
                        if (obj3 instanceof List) {
                            while (true) {
                                if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, c10225w)) {
                                    Iterator it = ((Iterable) obj3).iterator();
                                    while (it.hasNext()) {
                                        C10647a m17140e = m17140e(it.next());
                                        AbstractC5444k.m9025e(m17140e);
                                        m17140e.f45377c = null;
                                        m17140e.f45378d = -1;
                                        m17142g(m17140e, true);
                                    }
                                } else if (atomicReferenceFieldUpdater.get(this) != obj3) {
                                    break;
                                }
                            }
                        } else {
                            if (!(obj3 instanceof C10647a)) {
                                throw new IllegalStateException(("unexpected state: " + obj3).toString());
                            }
                            ((C10647a) obj3).getClass();
                            c7691l.mo13291g(obj, null);
                        }
                    }
                    Object m13309t = c7691l.m13309t();
                    if (m13309t == EnumC2975a.f10724m) {
                        obj = m13309t;
                    }
                    if (obj != enumC2975a) {
                        c10649c = this;
                    }
                }
                if (i8 != 1) {
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj2);
                    return obj2;
                }
                c10649c = c10648b.f45380p;
                AbstractC4759u.m7881Y(obj2);
                c10648b.f45380p = null;
                c10648b.f45383s = 2;
                Object m17138b = c10649c.m17138b(c10648b);
                return m17138b != enumC2975a ? enumC2975a : m17138b;
            }
        }
        c10648b = new C10648b(this, abstractC3097c);
        Object obj22 = c10648b.f45381q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c10648b.f45383s;
        if (i8 != 0) {
        }
        c10648b.f45380p = null;
        c10648b.f45383s = 2;
        Object m17138b2 = c10649c.m17138b(c10648b);
        if (m17138b2 != enumC2975a2) {
        }
    }

    /* renamed from: e */
    public final C10647a m17140e(Object obj) {
        ArrayList arrayList = this.f45386n;
        Object obj2 = null;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                break;
            }
            Object obj3 = arrayList.get(i8);
            i8++;
            if (((C10647a) obj3).f45375a == obj) {
                obj2 = obj3;
                break;
            }
        }
        C10647a c10647a = (C10647a) obj2;
        if (c10647a != null) {
            return c10647a;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    /* renamed from: f */
    public final void m17141f(C10375b c10375b, InterfaceC5044e interfaceC5044e) {
        C7716x0 c7716x0 = (C7716x0) c10375b.f44270n;
        C7712v0 c7712v0 = C7712v0.f31556u;
        C7714w0 c7714w0 = C7714w0.f31558u;
        m17142g(new C10647a(this, c7716x0, interfaceC5044e), false);
    }

    /* renamed from: g */
    public final void m17142g(C10647a c10647a, boolean z8) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f45384r;
        if (atomicReferenceFieldUpdater.get(this) instanceof C10647a) {
            return;
        }
        C7716x0 c7716x0 = c10647a.f45375a;
        if (!z8) {
            ArrayList arrayList = this.f45386n;
            AbstractC5444k.m9025e(arrayList);
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList.get(i8);
                    i8++;
                    if (((C10647a) obj).f45375a == c7716x0) {
                        throw new IllegalStateException(("Cannot use select clauses on the same object: " + c7716x0).toString());
                    }
                }
            }
        }
        C7712v0.f31556u.mo360e(c7716x0, this, null);
        if (this.f45389q != AbstractC10651e.f45393d) {
            atomicReferenceFieldUpdater.set(this, c10647a);
            return;
        }
        if (!z8) {
            ArrayList arrayList2 = this.f45386n;
            AbstractC5444k.m9025e(arrayList2);
            arrayList2.add(c10647a);
        }
        c10647a.f45377c = this.f45387o;
        c10647a.f45378d = this.f45388p;
        this.f45387o = null;
        this.f45388p = -1;
    }

    /* renamed from: h */
    public final void m17143h(Object obj) {
        this.f45389q = obj;
    }

    /* renamed from: i */
    public final boolean m17144i(Object obj, Object obj2) {
        return m17146k(obj, obj2) == 0;
    }

    /* renamed from: j */
    public final EnumC10652f m17145j(C8947e c8947e) {
        int m17146k = m17146k(c8947e, C0900B.f3255a);
        if (m17146k == 0) {
            return EnumC10652f.f45394m;
        }
        if (m17146k == 1) {
            return EnumC10652f.f45395n;
        }
        if (m17146k == 2) {
            return EnumC10652f.f45396o;
        }
        if (m17146k == 3) {
            return EnumC10652f.f45397p;
        }
        throw new IllegalStateException(("Unexpected internal result: " + m17146k).toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
    
        return 1;
     */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m17146k(Object obj, Object obj2) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f45384r;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            boolean z8 = false;
            if (obj3 instanceof InterfaceC7689k) {
                C10647a m17140e = m17140e(obj);
                if (m17140e != null) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, m17140e)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj3) {
                            break;
                        }
                    }
                    InterfaceC7689k interfaceC7689k = (InterfaceC7689k) obj3;
                    this.f45389q = obj2;
                    C10225w mo13293r = interfaceC7689k.mo13293r(C0900B.f3255a, null);
                    if (mo13293r == null) {
                        this.f45389q = AbstractC10651e.f45393d;
                        return 2;
                    }
                    interfaceC7689k.mo13294x(mo13293r);
                    return 0;
                }
                continue;
            } else {
                if (AbstractC5444k.m9023c(obj3, AbstractC10651e.f45391b) ? true : obj3 instanceof C10647a) {
                    return 3;
                }
                if (AbstractC5444k.m9023c(obj3, AbstractC10651e.f45392c)) {
                    return 2;
                }
                if (AbstractC5444k.m9023c(obj3, AbstractC10651e.f45390a)) {
                    List m7871M = AbstractC4759u.m7871M(obj);
                    while (true) {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, m7871M)) {
                            z8 = true;
                            break;
                        }
                        if (atomicReferenceFieldUpdater.get(this) != obj3) {
                            break;
                        }
                    }
                    if (z8) {
                        break;
                    }
                } else {
                    if (!(obj3 instanceof List)) {
                        throw new IllegalStateException(("Unexpected state: " + obj3).toString());
                    }
                    ArrayList m2318d1 = AbstractC1147p.m2318d1((Collection) obj3, obj);
                    while (true) {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, m2318d1)) {
                            z8 = true;
                            break;
                        }
                        if (atomicReferenceFieldUpdater.get(this) != obj3) {
                            break;
                        }
                    }
                    if (z8) {
                        break;
                    }
                }
            }
        }
    }
}
