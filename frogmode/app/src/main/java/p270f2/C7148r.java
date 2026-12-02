package p270f2;

import android.content.Context;
import android.support.v4.media.session.C6062z;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import p003A2.C0070g0;
import p095L.C2770w;
import p118N5.C3192l;
import p129P.AbstractC3489c;
import p172U1.C4719w;
import p172U1.C4724y0;
import p189W0.C5197k;
import p199X1.AbstractC5619b;
import p199X1.C5611A;
import p241b7.AbstractC6437i;
import p292h6.InterfaceC7619e;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8315N;
import p301i6.C8316O;
import p301i6.C8324X;
import p301i6.C8325Y;
import p301i6.C8354n0;

/* renamed from: f2.r */
/* loaded from: classes3.dex */
public final class C7148r implements InterfaceC7101M {

    /* renamed from: a */
    public boolean f28750a;

    /* renamed from: b */
    public int f28751b;

    /* renamed from: c */
    public final Object f28752c;

    /* renamed from: d */
    public final Object f28753d;

    /* renamed from: e */
    public Object f28754e;

    /* renamed from: f */
    public Object f28755f;

    /* renamed from: g */
    public Object f28756g;

    /* renamed from: h */
    public Object f28757h;

    /* renamed from: i */
    public Object f28758i;

    /* renamed from: j */
    public Object f28759j;

    /* renamed from: k */
    public Object f28760k;

    /* renamed from: l */
    public Object f28761l;

    /* renamed from: m */
    public Object f28762m;

    /* renamed from: n */
    public Object f28763n;

    /* renamed from: o */
    public Object f28764o;

    public C7148r(Context context, C2770w c2770w, ScheduledExecutorService scheduledExecutorService, C7111X c7111x, C7106S c7106s) {
        this.f28752c = c7111x;
        this.f28753d = c7106s;
        this.f28754e = c2770w;
        this.f28755f = new C6062z(context);
        this.f28751b = -1;
        this.f28757h = new SparseArray();
        this.f28758i = new C3192l(1, false);
        this.f28759j = new C5197k(1);
        this.f28760k = new C5197k(1);
        this.f28761l = C4724y0.f18710d;
        C7147q0 c7147q0 = new C7147q0(scheduledExecutorService, false, new C0070g0(6, c7111x));
        this.f28756g = c7147q0;
        c7147q0.m12480f(new C7140n(this, 2), true);
    }

    /* renamed from: a */
    public synchronized C8354n0 m12483a() {
        if (((C3192l) this.f28758i).m5582f() == 0) {
            C8316O c8316o = AbstractC8318Q.f35904n;
            return C8354n0.f35980q;
        }
        for (int i8 = 0; i8 < ((SparseArray) this.f28757h).size(); i8++) {
            if (((C7146q) ((SparseArray) this.f28757h).valueAt(i8)).f28741a.isEmpty()) {
                C8316O c8316o2 = AbstractC8318Q.f35904n;
                return C8354n0.f35980q;
            }
        }
        C8315N c8315n = new C8315N(4);
        C7144p c7144p = (C7144p) ((C7146q) ((SparseArray) this.f28757h).get(this.f28751b)).f28741a.element();
        c8315n.m13904a(c7144p);
        for (int i9 = 0; i9 < ((SparseArray) this.f28757h).size(); i9++) {
            if (((SparseArray) this.f28757h).keyAt(i9) != this.f28751b) {
                C7146q c7146q = (C7146q) ((SparseArray) this.f28757h).valueAt(i9);
                if (c7146q.f28741a.size() == 1 && !c7146q.f28742b) {
                    C8316O c8316o3 = AbstractC8318Q.f35904n;
                    return C8354n0.f35980q;
                }
                Iterator it = c7146q.f28741a.iterator();
                long j8 = Long.MAX_VALUE;
                C7144p c7144p2 = null;
                while (it.hasNext()) {
                    C7144p c7144p3 = (C7144p) it.next();
                    long j9 = c7144p3.f28740b.f28711b;
                    long abs = Math.abs(j9 - c7144p.f28740b.f28711b);
                    if (abs < j8) {
                        c7144p2 = c7144p3;
                        j8 = abs;
                    }
                    if (j9 > c7144p.f28740b.f28711b || (!it.hasNext() && c7146q.f28742b)) {
                        c7144p2.getClass();
                        c8315n.m13904a(c7144p2);
                        break;
                    }
                }
            }
        }
        C8354n0 m13918i = c8315n.m13918i();
        if (m13918i.f35982p == ((SparseArray) this.f28757h).size()) {
            return m13918i;
        }
        return C8354n0.f35980q;
    }

    @Override // p270f2.InterfaceC7101M
    /* renamed from: b */
    public void mo12426b(long j8) {
        ((C7147q0) this.f28756g).m12480f(new C7138m(this, j8, 0), true);
    }

    /* renamed from: c */
    public synchronized void m12484c() {
        try {
            C8354n0 m12483a = m12483a();
            if (m12483a.isEmpty()) {
                return;
            }
            C7144p c7144p = (C7144p) m12483a.get(this.f28751b);
            AbstractC8367u.m13979g(4, "initialCapacity");
            Object[] objArr = new Object[4];
            int i8 = 0;
            int i9 = 0;
            while (i8 < m12483a.f35982p) {
                C4719w c4719w = ((C7144p) m12483a.get(i8)).f28740b.f28710a;
                C5611A c5611a = new C5611A(c4719w.f18691c, c4719w.f18692d);
                int i10 = i9 + 1;
                int m13903g = AbstractC8312K.m13903g(objArr.length, i10);
                if (m13903g > objArr.length) {
                    objArr = Arrays.copyOf(objArr, m13903g);
                }
                objArr[i9] = c5611a;
                i8++;
                i9 = i10;
            }
            C4724y0 c4724y0 = (C4724y0) this.f28761l;
            C8354n0 m13920n = AbstractC8318Q.m13920n(i9, objArr);
            c4724y0.getClass();
            C5611A c5611a2 = (C5611A) m13920n.get(0);
            ((C3192l) this.f28758i).m5581e((C2770w) this.f28754e, c5611a2.f22433a, c5611a2.f22434b);
            C4719w m5584h = ((C3192l) this.f28758i).m5584h();
            long j8 = c7144p.f28740b.f28711b;
            ((C5197k) this.f28759j).m8676d(j8);
            ((C6062z) this.f28755f).m10070B(m12483a, m5584h);
            ((C5197k) this.f28760k).m8676d(AbstractC5619b.m9338k());
            C7113Z c7113z = ((C7106S) this.f28753d).f28577a;
            AbstractC3489c.m6426F(!c7113z.f28613r);
            AbstractC7128h.m12463c();
            c7113z.f28605j.add(new C7135k0(m5584h, j8));
            c7113z.f28606k.put(m5584h.f18689a, new C7112Y(this, j8));
            c7113z.m12452q();
            C7146q c7146q = (C7146q) ((SparseArray) this.f28757h).get(this.f28751b);
            m12487f(c7146q, 1);
            m12485d();
            if (this.f28750a && c7146q.f28741a.isEmpty()) {
                ((C7111X) this.f28752c).mo1252v();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: d */
    public synchronized void m12485d() {
        for (int i8 = 0; i8 < ((SparseArray) this.f28757h).size(); i8++) {
            if (((SparseArray) this.f28757h).keyAt(i8) != this.f28751b) {
                m12486e((C7146q) ((SparseArray) this.f28757h).valueAt(i8));
            }
        }
    }

    /* renamed from: e */
    public synchronized void m12486e(C7146q c7146q) {
        int m11021K;
        C7146q c7146q2 = (C7146q) ((SparseArray) this.f28757h).get(this.f28751b);
        if (c7146q2.f28741a.isEmpty() && c7146q2.f28742b) {
            m12487f(c7146q, c7146q.f28741a.size());
            return;
        }
        C7144p c7144p = (C7144p) c7146q2.f28741a.peek();
        final long j8 = c7144p != null ? c7144p.f28740b.f28711b : -9223372036854775807L;
        ArrayDeque arrayDeque = c7146q.f28741a;
        InterfaceC7619e interfaceC7619e = new InterfaceC7619e() { // from class: f2.o
            @Override // p292h6.InterfaceC7619e
            public final boolean apply(Object obj) {
                return ((C7144p) obj).f28740b.f28711b <= j8;
            }
        };
        arrayDeque.getClass();
        Iterable c8324x = new C8324X(arrayDeque, interfaceC7619e);
        if (c8324x instanceof Collection) {
            m11021K = ((Collection) c8324x).size();
        } else {
            Iterator it = c8324x.iterator();
            long j9 = 0;
            while (true) {
                C8325Y c8325y = (C8325Y) it;
                if (!c8325y.hasNext()) {
                    break;
                }
                c8325y.next();
                j9++;
            }
            m11021K = AbstractC6437i.m11021K(j9);
        }
        m12487f(c7146q, Math.max(m11021K - 1, 0));
    }

    /* renamed from: f */
    public synchronized void m12487f(C7146q c7146q, int i8) {
        for (int i9 = 0; i9 < i8; i9++) {
            C7144p c7144p = (C7144p) c7146q.f28741a.remove();
            c7144p.f28739a.mo12426b(c7144p.f28740b.f28711b);
        }
    }

    public C7148r(ContextThemeWrapper contextThemeWrapper) {
        this.f28751b = -1;
        this.f28752c = contextThemeWrapper;
        this.f28753d = (LayoutInflater) contextThemeWrapper.getSystemService("layout_inflater");
    }
}
