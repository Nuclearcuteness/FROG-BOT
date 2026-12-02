package p445z3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.lifecycle.C6208c0;
import androidx.lifecycle.EnumC6223p;
import androidx.lifecycle.InterfaceC6230w;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import p026D.C0505m;
import p035E.C0661S;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1144m;
import p050F6.C1157z;
import p071I1.C1666D;
import p073I3.C1757c;
import p078J.C1890w0;
import p152R6.C3998j;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p195W6.AbstractC5433A;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p195W6.C5453t;
import p195W6.C5455v;
import p259d7.AbstractC6904o;
import p259d7.C6890a;
import p259d7.C6899j;
import p290h4.C7572c;
import p313j7.EnumC8943a;
import p322k7.AbstractC9502Z;
import p322k7.C9496T;
import p322k7.C9497U;
import p322k7.C9501Y;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p349o.AbstractC10303E;
import p442z0.AbstractC12295c;

/* renamed from: z3.D */
/* loaded from: classes.dex */
public final class C12363D {

    /* renamed from: A */
    public int f52194A;

    /* renamed from: B */
    public final ArrayList f52195B;

    /* renamed from: C */
    public final C9501Y f52196C;

    /* renamed from: D */
    public final C9496T f52197D;

    /* renamed from: a */
    public final Context f52198a;

    /* renamed from: b */
    public final Activity f52199b;

    /* renamed from: c */
    public C12360A f52200c;

    /* renamed from: d */
    public Bundle f52201d;

    /* renamed from: e */
    public Parcelable[] f52202e;

    /* renamed from: f */
    public boolean f52203f;

    /* renamed from: g */
    public final C1144m f52204g;

    /* renamed from: h */
    public final C9528m0 f52205h;

    /* renamed from: i */
    public final C9528m0 f52206i;

    /* renamed from: j */
    public final C9497U f52207j;

    /* renamed from: k */
    public final LinkedHashMap f52208k;

    /* renamed from: l */
    public final LinkedHashMap f52209l;

    /* renamed from: m */
    public final LinkedHashMap f52210m;

    /* renamed from: n */
    public final LinkedHashMap f52211n;

    /* renamed from: o */
    public InterfaceC6230w f52212o;

    /* renamed from: p */
    public C12397s f52213p;

    /* renamed from: q */
    public final CopyOnWriteArrayList f52214q;

    /* renamed from: r */
    public EnumC6223p f52215r;

    /* renamed from: s */
    public final C1757c f52216s;

    /* renamed from: t */
    public final C1666D f52217t;

    /* renamed from: u */
    public final boolean f52218u;

    /* renamed from: v */
    public final C12378T f52219v;

    /* renamed from: w */
    public final LinkedHashMap f52220w;

    /* renamed from: x */
    public AbstractC5445l f52221x;

    /* renamed from: y */
    public C12395q f52222y;

    /* renamed from: z */
    public final LinkedHashMap f52223z;

    public C12363D(Context context) {
        Object obj;
        AbstractC5444k.m9028h(context, "context");
        this.f52198a = context;
        Iterator it = AbstractC6904o.m12207t0(context, C12380b.f52268p).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (((Context) obj) instanceof Activity) {
                    break;
                }
            }
        }
        this.f52199b = (Activity) obj;
        this.f52204g = new C1144m();
        C1157z c1157z = C1157z.f3959m;
        this.f52205h = AbstractC9502Z.m15748b(c1157z);
        C9528m0 m15748b = AbstractC9502Z.m15748b(c1157z);
        this.f52206i = m15748b;
        this.f52207j = new C9497U(m15748b);
        this.f52208k = new LinkedHashMap();
        this.f52209l = new LinkedHashMap();
        this.f52210m = new LinkedHashMap();
        this.f52211n = new LinkedHashMap();
        this.f52214q = new CopyOnWriteArrayList();
        this.f52215r = EnumC6223p.f24877n;
        this.f52216s = new C1757c(2, this);
        this.f52217t = new C1666D(1, this);
        this.f52218u = true;
        C12378T c12378t = new C12378T();
        this.f52219v = c12378t;
        this.f52220w = new LinkedHashMap();
        this.f52223z = new LinkedHashMap();
        c12378t.m19619a(new C12362C(c12378t));
        c12378t.m19619a(new C12381c(this.f52198a));
        this.f52195B = new ArrayList();
        AbstractC12295c.m19507B(new C7572c(8, this));
        C9501Y m15747a = AbstractC9502Z.m15747a(0, 2, EnumC8943a.f37469n);
        this.f52196C = m15747a;
        this.f52197D = new C9496T(m15747a);
    }

    /* renamed from: e */
    public static AbstractC12403y m19578e(AbstractC12403y abstractC12403y, int i8, boolean z8, AbstractC12403y abstractC12403y2) {
        C12360A c12360a;
        if (abstractC12403y.f52360r == i8 && (abstractC12403y2 == null || (abstractC12403y.equals(abstractC12403y2) && AbstractC5444k.m9023c(abstractC12403y.f52356n, abstractC12403y2.f52356n)))) {
            return abstractC12403y;
        }
        if (abstractC12403y instanceof C12360A) {
            c12360a = (C12360A) abstractC12403y;
        } else {
            c12360a = abstractC12403y.f52356n;
            AbstractC5444k.m9025e(c12360a);
        }
        return c12360a.m19574m(i8, c12360a, z8, abstractC12403y2);
    }

    /* renamed from: p */
    public static void m19579p(C12363D c12363d, String str, C12366G c12366g, int i8) {
        if ((i8 & 2) != 0) {
            c12366g = null;
        }
        c12363d.getClass();
        AbstractC5444k.m9028h(str, "route");
        if (c12363d.f52200c == null) {
            throw new IllegalArgumentException(("Cannot navigate to " + str + ". Navigation graph has not been set for NavController " + c12363d + '.').toString());
        }
        C12360A m19591l = c12363d.m19591l(c12363d.f52204g);
        C12401w m19576o = m19591l.m19576o(str, true, m19591l);
        if (m19576o == null) {
            StringBuilder m8452w = AbstractC5147m.m8452w("Navigation destination that matches route ", str, " cannot be found in the navigation graph ");
            m8452w.append(c12363d.f52200c);
            throw new IllegalArgumentException(m8452w.toString());
        }
        AbstractC12403y abstractC12403y = m19576o.f52347m;
        Bundle m19648a = abstractC12403y.m19648a(m19576o.f52348n);
        if (m19648a == null) {
            m19648a = new Bundle();
        }
        Intent intent = new Intent();
        int i9 = AbstractC12403y.f52354u;
        String str2 = abstractC12403y.f52361s;
        Uri parse = Uri.parse(str2 != null ? "android-app://androidx.navigation/".concat(str2) : "");
        AbstractC5444k.m9024d(parse);
        intent.setDataAndType(parse, null);
        intent.setAction(null);
        m19648a.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
        c12363d.m19594o(abstractC12403y, m19648a, c12366g);
    }

    /* renamed from: u */
    public static /* synthetic */ void m19580u(C12363D c12363d, C12391m c12391m) {
        c12363d.m19598t(c12391m, false, new C1144m());
    }

    /* renamed from: a */
    public final void m19581a(AbstractC12403y abstractC12403y, Bundle bundle, C12391m c12391m, List list) {
        Object obj;
        Object obj2;
        AbstractC12403y abstractC12403y2 = c12391m.f52290n;
        boolean z8 = abstractC12403y2 instanceof InterfaceC12382d;
        C1144m c1144m = this.f52204g;
        if (!z8) {
            while (!c1144m.isEmpty() && (((C12391m) c1144m.last()).f52290n instanceof InterfaceC12382d) && m19596r(((C12391m) c1144m.last()).f52290n.f52360r, true, false)) {
            }
        }
        C1144m c1144m2 = new C1144m();
        boolean z9 = abstractC12403y instanceof C12360A;
        Context context = this.f52198a;
        Object obj3 = null;
        if (z9) {
            AbstractC12403y abstractC12403y3 = abstractC12403y2;
            do {
                AbstractC5444k.m9025e(abstractC12403y3);
                abstractC12403y3 = abstractC12403y3.f52356n;
                if (abstractC12403y3 != null) {
                    ListIterator listIterator = list.listIterator(list.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            obj2 = null;
                            break;
                        } else {
                            obj2 = listIterator.previous();
                            if (AbstractC5444k.m9023c(((C12391m) obj2).f52290n, abstractC12403y3)) {
                                break;
                            }
                        }
                    }
                    C12391m c12391m2 = (C12391m) obj2;
                    if (c12391m2 == null) {
                        c12391m2 = C12387i.m19627a(context, abstractC12403y3, bundle, m19589j(), this.f52213p);
                    }
                    c1144m2.addFirst(c12391m2);
                    if (!c1144m.isEmpty() && ((C12391m) c1144m.last()).f52290n == abstractC12403y3) {
                        m19580u(this, (C12391m) c1144m.last());
                    }
                }
                if (abstractC12403y3 == null) {
                    break;
                }
            } while (abstractC12403y3 != abstractC12403y);
        }
        AbstractC12403y abstractC12403y4 = c1144m2.isEmpty() ? abstractC12403y2 : ((C12391m) c1144m2.first()).f52290n;
        while (abstractC12403y4 != null && m19584d(abstractC12403y4.f52360r, abstractC12403y4) != abstractC12403y4) {
            abstractC12403y4 = abstractC12403y4.f52356n;
            if (abstractC12403y4 != null) {
                Bundle bundle2 = (bundle == null || !bundle.isEmpty()) ? bundle : null;
                ListIterator listIterator2 = list.listIterator(list.size());
                while (true) {
                    if (!listIterator2.hasPrevious()) {
                        obj = null;
                        break;
                    } else {
                        obj = listIterator2.previous();
                        if (AbstractC5444k.m9023c(((C12391m) obj).f52290n, abstractC12403y4)) {
                            break;
                        }
                    }
                }
                C12391m c12391m3 = (C12391m) obj;
                if (c12391m3 == null) {
                    c12391m3 = C12387i.m19627a(context, abstractC12403y4, abstractC12403y4.m19648a(bundle2), m19589j(), this.f52213p);
                }
                c1144m2.addFirst(c12391m3);
            }
        }
        if (!c1144m2.isEmpty()) {
            abstractC12403y2 = ((C12391m) c1144m2.first()).f52290n;
        }
        while (!c1144m.isEmpty() && (((C12391m) c1144m.last()).f52290n instanceof C12360A)) {
            AbstractC12403y abstractC12403y5 = ((C12391m) c1144m.last()).f52290n;
            AbstractC5444k.m9026f(abstractC12403y5, "null cannot be cast to non-null type androidx.navigation.NavGraph");
            if (((C12360A) abstractC12403y5).f52186v.m17378c(abstractC12403y2.f52360r) != null) {
                break;
            } else {
                m19580u(this, (C12391m) c1144m.last());
            }
        }
        C12391m c12391m4 = (C12391m) c1144m.m2251l();
        if (c12391m4 == null) {
            c12391m4 = (C12391m) c1144m2.m2251l();
        }
        if (!AbstractC5444k.m9023c(c12391m4 != null ? c12391m4.f52290n : null, this.f52200c)) {
            ListIterator listIterator3 = list.listIterator(list.size());
            while (true) {
                if (!listIterator3.hasPrevious()) {
                    break;
                }
                Object previous = listIterator3.previous();
                AbstractC12403y abstractC12403y6 = ((C12391m) previous).f52290n;
                C12360A c12360a = this.f52200c;
                AbstractC5444k.m9025e(c12360a);
                if (AbstractC5444k.m9023c(abstractC12403y6, c12360a)) {
                    obj3 = previous;
                    break;
                }
            }
            C12391m c12391m5 = (C12391m) obj3;
            if (c12391m5 == null) {
                C12360A c12360a2 = this.f52200c;
                AbstractC5444k.m9025e(c12360a2);
                C12360A c12360a3 = this.f52200c;
                AbstractC5444k.m9025e(c12360a3);
                c12391m5 = C12387i.m19627a(context, c12360a2, c12360a3.m19648a(bundle), m19589j(), this.f52213p);
            }
            c1144m2.addFirst(c12391m5);
        }
        Iterator it = c1144m2.iterator();
        while (it.hasNext()) {
            C12391m c12391m6 = (C12391m) it.next();
            Object obj4 = this.f52220w.get(this.f52219v.m19620b(c12391m6.f52290n.f52355m));
            if (obj4 == null) {
                throw new IllegalStateException(AbstractC5147m.m8448s(new StringBuilder("NavigatorBackStack for "), abstractC12403y.f52355m, " should already be created").toString());
            }
            ((C12393o) obj4).m19634a(c12391m6);
        }
        c1144m.addAll(c1144m2);
        c1144m.addLast(c12391m);
        ArrayList m2318d1 = AbstractC1147p.m2318d1(c1144m2, c12391m);
        int size = m2318d1.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj5 = m2318d1.get(i8);
            i8++;
            C12391m c12391m7 = (C12391m) obj5;
            C12360A c12360a4 = c12391m7.f52290n.f52356n;
            if (c12360a4 != null) {
                m19592m(c12391m7, m19585f(c12360a4.f52360r));
            }
        }
    }

    /* renamed from: b */
    public final boolean m19582b() {
        C1144m c1144m;
        while (true) {
            c1144m = this.f52204g;
            if (c1144m.isEmpty() || !(((C12391m) c1144m.last()).f52290n instanceof C12360A)) {
                break;
            }
            m19580u(this, (C12391m) c1144m.last());
        }
        C12391m c12391m = (C12391m) c1144m.m2253n();
        ArrayList arrayList = this.f52195B;
        if (c12391m != null) {
            arrayList.add(c12391m);
        }
        this.f52194A++;
        m19602y();
        int i8 = this.f52194A - 1;
        this.f52194A = i8;
        if (i8 == 0) {
            ArrayList m2334t1 = AbstractC1147p.m2334t1(arrayList);
            arrayList.clear();
            int size = m2334t1.size();
            int i9 = 0;
            while (i9 < size) {
                Object obj = m2334t1.get(i9);
                i9++;
                C12391m c12391m2 = (C12391m) obj;
                Iterator it = this.f52214q.iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    AbstractC12403y abstractC12403y = c12391m2.f52290n;
                    c12391m2.m19630c();
                    throw null;
                }
                this.f52196C.m15741r(c12391m2);
            }
            ArrayList m2334t12 = AbstractC1147p.m2334t1(c1144m);
            C9528m0 c9528m0 = this.f52205h;
            c9528m0.getClass();
            c9528m0.m15773k(null, m2334t12);
            ArrayList m19599v = m19599v();
            C9528m0 c9528m02 = this.f52206i;
            c9528m02.getClass();
            c9528m02.m15773k(null, m19599v);
        }
        return c12391m != null;
    }

    /* renamed from: c */
    public final boolean m19583c(ArrayList arrayList, AbstractC12403y abstractC12403y, boolean z8, boolean z9) {
        C12363D c12363d;
        boolean z10;
        String str;
        C5453t c5453t = new C5453t();
        C1144m c1144m = new C1144m();
        int size = arrayList.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                c12363d = this;
                z10 = z9;
                break;
            }
            int i9 = i8 + 1;
            AbstractC12377S abstractC12377S = (AbstractC12377S) arrayList.get(i8);
            C5453t c5453t2 = new C5453t();
            C12391m c12391m = (C12391m) this.f52204g.last();
            c12363d = this;
            z10 = z9;
            c12363d.f52222y = new C12395q(c5453t2, c5453t, c12363d, z10, c1144m);
            abstractC12377S.mo364e(c12391m, z10);
            c12363d.f52222y = null;
            if (!c5453t2.f22109m) {
                break;
            }
            z9 = z10;
            i8 = i9;
        }
        if (z10) {
            LinkedHashMap linkedHashMap = c12363d.f52210m;
            if (!z8) {
                Iterator it = new C3998j(AbstractC6904o.m12207t0(abstractC12403y, C12394p.f52314p), new C12396r(this, 0), 2).iterator();
                while (true) {
                    C6899j c6899j = (C6899j) it;
                    if (!c6899j.hasNext()) {
                        break;
                    }
                    Integer valueOf = Integer.valueOf(((AbstractC12403y) c6899j.next()).f52360r);
                    C12392n c12392n = (C12392n) c1144m.m2251l();
                    linkedHashMap.put(valueOf, c12392n != null ? c12392n.f52301m : null);
                }
            }
            if (!c1144m.isEmpty()) {
                C12392n c12392n2 = (C12392n) c1144m.first();
                Iterator it2 = new C3998j(AbstractC6904o.m12207t0(m19584d(c12392n2.f52302n, null), C12394p.f52315q), new C12396r(this, 1), 2).iterator();
                while (true) {
                    C6899j c6899j2 = (C6899j) it2;
                    boolean hasNext = c6899j2.hasNext();
                    str = c12392n2.f52301m;
                    if (!hasNext) {
                        break;
                    }
                    linkedHashMap.put(Integer.valueOf(((AbstractC12403y) c6899j2.next()).f52360r), str);
                }
                if (linkedHashMap.values().contains(str)) {
                    c12363d.f52211n.put(str, c1144m);
                }
            }
        }
        m19603z();
        return c5453t.f22109m;
    }

    /* renamed from: d */
    public final AbstractC12403y m19584d(int i8, AbstractC12403y abstractC12403y) {
        AbstractC12403y abstractC12403y2;
        C12360A c12360a = this.f52200c;
        if (c12360a == null) {
            return null;
        }
        if (c12360a.f52360r == i8) {
            if (abstractC12403y == null) {
                return c12360a;
            }
            if (AbstractC5444k.m9023c(c12360a, abstractC12403y) && abstractC12403y.f52356n == null) {
                return this.f52200c;
            }
        }
        C12391m c12391m = (C12391m) this.f52204g.m2253n();
        if (c12391m == null || (abstractC12403y2 = c12391m.f52290n) == null) {
            abstractC12403y2 = this.f52200c;
            AbstractC5444k.m9025e(abstractC12403y2);
        }
        return m19578e(abstractC12403y2, i8, false, abstractC12403y);
    }

    /* renamed from: f */
    public final C12391m m19585f(int i8) {
        Object obj;
        C1144m c1144m = this.f52204g;
        ListIterator<E> listIterator = c1144m.listIterator(c1144m.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            if (((C12391m) obj).f52290n.f52360r == i8) {
                break;
            }
        }
        C12391m c12391m = (C12391m) obj;
        if (c12391m != null) {
            return c12391m;
        }
        StringBuilder m16470x = AbstractC10303E.m16470x("No destination with ID ", i8, " is on the NavController's back stack. The current destination is ");
        m16470x.append(m19587h());
        throw new IllegalArgumentException(m16470x.toString().toString());
    }

    /* renamed from: g */
    public final C12391m m19586g(String str) {
        Object obj;
        C1144m c1144m = this.f52204g;
        ListIterator listIterator = c1144m.listIterator(c1144m.mo2246a());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            C12391m c12391m = (C12391m) obj;
            if (c12391m.f52290n.m19649h(str, c12391m.m19630c())) {
                break;
            }
        }
        C12391m c12391m2 = (C12391m) obj;
        if (c12391m2 != null) {
            return c12391m2;
        }
        StringBuilder m8452w = AbstractC5147m.m8452w("No destination with route ", str, " is on the NavController's back stack. The current destination is ");
        m8452w.append(m19587h());
        throw new IllegalArgumentException(m8452w.toString().toString());
    }

    /* renamed from: h */
    public final AbstractC12403y m19587h() {
        C12391m c12391m = (C12391m) this.f52204g.m2253n();
        if (c12391m != null) {
            return c12391m.f52290n;
        }
        return null;
    }

    /* renamed from: i */
    public final C12360A m19588i() {
        C12360A c12360a = this.f52200c;
        if (c12360a == null) {
            throw new IllegalStateException("You must call setGraph() before calling getGraph()");
        }
        AbstractC5444k.m9026f(c12360a, "null cannot be cast to non-null type androidx.navigation.NavGraph");
        return c12360a;
    }

    /* renamed from: j */
    public final EnumC6223p m19589j() {
        return this.f52212o == null ? EnumC6223p.f24878o : this.f52215r;
    }

    /* renamed from: k */
    public final C12391m m19590k() {
        Object obj;
        Iterator it = AbstractC1147p.m2320f1(this.f52204g).iterator();
        if (it.hasNext()) {
            it.next();
        }
        Iterator it2 = ((C6890a) AbstractC6904o.m12202o0(it)).iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            if (!(((C12391m) obj).f52290n instanceof C12360A)) {
                break;
            }
        }
        return (C12391m) obj;
    }

    /* renamed from: l */
    public final C12360A m19591l(C1144m c1144m) {
        AbstractC12403y abstractC12403y;
        C12391m c12391m = (C12391m) c1144m.m2253n();
        if (c12391m == null || (abstractC12403y = c12391m.f52290n) == null) {
            abstractC12403y = this.f52200c;
            AbstractC5444k.m9025e(abstractC12403y);
        }
        if (abstractC12403y instanceof C12360A) {
            return (C12360A) abstractC12403y;
        }
        C12360A c12360a = abstractC12403y.f52356n;
        AbstractC5444k.m9025e(c12360a);
        return c12360a;
    }

    /* renamed from: m */
    public final void m19592m(C12391m c12391m, C12391m c12391m2) {
        this.f52208k.put(c12391m, c12391m2);
        LinkedHashMap linkedHashMap = this.f52209l;
        if (linkedHashMap.get(c12391m2) == null) {
            linkedHashMap.put(c12391m2, new AtomicInteger(0));
        }
        Object obj = linkedHashMap.get(c12391m2);
        AbstractC5444k.m9025e(obj);
        ((AtomicInteger) obj).incrementAndGet();
    }

    /* renamed from: n */
    public final void m19593n(InterfaceC5042c interfaceC5042c, String str) {
        AbstractC5444k.m9028h(str, "route");
        m19579p(this, str, AbstractC10108l.m16134m0(interfaceC5042c), 4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x01f0, code lost:
    
        r16 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x00fd, code lost:
    
        if (r27.f52360r == r0.f52360r) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ef, code lost:
    
        if (r15.equals(r13) == false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ff, code lost:
    
        r0 = new p050F6.C1144m();
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0108, code lost:
    
        if (p050F6.AbstractC1148q.m2344g0(r12) < r14) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010a, code lost:
    
        r4 = (p445z3.C12391m) p050F6.AbstractC1154w.m2359B0(r12);
        m19601x(r4);
        r20 = r4.f52290n.m19648a(r28);
        r25 = r1;
        r17 = new p445z3.C12391m(r4.f52289m, r4.f52290n, r20, r4.f52292p, r4.f52293q, r4.f52294r, r4.f52295s);
        r17.f52292p = r4.f52292p;
        r17.m19631f(r4.f52299w);
        r0.addFirst(r17);
        r1 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x014b, code lost:
    
        r25 = r1;
        r1 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0155, code lost:
    
        if (r1.hasNext() == false) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0157, code lost:
    
        r4 = (p445z3.C12391m) r1.next();
        r8 = r4.f52290n.f52356n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0161, code lost:
    
        if (r8 == null) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0163, code lost:
    
        m19592m(r4, m19585f(r8.f52360r));
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x016c, code lost:
    
        r12.addLast(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0170, code lost:
    
        r0 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0178, code lost:
    
        if (r0.hasNext() == false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x017a, code lost:
    
        r1 = (p445z3.C12391m) r0.next();
        r4 = r10.m19620b(r1.f52290n.f52355m);
        r8 = r1.f52290n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x018e, code lost:
    
        if (p395t2.AbstractC10980c.m17940v(r8) == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0191, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0192, code lost:
    
        if (r8 != null) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0195, code lost:
    
        p333m0.AbstractC10108l.m16134m0(p445z3.C12394p.f52318t);
        r4.mo19617c(r8);
        r4 = r4.m19616b();
        r8 = r4.f52305a;
        r8.lock();
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01a6, code lost:
    
        r11 = p050F6.AbstractC1147p.m2334t1((java.util.Collection) ((p322k7.C9528m0) r4.f52309e.f40064m).getValue());
        r12 = r11.listIterator(r11.size());
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01c2, code lost:
    
        if (r12.hasPrevious() == false) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01d2, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(((p445z3.C12391m) r12.previous()).f52294r, r1.f52294r) == false) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01d4, code lost:
    
        r12 = r12.nextIndex();
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01dc, code lost:
    
        r11.set(r12, r1);
        r1 = r4.f52306b;
        r1.getClass();
        r1.m15773k(null, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01e8, code lost:
    
        r8.unlock();
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01db, code lost:
    
        r12 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01d9, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01ec, code lost:
    
        r8.unlock();
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01ef, code lost:
    
        throw r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0236 A[LOOP:1: B:20:0x0230->B:22:0x0236, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0098  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m19594o(AbstractC12403y abstractC12403y, Bundle bundle, C12366G c12366g) {
        boolean z8;
        C5453t c5453t;
        boolean z9;
        ListIterator listIterator;
        int i8;
        Iterator it;
        boolean m19596r;
        LinkedHashMap linkedHashMap = this.f52220w;
        Iterator it2 = linkedHashMap.values().iterator();
        while (it2.hasNext()) {
            ((C12393o) it2.next()).f52308d = true;
        }
        C5453t c5453t2 = new C5453t();
        if (c12366g != null) {
            String str = c12366g.f52237h;
            boolean z10 = c12366g.f52234e;
            boolean z11 = c12366g.f52233d;
            if (str != null) {
                m19596r = m19597s(str, z11, z10);
            } else {
                int i9 = c12366g.f52232c;
                if (i9 != -1) {
                    m19596r = m19596r(i9, z11, z10);
                }
            }
            z8 = m19596r;
            Bundle m19648a = abstractC12403y.m19648a(bundle);
            if (c12366g == null && c12366g.f52231b && this.f52210m.containsKey(Integer.valueOf(abstractC12403y.f52360r))) {
                c5453t2.f22109m = m19600w(abstractC12403y.f52360r, m19648a, c12366g);
                z9 = false;
            } else {
                C12378T c12378t = this.f52219v;
                if (c12366g != null && c12366g.f52230a) {
                    C1144m c1144m = this.f52204g;
                    C12391m c12391m = (C12391m) c1144m.m2253n();
                    listIterator = c1144m.listIterator(c1144m.mo2246a());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            i8 = -1;
                            break;
                        } else if (((C12391m) listIterator.previous()).f52290n == abstractC12403y) {
                            i8 = listIterator.nextIndex();
                            break;
                        }
                    }
                    if (i8 != -1) {
                        if (abstractC12403y instanceof C12360A) {
                            int i10 = C12360A.f52185z;
                            List m12199B0 = AbstractC6904o.m12199B0(AbstractC6904o.m12210w0(AbstractC6904o.m12207t0((C12360A) abstractC12403y, C12394p.f52317s), C12394p.f52316r));
                            if (c1144m.f3951o - i8 == m12199B0.size()) {
                                List subList = c1144m.subList(i8, c1144m.f3951o);
                                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(subList, 10));
                                Iterator it3 = subList.iterator();
                                while (it3.hasNext()) {
                                    arrayList.add(Integer.valueOf(((C12391m) it3.next()).f52290n.f52360r));
                                }
                            }
                        } else if (c12391m != null) {
                            AbstractC12403y abstractC12403y2 = c12391m.f52290n;
                            if (abstractC12403y2 != null) {
                            }
                        }
                        if (z9) {
                            c5453t2 = c5453t;
                        } else {
                            C12391m m19627a = C12387i.m19627a(this.f52198a, abstractC12403y, m19648a, m19589j(), this.f52213p);
                            AbstractC12377S m19620b = c12378t.m19620b(abstractC12403y.f52355m);
                            List m7871M = AbstractC4759u.m7871M(m19627a);
                            c5453t2 = c5453t;
                            this.f52221x = new C0661S(c5453t2, this, abstractC12403y, m19648a, 4);
                            m19620b.mo363d(m7871M, c12366g);
                            this.f52221x = null;
                        }
                    }
                }
                c5453t = c5453t2;
                z9 = false;
                if (z9) {
                }
            }
            m19603z();
            it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                ((C12393o) it.next()).f52308d = false;
            }
            if (!z8 || c5453t2.f22109m || z9) {
                m19582b();
            } else {
                m19602y();
                return;
            }
        }
        z8 = false;
        Bundle m19648a2 = abstractC12403y.m19648a(bundle);
        if (c12366g == null) {
        }
        C12378T c12378t2 = this.f52219v;
        if (c12366g != null) {
            C1144m c1144m2 = this.f52204g;
            C12391m c12391m2 = (C12391m) c1144m2.m2253n();
            listIterator = c1144m2.listIterator(c1144m2.mo2246a());
            while (true) {
                if (listIterator.hasPrevious()) {
                }
            }
            if (i8 != -1) {
            }
        }
        c5453t = c5453t2;
        z9 = false;
        if (z9) {
        }
        m19603z();
        it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
        }
        if (z8) {
        }
        m19582b();
    }

    /* renamed from: q */
    public final void m19595q() {
        if (this.f52204g.isEmpty()) {
            return;
        }
        AbstractC12403y m19587h = m19587h();
        AbstractC5444k.m9025e(m19587h);
        if (m19596r(m19587h.f52360r, true, false)) {
            m19582b();
        }
    }

    /* renamed from: r */
    public final boolean m19596r(int i8, boolean z8, boolean z9) {
        AbstractC12403y abstractC12403y;
        C1144m c1144m = this.f52204g;
        if (c1144m.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = AbstractC1147p.m2320f1(c1144m).iterator();
        while (true) {
            if (!it.hasNext()) {
                abstractC12403y = null;
                break;
            }
            abstractC12403y = ((C12391m) it.next()).f52290n;
            AbstractC12377S m19620b = this.f52219v.m19620b(abstractC12403y.f52355m);
            if (z8 || abstractC12403y.f52360r != i8) {
                arrayList.add(m19620b);
            }
            if (abstractC12403y.f52360r == i8) {
                break;
            }
        }
        if (abstractC12403y != null) {
            return m19583c(arrayList, abstractC12403y, z8, z9);
        }
        int i9 = AbstractC12403y.f52354u;
        Log.i("NavController", "Ignoring popBackStack to destination " + AbstractC10102f.m16055c0(this.f52198a, i8) + " as it was not found on the current back stack");
        return false;
    }

    /* renamed from: s */
    public final boolean m19597s(String str, boolean z8, boolean z9) {
        Object obj;
        C1144m c1144m = this.f52204g;
        if (c1144m.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        ListIterator listIterator = c1144m.listIterator(c1144m.mo2246a());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            C12391m c12391m = (C12391m) obj;
            boolean m19649h = c12391m.f52290n.m19649h(str, c12391m.m19630c());
            if (z8 || !m19649h) {
                arrayList.add(this.f52219v.m19620b(c12391m.f52290n.f52355m));
            }
            if (m19649h) {
                break;
            }
        }
        C12391m c12391m2 = (C12391m) obj;
        AbstractC12403y abstractC12403y = c12391m2 != null ? c12391m2.f52290n : null;
        if (abstractC12403y != null) {
            return m19583c(arrayList, abstractC12403y, z8, z9);
        }
        Log.i("NavController", "Ignoring popBackStack to route " + str + " as it was not found on the current back stack");
        return false;
    }

    /* renamed from: t */
    public final void m19598t(C12391m c12391m, boolean z8, C1144m c1144m) {
        C12397s c12397s;
        C9497U c9497u;
        Set set;
        C1144m c1144m2 = this.f52204g;
        C12391m c12391m2 = (C12391m) c1144m2.last();
        if (!AbstractC5444k.m9023c(c12391m2, c12391m)) {
            throw new IllegalStateException(("Attempted to pop " + c12391m.f52290n + ", which is not the top of the back stack (" + c12391m2.f52290n + ')').toString());
        }
        AbstractC1154w.m2359B0(c1144m2);
        C12393o c12393o = (C12393o) this.f52220w.get(this.f52219v.m19620b(c12391m2.f52290n.f52355m));
        boolean z9 = true;
        if ((c12393o == null || (c9497u = c12393o.f52310f) == null || (set = (Set) ((C9528m0) c9497u.f40064m).getValue()) == null || !set.contains(c12391m2)) && !this.f52209l.containsKey(c12391m2)) {
            z9 = false;
        }
        EnumC6223p enumC6223p = c12391m2.f52296t.f24891d;
        EnumC6223p enumC6223p2 = EnumC6223p.f24878o;
        if (enumC6223p.compareTo(enumC6223p2) >= 0) {
            if (z8) {
                c12391m2.m19631f(enumC6223p2);
                c1144m.addFirst(new C12392n(c12391m2));
            }
            if (z9) {
                c12391m2.m19631f(enumC6223p2);
            } else {
                c12391m2.m19631f(EnumC6223p.f24876m);
                m19601x(c12391m2);
            }
        }
        if (z8 || z9 || (c12397s = this.f52213p) == null) {
            return;
        }
        String str = c12391m2.f52294r;
        AbstractC5444k.m9028h(str, "backStackEntryId");
        C6208c0 c6208c0 = (C6208c0) c12397s.f52328b.remove(str);
        if (c6208c0 != null) {
            c6208c0.m10594a();
        }
    }

    /* renamed from: v */
    public final ArrayList m19599v() {
        EnumC6223p enumC6223p;
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f52220w.values().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            enumC6223p = EnumC6223p.f24879p;
            if (!hasNext) {
                break;
            }
            Iterable iterable = (Iterable) ((C9528m0) ((C12393o) it.next()).f52310f.f40064m).getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : iterable) {
                C12391m c12391m = (C12391m) obj;
                if (!arrayList.contains(c12391m) && c12391m.f52299w.compareTo(enumC6223p) < 0) {
                    arrayList2.add(obj);
                }
            }
            AbstractC1154w.m2361v0(arrayList, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = this.f52204g.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            C12391m c12391m2 = (C12391m) next;
            if (!arrayList.contains(c12391m2) && c12391m2.f52299w.compareTo(enumC6223p) >= 0) {
                arrayList3.add(next);
            }
        }
        AbstractC1154w.m2361v0(arrayList, arrayList3);
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj2 = arrayList.get(i8);
            i8++;
            if (!(((C12391m) obj2).f52290n instanceof C12360A)) {
                arrayList4.add(obj2);
            }
        }
        return arrayList4;
    }

    /* renamed from: w */
    public final boolean m19600w(int i8, Bundle bundle, C12366G c12366g) {
        AbstractC12403y m19588i;
        C12391m c12391m;
        AbstractC12403y abstractC12403y;
        LinkedHashMap linkedHashMap = this.f52210m;
        int i9 = 0;
        if (!linkedHashMap.containsKey(Integer.valueOf(i8))) {
            return false;
        }
        String str = (String) linkedHashMap.get(Integer.valueOf(i8));
        AbstractC1154w.m2365z0(linkedHashMap.values(), new C0505m(str, 8));
        C1144m c1144m = (C1144m) AbstractC5433A.m9009c(this.f52211n).remove(str);
        ArrayList arrayList = new ArrayList();
        C12391m c12391m2 = (C12391m) this.f52204g.m2253n();
        if (c12391m2 == null || (m19588i = c12391m2.f52290n) == null) {
            m19588i = m19588i();
        }
        if (c1144m != null) {
            Iterator it = c1144m.iterator();
            while (it.hasNext()) {
                C12392n c12392n = (C12392n) it.next();
                AbstractC12403y m19578e = m19578e(m19588i, c12392n.f52302n, true, null);
                Context context = this.f52198a;
                if (m19578e == null) {
                    int i10 = AbstractC12403y.f52354u;
                    throw new IllegalStateException(("Restore State failed: destination " + AbstractC10102f.m16055c0(context, c12392n.f52302n) + " cannot be found from the current destination " + m19588i).toString());
                }
                arrayList.add(c12392n.m19633a(context, m19578e, m19589j(), this.f52213p));
                m19588i = m19578e;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            if (!(((C12391m) obj).f52290n instanceof C12360A)) {
                arrayList3.add(obj);
            }
        }
        int size2 = arrayList3.size();
        int i12 = 0;
        while (i12 < size2) {
            Object obj2 = arrayList3.get(i12);
            i12++;
            C12391m c12391m3 = (C12391m) obj2;
            List list = (List) AbstractC1147p.m2308T0(arrayList2);
            if (AbstractC5444k.m9023c((list == null || (c12391m = (C12391m) AbstractC1147p.m2307S0(list)) == null || (abstractC12403y = c12391m.f52290n) == null) ? null : abstractC12403y.f52355m, c12391m3.f52290n.f52355m)) {
                list.add(c12391m3);
            } else {
                arrayList2.add(AbstractC1148q.m2348k0(c12391m3));
            }
        }
        C5453t c5453t = new C5453t();
        int size3 = arrayList2.size();
        while (i9 < size3) {
            Object obj3 = arrayList2.get(i9);
            i9++;
            List list2 = (List) obj3;
            AbstractC12377S m19620b = this.f52219v.m19620b(((C12391m) AbstractC1147p.m2299K0(list2)).f52290n.f52355m);
            this.f52221x = new C1890w0(c5453t, arrayList, new C5455v(), this, bundle, 3);
            m19620b.mo363d(list2, c12366g);
            this.f52221x = null;
        }
        return c5453t.f22109m;
    }

    /* renamed from: x */
    public final void m19601x(C12391m c12391m) {
        AbstractC5444k.m9028h(c12391m, "child");
        C12391m c12391m2 = (C12391m) this.f52208k.remove(c12391m);
        if (c12391m2 == null) {
            return;
        }
        LinkedHashMap linkedHashMap = this.f52209l;
        AtomicInteger atomicInteger = (AtomicInteger) linkedHashMap.get(c12391m2);
        Integer valueOf = atomicInteger != null ? Integer.valueOf(atomicInteger.decrementAndGet()) : null;
        if (valueOf != null && valueOf.intValue() == 0) {
            C12393o c12393o = (C12393o) this.f52220w.get(this.f52219v.m19620b(c12391m2.f52290n.f52355m));
            if (c12393o != null) {
                c12393o.m19635b(c12391m2);
            }
            linkedHashMap.remove(c12391m2);
        }
    }

    /* renamed from: y */
    public final void m19602y() {
        AtomicInteger atomicInteger;
        C9497U c9497u;
        Set set;
        ArrayList m2334t1 = AbstractC1147p.m2334t1(this.f52204g);
        if (m2334t1.isEmpty()) {
            return;
        }
        AbstractC12403y abstractC12403y = ((C12391m) AbstractC1147p.m2307S0(m2334t1)).f52290n;
        ArrayList arrayList = new ArrayList();
        if (abstractC12403y instanceof InterfaceC12382d) {
            Iterator it = AbstractC1147p.m2320f1(m2334t1).iterator();
            while (it.hasNext()) {
                AbstractC12403y abstractC12403y2 = ((C12391m) it.next()).f52290n;
                arrayList.add(abstractC12403y2);
                if (!(abstractC12403y2 instanceof InterfaceC12382d) && !(abstractC12403y2 instanceof C12360A)) {
                    break;
                }
            }
        }
        HashMap hashMap = new HashMap();
        for (C12391m c12391m : AbstractC1147p.m2320f1(m2334t1)) {
            EnumC6223p enumC6223p = c12391m.f52299w;
            AbstractC12403y abstractC12403y3 = c12391m.f52290n;
            EnumC6223p enumC6223p2 = EnumC6223p.f24880q;
            EnumC6223p enumC6223p3 = EnumC6223p.f24879p;
            if (abstractC12403y != null && abstractC12403y3.f52360r == abstractC12403y.f52360r) {
                if (enumC6223p != enumC6223p2) {
                    C12393o c12393o = (C12393o) this.f52220w.get(this.f52219v.m19620b(abstractC12403y3.f52355m));
                    if (AbstractC5444k.m9023c((c12393o == null || (c9497u = c12393o.f52310f) == null || (set = (Set) ((C9528m0) c9497u.f40064m).getValue()) == null) ? null : Boolean.valueOf(set.contains(c12391m)), Boolean.TRUE) || ((atomicInteger = (AtomicInteger) this.f52209l.get(c12391m)) != null && atomicInteger.get() == 0)) {
                        hashMap.put(c12391m, enumC6223p3);
                    } else {
                        hashMap.put(c12391m, enumC6223p2);
                    }
                }
                AbstractC12403y abstractC12403y4 = (AbstractC12403y) AbstractC1147p.m2301M0(arrayList);
                if (abstractC12403y4 != null && abstractC12403y4.f52360r == abstractC12403y3.f52360r) {
                    AbstractC1154w.m2358A0(arrayList);
                }
                abstractC12403y = abstractC12403y.f52356n;
            } else if (arrayList.isEmpty() || abstractC12403y3.f52360r != ((AbstractC12403y) AbstractC1147p.m2299K0(arrayList)).f52360r) {
                c12391m.m19631f(EnumC6223p.f24878o);
            } else {
                AbstractC12403y abstractC12403y5 = (AbstractC12403y) AbstractC1154w.m2358A0(arrayList);
                if (enumC6223p == enumC6223p2) {
                    c12391m.m19631f(enumC6223p3);
                } else if (enumC6223p != enumC6223p3) {
                    hashMap.put(c12391m, enumC6223p3);
                }
                C12360A c12360a = abstractC12403y5.f52356n;
                if (c12360a != null && !arrayList.contains(c12360a)) {
                    arrayList.add(c12360a);
                }
            }
        }
        int size = m2334t1.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = m2334t1.get(i8);
            i8++;
            C12391m c12391m2 = (C12391m) obj;
            EnumC6223p enumC6223p4 = (EnumC6223p) hashMap.get(c12391m2);
            if (enumC6223p4 != null) {
                c12391m2.m19631f(enumC6223p4);
            } else {
                c12391m2.m19632i();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [V6.a, W6.i] */
    /* renamed from: z */
    public final void m19603z() {
        int i8;
        boolean z8 = false;
        if (this.f52218u) {
            C1144m c1144m = this.f52204g;
            if (c1144m == null || !c1144m.isEmpty()) {
                Iterator it = c1144m.iterator();
                i8 = 0;
                while (it.hasNext()) {
                    if (!(((C12391m) it.next()).f52290n instanceof C12360A) && (i8 = i8 + 1) < 0) {
                        AbstractC1148q.m2352o0();
                        throw null;
                    }
                }
            } else {
                i8 = 0;
            }
            if (i8 > 1) {
                z8 = true;
            }
        }
        C1666D c1666d = this.f52217t;
        c1666d.f27202a = z8;
        ?? r02 = c1666d.f27204c;
        if (r02 != 0) {
            r02.mo15a();
        }
    }
}
