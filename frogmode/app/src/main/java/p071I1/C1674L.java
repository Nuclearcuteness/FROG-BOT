package p071I1;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p188W.AbstractC5147m;

/* renamed from: I1.L */
/* loaded from: classes3.dex */
public final class C1674L implements InterfaceC1672J {

    /* renamed from: a */
    public final /* synthetic */ AbstractC1675M f5854a;

    public C1674L(AbstractC1675M abstractC1675M) {
        this.f5854a = abstractC1675M;
    }

    @Override // p071I1.InterfaceC1672J
    /* renamed from: a */
    public final boolean mo3608a(ArrayList arrayList, ArrayList arrayList2) {
        boolean m3627R;
        AbstractC1675M abstractC1675M = this.f5854a;
        abstractC1675M.getClass();
        if (AbstractC1675M.m3610J(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + abstractC1675M.f5871a);
        }
        int i8 = 0;
        if (abstractC1675M.f5874d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            m3627R = false;
        } else {
            C1688a c1688a = (C1688a) AbstractC5147m.m8441l(1, abstractC1675M.f5874d);
            abstractC1675M.f5878h = c1688a;
            ArrayList arrayList3 = c1688a.f5954a;
            int size = arrayList3.size();
            int i9 = 0;
            while (i9 < size) {
                Object obj = arrayList3.get(i9);
                i9++;
                AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = ((C1683V) obj).f5935b;
                if (abstractComponentCallbacksC1710u != null) {
                    abstractComponentCallbacksC1710u.f6086y = true;
                }
            }
            m3627R = abstractC1675M.m3627R(arrayList, arrayList2, -1, 0);
        }
        if (!abstractC1675M.f5884n.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i10 = 0;
            while (i10 < size2) {
                Object obj2 = arrayList.get(i10);
                i10++;
                linkedHashSet.addAll(AbstractC1675M.m3609E((C1688a) obj2));
            }
            ArrayList arrayList4 = abstractC1675M.f5884n;
            int size3 = arrayList4.size();
            while (i8 < size3) {
                Object obj3 = arrayList4.get(i8);
                i8++;
                if (obj3 != null) {
                    throw new ClassCastException();
                }
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw null;
                }
            }
        }
        return m3627R;
    }
}
