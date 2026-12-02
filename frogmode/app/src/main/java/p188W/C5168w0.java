package p188W;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import p001A0.C0020b;
import p004A3.C0109A;
import p004A3.C0113E;
import p020C2.C0445e;
import p041E6.C0900B;
import p041E6.C0911j;
import p043F.C0972k;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p169T7.AbstractC4587d;
import p174U3.AbstractC4759u;
import p206Y.C5707d;
import p206Y.C5709f;
import p243c0.C6444b;
import p261e0.C6928a;
import p277g0.AbstractC7354g;
import p277g0.AbstractC7361n;
import p277g0.C7350c;
import p277g0.C7355h;
import p293h7.C7625A;
import p293h7.C7691l;
import p293h7.C7698o0;
import p293h7.InterfaceC7689k;
import p293h7.InterfaceC7692l0;
import p322k7.AbstractC9502Z;
import p322k7.C9528m0;
import p384s.C10812C;

/* renamed from: W.w0 */
/* loaded from: classes.dex */
public final class C5168w0 extends AbstractC5161t {

    /* renamed from: v */
    public static final C9528m0 f20834v = AbstractC9502Z.m15748b(C6444b.f25971p);

    /* renamed from: w */
    public static final AtomicReference f20835w = new AtomicReference(Boolean.FALSE);

    /* renamed from: a */
    public final C5135g f20836a;

    /* renamed from: b */
    public final Object f20837b;

    /* renamed from: c */
    public InterfaceC7692l0 f20838c;

    /* renamed from: d */
    public Throwable f20839d;

    /* renamed from: e */
    public final ArrayList f20840e;

    /* renamed from: f */
    public Object f20841f;

    /* renamed from: g */
    public C10812C f20842g;

    /* renamed from: h */
    public final C5707d f20843h;

    /* renamed from: i */
    public final ArrayList f20844i;

    /* renamed from: j */
    public final ArrayList f20845j;

    /* renamed from: k */
    public final LinkedHashMap f20846k;

    /* renamed from: l */
    public final LinkedHashMap f20847l;

    /* renamed from: m */
    public ArrayList f20848m;

    /* renamed from: n */
    public LinkedHashSet f20849n;

    /* renamed from: o */
    public C7691l f20850o;

    /* renamed from: p */
    public C0445e f20851p;

    /* renamed from: q */
    public boolean f20852q;

    /* renamed from: r */
    public final C9528m0 f20853r;

    /* renamed from: s */
    public final C7698o0 f20854s;

    /* renamed from: t */
    public final InterfaceC2723j f20855t;

    /* renamed from: u */
    public final C5112U f20856u;

    public C5168w0(InterfaceC2723j interfaceC2723j) {
        C5135g c5135g = new C5135g(new C0020b(21, this));
        this.f20836a = c5135g;
        this.f20837b = new Object();
        this.f20840e = new ArrayList();
        this.f20842g = new C10812C();
        this.f20843h = new C5707d(new C5165v[16]);
        this.f20844i = new ArrayList();
        this.f20845j = new ArrayList();
        this.f20846k = new LinkedHashMap();
        this.f20847l = new LinkedHashMap();
        this.f20853r = AbstractC9502Z.m15748b(EnumC5156q0.f20769o);
        C7698o0 c7698o0 = new C7698o0((InterfaceC7692l0) interfaceC2723j.mo3363z(C7625A.f31439n));
        c7698o0.mo13205q(new C0109A(17, this));
        this.f20854s = c7698o0;
        this.f20855t = interfaceC2723j.mo3362t(c5135g).mo3362t(c7698o0);
        this.f20856u = new C5112U(8);
    }

    /* renamed from: D */
    public static final void m8633D(ArrayList arrayList, C5168w0 c5168w0, C5165v c5165v) {
        arrayList.clear();
        synchronized (c5168w0.f20837b) {
            Iterator it = c5168w0.f20845j.iterator();
            while (it.hasNext()) {
                AbstractC5118X abstractC5118X = (AbstractC5118X) it.next();
                if (abstractC5118X.m8383a().equals(c5165v)) {
                    arrayList.add(abstractC5118X);
                    it.remove();
                }
            }
        }
    }

    /* renamed from: p */
    public static final Object m8634p(C5168w0 c5168w0, C5166v0 c5166v0) {
        C7691l c7691l;
        if (c5168w0.m8651z()) {
            return C0900B.f3255a;
        }
        C7691l c7691l2 = new C7691l(1, AbstractC4759u.m7870L(c5166v0));
        c7691l2.m13310u();
        synchronized (c5168w0.f20837b) {
            if (c5168w0.m8651z()) {
                c7691l = c7691l2;
            } else {
                c5168w0.f20850o = c7691l2;
                c7691l = null;
            }
        }
        if (c7691l != null) {
            c7691l.mo623k(C0900B.f3255a);
        }
        Object m13309t = c7691l2.m13309t();
        return m13309t == EnumC2975a.f10724m ? m13309t : C0900B.f3255a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: q */
    public static final void m8635q(C5168w0 c5168w0) {
        int i8;
        C1157z c1157z;
        synchronized (c5168w0.f20837b) {
            try {
                if (c5168w0.f20846k.isEmpty()) {
                    c1157z = C1157z.f3959m;
                } else {
                    ArrayList m2355r0 = AbstractC1149r.m2355r0(c5168w0.f20846k.values());
                    c5168w0.f20846k.clear();
                    ArrayList arrayList = new ArrayList(m2355r0.size());
                    int size = m2355r0.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        AbstractC5118X abstractC5118X = (AbstractC5118X) m2355r0.get(i9);
                        arrayList.add(new C0911j(abstractC5118X, c5168w0.f20847l.get(abstractC5118X)));
                    }
                    c5168w0.f20847l.clear();
                    c1157z = arrayList;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int size2 = c1157z.size();
        for (i8 = 0; i8 < size2; i8++) {
            C0911j c0911j = (C0911j) c1157z.get(i8);
        }
    }

    /* renamed from: r */
    public static final boolean m8636r(C5168w0 c5168w0) {
        boolean m8650y;
        synchronized (c5168w0.f20837b) {
            m8650y = c5168w0.m8650y();
        }
        return m8650y;
    }

    /* renamed from: s */
    public static final C5165v m8637s(C5168w0 c5168w0, C5165v c5165v, C10812C c10812c) {
        LinkedHashSet linkedHashSet;
        C7350c mo12676C;
        if (!c5165v.f20805C.f20729E && !c5165v.f20806D && ((linkedHashSet = c5168w0.f20849n) == null || !linkedHashSet.contains(c5165v))) {
            C0109A c0109a = new C0109A(18, c5165v);
            C0113E c0113e = new C0113E(c5165v, 16, c10812c);
            AbstractC7354g m12721k = AbstractC7361n.m12721k();
            C7350c c7350c = m12721k instanceof C7350c ? (C7350c) m12721k : null;
            if (c7350c == null || (mo12676C = c7350c.mo12676C(c0109a, c0113e)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                AbstractC7354g m12705j = mo12676C.m12705j();
                if (c10812c != null) {
                    try {
                        if (c10812c.m17358h()) {
                            C0972k c0972k = new C0972k(c10812c, 4, c5165v);
                            C5155q c5155q = c5165v.f20805C;
                            if (c5155q.f20729E) {
                                AbstractC5157r.m8546A("Preparing a composition while composing is not supported");
                                throw null;
                            }
                            c5155q.f20729E = true;
                            try {
                                c0972k.mo15a();
                                c5155q.f20729E = false;
                            } catch (Throwable th) {
                                c5155q.f20729E = false;
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        AbstractC7354g.m12703p(m12705j);
                        throw th2;
                    }
                }
                boolean m8627u = c5165v.m8627u();
                AbstractC7354g.m12703p(m12705j);
                if (m8627u) {
                    return c5165v;
                }
            } finally {
                m8640v(mo12676C);
            }
        }
        return null;
    }

    /* renamed from: t */
    public static final boolean m8638t(C5168w0 c5168w0) {
        List m8641A;
        synchronized (c5168w0.f20837b) {
            boolean z8 = true;
            if (c5168w0.f20842g.m17357g()) {
                if (!c5168w0.f20843h.m9512l() && !c5168w0.m8650y()) {
                    z8 = false;
                }
                return z8;
            }
            C5709f c5709f = new C5709f(c5168w0.f20842g);
            c5168w0.f20842g = new C10812C();
            synchronized (c5168w0.f20837b) {
                m8641A = c5168w0.m8641A();
            }
            try {
                int size = m8641A.size();
                for (int i8 = 0; i8 < size; i8++) {
                    ((C5165v) m8641A.get(i8)).m8628v(c5709f);
                    if (((EnumC5156q0) c5168w0.f20853r.getValue()).compareTo(EnumC5156q0.f20768n) <= 0) {
                        break;
                    }
                }
                synchronized (c5168w0.f20837b) {
                    c5168w0.f20842g = new C10812C();
                }
                synchronized (c5168w0.f20837b) {
                    if (c5168w0.m8649x() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    if (!c5168w0.f20843h.m9512l() && !c5168w0.m8650y()) {
                        z8 = false;
                    }
                }
                return z8;
            } catch (Throwable th) {
                synchronized (c5168w0.f20837b) {
                    C10812C c10812c = c5168w0.f20842g;
                    c10812c.getClass();
                    for (Object obj : c5709f) {
                        c10812c.f46015b[c10812c.m17354d(obj)] = obj;
                    }
                    throw th;
                }
            }
        }
    }

    /* renamed from: u */
    public static final void m8639u(C5168w0 c5168w0, InterfaceC7692l0 interfaceC7692l0) {
        synchronized (c5168w0.f20837b) {
            Throwable th = c5168w0.f20839d;
            if (th != null) {
                throw th;
            }
            if (((EnumC5156q0) c5168w0.f20853r.getValue()).compareTo(EnumC5156q0.f20768n) <= 0) {
                throw new IllegalStateException("Recomposer shut down");
            }
            if (c5168w0.f20838c != null) {
                throw new IllegalStateException("Recomposer already running");
            }
            c5168w0.f20838c = interfaceC7692l0;
            c5168w0.m8649x();
        }
    }

    /* renamed from: v */
    public static void m8640v(C7350c c7350c) {
        try {
            if (c7350c.mo12693v() instanceof C7355h) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
        } finally {
            c7350c.mo12678c();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* renamed from: A */
    public final List m8641A() {
        Object obj = this.f20841f;
        ?? r02 = obj;
        if (obj == null) {
            ArrayList arrayList = this.f20840e;
            RandomAccess arrayList2 = arrayList.isEmpty() ? C1157z.f3959m : new ArrayList(arrayList);
            this.f20841f = arrayList2;
            r02 = arrayList2;
        }
        return r02;
    }

    /* renamed from: B */
    public final void m8642B() {
        synchronized (this.f20837b) {
            this.f20852q = true;
        }
    }

    /* renamed from: C */
    public final void m8643C(C5165v c5165v) {
        synchronized (this.f20837b) {
            ArrayList arrayList = this.f20845j;
            int size = arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                if (((AbstractC5118X) arrayList.get(i8)).m8383a().equals(c5165v)) {
                    ArrayList arrayList2 = new ArrayList();
                    m8633D(arrayList2, this, c5165v);
                    while (!arrayList2.isEmpty()) {
                        m8644E(arrayList2, null);
                        m8633D(arrayList2, this, c5165v);
                    }
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c6, code lost:
    
        r1 = r7.size();
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00cb, code lost:
    
        if (r6 >= r1) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d5, code lost:
    
        if (((p041E6.C0911j) r7.get(r6)).f3269n == null) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d7, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00da, code lost:
    
        r1 = new java.util.ArrayList(r7.size());
        r6 = r7.size();
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e8, code lost:
    
        if (r8 >= r6) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ea, code lost:
    
        r9 = (p041E6.C0911j) r7.get(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00f2, code lost:
    
        if (r9.f3269n != null) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f4, code lost:
    
        r9 = (p188W.AbstractC5118X) r9.f3268m;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00fb, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00fe, code lost:
    
        r6 = r13.f20837b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0100, code lost:
    
        monitor-enter(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0101, code lost:
    
        p050F6.AbstractC1154w.m2361v0(r13.f20845j, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0106, code lost:
    
        monitor-exit(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0107, code lost:
    
        r1 = new java.util.ArrayList(r7.size());
        r6 = r7.size();
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0115, code lost:
    
        if (r8 >= r6) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0117, code lost:
    
        r9 = r7.get(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0120, code lost:
    
        if (((p041E6.C0911j) r9).f3269n == null) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0122, code lost:
    
        r1.add(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0125, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0128, code lost:
    
        r7 = r1;
     */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List m8644E(List list, C10812C c10812c) {
        C7350c mo12676C;
        ArrayList arrayList;
        HashMap hashMap = new HashMap(list.size());
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            Object obj = list.get(i8);
            C5165v m8383a = ((AbstractC5118X) obj).m8383a();
            Object obj2 = hashMap.get(m8383a);
            if (obj2 == null) {
                obj2 = new ArrayList();
                hashMap.put(m8383a, obj2);
            }
            ((ArrayList) obj2).add(obj);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            C5165v c5165v = (C5165v) entry.getKey();
            List list2 = (List) entry.getValue();
            AbstractC5157r.m8575b0(!c5165v.f20805C.f20729E);
            C0109A c0109a = new C0109A(18, c5165v);
            C0113E c0113e = new C0113E(c5165v, 16, c10812c);
            AbstractC7354g m12721k = AbstractC7361n.m12721k();
            C7350c c7350c = m12721k instanceof C7350c ? (C7350c) m12721k : null;
            if (c7350c == null || (mo12676C = c7350c.mo12676C(c0109a, c0113e)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                AbstractC7354g m12705j = mo12676C.m12705j();
                try {
                    synchronized (this.f20837b) {
                        arrayList = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i9 = 0; i9 < size2; i9++) {
                            AbstractC5118X abstractC5118X = (AbstractC5118X) list2.get(i9);
                            LinkedHashMap linkedHashMap = this.f20846k;
                            abstractC5118X.getClass();
                            arrayList.add(new C0911j(abstractC5118X, AbstractC4587d.m7635M(linkedHashMap)));
                        }
                    }
                    int size3 = arrayList.size();
                    int i10 = 0;
                    while (true) {
                        if (i10 >= size3) {
                            break;
                        }
                        if (((C0911j) arrayList.get(i10)).f3269n != null) {
                            break;
                        }
                        i10++;
                    }
                    c5165v.m8621o(arrayList);
                    AbstractC7354g.m12703p(m12705j);
                } catch (Throwable th) {
                    AbstractC7354g.m12703p(m12705j);
                    throw th;
                }
            } finally {
                m8640v(mo12676C);
            }
        }
        return AbstractC1147p.m2332r1(hashMap.keySet());
    }

    /* renamed from: F */
    public final void m8645F(Exception exc, C5165v c5165v) {
        int i8 = 29;
        if (!((Boolean) f20835w.get()).booleanValue() || (exc instanceof C5143k)) {
            synchronized (this.f20837b) {
                C0445e c0445e = this.f20851p;
                if (c0445e != null) {
                    throw c0445e.m1062F();
                }
                this.f20851p = new C0445e(i8, exc);
            }
            throw exc;
        }
        synchronized (this.f20837b) {
            int i9 = AbstractC5125b.f20660b;
            Log.e("ComposeInternal", "Error was captured in composition while live edit was enabled.", exc);
            this.f20844i.clear();
            this.f20843h.m9507g();
            this.f20842g = new C10812C();
            this.f20845j.clear();
            this.f20846k.clear();
            this.f20847l.clear();
            this.f20851p = new C0445e(i8, exc);
            if (c5165v != null) {
                m8646G(c5165v);
            }
            m8649x();
        }
    }

    /* renamed from: G */
    public final void m8646G(C5165v c5165v) {
        ArrayList arrayList = this.f20848m;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f20848m = arrayList;
        }
        if (!arrayList.contains(c5165v)) {
            arrayList.add(c5165v);
        }
        this.f20840e.remove(c5165v);
        this.f20841f = null;
    }

    /* renamed from: H */
    public final void m8647H() {
        InterfaceC7689k interfaceC7689k;
        synchronized (this.f20837b) {
            if (this.f20852q) {
                this.f20852q = false;
                interfaceC7689k = m8649x();
            } else {
                interfaceC7689k = null;
            }
        }
        if (interfaceC7689k != null) {
            ((C7691l) interfaceC7689k).mo623k(C0900B.f3255a);
        }
    }

    @Override // p188W.AbstractC5161t
    /* renamed from: a */
    public final void mo8458a(C5165v c5165v, C6928a c6928a) {
        C7350c mo12676C;
        boolean z8 = c5165v.f20805C.f20729E;
        try {
            C0109A c0109a = new C0109A(18, c5165v);
            C0113E c0113e = new C0113E(c5165v, 16, null);
            AbstractC7354g m12721k = AbstractC7361n.m12721k();
            C7350c c7350c = m12721k instanceof C7350c ? (C7350c) m12721k : null;
            if (c7350c == null || (mo12676C = c7350c.mo12676C(c0109a, c0113e)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                AbstractC7354g m12705j = mo12676C.m12705j();
                try {
                    c5165v.m8615i(c6928a);
                    if (!z8) {
                        AbstractC7361n.m12721k().mo12687m();
                    }
                    synchronized (this.f20837b) {
                        if (((EnumC5156q0) this.f20853r.getValue()).compareTo(EnumC5156q0.f20768n) > 0 && !m8641A().contains(c5165v)) {
                            this.f20840e.add(c5165v);
                            this.f20841f = null;
                        }
                    }
                    try {
                        m8643C(c5165v);
                        try {
                            c5165v.m8610d();
                            c5165v.m8612f();
                            if (z8) {
                                return;
                            }
                            AbstractC7361n.m12721k().mo12687m();
                        } catch (Exception e3) {
                            m8645F(e3, null);
                        }
                    } catch (Exception e8) {
                        m8645F(e8, c5165v);
                    }
                } finally {
                    AbstractC7354g.m12703p(m12705j);
                }
            } finally {
                m8640v(mo12676C);
            }
        } catch (Exception e9) {
            m8645F(e9, c5165v);
        }
    }

    @Override // p188W.AbstractC5161t
    /* renamed from: c */
    public final boolean mo8460c() {
        return ((Boolean) f20835w.get()).booleanValue();
    }

    @Override // p188W.AbstractC5161t
    /* renamed from: d */
    public final boolean mo8461d() {
        return false;
    }

    @Override // p188W.AbstractC5161t
    /* renamed from: e */
    public final boolean mo8462e() {
        return false;
    }

    @Override // p188W.AbstractC5161t
    /* renamed from: g */
    public final int mo8464g() {
        return 1000;
    }

    @Override // p188W.AbstractC5161t
    /* renamed from: h */
    public final InterfaceC2723j mo8465h() {
        return this.f20855t;
    }

    @Override // p188W.AbstractC5161t
    /* renamed from: i */
    public final void mo8466i(C5165v c5165v) {
        InterfaceC7689k interfaceC7689k;
        synchronized (this.f20837b) {
            if (this.f20843h.m9508h(c5165v)) {
                interfaceC7689k = null;
            } else {
                this.f20843h.m9502b(c5165v);
                interfaceC7689k = m8649x();
            }
        }
        if (interfaceC7689k != null) {
            ((C7691l) interfaceC7689k).mo623k(C0900B.f3255a);
        }
    }

    @Override // p188W.AbstractC5161t
    /* renamed from: l */
    public final void mo8469l(C5165v c5165v) {
        synchronized (this.f20837b) {
            try {
                LinkedHashSet linkedHashSet = this.f20849n;
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    this.f20849n = linkedHashSet;
                }
                linkedHashSet.add(c5165v);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p188W.AbstractC5161t
    /* renamed from: o */
    public final void mo8472o(C5165v c5165v) {
        synchronized (this.f20837b) {
            this.f20840e.remove(c5165v);
            this.f20841f = null;
            this.f20843h.m9513m(c5165v);
            this.f20844i.remove(c5165v);
        }
    }

    /* renamed from: w */
    public final void m8648w() {
        synchronized (this.f20837b) {
            if (((EnumC5156q0) this.f20853r.getValue()).compareTo(EnumC5156q0.f20771q) >= 0) {
                C9528m0 c9528m0 = this.f20853r;
                EnumC5156q0 enumC5156q0 = EnumC5156q0.f20768n;
                c9528m0.getClass();
                c9528m0.m15773k(null, enumC5156q0);
            }
        }
        this.f20854s.mo13203c(null);
    }

    /* renamed from: x */
    public final InterfaceC7689k m8649x() {
        C9528m0 c9528m0 = this.f20853r;
        int compareTo = ((EnumC5156q0) c9528m0.getValue()).compareTo(EnumC5156q0.f20768n);
        ArrayList arrayList = this.f20845j;
        ArrayList arrayList2 = this.f20844i;
        C5707d c5707d = this.f20843h;
        if (compareTo <= 0) {
            this.f20840e.clear();
            this.f20841f = C1157z.f3959m;
            this.f20842g = new C10812C();
            c5707d.m9507g();
            arrayList2.clear();
            arrayList.clear();
            this.f20848m = null;
            C7691l c7691l = this.f20850o;
            if (c7691l != null) {
                c7691l.mo13292o(null);
            }
            this.f20850o = null;
            this.f20851p = null;
            return null;
        }
        C0445e c0445e = this.f20851p;
        EnumC5156q0 enumC5156q0 = EnumC5156q0.f20772r;
        EnumC5156q0 enumC5156q02 = EnumC5156q0.f20769o;
        if (c0445e == null) {
            if (this.f20838c == null) {
                this.f20842g = new C10812C();
                c5707d.m9507g();
                if (m8650y()) {
                    enumC5156q02 = EnumC5156q0.f20770p;
                }
            } else {
                enumC5156q02 = (c5707d.m9512l() || this.f20842g.m17358h() || !arrayList2.isEmpty() || !arrayList.isEmpty() || m8650y()) ? enumC5156q0 : EnumC5156q0.f20771q;
            }
        }
        c9528m0.getClass();
        c9528m0.m15773k(null, enumC5156q02);
        if (enumC5156q02 != enumC5156q0) {
            return null;
        }
        C7691l c7691l2 = this.f20850o;
        this.f20850o = null;
        return c7691l2;
    }

    /* renamed from: y */
    public final boolean m8650y() {
        return (this.f20852q || this.f20836a.f20673r.get() == 0) ? false : true;
    }

    /* renamed from: z */
    public final boolean m8651z() {
        boolean z8;
        synchronized (this.f20837b) {
            if (!this.f20842g.m17358h() && !this.f20843h.m9512l()) {
                z8 = m8650y();
            }
        }
        return z8;
    }

    @Override // p188W.AbstractC5161t
    /* renamed from: j */
    public final void mo8467j(Set set) {
    }
}
