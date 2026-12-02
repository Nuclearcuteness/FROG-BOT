package p118N5;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.support.v4.media.session.C6062z;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.AbstractC6568a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import p008B.AbstractC0203L;
import p020C2.C0445e;
import p037E2.RunnableC0732n;
import p083J5.RunnableC1948t;
import p085J7.AbstractC1965l;
import p091K4.C2385c7;
import p095L.C2770w;
import p101L5.C2959a;
import p101L5.C2961c;
import p101L5.C2962d;
import p110M5.AbstractC3087f;
import p110M5.C3094m;
import p110M5.InterfaceC3084c;
import p110M5.InterfaceC3088g;
import p110M5.InterfaceC3089h;
import p134P5.AbstractC3556s;
import p134P5.C3540c;
import p134P5.C3545h;
import p151R5.C3988c;
import p220Z5.HandlerC5847e;
import p265e6.C7032a;
import p274f6.C7320a;
import p283g6.C7516d;
import p384s.C10825e;
import p384s.C10826f;
import p403u3.C11272S;

/* renamed from: N5.p */
/* loaded from: classes3.dex */
public final class C3196p implements InterfaceC3088g, InterfaceC3089h {

    /* renamed from: f */
    public final InterfaceC3084c f11536f;

    /* renamed from: g */
    public final C3182b f11537g;

    /* renamed from: h */
    public final C11272S f11538h;

    /* renamed from: k */
    public final int f11541k;

    /* renamed from: l */
    public final BinderC3178A f11542l;

    /* renamed from: m */
    public boolean f11543m;

    /* renamed from: q */
    public final /* synthetic */ C3185e f11547q;

    /* renamed from: e */
    public final LinkedList f11535e = new LinkedList();

    /* renamed from: i */
    public final HashSet f11539i = new HashSet();

    /* renamed from: j */
    public final HashMap f11540j = new HashMap();

    /* renamed from: n */
    public final ArrayList f11544n = new ArrayList();

    /* renamed from: o */
    public C2959a f11545o = null;

    /* renamed from: p */
    public int f11546p = 0;

    public C3196p(C3185e c3185e, AbstractC3087f abstractC3087f) {
        this.f11547q = c3185e;
        Looper looper = c3185e.f11524y.getLooper();
        C6062z m5470a = abstractC3087f.m5470a();
        C3540c c3540c = new C3540c((C10826f) m5470a.f24121n, (String) m5470a.f24122o, (String) m5470a.f24123p);
        AbstractC1965l abstractC1965l = (AbstractC1965l) abstractC3087f.f11102c.f47926n;
        AbstractC3556s.m6544e(abstractC1965l);
        InterfaceC3084c mo1933i = abstractC1965l.mo1933i(abstractC3087f.f11100a, looper, c3540c, abstractC3087f.f11103d, this, this);
        String str = abstractC3087f.f11101b;
        if (str != null && (mo1933i instanceof AbstractC6568a)) {
            ((AbstractC6568a) mo1933i).f26718E = str;
        }
        if (str != null && (mo1933i instanceof AbstractServiceConnectionC3190j)) {
            AbstractC0203L.m524y(mo1933i);
            throw null;
        }
        this.f11536f = mo1933i;
        this.f11537g = abstractC3087f.f11104e;
        this.f11538h = new C11272S(12);
        this.f11541k = abstractC3087f.f11106g;
        if (!mo1933i.mo5465H()) {
            this.f11542l = null;
            return;
        }
        Context context = c3185e.f11516q;
        HandlerC5847e handlerC5847e = c3185e.f11524y;
        C6062z m5470a2 = abstractC3087f.m5470a();
        this.f11542l = new BinderC3178A(context, handlerC5847e, new C3540c((C10826f) m5470a2.f24121n, (String) m5470a2.f24122o, (String) m5470a2.f24123p));
    }

    @Override // p110M5.InterfaceC3089h
    /* renamed from: D0 */
    public final void mo5475D0(C2959a c2959a) {
        m5597m(c2959a, null);
    }

    @Override // p110M5.InterfaceC3088g
    /* renamed from: W */
    public final void mo5473W(int i8) {
        Looper myLooper = Looper.myLooper();
        C3185e c3185e = this.f11547q;
        if (myLooper == c3185e.f11524y.getLooper()) {
            m5591g(i8);
        } else {
            c3185e.f11524y.post(new RunnableC1948t(this, i8, 1));
        }
    }

    /* renamed from: a */
    public final C2961c m5585a(C2961c[] c2961cArr) {
        if (c2961cArr == null || c2961cArr.length == 0) {
            return null;
        }
        C2961c[] mo5460B = this.f11536f.mo5460B();
        if (mo5460B == null) {
            mo5460B = new C2961c[0];
        }
        C10825e c10825e = new C10825e(mo5460B.length);
        for (C2961c c2961c : mo5460B) {
            c10825e.put(c2961c.f10698m, Long.valueOf(c2961c.m5234b()));
        }
        for (C2961c c2961c2 : c2961cArr) {
            Long l8 = (Long) c10825e.get(c2961c2.f10698m);
            if (l8 == null || l8.longValue() < c2961c2.m5234b()) {
                return c2961c2;
            }
        }
        return null;
    }

    /* renamed from: b */
    public final void m5586b(C2959a c2959a) {
        HashSet hashSet = this.f11539i;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
        } else {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (AbstractC3556s.m6547h(c2959a, C2959a.f10690q)) {
                this.f11536f.mo5461C();
            }
            throw null;
        }
    }

    /* renamed from: c */
    public final void m5587c(Status status) {
        AbstractC3556s.m6540a(this.f11547q.f11524y);
        m5588d(status, null, false);
    }

    /* renamed from: d */
    public final void m5588d(Status status, RuntimeException runtimeException, boolean z8) {
        AbstractC3556s.m6540a(this.f11547q.f11524y);
        if ((status == null) == (runtimeException == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.f11535e.iterator();
        while (it.hasNext()) {
            AbstractC3201u abstractC3201u = (AbstractC3201u) it.next();
            if (!z8 || abstractC3201u.f11558a == 2) {
                if (status != null) {
                    abstractC3201u.mo5561c(status);
                } else {
                    abstractC3201u.mo5562d(runtimeException);
                }
                it.remove();
            }
        }
    }

    /* renamed from: e */
    public final void m5589e() {
        LinkedList linkedList = this.f11535e;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            AbstractC3201u abstractC3201u = (AbstractC3201u) arrayList.get(i8);
            if (!this.f11536f.mo5466v()) {
                return;
            }
            if (m5593i(abstractC3201u)) {
                linkedList.remove(abstractC3201u);
            }
        }
    }

    /* renamed from: f */
    public final void m5590f() {
        InterfaceC3084c interfaceC3084c = this.f11536f;
        C3185e c3185e = this.f11547q;
        AbstractC3556s.m6540a(c3185e.f11524y);
        this.f11545o = null;
        m5586b(C2959a.f10690q);
        if (this.f11543m) {
            HandlerC5847e handlerC5847e = c3185e.f11524y;
            C3182b c3182b = this.f11537g;
            handlerC5847e.removeMessages(11, c3182b);
            c3185e.f11524y.removeMessages(9, c3182b);
            this.f11543m = false;
        }
        Iterator it = this.f11540j.values().iterator();
        while (it.hasNext()) {
            C3205y c3205y = (C3205y) it.next();
            if (m5585a((C2961c[]) c3205y.f11571a.f24122o) != null) {
                it.remove();
            } else {
                try {
                    C6062z c6062z = c3205y.f11571a;
                    ((C0445e) ((C2385c7) c6062z.f24123p).f8648n).accept(interfaceC3084c, new C7516d());
                } catch (DeadObjectException unused) {
                    mo5473W(3);
                    interfaceC3084c.mo5468x("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException unused2) {
                    it.remove();
                }
            }
        }
        m5589e();
        m5592h();
    }

    /* renamed from: g */
    public final void m5591g(int i8) {
        C3185e c3185e = this.f11547q;
        AbstractC3556s.m6540a(c3185e.f11524y);
        this.f11545o = null;
        this.f11543m = true;
        String mo5462D = this.f11536f.mo5462D();
        C11272S c11272s = this.f11538h;
        c11272s.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i8 == 1) {
            sb.append(" due to service disconnection.");
        } else if (i8 == 3) {
            sb.append(" due to dead object exception.");
        }
        if (mo5462D != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(mo5462D);
        }
        c11272s.m18517X(true, new Status(20, sb.toString(), null, null));
        HandlerC5847e handlerC5847e = c3185e.f11524y;
        C3182b c3182b = this.f11537g;
        handlerC5847e.sendMessageDelayed(Message.obtain(handlerC5847e, 9, c3182b), 5000L);
        HandlerC5847e handlerC5847e2 = c3185e.f11524y;
        handlerC5847e2.sendMessageDelayed(Message.obtain(handlerC5847e2, 11, c3182b), 120000L);
        ((SparseIntArray) c3185e.f11518s.f9798n).clear();
        Iterator it = this.f11540j.values().iterator();
        while (it.hasNext()) {
            ((C3205y) it.next()).getClass();
        }
    }

    /* renamed from: h */
    public final void m5592h() {
        C3185e c3185e = this.f11547q;
        HandlerC5847e handlerC5847e = c3185e.f11524y;
        C3182b c3182b = this.f11537g;
        handlerC5847e.removeMessages(12, c3182b);
        HandlerC5847e handlerC5847e2 = c3185e.f11524y;
        handlerC5847e2.sendMessageDelayed(handlerC5847e2.obtainMessage(12, c3182b), c3185e.f11512m);
    }

    /* renamed from: i */
    public final boolean m5593i(AbstractC3201u abstractC3201u) {
        if (abstractC3201u != null) {
            C2961c m5585a = m5585a(abstractC3201u.mo5560b(this));
            if (m5585a != null) {
                Log.w("GoogleApiManager", this.f11536f.getClass().getName() + " could not execute call because it requires feature (" + m5585a.f10698m + ", " + m5585a.m5234b() + ").");
                if (!this.f11547q.f11525z || !abstractC3201u.mo5559a(this)) {
                    abstractC3201u.mo5562d(new C3094m(m5585a));
                    return true;
                }
                C3197q c3197q = new C3197q(this.f11537g, m5585a);
                int indexOf = this.f11544n.indexOf(c3197q);
                if (indexOf >= 0) {
                    C3197q c3197q2 = (C3197q) this.f11544n.get(indexOf);
                    this.f11547q.f11524y.removeMessages(15, c3197q2);
                    HandlerC5847e handlerC5847e = this.f11547q.f11524y;
                    handlerC5847e.sendMessageDelayed(Message.obtain(handlerC5847e, 15, c3197q2), 5000L);
                } else {
                    this.f11544n.add(c3197q);
                    HandlerC5847e handlerC5847e2 = this.f11547q.f11524y;
                    handlerC5847e2.sendMessageDelayed(Message.obtain(handlerC5847e2, 15, c3197q), 5000L);
                    HandlerC5847e handlerC5847e3 = this.f11547q.f11524y;
                    handlerC5847e3.sendMessageDelayed(Message.obtain(handlerC5847e3, 16, c3197q), 120000L);
                    C2959a c2959a = new C2959a(2, null);
                    if (!m5594j(c2959a)) {
                        this.f11547q.m5571b(c2959a, this.f11541k);
                    }
                }
                return false;
            }
            InterfaceC3084c interfaceC3084c = this.f11536f;
            abstractC3201u.mo5564f(this.f11538h, interfaceC3084c.mo5465H());
            try {
                abstractC3201u.mo5563e(this);
                return true;
            } catch (DeadObjectException unused) {
                mo5473W(1);
                interfaceC3084c.mo5468x("DeadObjectException thrown while running ApiCallRunner.");
            }
        } else {
            InterfaceC3084c interfaceC3084c2 = this.f11536f;
            abstractC3201u.mo5564f(this.f11538h, interfaceC3084c2.mo5465H());
            try {
                abstractC3201u.mo5563e(this);
                return true;
            } catch (DeadObjectException unused2) {
                mo5473W(1);
                interfaceC3084c2.mo5468x("DeadObjectException thrown while running ApiCallRunner.");
            }
        }
        return true;
    }

    /* renamed from: j */
    public final boolean m5594j(C2959a c2959a) {
        synchronized (C3185e.f11510C) {
            this.f11547q.getClass();
        }
        return false;
    }

    /* renamed from: k */
    public final void m5595k() {
        C3185e c3185e = this.f11547q;
        AbstractC3556s.m6540a(c3185e.f11524y);
        InterfaceC3084c interfaceC3084c = this.f11536f;
        if (interfaceC3084c.mo5466v() || interfaceC3084c.mo5459A()) {
            return;
        }
        try {
            C2770w c2770w = c3185e.f11518s;
            Context context = c3185e.f11516q;
            c2770w.getClass();
            AbstractC3556s.m6544e(context);
            int mo4021z = interfaceC3084c.mo4021z();
            SparseIntArray sparseIntArray = (SparseIntArray) c2770w.f9798n;
            int i8 = sparseIntArray.get(mo4021z, -1);
            if (i8 == -1) {
                i8 = 0;
                int i9 = 0;
                while (true) {
                    if (i9 >= sparseIntArray.size()) {
                        i8 = -1;
                        break;
                    }
                    int keyAt = sparseIntArray.keyAt(i9);
                    if (keyAt > mo4021z && sparseIntArray.get(keyAt) == 0) {
                        break;
                    } else {
                        i9++;
                    }
                }
                if (i8 == -1) {
                    i8 = ((C2962d) c2770w.f9799o).m5242b(context, mo4021z);
                }
                sparseIntArray.put(mo4021z, i8);
            }
            if (i8 != 0) {
                C2959a c2959a = new C2959a(i8, null);
                Log.w("GoogleApiManager", "The service for " + interfaceC3084c.getClass().getName() + " is not available: " + c2959a.toString());
                m5597m(c2959a, null);
                return;
            }
            C3198r c3198r = new C3198r(c3185e, interfaceC3084c, this.f11537g);
            if (interfaceC3084c.mo5465H()) {
                BinderC3178A binderC3178A = this.f11542l;
                AbstractC3556s.m6544e(binderC3178A);
                C7320a c7320a = binderC3178A.f11491k;
                if (c7320a != null) {
                    c7320a.mo4023F();
                }
                Integer valueOf = Integer.valueOf(System.identityHashCode(binderC3178A));
                C3540c c3540c = binderC3178A.f11490j;
                c3540c.f12848r = valueOf;
                HandlerC5847e handlerC5847e = binderC3178A.f11487g;
                binderC3178A.f11491k = (C7320a) binderC3178A.f11488h.mo1933i(binderC3178A.f11486f, handlerC5847e.getLooper(), c3540c, (C7032a) c3540c.f12847q, binderC3178A, binderC3178A);
                binderC3178A.f11492l = c3198r;
                Set set = binderC3178A.f11489i;
                if (set == null || set.isEmpty()) {
                    handlerC5847e.post(new RunnableC0732n(10, binderC3178A));
                } else {
                    C7320a c7320a2 = binderC3178A.f11491k;
                    c7320a2.getClass();
                    c7320a2.mo5464G(new C3545h(c7320a2));
                }
            }
            try {
                interfaceC3084c.mo5464G(c3198r);
            } catch (SecurityException e3) {
                m5597m(new C2959a(10), e3);
            }
        } catch (IllegalStateException e8) {
            m5597m(new C2959a(10), e8);
        }
    }

    @Override // p110M5.InterfaceC3088g
    /* renamed from: k0 */
    public final void mo5474k0() {
        Looper myLooper = Looper.myLooper();
        C3185e c3185e = this.f11547q;
        if (myLooper == c3185e.f11524y.getLooper()) {
            m5590f();
        } else {
            c3185e.f11524y.post(new RunnableC0732n(8, this));
        }
    }

    /* renamed from: l */
    public final void m5596l(AbstractC3201u abstractC3201u) {
        AbstractC3556s.m6540a(this.f11547q.f11524y);
        boolean mo5466v = this.f11536f.mo5466v();
        LinkedList linkedList = this.f11535e;
        if (mo5466v) {
            if (m5593i(abstractC3201u)) {
                m5592h();
                return;
            } else {
                linkedList.add(abstractC3201u);
                return;
            }
        }
        linkedList.add(abstractC3201u);
        C2959a c2959a = this.f11545o;
        if (c2959a == null || c2959a.f10692n == 0 || c2959a.f10693o == null) {
            m5595k();
        } else {
            m5597m(c2959a, null);
        }
    }

    /* renamed from: m */
    public final void m5597m(C2959a c2959a, RuntimeException runtimeException) {
        C7320a c7320a;
        AbstractC3556s.m6540a(this.f11547q.f11524y);
        BinderC3178A binderC3178A = this.f11542l;
        if (binderC3178A != null && (c7320a = binderC3178A.f11491k) != null) {
            c7320a.mo4023F();
        }
        AbstractC3556s.m6540a(this.f11547q.f11524y);
        this.f11545o = null;
        ((SparseIntArray) this.f11547q.f11518s.f9798n).clear();
        m5586b(c2959a);
        if ((this.f11536f instanceof C3988c) && c2959a.f10692n != 24) {
            C3185e c3185e = this.f11547q;
            c3185e.f11513n = true;
            HandlerC5847e handlerC5847e = c3185e.f11524y;
            handlerC5847e.sendMessageDelayed(handlerC5847e.obtainMessage(19), 300000L);
        }
        if (c2959a.f10692n == 4) {
            m5587c(C3185e.f11509B);
            return;
        }
        if (this.f11535e.isEmpty()) {
            this.f11545o = c2959a;
            return;
        }
        if (runtimeException != null) {
            AbstractC3556s.m6540a(this.f11547q.f11524y);
            m5588d(null, runtimeException, false);
            return;
        }
        if (!this.f11547q.f11525z) {
            m5587c(C3185e.m5568c(this.f11537g, c2959a));
            return;
        }
        m5588d(C3185e.m5568c(this.f11537g, c2959a), null, true);
        if (this.f11535e.isEmpty() || m5594j(c2959a) || this.f11547q.m5571b(c2959a, this.f11541k)) {
            return;
        }
        if (c2959a.f10692n == 18) {
            this.f11543m = true;
        }
        if (!this.f11543m) {
            m5587c(C3185e.m5568c(this.f11537g, c2959a));
            return;
        }
        C3185e c3185e2 = this.f11547q;
        C3182b c3182b = this.f11537g;
        HandlerC5847e handlerC5847e2 = c3185e2.f11524y;
        handlerC5847e2.sendMessageDelayed(Message.obtain(handlerC5847e2, 9, c3182b), 5000L);
    }

    /* renamed from: n */
    public final void m5598n(C2959a c2959a) {
        AbstractC3556s.m6540a(this.f11547q.f11524y);
        InterfaceC3084c interfaceC3084c = this.f11536f;
        interfaceC3084c.mo5468x("onSignInFailed for " + interfaceC3084c.getClass().getName() + " with " + String.valueOf(c2959a));
        m5597m(c2959a, null);
    }

    /* renamed from: o */
    public final void m5599o() {
        AbstractC3556s.m6540a(this.f11547q.f11524y);
        Status status = C3185e.f11508A;
        m5587c(status);
        this.f11538h.m18517X(false, status);
        for (C3188h c3188h : (C3188h[]) this.f11540j.keySet().toArray(new C3188h[0])) {
            m5596l(new C3179B(c3188h, new C7516d()));
        }
        m5586b(new C2959a(4));
        InterfaceC3084c interfaceC3084c = this.f11536f;
        if (interfaceC3084c.mo5466v()) {
            interfaceC3084c.mo5463E(new C0445e(19, this));
        }
    }
}
