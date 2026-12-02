package p445z3;

import android.util.Log;
import androidx.lifecycle.C6208c0;
import androidx.lifecycle.EnumC6223p;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.C1120B;
import p050F6.C1144m;
import p050F6.C1157z;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p322k7.InterfaceC9495S;

/* renamed from: z3.o */
/* loaded from: classes.dex */
public final class C12393o {

    /* renamed from: a */
    public final ReentrantLock f52305a;

    /* renamed from: b */
    public final C9528m0 f52306b;

    /* renamed from: c */
    public final C9528m0 f52307c;

    /* renamed from: d */
    public boolean f52308d;

    /* renamed from: e */
    public final C9497U f52309e;

    /* renamed from: f */
    public final C9497U f52310f;

    /* renamed from: g */
    public final AbstractC12377S f52311g;

    /* renamed from: h */
    public final /* synthetic */ C12363D f52312h;

    public C12393o(C12363D c12363d, AbstractC12377S abstractC12377S) {
        AbstractC5444k.m9028h(abstractC12377S, "navigator");
        this.f52312h = c12363d;
        this.f52305a = new ReentrantLock(true);
        C9528m0 m15748b = AbstractC9502Z.m15748b(C1157z.f3959m);
        this.f52306b = m15748b;
        C9528m0 m15748b2 = AbstractC9502Z.m15748b(C1120B.f3914m);
        this.f52307c = m15748b2;
        this.f52309e = new C9497U(m15748b);
        this.f52310f = new C9497U(m15748b2);
        this.f52311g = abstractC12377S;
    }

    /* renamed from: a */
    public final void m19634a(C12391m c12391m) {
        AbstractC5444k.m9028h(c12391m, "backStackEntry");
        ReentrantLock reentrantLock = this.f52305a;
        reentrantLock.lock();
        try {
            C9528m0 c9528m0 = this.f52306b;
            ArrayList m2318d1 = AbstractC1147p.m2318d1((Collection) c9528m0.getValue(), c12391m);
            c9528m0.getClass();
            c9528m0.m15773k(null, m2318d1);
        } finally {
            reentrantLock.unlock();
        }
    }

    /* renamed from: b */
    public final void m19635b(C12391m c12391m) {
        C12397s c12397s;
        AbstractC5444k.m9028h(c12391m, "entry");
        C12363D c12363d = this.f52312h;
        boolean m9023c = AbstractC5444k.m9023c(c12363d.f52223z.get(c12391m), Boolean.TRUE);
        C9528m0 c9528m0 = this.f52307c;
        c9528m0.m15773k(null, AbstractC1130L.m2240S((Set) c9528m0.getValue(), c12391m));
        c12363d.f52223z.remove(c12391m);
        C1144m c1144m = c12363d.f52204g;
        boolean contains = c1144m.contains(c12391m);
        C9528m0 c9528m02 = c12363d.f52206i;
        if (contains) {
            if (this.f52308d) {
                return;
            }
            c12363d.m19602y();
            ArrayList m2334t1 = AbstractC1147p.m2334t1(c1144m);
            C9528m0 c9528m03 = c12363d.f52205h;
            c9528m03.getClass();
            c9528m03.m15773k(null, m2334t1);
            ArrayList m19599v = c12363d.m19599v();
            c9528m02.getClass();
            c9528m02.m15773k(null, m19599v);
            return;
        }
        c12363d.m19601x(c12391m);
        if (c12391m.f52296t.f24891d.compareTo(EnumC6223p.f24878o) >= 0) {
            c12391m.m19631f(EnumC6223p.f24876m);
        }
        boolean z8 = c1144m != null;
        String str = c12391m.f52294r;
        if (!z8 || !c1144m.isEmpty()) {
            Iterator it = c1144m.iterator();
            while (it.hasNext()) {
                if (AbstractC5444k.m9023c(((C12391m) it.next()).f52294r, str)) {
                    break;
                }
            }
        }
        if (!m9023c && (c12397s = c12363d.f52213p) != null) {
            AbstractC5444k.m9028h(str, "backStackEntryId");
            C6208c0 c6208c0 = (C6208c0) c12397s.f52328b.remove(str);
            if (c6208c0 != null) {
                c6208c0.m10594a();
            }
        }
        c12363d.m19602y();
        ArrayList m19599v2 = c12363d.m19599v();
        c9528m02.getClass();
        c9528m02.m15773k(null, m19599v2);
    }

    /* renamed from: c */
    public final void m19636c(C12391m c12391m, boolean z8) {
        AbstractC5444k.m9028h(c12391m, "popUpTo");
        C12363D c12363d = this.f52312h;
        AbstractC12377S m19620b = c12363d.f52219v.m19620b(c12391m.f52290n.f52355m);
        c12363d.f52223z.put(c12391m, Boolean.valueOf(z8));
        if (!m19620b.equals(this.f52311g)) {
            Object obj = c12363d.f52220w.get(m19620b);
            AbstractC5444k.m9025e(obj);
            ((C12393o) obj).m19636c(c12391m, z8);
            return;
        }
        C12395q c12395q = c12363d.f52222y;
        if (c12395q != null) {
            c12395q.mo350c(c12391m);
            m19637d(c12391m);
            return;
        }
        C1144m c1144m = c12363d.f52204g;
        int indexOf = c1144m.indexOf(c12391m);
        if (indexOf < 0) {
            Log.i("NavController", "Ignoring pop of " + c12391m + " as it was not found on the current back stack");
            return;
        }
        int i8 = indexOf + 1;
        if (i8 != c1144m.f3951o) {
            c12363d.m19596r(((C12391m) c1144m.get(i8)).f52290n.f52360r, true, false);
        }
        C12363D.m19580u(c12363d, c12391m);
        m19637d(c12391m);
        c12363d.m19603z();
        c12363d.m19582b();
    }

    /* renamed from: d */
    public final void m19637d(C12391m c12391m) {
        AbstractC5444k.m9028h(c12391m, "popUpTo");
        ReentrantLock reentrantLock = this.f52305a;
        reentrantLock.lock();
        try {
            C9528m0 c9528m0 = this.f52306b;
            Iterable iterable = (Iterable) c9528m0.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterable) {
                if (AbstractC5444k.m9023c((C12391m) obj, c12391m)) {
                    break;
                } else {
                    arrayList.add(obj);
                }
            }
            c9528m0.getClass();
            c9528m0.m15773k(null, arrayList);
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* renamed from: e */
    public final void m19638e(C12391m c12391m, boolean z8) {
        Object obj;
        AbstractC5444k.m9028h(c12391m, "popUpTo");
        C9528m0 c9528m0 = this.f52307c;
        Iterable iterable = (Iterable) c9528m0.getValue();
        boolean z9 = iterable instanceof Collection;
        C9497U c9497u = this.f52309e;
        if (!z9 || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((C12391m) it.next()) == c12391m) {
                    Iterable iterable2 = (Iterable) ((C9528m0) c9497u.f40064m).getValue();
                    if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                        return;
                    }
                    Iterator it2 = iterable2.iterator();
                    while (it2.hasNext()) {
                        if (((C12391m) it2.next()) == c12391m) {
                        }
                    }
                    return;
                }
            }
        }
        c9528m0.m15773k(null, AbstractC1130L.m2243V((Set) c9528m0.getValue(), c12391m));
        List list = (List) ((C9528m0) c9497u.f40064m).getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            C12391m c12391m2 = (C12391m) obj;
            if (!AbstractC5444k.m9023c(c12391m2, c12391m)) {
                InterfaceC9495S interfaceC9495S = c9497u.f40064m;
                if (((List) ((C9528m0) interfaceC9495S).getValue()).lastIndexOf(c12391m2) < ((List) ((C9528m0) interfaceC9495S).getValue()).lastIndexOf(c12391m)) {
                    break;
                }
            }
        }
        C12391m c12391m3 = (C12391m) obj;
        if (c12391m3 != null) {
            c9528m0.m15773k(null, AbstractC1130L.m2243V((Set) c9528m0.getValue(), c12391m3));
        }
        m19636c(c12391m, z8);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [V6.c, W6.l] */
    /* renamed from: f */
    public final void m19639f(C12391m c12391m) {
        AbstractC5444k.m9028h(c12391m, "backStackEntry");
        C12363D c12363d = this.f52312h;
        AbstractC12377S m19620b = c12363d.f52219v.m19620b(c12391m.f52290n.f52355m);
        if (!m19620b.equals(this.f52311g)) {
            Object obj = c12363d.f52220w.get(m19620b);
            if (obj == null) {
                throw new IllegalStateException(AbstractC5147m.m8448s(new StringBuilder("NavigatorBackStack for "), c12391m.f52290n.f52355m, " should already be created").toString());
            }
            ((C12393o) obj).m19639f(c12391m);
            return;
        }
        ?? r02 = c12363d.f52221x;
        if (r02 != 0) {
            r02.mo350c(c12391m);
            m19634a(c12391m);
        } else {
            Log.i("NavController", "Ignoring add of destination " + c12391m.f52290n + " outside of the call to navigate(). ");
        }
    }
}
