package androidx.lifecycle;

import android.os.Bundle;
import android.view.View;
import com.anilili.MainActivity;
import com.frogmode.skeleton.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicReference;
import p041E6.C0910i;
import p071I1.C1678P;
import p073I3.C1756b;
import p073I3.C1760f;
import p073I3.InterfaceC1759e;
import p073I3.InterfaceC1761g;
import p093K6.C2724k;
import p093K6.InterfaceC2723j;
import p100L4.C2792A;
import p106M1.AbstractC2997b;
import p106M1.C2996a;
import p106M1.C2998c;
import p122O1.C3236a;
import p122O1.C3239d;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5458y;
import p247c4.C6491A;
import p259d7.AbstractC6904o;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7640H0;
import p340m7.AbstractC10217o;
import p357o7.C10363e;

/* renamed from: androidx.lifecycle.S */
/* loaded from: classes.dex */
public abstract class AbstractC6195S {

    /* renamed from: a */
    public static final C2792A f24832a = new C2792A(19);

    /* renamed from: b */
    public static final C2792A f24833b = new C2792A(20);

    /* renamed from: c */
    public static final C2792A f24834c = new C2792A(18);

    /* renamed from: d */
    public static final C3239d f24835d = new C3239d();

    /* renamed from: a */
    public static final void m10572a(AbstractC6201Y abstractC6201Y, C1760f c1760f, AbstractC2997b abstractC2997b) {
        AbstractC5444k.m9028h(c1760f, "registry");
        AbstractC5444k.m9028h(abstractC2997b, "lifecycle");
        C6194Q c6194q = (C6194Q) abstractC6201Y.m10591c("androidx.lifecycle.savedstate.vm.tag");
        if (c6194q == null || c6194q.f24831o) {
            return;
        }
        c6194q.m10571l(c1760f, abstractC2997b);
        m10583l(c1760f, abstractC2997b);
    }

    /* renamed from: b */
    public static final C6194Q m10573b(C1760f c1760f, AbstractC2997b abstractC2997b, String str, Bundle bundle) {
        AbstractC5444k.m9028h(c1760f, "registry");
        AbstractC5444k.m9028h(abstractC2997b, "lifecycle");
        Bundle m3839a = c1760f.m3839a(str);
        Class[] clsArr = C6193P.f24823f;
        C6194Q c6194q = new C6194Q(str, m10574c(m3839a, bundle));
        c6194q.m10571l(c1760f, abstractC2997b);
        m10583l(c1760f, abstractC2997b);
        return c6194q;
    }

    /* renamed from: c */
    public static C6193P m10574c(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            if (bundle2 == null) {
                return new C6193P();
            }
            HashMap hashMap = new HashMap();
            for (String str : bundle2.keySet()) {
                AbstractC5444k.m9027g(str, "key");
                hashMap.put(str, bundle2.get(str));
            }
            return new C6193P(hashMap);
        }
        ClassLoader classLoader = C6193P.class.getClassLoader();
        AbstractC5444k.m9025e(classLoader);
        bundle.setClassLoader(classLoader);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
        if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
            throw new IllegalStateException("Invalid bundle passed as restored state");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = parcelableArrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            Object obj = parcelableArrayList.get(i8);
            AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type kotlin.String");
            linkedHashMap.put((String) obj, parcelableArrayList2.get(i8));
        }
        return new C6193P(linkedHashMap);
    }

    /* renamed from: d */
    public static final C6193P m10575d(C2998c c2998c) {
        C2792A c2792a = f24832a;
        LinkedHashMap linkedHashMap = (LinkedHashMap) c2998c.f10826a;
        InterfaceC1761g interfaceC1761g = (InterfaceC1761g) linkedHashMap.get(c2792a);
        if (interfaceC1761g == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        InterfaceC6210d0 interfaceC6210d0 = (InterfaceC6210d0) linkedHashMap.get(f24833b);
        if (interfaceC6210d0 == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) linkedHashMap.get(f24834c);
        String str = (String) linkedHashMap.get(C3239d.f11694a);
        if (str == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        }
        InterfaceC1759e m3840b = interfaceC1761g.mo3691b().m3840b();
        C6196T c6196t = m3840b instanceof C6196T ? (C6196T) m3840b : null;
        if (c6196t == null) {
            throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        }
        LinkedHashMap linkedHashMap2 = m10580i(interfaceC6210d0).f24840b;
        C6193P c6193p = (C6193P) linkedHashMap2.get(str);
        if (c6193p != null) {
            return c6193p;
        }
        Class[] clsArr = C6193P.f24823f;
        c6196t.m10584b();
        Bundle bundle2 = c6196t.f24838c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = c6196t.f24838c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = c6196t.f24838c;
        if (bundle5 != null && bundle5.isEmpty()) {
            c6196t.f24838c = null;
        }
        C6193P m10574c = m10574c(bundle3, bundle);
        linkedHashMap2.put(str, m10574c);
        return m10574c;
    }

    /* renamed from: e */
    public static final void m10576e(InterfaceC1761g interfaceC1761g) {
        EnumC6223p mo5283b = interfaceC1761g.mo3697h().mo5283b();
        if (mo5283b != EnumC6223p.f24877n && mo5283b != EnumC6223p.f24878o) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (interfaceC1761g.mo3691b().m3840b() == null) {
            C6196T c6196t = new C6196T(interfaceC1761g.mo3691b(), (InterfaceC6210d0) interfaceC1761g);
            interfaceC1761g.mo3691b().m3841c("androidx.lifecycle.internal.SavedStateHandlesProvider", c6196t);
            interfaceC1761g.mo3697h().mo5282a(new C1756b(1, c6196t));
        }
    }

    /* renamed from: f */
    public static final InterfaceC6230w m10577f(View view) {
        AbstractC5444k.m9028h(view, "<this>");
        return (InterfaceC6230w) AbstractC6904o.m12206s0(AbstractC6904o.m12211x0(AbstractC6904o.m12207t0(view, C6212e0.f24864o), C6212e0.f24865p));
    }

    /* renamed from: g */
    public static final InterfaceC6210d0 m10578g(View view) {
        AbstractC5444k.m9028h(view, "<this>");
        return (InterfaceC6210d0) AbstractC6904o.m12206s0(AbstractC6904o.m12211x0(AbstractC6904o.m12207t0(view, C6212e0.f24866q), C6212e0.f24867r));
    }

    /* renamed from: h */
    public static final C6225r m10579h(MainActivity mainActivity) {
        C6232y c6232y = mainActivity.f37197m;
        AbstractC5444k.m9028h(c6232y, "<this>");
        while (true) {
            AtomicReference atomicReference = (AtomicReference) c6232y.f10826a;
            C6225r c6225r = (C6225r) atomicReference.get();
            if (c6225r != null) {
                return c6225r;
            }
            C7640H0 m13223d = AbstractC7635F.m13223d();
            C10363e c10363e = AbstractC7655P.f31475a;
            C6225r c6225r2 = new C6225r(c6232y, AbstractC4759u.m7874R(m13223d, AbstractC10217o.f43607a.f36049r));
            while (!atomicReference.compareAndSet(null, c6225r2)) {
                if (atomicReference.get() != null) {
                    break;
                }
            }
            C10363e c10363e2 = AbstractC7655P.f31475a;
            AbstractC7635F.m13243x(c6225r2, AbstractC10217o.f43607a.f36049r, null, new C6224q(c6225r2, null), 2);
            return c6225r2;
        }
    }

    /* renamed from: i */
    public static final C6197U m10580i(InterfaceC6210d0 interfaceC6210d0) {
        C1678P c1678p = new C1678P(1);
        C6208c0 mo3696g = interfaceC6210d0.mo3696g();
        AbstractC2997b mo3694e = interfaceC6210d0 instanceof InterfaceC6217j ? ((InterfaceC6217j) interfaceC6210d0).mo3694e() : C2996a.f10825b;
        AbstractC5444k.m9028h(mo3696g, "store");
        AbstractC5444k.m9028h(mo3694e, "defaultCreationExtras");
        return (C6197U) new C6491A(mo3696g, c1678p, mo3694e).m11272D(AbstractC5458y.m9035a(C6197U.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    /* renamed from: j */
    public static final C3236a m10581j(AbstractC6201Y abstractC6201Y) {
        C3236a c3236a;
        AbstractC5444k.m9028h(abstractC6201Y, "<this>");
        synchronized (f24835d) {
            c3236a = (C3236a) abstractC6201Y.m10591c("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (c3236a == null) {
                InterfaceC2723j interfaceC2723j = C2724k.f9706m;
                try {
                    C10363e c10363e = AbstractC7655P.f31475a;
                    interfaceC2723j = AbstractC10217o.f43607a.f36049r;
                } catch (C0910i | IllegalStateException unused) {
                }
                C3236a c3236a2 = new C3236a(interfaceC2723j.mo3362t(AbstractC7635F.m13223d()));
                abstractC6201Y.m10589a("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", c3236a2);
                c3236a = c3236a2;
            }
        }
        return c3236a;
    }

    /* renamed from: k */
    public static final void m10582k(View view, InterfaceC6230w interfaceC6230w) {
        AbstractC5444k.m9028h(view, "<this>");
        view.setTag(R.id.view_tree_lifecycle_owner, interfaceC6230w);
    }

    /* renamed from: l */
    public static void m10583l(C1760f c1760f, AbstractC2997b abstractC2997b) {
        EnumC6223p mo5283b = abstractC2997b.mo5283b();
        if (mo5283b == EnumC6223p.f24877n || mo5283b.compareTo(EnumC6223p.f24879p) >= 0) {
            c1760f.m3842d();
        } else {
            abstractC2997b.mo5282a(new C6219l(c1760f, abstractC2997b));
        }
    }
}
