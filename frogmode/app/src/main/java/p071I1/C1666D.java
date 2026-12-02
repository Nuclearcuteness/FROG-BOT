package p071I1;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p008B.AbstractC0203L;
import p055G2.RunnableC1218c;
import p251d.AbstractC6778B;
import p251d.C6792b;
import p445z3.C12363D;

/* renamed from: I1.D */
/* loaded from: classes.dex */
public final class C1666D extends AbstractC6778B {

    /* renamed from: d */
    public final /* synthetic */ int f5843d;

    /* renamed from: e */
    public final /* synthetic */ Object f5844e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1666D(int i8, Object obj) {
        super(false);
        this.f5843d = i8;
        this.f5844e = obj;
    }

    @Override // p251d.AbstractC6778B
    /* renamed from: a */
    public void mo3597a() {
        switch (this.f5843d) {
            case 0:
                boolean m3610J = AbstractC1675M.m3610J(3);
                AbstractC1675M abstractC1675M = (AbstractC1675M) this.f5844e;
                if (m3610J) {
                    Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + abstractC1675M);
                }
                abstractC1675M.getClass();
                if (AbstractC1675M.m3610J(3)) {
                    Log.d("FragmentManager", "cancelBackStackTransition for transition " + abstractC1675M.f5878h);
                }
                C1688a c1688a = abstractC1675M.f5878h;
                if (c1688a != null) {
                    c1688a.f5971r = false;
                    c1688a.m3708d();
                    C1688a c1688a2 = abstractC1675M.f5878h;
                    RunnableC1218c runnableC1218c = new RunnableC1218c(5, abstractC1675M);
                    if (c1688a2.f5969p == null) {
                        c1688a2.f5969p = new ArrayList();
                    }
                    c1688a2.f5969p.add(runnableC1218c);
                    abstractC1675M.f5878h.m3709e(false, true);
                    abstractC1675M.f5879i = true;
                    abstractC1675M.m3615A(true);
                    Iterator it = abstractC1675M.m3643e().iterator();
                    while (it.hasNext()) {
                        ((C1701l) it.next()).m3724f();
                    }
                    abstractC1675M.f5879i = false;
                    abstractC1675M.f5878h = null;
                    break;
                }
                break;
        }
    }

    @Override // p251d.AbstractC6778B
    /* renamed from: b */
    public final void mo3598b() {
        switch (this.f5843d) {
            case 0:
                boolean m3610J = AbstractC1675M.m3610J(3);
                AbstractC1675M abstractC1675M = (AbstractC1675M) this.f5844e;
                if (m3610J) {
                    Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + abstractC1675M);
                }
                abstractC1675M.f5879i = true;
                abstractC1675M.m3615A(true);
                int i8 = 0;
                abstractC1675M.f5879i = false;
                C1688a c1688a = abstractC1675M.f5878h;
                C1666D c1666d = abstractC1675M.f5880j;
                if (c1688a == null) {
                    if (c1666d.f27202a) {
                        if (AbstractC1675M.m3610J(3)) {
                            Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                        }
                        abstractC1675M.m3626Q();
                        return;
                    } else {
                        if (AbstractC1675M.m3610J(3)) {
                            Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                        }
                        abstractC1675M.f5877g.m12113c();
                        return;
                    }
                }
                ArrayList arrayList = abstractC1675M.f5884n;
                if (!arrayList.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC1675M.m3609E(abstractC1675M.f5878h));
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj = arrayList.get(i9);
                        i9++;
                        AbstractC0203L.m524y(obj);
                        Iterator it = linkedHashSet.iterator();
                        if (it.hasNext()) {
                            throw null;
                        }
                    }
                }
                ArrayList arrayList2 = abstractC1675M.f5878h.f5954a;
                int size2 = arrayList2.size();
                int i10 = 0;
                while (i10 < size2) {
                    Object obj2 = arrayList2.get(i10);
                    i10++;
                    AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = ((C1683V) obj2).f5935b;
                    if (abstractComponentCallbacksC1710u != null) {
                        abstractComponentCallbacksC1710u.f6086y = false;
                    }
                }
                Iterator it2 = abstractC1675M.m3645f(new ArrayList(Collections.singletonList(abstractC1675M.f5878h)), 0, 1).iterator();
                while (it2.hasNext()) {
                    ((C1701l) it2.next()).m3721c();
                }
                ArrayList arrayList3 = abstractC1675M.f5878h.f5954a;
                int size3 = arrayList3.size();
                while (i8 < size3) {
                    Object obj3 = arrayList3.get(i8);
                    i8++;
                    AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u2 = ((C1683V) obj3).f5935b;
                    if (abstractComponentCallbacksC1710u2 != null && abstractComponentCallbacksC1710u2.f6059R == null) {
                        abstractC1675M.m3646g(abstractComponentCallbacksC1710u2).m3683k();
                    }
                }
                abstractC1675M.f5878h = null;
                abstractC1675M.m3644e0();
                if (AbstractC1675M.m3610J(3)) {
                    Log.d("FragmentManager", "Op is being set to null");
                    Log.d("FragmentManager", "OnBackPressedCallback enabled=" + c1666d.f27202a + " for  FragmentManager " + abstractC1675M);
                    return;
                }
                return;
            default:
                ((C12363D) this.f5844e).m19595q();
                return;
        }
    }

    @Override // p251d.AbstractC6778B
    /* renamed from: c */
    public void mo3599c(C6792b c6792b) {
        switch (this.f5843d) {
            case 0:
                boolean m3610J = AbstractC1675M.m3610J(2);
                AbstractC1675M abstractC1675M = (AbstractC1675M) this.f5844e;
                if (m3610J) {
                    Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + abstractC1675M);
                }
                if (abstractC1675M.f5878h != null) {
                    Iterator it = abstractC1675M.m3645f(new ArrayList(Collections.singletonList(abstractC1675M.f5878h)), 0, 1).iterator();
                    while (it.hasNext()) {
                        ((C1701l) it.next()).m3726j(c6792b);
                    }
                    Iterator it2 = abstractC1675M.f5884n.iterator();
                    if (it2.hasNext()) {
                        AbstractC0203L.m524y(it2.next());
                        throw null;
                    }
                    return;
                }
                return;
            default:
                super.mo3599c(c6792b);
                return;
        }
    }

    @Override // p251d.AbstractC6778B
    /* renamed from: d */
    public void mo3600d(C6792b c6792b) {
        switch (this.f5843d) {
            case 0:
                boolean m3610J = AbstractC1675M.m3610J(3);
                AbstractC1675M abstractC1675M = (AbstractC1675M) this.f5844e;
                if (m3610J) {
                    Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + abstractC1675M);
                }
                abstractC1675M.m3663x();
                abstractC1675M.m3664y(new C1674L(abstractC1675M), false);
                break;
            default:
                super.mo3600d(c6792b);
                break;
        }
    }
}
