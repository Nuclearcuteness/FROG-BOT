package p071I1;

import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.EnumC6222o;
import androidx.lifecycle.EnumC6223p;
import com.anilili.MainActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import p079J1.AbstractC1900d;
import p079J1.C1897a;
import p079J1.C1899c;
import p095L.C2770w;
import p131P1.C3492b;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p247c4.C6494c;
import p247c4.C6507p;
import p384s.C10818I;

/* renamed from: I1.U */
/* loaded from: classes3.dex */
public final class C1682U {

    /* renamed from: a */
    public final C6494c f5929a;

    /* renamed from: b */
    public final C6507p f5930b;

    /* renamed from: c */
    public final AbstractComponentCallbacksC1710u f5931c;

    /* renamed from: d */
    public boolean f5932d = false;

    /* renamed from: e */
    public int f5933e = -1;

    public C1682U(C6494c c6494c, C6507p c6507p, AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u) {
        this.f5929a = c6494c;
        this.f5930b = c6507p;
        this.f5931c = abstractComponentCallbacksC1710u;
    }

    /* renamed from: a */
    public final void m3673a() {
        boolean m3610J = AbstractC1675M.m3610J(3);
        AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = this.f5931c;
        if (m3610J) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + abstractComponentCallbacksC1710u);
        }
        Bundle bundle = abstractComponentCallbacksC1710u.f6075n;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        abstractComponentCallbacksC1710u.f6049H.m3625P();
        abstractComponentCallbacksC1710u.f6074m = 3;
        abstractComponentCallbacksC1710u.f6058Q = false;
        abstractComponentCallbacksC1710u.mo3735q();
        if (!abstractComponentCallbacksC1710u.f6058Q) {
            throw new C1691b0("Fragment " + abstractComponentCallbacksC1710u + " did not call through to super.onActivityCreated()");
        }
        if (AbstractC1675M.m3610J(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + abstractComponentCallbacksC1710u);
        }
        abstractComponentCallbacksC1710u.f6075n = null;
        C1676N c1676n = abstractComponentCallbacksC1710u.f6049H;
        c1676n.f5862H = false;
        c1676n.f5863I = false;
        c1676n.f5869O.f5913g = false;
        c1676n.m3660u(4);
        this.f5929a.m11314b(abstractComponentCallbacksC1710u, false);
    }

    /* renamed from: b */
    public final void m3674b() {
        boolean m3610J = AbstractC1675M.m3610J(3);
        AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = this.f5931c;
        if (m3610J) {
            Log.d("FragmentManager", "moveto ATTACHED: " + abstractComponentCallbacksC1710u);
        }
        AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u2 = abstractComponentCallbacksC1710u.f6080s;
        C1682U c1682u = null;
        C6507p c6507p = this.f5930b;
        if (abstractComponentCallbacksC1710u2 != null) {
            C1682U c1682u2 = (C1682U) ((HashMap) c6507p.f26250b).get(abstractComponentCallbacksC1710u2.f6078q);
            if (c1682u2 == null) {
                throw new IllegalStateException("Fragment " + abstractComponentCallbacksC1710u + " declared target fragment " + abstractComponentCallbacksC1710u.f6080s + " that does not belong to this FragmentManager!");
            }
            abstractComponentCallbacksC1710u.f6081t = abstractComponentCallbacksC1710u.f6080s.f6078q;
            abstractComponentCallbacksC1710u.f6080s = null;
            c1682u = c1682u2;
        } else {
            String str = abstractComponentCallbacksC1710u.f6081t;
            if (str != null && (c1682u = (C1682U) ((HashMap) c6507p.f26250b).get(str)) == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(abstractComponentCallbacksC1710u);
                sb.append(" declared target fragment ");
                throw new IllegalStateException(AbstractC5147m.m8448s(sb, abstractComponentCallbacksC1710u.f6081t, " that does not belong to this FragmentManager!"));
            }
        }
        if (c1682u != null) {
            c1682u.m3683k();
        }
        AbstractC1675M abstractC1675M = abstractComponentCallbacksC1710u.f6047F;
        abstractComponentCallbacksC1710u.f6048G = abstractC1675M.f5893w;
        abstractComponentCallbacksC1710u.f6050I = abstractC1675M.f5895y;
        C6494c c6494c = this.f5929a;
        c6494c.m11320i(abstractComponentCallbacksC1710u, false);
        ArrayList arrayList = abstractComponentCallbacksC1710u.f6072e0;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            ((C1706q) obj).m3744a();
        }
        arrayList.clear();
        abstractComponentCallbacksC1710u.f6049H.m3638b(abstractComponentCallbacksC1710u.f6048G, abstractComponentCallbacksC1710u.mo3734c(), abstractComponentCallbacksC1710u);
        abstractComponentCallbacksC1710u.f6074m = 0;
        abstractComponentCallbacksC1710u.f6058Q = false;
        abstractComponentCallbacksC1710u.mo3736s(abstractComponentCallbacksC1710u.f6048G.f6093o);
        if (!abstractComponentCallbacksC1710u.f6058Q) {
            throw new C1691b0("Fragment " + abstractComponentCallbacksC1710u + " did not call through to super.onAttach()");
        }
        Iterator it = abstractComponentCallbacksC1710u.f6047F.f5886p.iterator();
        while (it.hasNext()) {
            ((InterfaceC1680S) it.next()).mo3604c();
        }
        C1676N c1676n = abstractComponentCallbacksC1710u.f6049H;
        c1676n.f5862H = false;
        c1676n.f5863I = false;
        c1676n.f5869O.f5913g = false;
        c1676n.m3660u(0);
        c6494c.m11315c(abstractComponentCallbacksC1710u, false);
    }

    /* renamed from: c */
    public final int m3675c() {
        int i8;
        Object obj;
        Object obj2;
        AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = this.f5931c;
        if (abstractComponentCallbacksC1710u.f6047F == null) {
            return abstractComponentCallbacksC1710u.f6074m;
        }
        int i9 = this.f5933e;
        int ordinal = abstractComponentCallbacksC1710u.f6066Y.ordinal();
        int i10 = 0;
        if (ordinal == 1) {
            i9 = Math.min(i9, 0);
        } else if (ordinal == 2) {
            i9 = Math.min(i9, 1);
        } else if (ordinal == 3) {
            i9 = Math.min(i9, 5);
        } else if (ordinal != 4) {
            i9 = Math.min(i9, -1);
        }
        if (abstractComponentCallbacksC1710u.f6087z) {
            i9 = abstractComponentCallbacksC1710u.f6042A ? Math.max(this.f5933e, 2) : this.f5933e < 4 ? Math.min(i9, abstractComponentCallbacksC1710u.f6074m) : Math.min(i9, 1);
        }
        if (abstractComponentCallbacksC1710u.f6043B && abstractComponentCallbacksC1710u.f6059R == null) {
            i9 = Math.min(i9, 4);
        }
        if (!abstractComponentCallbacksC1710u.f6084w) {
            i9 = Math.min(i9, 1);
        }
        ViewGroup viewGroup = abstractComponentCallbacksC1710u.f6059R;
        if (viewGroup != null) {
            C1701l m3718h = C1701l.m3718h(viewGroup, abstractComponentCallbacksC1710u.m3752l());
            m3718h.getClass();
            ArrayList arrayList = m3718h.f6004b;
            int size = arrayList.size();
            int i11 = 0;
            while (true) {
                obj = null;
                if (i11 >= size) {
                    i8 = 2;
                    obj2 = null;
                    break;
                }
                obj2 = arrayList.get(i11);
                i11++;
                i8 = 2;
                ((AbstractC1687Z) obj2).getClass();
                if (AbstractC5444k.m9023c(null, abstractComponentCallbacksC1710u)) {
                    break;
                }
            }
            ArrayList arrayList2 = m3718h.f6005c;
            int size2 = arrayList2.size();
            while (true) {
                if (i10 >= size2) {
                    break;
                }
                Object obj3 = arrayList2.get(i10);
                i10++;
                ((AbstractC1687Z) obj3).getClass();
                if (AbstractC5444k.m9023c(null, abstractComponentCallbacksC1710u)) {
                    obj = obj3;
                    break;
                }
            }
        } else {
            i8 = 2;
        }
        if (abstractComponentCallbacksC1710u.f6085x) {
            i9 = abstractComponentCallbacksC1710u.m3756p() ? Math.min(i9, 1) : Math.min(i9, -1);
        }
        if (abstractComponentCallbacksC1710u.f6060S && abstractComponentCallbacksC1710u.f6074m < 5) {
            i9 = Math.min(i9, 4);
        }
        if (abstractComponentCallbacksC1710u.f6086y) {
            i9 = Math.max(i9, 3);
        }
        if (AbstractC1675M.m3610J(i8)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i9 + " for " + abstractComponentCallbacksC1710u);
        }
        return i9;
    }

    /* renamed from: d */
    public final void m3676d() {
        Bundle bundle;
        boolean m3610J = AbstractC1675M.m3610J(3);
        AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = this.f5931c;
        if (m3610J) {
            Log.d("FragmentManager", "moveto CREATED: " + abstractComponentCallbacksC1710u);
        }
        Bundle bundle2 = abstractComponentCallbacksC1710u.f6075n;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle("savedInstanceState") : null;
        if (abstractComponentCallbacksC1710u.f6064W) {
            abstractComponentCallbacksC1710u.f6074m = 1;
            Bundle bundle4 = abstractComponentCallbacksC1710u.f6075n;
            if (bundle4 == null || (bundle = bundle4.getBundle("childFragmentManager")) == null) {
                return;
            }
            abstractComponentCallbacksC1710u.f6049H.m3630U(bundle);
            C1676N c1676n = abstractComponentCallbacksC1710u.f6049H;
            c1676n.f5862H = false;
            c1676n.f5863I = false;
            c1676n.f5869O.f5913g = false;
            c1676n.m3660u(1);
            return;
        }
        C6494c c6494c = this.f5929a;
        c6494c.m11321j(abstractComponentCallbacksC1710u, false);
        abstractComponentCallbacksC1710u.f6049H.m3625P();
        abstractComponentCallbacksC1710u.f6074m = 1;
        abstractComponentCallbacksC1710u.f6058Q = false;
        abstractComponentCallbacksC1710u.f6067Z.mo5282a(new C1708s(0, abstractComponentCallbacksC1710u));
        abstractComponentCallbacksC1710u.mo3737t(bundle3);
        abstractComponentCallbacksC1710u.f6064W = true;
        if (abstractComponentCallbacksC1710u.f6058Q) {
            abstractComponentCallbacksC1710u.f6067Z.m10603k(EnumC6222o.ON_CREATE);
            c6494c.m11316d(abstractComponentCallbacksC1710u, false);
        } else {
            throw new C1691b0("Fragment " + abstractComponentCallbacksC1710u + " did not call through to super.onCreate()");
        }
    }

    /* renamed from: e */
    public final void m3677e() {
        String str;
        AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = this.f5931c;
        if (abstractComponentCallbacksC1710u.f6087z) {
            return;
        }
        if (AbstractC1675M.m3610J(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + abstractComponentCallbacksC1710u);
        }
        Bundle bundle = abstractComponentCallbacksC1710u.f6075n;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater mo3740w = abstractComponentCallbacksC1710u.mo3740w(bundle2);
        ViewGroup viewGroup2 = abstractComponentCallbacksC1710u.f6059R;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i8 = abstractComponentCallbacksC1710u.f6052K;
            if (i8 != 0) {
                if (i8 == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + abstractComponentCallbacksC1710u + " for a container view with no id");
                }
                viewGroup = (ViewGroup) abstractComponentCallbacksC1710u.f6047F.f5894x.mo3730O(i8);
                if (viewGroup == null) {
                    if (!abstractComponentCallbacksC1710u.f6044C && !abstractComponentCallbacksC1710u.f6043B) {
                        try {
                            str = abstractComponentCallbacksC1710u.m3745B().getResources().getResourceName(abstractComponentCallbacksC1710u.f6052K);
                        } catch (Resources.NotFoundException unused) {
                            str = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(abstractComponentCallbacksC1710u.f6052K) + " (" + str + ") for fragment " + abstractComponentCallbacksC1710u);
                    }
                } else if (!(viewGroup instanceof C1715z)) {
                    C1899c c1899c = AbstractC1900d.f6856a;
                    AbstractC1900d.m3935b(new C1897a(abstractComponentCallbacksC1710u, "Attempting to add fragment " + abstractComponentCallbacksC1710u + " to container " + viewGroup + " which is not a FragmentContainerView"));
                    AbstractC1900d.m3934a(abstractComponentCallbacksC1710u).getClass();
                }
            }
        }
        abstractComponentCallbacksC1710u.f6059R = viewGroup;
        abstractComponentCallbacksC1710u.mo3732A(mo3740w, viewGroup, bundle2);
        abstractComponentCallbacksC1710u.f6074m = 2;
    }

    /* renamed from: f */
    public final void m3678f() {
        AbstractComponentCallbacksC1710u m11377i;
        boolean m3610J = AbstractC1675M.m3610J(3);
        AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = this.f5931c;
        if (m3610J) {
            Log.d("FragmentManager", "movefrom CREATED: " + abstractComponentCallbacksC1710u);
        }
        int i8 = 0;
        boolean z8 = true;
        boolean z9 = abstractComponentCallbacksC1710u.f6085x && !abstractComponentCallbacksC1710u.m3756p();
        C6507p c6507p = this.f5930b;
        if (z9) {
            c6507p.m11390v(abstractComponentCallbacksC1710u.f6078q, null);
        }
        if (!z9) {
            C1679Q c1679q = (C1679Q) c6507p.f26252d;
            if (!((c1679q.f5908b.containsKey(abstractComponentCallbacksC1710u.f6078q) && c1679q.f5911e) ? c1679q.f5912f : true)) {
                String str = abstractComponentCallbacksC1710u.f6081t;
                if (str != null && (m11377i = c6507p.m11377i(str)) != null && m11377i.f6056O) {
                    abstractComponentCallbacksC1710u.f6080s = m11377i;
                }
                abstractComponentCallbacksC1710u.f6074m = 0;
                return;
            }
        }
        C1713x c1713x = abstractComponentCallbacksC1710u.f6048G;
        if (c1713x != null) {
            z8 = ((C1679Q) c6507p.f26252d).f5912f;
        } else {
            MainActivity mainActivity = c1713x.f6093o;
            if (AbstractC5147m.m8426E(mainActivity)) {
                z8 = true ^ mainActivity.isChangingConfigurations();
            }
        }
        if (z9 || z8) {
            ((C1679Q) c6507p.f26252d).m3669e(abstractComponentCallbacksC1710u, false);
        }
        abstractComponentCallbacksC1710u.f6049H.m3651l();
        abstractComponentCallbacksC1710u.f6067Z.m10603k(EnumC6222o.ON_DESTROY);
        abstractComponentCallbacksC1710u.f6074m = 0;
        abstractComponentCallbacksC1710u.f6058Q = false;
        abstractComponentCallbacksC1710u.f6064W = false;
        abstractComponentCallbacksC1710u.f6058Q = true;
        if (!abstractComponentCallbacksC1710u.f6058Q) {
            throw new C1691b0("Fragment " + abstractComponentCallbacksC1710u + " did not call through to super.onDestroy()");
        }
        this.f5929a.m11317e(abstractComponentCallbacksC1710u, false);
        ArrayList m11381m = c6507p.m11381m();
        int size = m11381m.size();
        while (i8 < size) {
            Object obj = m11381m.get(i8);
            i8++;
            C1682U c1682u = (C1682U) obj;
            if (c1682u != null) {
                String str2 = abstractComponentCallbacksC1710u.f6078q;
                AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u2 = c1682u.f5931c;
                if (str2.equals(abstractComponentCallbacksC1710u2.f6081t)) {
                    abstractComponentCallbacksC1710u2.f6080s = abstractComponentCallbacksC1710u;
                    abstractComponentCallbacksC1710u2.f6081t = null;
                }
            }
        }
        String str3 = abstractComponentCallbacksC1710u.f6081t;
        if (str3 != null) {
            abstractComponentCallbacksC1710u.f6080s = c6507p.m11377i(str3);
        }
        c6507p.m11386r(this);
    }

    /* renamed from: g */
    public final void m3679g() {
        boolean m3610J = AbstractC1675M.m3610J(3);
        AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = this.f5931c;
        if (m3610J) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + abstractComponentCallbacksC1710u);
        }
        ViewGroup viewGroup = abstractComponentCallbacksC1710u.f6059R;
        abstractComponentCallbacksC1710u.f6049H.m3660u(1);
        abstractComponentCallbacksC1710u.f6074m = 1;
        abstractComponentCallbacksC1710u.f6058Q = false;
        abstractComponentCallbacksC1710u.mo3738u();
        if (!abstractComponentCallbacksC1710u.f6058Q) {
            throw new C1691b0("Fragment " + abstractComponentCallbacksC1710u + " did not call through to super.onDestroyView()");
        }
        C10818I c10818i = ((C3492b) C2770w.m5034q(abstractComponentCallbacksC1710u).f9799o).f12676b;
        if (c10818i.m17381f() > 0) {
            c10818i.m17382g(0).getClass();
            throw new ClassCastException();
        }
        abstractComponentCallbacksC1710u.f6045D = false;
        this.f5929a.m11326o(abstractComponentCallbacksC1710u, false);
        abstractComponentCallbacksC1710u.f6059R = null;
        abstractComponentCallbacksC1710u.f6068a0 = null;
        abstractComponentCallbacksC1710u.f6069b0.m10563d(null);
        abstractComponentCallbacksC1710u.f6042A = false;
    }

    /* renamed from: h */
    public final void m3680h() {
        boolean m3610J = AbstractC1675M.m3610J(3);
        AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = this.f5931c;
        if (m3610J) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + abstractComponentCallbacksC1710u);
        }
        abstractComponentCallbacksC1710u.f6074m = -1;
        abstractComponentCallbacksC1710u.f6058Q = false;
        abstractComponentCallbacksC1710u.mo3739v();
        if (!abstractComponentCallbacksC1710u.f6058Q) {
            throw new C1691b0("Fragment " + abstractComponentCallbacksC1710u + " did not call through to super.onDetach()");
        }
        C1676N c1676n = abstractComponentCallbacksC1710u.f6049H;
        if (!c1676n.f5864J) {
            c1676n.m3651l();
            abstractComponentCallbacksC1710u.f6049H = new C1676N();
        }
        this.f5929a.m11318g(abstractComponentCallbacksC1710u, false);
        abstractComponentCallbacksC1710u.f6074m = -1;
        abstractComponentCallbacksC1710u.f6048G = null;
        abstractComponentCallbacksC1710u.f6050I = null;
        abstractComponentCallbacksC1710u.f6047F = null;
        if (!abstractComponentCallbacksC1710u.f6085x || abstractComponentCallbacksC1710u.m3756p()) {
            C1679Q c1679q = (C1679Q) this.f5930b.f26252d;
            if (!((c1679q.f5908b.containsKey(abstractComponentCallbacksC1710u.f6078q) && c1679q.f5911e) ? c1679q.f5912f : true)) {
                return;
            }
        }
        if (AbstractC1675M.m3610J(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + abstractComponentCallbacksC1710u);
        }
        abstractComponentCallbacksC1710u.m3754n();
    }

    /* renamed from: i */
    public final void m3681i() {
        AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = this.f5931c;
        if (abstractComponentCallbacksC1710u.f6087z && abstractComponentCallbacksC1710u.f6042A && !abstractComponentCallbacksC1710u.f6045D) {
            if (AbstractC1675M.m3610J(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + abstractComponentCallbacksC1710u);
            }
            Bundle bundle = abstractComponentCallbacksC1710u.f6075n;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            abstractComponentCallbacksC1710u.mo3732A(abstractComponentCallbacksC1710u.mo3740w(bundle2), null, bundle2);
        }
    }

    /* renamed from: j */
    public final AbstractComponentCallbacksC1710u m3682j() {
        return this.f5931c;
    }

    /* renamed from: k */
    public final void m3683k() {
        C6507p c6507p = this.f5930b;
        boolean z8 = this.f5932d;
        AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = this.f5931c;
        if (z8) {
            if (AbstractC1675M.m3610J(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + abstractComponentCallbacksC1710u);
                return;
            }
            return;
        }
        try {
            this.f5932d = true;
            boolean z9 = false;
            while (true) {
                int m3675c = m3675c();
                int i8 = abstractComponentCallbacksC1710u.f6074m;
                if (m3675c == i8) {
                    if (!z9 && i8 == -1 && abstractComponentCallbacksC1710u.f6085x && !abstractComponentCallbacksC1710u.m3756p()) {
                        if (AbstractC1675M.m3610J(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + abstractComponentCallbacksC1710u);
                        }
                        ((C1679Q) c6507p.f26252d).m3669e(abstractComponentCallbacksC1710u, true);
                        c6507p.m11386r(this);
                        if (AbstractC1675M.m3610J(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + abstractComponentCallbacksC1710u);
                        }
                        abstractComponentCallbacksC1710u.m3754n();
                    }
                    if (abstractComponentCallbacksC1710u.f6063V) {
                        AbstractC1675M abstractC1675M = abstractComponentCallbacksC1710u.f6047F;
                        if (abstractC1675M != null && abstractComponentCallbacksC1710u.f6084w && AbstractC1675M.m3611K(abstractComponentCallbacksC1710u)) {
                            abstractC1675M.f5861G = true;
                        }
                        abstractComponentCallbacksC1710u.f6063V = false;
                        abstractComponentCallbacksC1710u.f6049H.m3654o();
                    }
                    this.f5932d = false;
                    return;
                }
                if (m3675c <= i8) {
                    switch (i8 - 1) {
                        case -1:
                            m3680h();
                            break;
                        case 0:
                            m3678f();
                            break;
                        case 1:
                            m3679g();
                            abstractComponentCallbacksC1710u.f6074m = 1;
                            break;
                        case 2:
                            abstractComponentCallbacksC1710u.f6042A = false;
                            abstractComponentCallbacksC1710u.f6074m = 2;
                            break;
                        case 3:
                            if (AbstractC1675M.m3610J(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + abstractComponentCallbacksC1710u);
                            }
                            abstractComponentCallbacksC1710u.f6074m = 3;
                            break;
                        case 4:
                            m3690r();
                            break;
                        case 5:
                            abstractComponentCallbacksC1710u.f6074m = 5;
                            break;
                        case 6:
                            m3684l();
                            break;
                    }
                } else {
                    switch (i8 + 1) {
                        case 0:
                            m3674b();
                            break;
                        case 1:
                            m3676d();
                            break;
                        case 2:
                            m3681i();
                            m3677e();
                            break;
                        case 3:
                            m3673a();
                            break;
                        case 4:
                            abstractComponentCallbacksC1710u.f6074m = 4;
                            break;
                        case 5:
                            m3689q();
                            break;
                        case 6:
                            abstractComponentCallbacksC1710u.f6074m = 6;
                            break;
                        case 7:
                            m3686n();
                            break;
                    }
                }
                z9 = true;
            }
        } catch (Throwable th) {
            this.f5932d = false;
            throw th;
        }
    }

    /* renamed from: l */
    public final void m3684l() {
        boolean m3610J = AbstractC1675M.m3610J(3);
        AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = this.f5931c;
        if (m3610J) {
            Log.d("FragmentManager", "movefrom RESUMED: " + abstractComponentCallbacksC1710u);
        }
        abstractComponentCallbacksC1710u.f6049H.m3660u(5);
        abstractComponentCallbacksC1710u.f6067Z.m10603k(EnumC6222o.ON_PAUSE);
        abstractComponentCallbacksC1710u.f6074m = 6;
        abstractComponentCallbacksC1710u.f6058Q = true;
        this.f5929a.m11319h(abstractComponentCallbacksC1710u, false);
    }

    /* renamed from: m */
    public final void m3685m(ClassLoader classLoader) {
        AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = this.f5931c;
        Bundle bundle = abstractComponentCallbacksC1710u.f6075n;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (abstractComponentCallbacksC1710u.f6075n.getBundle("savedInstanceState") == null) {
            abstractComponentCallbacksC1710u.f6075n.putBundle("savedInstanceState", new Bundle());
        }
        try {
            abstractComponentCallbacksC1710u.f6076o = abstractComponentCallbacksC1710u.f6075n.getSparseParcelableArray("viewState");
            abstractComponentCallbacksC1710u.f6077p = abstractComponentCallbacksC1710u.f6075n.getBundle("viewRegistryState");
            C1681T c1681t = (C1681T) abstractComponentCallbacksC1710u.f6075n.getParcelable("state");
            if (c1681t != null) {
                abstractComponentCallbacksC1710u.f6081t = c1681t.f5927y;
                abstractComponentCallbacksC1710u.f6082u = c1681t.f5928z;
                abstractComponentCallbacksC1710u.f6061T = c1681t.f5914A;
            }
            if (abstractComponentCallbacksC1710u.f6061T) {
                return;
            }
            abstractComponentCallbacksC1710u.f6060S = true;
        } catch (BadParcelableException e3) {
            throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + abstractComponentCallbacksC1710u, e3);
        }
    }

    /* renamed from: n */
    public final void m3686n() {
        boolean m3610J = AbstractC1675M.m3610J(3);
        AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = this.f5931c;
        if (m3610J) {
            Log.d("FragmentManager", "moveto RESUMED: " + abstractComponentCallbacksC1710u);
        }
        C1709t c1709t = abstractComponentCallbacksC1710u.f6062U;
        View view = c1709t == null ? null : c1709t.f6040j;
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            }
        }
        abstractComponentCallbacksC1710u.m3748f().f6040j = null;
        abstractComponentCallbacksC1710u.f6049H.m3625P();
        abstractComponentCallbacksC1710u.f6049H.m3615A(true);
        abstractComponentCallbacksC1710u.f6074m = 7;
        abstractComponentCallbacksC1710u.f6058Q = false;
        abstractComponentCallbacksC1710u.f6058Q = true;
        if (!abstractComponentCallbacksC1710u.f6058Q) {
            throw new C1691b0("Fragment " + abstractComponentCallbacksC1710u + " did not call through to super.onResume()");
        }
        abstractComponentCallbacksC1710u.f6067Z.m10603k(EnumC6222o.ON_RESUME);
        C1676N c1676n = abstractComponentCallbacksC1710u.f6049H;
        c1676n.f5862H = false;
        c1676n.f5863I = false;
        c1676n.f5869O.f5913g = false;
        c1676n.m3660u(7);
        this.f5929a.m11322k(abstractComponentCallbacksC1710u, false);
        this.f5930b.m11390v(abstractComponentCallbacksC1710u.f6078q, null);
        abstractComponentCallbacksC1710u.f6075n = null;
        abstractComponentCallbacksC1710u.f6076o = null;
        abstractComponentCallbacksC1710u.f6077p = null;
    }

    /* renamed from: o */
    public final Bundle m3687o() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = this.f5931c;
        if (abstractComponentCallbacksC1710u.f6074m == -1 && (bundle = abstractComponentCallbacksC1710u.f6075n) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new C1681T(abstractComponentCallbacksC1710u));
        if (abstractComponentCallbacksC1710u.f6074m > -1) {
            Bundle bundle3 = new Bundle();
            abstractComponentCallbacksC1710u.mo3741x(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f5929a.m11323l(abstractComponentCallbacksC1710u, bundle3, false);
            Bundle bundle4 = new Bundle();
            abstractComponentCallbacksC1710u.f6071d0.m646g(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle m3631V = abstractComponentCallbacksC1710u.f6049H.m3631V();
            if (!m3631V.isEmpty()) {
                bundle2.putBundle("childFragmentManager", m3631V);
            }
            SparseArray<? extends Parcelable> sparseArray = abstractComponentCallbacksC1710u.f6076o;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = abstractComponentCallbacksC1710u.f6077p;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = abstractComponentCallbacksC1710u.f6079r;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    /* renamed from: p */
    public final void m3688p(int i8) {
        this.f5933e = i8;
    }

    /* renamed from: q */
    public final void m3689q() {
        boolean m3610J = AbstractC1675M.m3610J(3);
        AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = this.f5931c;
        if (m3610J) {
            Log.d("FragmentManager", "moveto STARTED: " + abstractComponentCallbacksC1710u);
        }
        abstractComponentCallbacksC1710u.f6049H.m3625P();
        abstractComponentCallbacksC1710u.f6049H.m3615A(true);
        abstractComponentCallbacksC1710u.f6074m = 5;
        abstractComponentCallbacksC1710u.f6058Q = false;
        abstractComponentCallbacksC1710u.mo3742y();
        if (!abstractComponentCallbacksC1710u.f6058Q) {
            throw new C1691b0("Fragment " + abstractComponentCallbacksC1710u + " did not call through to super.onStart()");
        }
        abstractComponentCallbacksC1710u.f6067Z.m10603k(EnumC6222o.ON_START);
        C1676N c1676n = abstractComponentCallbacksC1710u.f6049H;
        c1676n.f5862H = false;
        c1676n.f5863I = false;
        c1676n.f5869O.f5913g = false;
        c1676n.m3660u(5);
        this.f5929a.m11324m(abstractComponentCallbacksC1710u, false);
    }

    /* renamed from: r */
    public final void m3690r() {
        boolean m3610J = AbstractC1675M.m3610J(3);
        AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = this.f5931c;
        if (m3610J) {
            Log.d("FragmentManager", "movefrom STARTED: " + abstractComponentCallbacksC1710u);
        }
        C1676N c1676n = abstractComponentCallbacksC1710u.f6049H;
        c1676n.f5863I = true;
        c1676n.f5869O.f5913g = true;
        c1676n.m3660u(4);
        abstractComponentCallbacksC1710u.f6067Z.m10603k(EnumC6222o.ON_STOP);
        abstractComponentCallbacksC1710u.f6074m = 4;
        abstractComponentCallbacksC1710u.f6058Q = false;
        abstractComponentCallbacksC1710u.mo3743z();
        if (abstractComponentCallbacksC1710u.f6058Q) {
            this.f5929a.m11325n(abstractComponentCallbacksC1710u, false);
            return;
        }
        throw new C1691b0("Fragment " + abstractComponentCallbacksC1710u + " did not call through to super.onStop()");
    }

    public C1682U(C6494c c6494c, C6507p c6507p, ClassLoader classLoader, C1668F c1668f, Bundle bundle) {
        this.f5929a = c6494c;
        this.f5930b = c6507p;
        C1681T c1681t = (C1681T) bundle.getParcelable("state");
        AbstractComponentCallbacksC1710u m3603a = c1668f.m3603a(c1681t.f5915m);
        m3603a.f6078q = c1681t.f5916n;
        m3603a.f6087z = c1681t.f5917o;
        m3603a.f6043B = c1681t.f5918p;
        m3603a.f6044C = true;
        m3603a.f6051J = c1681t.f5919q;
        m3603a.f6052K = c1681t.f5920r;
        m3603a.f6053L = c1681t.f5921s;
        m3603a.f6056O = c1681t.f5922t;
        m3603a.f6085x = c1681t.f5923u;
        m3603a.f6055N = c1681t.f5924v;
        m3603a.f6054M = c1681t.f5925w;
        m3603a.f6066Y = EnumC6223p.values()[c1681t.f5926x];
        m3603a.f6081t = c1681t.f5927y;
        m3603a.f6082u = c1681t.f5928z;
        m3603a.f6061T = c1681t.f5914A;
        this.f5931c = m3603a;
        m3603a.f6075n = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        m3603a.m3747D(bundle2);
        if (AbstractC1675M.m3610J(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + m3603a);
        }
    }

    public C1682U(C6494c c6494c, C6507p c6507p, AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u, Bundle bundle) {
        this.f5929a = c6494c;
        this.f5930b = c6507p;
        this.f5931c = abstractComponentCallbacksC1710u;
        abstractComponentCallbacksC1710u.f6076o = null;
        abstractComponentCallbacksC1710u.f6077p = null;
        abstractComponentCallbacksC1710u.f6046E = 0;
        abstractComponentCallbacksC1710u.f6042A = false;
        abstractComponentCallbacksC1710u.f6084w = false;
        AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u2 = abstractComponentCallbacksC1710u.f6080s;
        abstractComponentCallbacksC1710u.f6081t = abstractComponentCallbacksC1710u2 != null ? abstractComponentCallbacksC1710u2.f6078q : null;
        abstractComponentCallbacksC1710u.f6080s = null;
        abstractComponentCallbacksC1710u.f6075n = bundle;
        abstractComponentCallbacksC1710u.f6079r = bundle.getBundle("arguments");
    }
}
