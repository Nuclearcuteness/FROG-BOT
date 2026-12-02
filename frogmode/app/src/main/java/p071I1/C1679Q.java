package p071I1;

import android.util.Log;
import androidx.lifecycle.AbstractC6201Y;
import androidx.lifecycle.C6208c0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: I1.Q */
/* loaded from: classes.dex */
public final class C1679Q extends AbstractC6201Y {

    /* renamed from: h */
    public static final C1678P f5907h = new C1678P(0);

    /* renamed from: e */
    public final boolean f5911e;

    /* renamed from: b */
    public final HashMap f5908b = new HashMap();

    /* renamed from: c */
    public final HashMap f5909c = new HashMap();

    /* renamed from: d */
    public final HashMap f5910d = new HashMap();

    /* renamed from: f */
    public boolean f5912f = false;

    /* renamed from: g */
    public boolean f5913g = false;

    public C1679Q(boolean z8) {
        this.f5911e = z8;
    }

    @Override // androidx.lifecycle.AbstractC6201Y
    /* renamed from: d */
    public final void mo359d() {
        if (AbstractC1675M.m3610J(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f5912f = true;
    }

    /* renamed from: e */
    public final void m3669e(AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u, boolean z8) {
        if (AbstractC1675M.m3610J(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + abstractComponentCallbacksC1710u);
        }
        m3671g(abstractComponentCallbacksC1710u.f6078q, z8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1679Q.class == obj.getClass()) {
            C1679Q c1679q = (C1679Q) obj;
            if (this.f5908b.equals(c1679q.f5908b) && this.f5909c.equals(c1679q.f5909c) && this.f5910d.equals(c1679q.f5910d)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final void m3670f(String str, boolean z8) {
        if (AbstractC1675M.m3610J(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        m3671g(str, z8);
    }

    /* renamed from: g */
    public final void m3671g(String str, boolean z8) {
        HashMap hashMap = this.f5909c;
        C1679Q c1679q = (C1679Q) hashMap.get(str);
        if (c1679q != null) {
            if (z8) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(c1679q.f5909c.keySet());
                int size = arrayList.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList.get(i8);
                    i8++;
                    c1679q.m3670f((String) obj, true);
                }
            }
            c1679q.mo359d();
            hashMap.remove(str);
        }
        HashMap hashMap2 = this.f5910d;
        C6208c0 c6208c0 = (C6208c0) hashMap2.get(str);
        if (c6208c0 != null) {
            c6208c0.m10594a();
            hashMap2.remove(str);
        }
    }

    /* renamed from: h */
    public final void m3672h(AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u) {
        if (this.f5913g) {
            if (AbstractC1675M.m3610J(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f5908b.remove(abstractComponentCallbacksC1710u.f6078q) == null || !AbstractC1675M.m3610J(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + abstractComponentCallbacksC1710u);
        }
    }

    public final int hashCode() {
        return this.f5910d.hashCode() + ((this.f5909c.hashCode() + (this.f5908b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.f5908b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.f5909c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.f5910d.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
