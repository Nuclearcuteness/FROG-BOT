package p445z3;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.AbstractC6195S;
import androidx.lifecycle.C6198V;
import androidx.lifecycle.C6202Z;
import androidx.lifecycle.C6208c0;
import androidx.lifecycle.C6232y;
import androidx.lifecycle.EnumC6223p;
import androidx.lifecycle.InterfaceC6204a0;
import androidx.lifecycle.InterfaceC6210d0;
import androidx.lifecycle.InterfaceC6217j;
import androidx.lifecycle.InterfaceC6230w;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import p009B0.C0287d;
import p041E6.C0916o;
import p073I3.C1760f;
import p073I3.InterfaceC1761g;
import p106M1.AbstractC2997b;
import p106M1.C2998c;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: z3.m */
/* loaded from: classes.dex */
public final class C12391m implements InterfaceC6230w, InterfaceC6210d0, InterfaceC6217j, InterfaceC1761g {

    /* renamed from: m */
    public final Context f52289m;

    /* renamed from: n */
    public AbstractC12403y f52290n;

    /* renamed from: o */
    public final Bundle f52291o;

    /* renamed from: p */
    public EnumC6223p f52292p;

    /* renamed from: q */
    public final C12397s f52293q;

    /* renamed from: r */
    public final String f52294r;

    /* renamed from: s */
    public final Bundle f52295s;

    /* renamed from: t */
    public final C6232y f52296t = new C6232y(this);

    /* renamed from: u */
    public final C0287d f52297u = new C0287d(this);

    /* renamed from: v */
    public boolean f52298v;

    /* renamed from: w */
    public EnumC6223p f52299w;

    /* renamed from: x */
    public final C6198V f52300x;

    public C12391m(Context context, AbstractC12403y abstractC12403y, Bundle bundle, EnumC6223p enumC6223p, C12397s c12397s, String str, Bundle bundle2) {
        this.f52289m = context;
        this.f52290n = abstractC12403y;
        this.f52291o = bundle;
        this.f52292p = enumC6223p;
        this.f52293q = c12397s;
        this.f52294r = str;
        this.f52295s = bundle2;
        C0916o m19507B = AbstractC12295c.m19507B(new C12390l(this, 0));
        AbstractC12295c.m19507B(new C12390l(this, 1));
        this.f52299w = EnumC6223p.f24877n;
        this.f52300x = (C6198V) m19507B.getValue();
    }

    @Override // p073I3.InterfaceC1761g
    /* renamed from: b */
    public final C1760f mo3691b() {
        return (C1760f) this.f52297u.f936c;
    }

    /* renamed from: c */
    public final Bundle m19630c() {
        Bundle bundle = this.f52291o;
        if (bundle == null) {
            return null;
        }
        return new Bundle(bundle);
    }

    @Override // androidx.lifecycle.InterfaceC6217j
    /* renamed from: d */
    public final InterfaceC6204a0 mo3693d() {
        return this.f52300x;
    }

    @Override // androidx.lifecycle.InterfaceC6217j
    /* renamed from: e */
    public final C2998c mo3694e() {
        C2998c c2998c = new C2998c(0);
        Context context = this.f52289m;
        Object applicationContext = context != null ? context.getApplicationContext() : null;
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        LinkedHashMap linkedHashMap = (LinkedHashMap) c2998c.f10826a;
        if (application != null) {
            linkedHashMap.put(C6202Z.f24853e, application);
        }
        linkedHashMap.put(AbstractC6195S.f24832a, this);
        linkedHashMap.put(AbstractC6195S.f24833b, this);
        Bundle m19630c = m19630c();
        if (m19630c != null) {
            linkedHashMap.put(AbstractC6195S.f24834c, m19630c);
        }
        return c2998c;
    }

    public final boolean equals(Object obj) {
        Set<String> keySet;
        if (obj != null && (obj instanceof C12391m)) {
            C12391m c12391m = (C12391m) obj;
            if (AbstractC5444k.m9023c(this.f52294r, c12391m.f52294r) && AbstractC5444k.m9023c(this.f52290n, c12391m.f52290n) && AbstractC5444k.m9023c(this.f52296t, c12391m.f52296t) && AbstractC5444k.m9023c((C1760f) this.f52297u.f936c, (C1760f) c12391m.f52297u.f936c)) {
                Bundle bundle = this.f52291o;
                Bundle bundle2 = c12391m.f52291o;
                if (AbstractC5444k.m9023c(bundle, bundle2)) {
                    return true;
                }
                if (bundle != null && (keySet = bundle.keySet()) != null) {
                    Set<String> set = keySet;
                    if ((set instanceof Collection) && set.isEmpty()) {
                        return true;
                    }
                    for (String str : set) {
                        if (!AbstractC5444k.m9023c(bundle.get(str), bundle2 != null ? bundle2.get(str) : null)) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: f */
    public final void m19631f(EnumC6223p enumC6223p) {
        AbstractC5444k.m9028h(enumC6223p, "maxState");
        this.f52299w = enumC6223p;
        m19632i();
    }

    @Override // androidx.lifecycle.InterfaceC6210d0
    /* renamed from: g */
    public final C6208c0 mo3696g() {
        if (!this.f52298v) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
        }
        if (this.f52296t.f24891d == EnumC6223p.f24876m) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.");
        }
        C12397s c12397s = this.f52293q;
        if (c12397s == null) {
            throw new IllegalStateException("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.");
        }
        String str = this.f52294r;
        AbstractC5444k.m9028h(str, "backStackEntryId");
        LinkedHashMap linkedHashMap = c12397s.f52328b;
        C6208c0 c6208c0 = (C6208c0) linkedHashMap.get(str);
        if (c6208c0 != null) {
            return c6208c0;
        }
        C6208c0 c6208c02 = new C6208c0();
        linkedHashMap.put(str, c6208c02);
        return c6208c02;
    }

    @Override // androidx.lifecycle.InterfaceC6230w
    /* renamed from: h */
    public final AbstractC2997b mo3697h() {
        return this.f52296t;
    }

    public final int hashCode() {
        Set<String> keySet;
        int hashCode = this.f52290n.hashCode() + (this.f52294r.hashCode() * 31);
        Bundle bundle = this.f52291o;
        if (bundle != null && (keySet = bundle.keySet()) != null) {
            Iterator<T> it = keySet.iterator();
            while (it.hasNext()) {
                int i8 = hashCode * 31;
                Object obj = bundle.get((String) it.next());
                hashCode = i8 + (obj != null ? obj.hashCode() : 0);
            }
        }
        return ((C1760f) this.f52297u.f936c).hashCode() + ((this.f52296t.hashCode() + (hashCode * 31)) * 31);
    }

    /* renamed from: i */
    public final void m19632i() {
        if (!this.f52298v) {
            C0287d c0287d = this.f52297u;
            c0287d.m644e();
            this.f52298v = true;
            if (this.f52293q != null) {
                AbstractC6195S.m10576e(this);
            }
            c0287d.m645f(this.f52295s);
        }
        int ordinal = this.f52292p.ordinal();
        int ordinal2 = this.f52299w.ordinal();
        C6232y c6232y = this.f52296t;
        if (ordinal < ordinal2) {
            c6232y.m10605m(this.f52292p);
        } else {
            c6232y.m10605m(this.f52299w);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(C12391m.class.getSimpleName());
        sb.append("(" + this.f52294r + ')');
        sb.append(" destination=");
        sb.append(this.f52290n);
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "sb.toString()");
        return sb2;
    }
}
