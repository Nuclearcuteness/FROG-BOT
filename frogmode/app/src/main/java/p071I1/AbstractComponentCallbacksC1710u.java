package p071I1;

import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.AbstractC6195S;
import androidx.lifecycle.C6180C;
import androidx.lifecycle.C6198V;
import androidx.lifecycle.C6202Z;
import androidx.lifecycle.C6208c0;
import androidx.lifecycle.C6232y;
import androidx.lifecycle.EnumC6223p;
import androidx.lifecycle.InterfaceC6204a0;
import androidx.lifecycle.InterfaceC6210d0;
import androidx.lifecycle.InterfaceC6217j;
import androidx.lifecycle.InterfaceC6230w;
import com.anilili.MainActivity;
import com.google.android.gms.internal.cast.AbstractC6581D;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import p009B0.C0287d;
import p037E2.RunnableC0732n;
import p055G2.RunnableC1218c;
import p073I3.C1760f;
import p073I3.InterfaceC1761g;
import p106M1.AbstractC2997b;
import p106M1.C2998c;
import p174U3.AbstractC4759u;

/* renamed from: I1.u */
/* loaded from: classes.dex */
public abstract class AbstractComponentCallbacksC1710u implements ComponentCallbacks, View.OnCreateContextMenuListener, InterfaceC6230w, InterfaceC6210d0, InterfaceC6217j, InterfaceC1761g {

    /* renamed from: g0 */
    public static final Object f6041g0 = new Object();

    /* renamed from: A */
    public boolean f6042A;

    /* renamed from: B */
    public boolean f6043B;

    /* renamed from: C */
    public boolean f6044C;

    /* renamed from: D */
    public boolean f6045D;

    /* renamed from: E */
    public int f6046E;

    /* renamed from: F */
    public AbstractC1675M f6047F;

    /* renamed from: G */
    public C1713x f6048G;

    /* renamed from: I */
    public AbstractComponentCallbacksC1710u f6050I;

    /* renamed from: J */
    public int f6051J;

    /* renamed from: K */
    public int f6052K;

    /* renamed from: L */
    public String f6053L;

    /* renamed from: M */
    public boolean f6054M;

    /* renamed from: N */
    public boolean f6055N;

    /* renamed from: O */
    public boolean f6056O;

    /* renamed from: Q */
    public boolean f6058Q;

    /* renamed from: R */
    public ViewGroup f6059R;

    /* renamed from: S */
    public boolean f6060S;

    /* renamed from: U */
    public C1709t f6062U;

    /* renamed from: V */
    public boolean f6063V;

    /* renamed from: W */
    public boolean f6064W;

    /* renamed from: X */
    public String f6065X;

    /* renamed from: Y */
    public EnumC6223p f6066Y;

    /* renamed from: Z */
    public C6232y f6067Z;

    /* renamed from: a0 */
    public C1684W f6068a0;

    /* renamed from: b0 */
    public final C6180C f6069b0;

    /* renamed from: c0 */
    public C6198V f6070c0;

    /* renamed from: d0 */
    public C0287d f6071d0;

    /* renamed from: e0 */
    public final ArrayList f6072e0;

    /* renamed from: f0 */
    public final C1706q f6073f0;

    /* renamed from: n */
    public Bundle f6075n;

    /* renamed from: o */
    public SparseArray f6076o;

    /* renamed from: p */
    public Bundle f6077p;

    /* renamed from: r */
    public Bundle f6079r;

    /* renamed from: s */
    public AbstractComponentCallbacksC1710u f6080s;

    /* renamed from: u */
    public int f6082u;

    /* renamed from: w */
    public boolean f6084w;

    /* renamed from: x */
    public boolean f6085x;

    /* renamed from: y */
    public boolean f6086y;

    /* renamed from: z */
    public boolean f6087z;

    /* renamed from: m */
    public int f6074m = -1;

    /* renamed from: q */
    public String f6078q = UUID.randomUUID().toString();

    /* renamed from: t */
    public String f6081t = null;

    /* renamed from: v */
    public Boolean f6083v = null;

    /* renamed from: H */
    public C1676N f6049H = new C1676N();

    /* renamed from: P */
    public final boolean f6057P = true;

    /* renamed from: T */
    public boolean f6061T = true;

    public AbstractComponentCallbacksC1710u() {
        new RunnableC0732n(6, this);
        this.f6066Y = EnumC6223p.f24880q;
        this.f6069b0 = new C6180C();
        new AtomicInteger();
        this.f6072e0 = new ArrayList();
        this.f6073f0 = new C1706q(this);
        m3753m();
    }

    /* renamed from: A */
    public void mo3732A(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f6049H.m3625P();
        this.f6045D = true;
        C1684W c1684w = new C1684W(this, mo3696g(), new RunnableC1218c(4, this));
        this.f6068a0 = c1684w;
        if (c1684w.m3695f()) {
            throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
        }
        this.f6068a0 = null;
    }

    /* renamed from: B */
    public final Context m3745B() {
        Context m3750j = m3750j();
        if (m3750j != null) {
            return m3750j;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    /* renamed from: C */
    public final void m3746C(int i8, int i9, int i10, int i11) {
        if (this.f6062U == null && i8 == 0 && i9 == 0 && i10 == 0 && i11 == 0) {
            return;
        }
        m3748f().f6032b = i8;
        m3748f().f6033c = i9;
        m3748f().f6034d = i10;
        m3748f().f6035e = i11;
    }

    /* renamed from: D */
    public final void m3747D(Bundle bundle) {
        AbstractC1675M abstractC1675M = this.f6047F;
        if (abstractC1675M != null && (abstractC1675M.f5862H || abstractC1675M.f5863I)) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.f6079r = bundle;
    }

    @Override // p073I3.InterfaceC1761g
    /* renamed from: b */
    public final C1760f mo3691b() {
        return (C1760f) this.f6071d0.f936c;
    }

    /* renamed from: c */
    public abstract AbstractC4759u mo3734c();

    @Override // androidx.lifecycle.InterfaceC6217j
    /* renamed from: d */
    public final InterfaceC6204a0 mo3693d() {
        Application application;
        if (this.f6047F == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (this.f6070c0 == null) {
            Context applicationContext = m3745B().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            if (application == null && AbstractC1675M.m3610J(3)) {
                Log.d("FragmentManager", "Could not find Application instance from Context " + m3745B().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
            }
            this.f6070c0 = new C6198V(application, this, this.f6079r);
        }
        return this.f6070c0;
    }

    @Override // androidx.lifecycle.InterfaceC6217j
    /* renamed from: e */
    public final C2998c mo3694e() {
        Application application;
        Context applicationContext = m3745B().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && AbstractC1675M.m3610J(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + m3745B().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        C2998c c2998c = new C2998c(0);
        LinkedHashMap linkedHashMap = (LinkedHashMap) c2998c.f10826a;
        if (application != null) {
            linkedHashMap.put(C6202Z.f24853e, application);
        }
        linkedHashMap.put(AbstractC6195S.f24832a, this);
        linkedHashMap.put(AbstractC6195S.f24833b, this);
        Bundle bundle = this.f6079r;
        if (bundle != null) {
            linkedHashMap.put(AbstractC6195S.f24834c, bundle);
        }
        return c2998c;
    }

    /* renamed from: f */
    public final C1709t m3748f() {
        if (this.f6062U == null) {
            this.f6062U = new C1709t();
        }
        return this.f6062U;
    }

    @Override // androidx.lifecycle.InterfaceC6210d0
    /* renamed from: g */
    public final C6208c0 mo3696g() {
        if (this.f6047F == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (m3751k() == 1) {
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        HashMap hashMap = this.f6047F.f5869O.f5910d;
        C6208c0 c6208c0 = (C6208c0) hashMap.get(this.f6078q);
        if (c6208c0 != null) {
            return c6208c0;
        }
        C6208c0 c6208c02 = new C6208c0();
        hashMap.put(this.f6078q, c6208c02);
        return c6208c02;
    }

    @Override // androidx.lifecycle.InterfaceC6230w
    /* renamed from: h */
    public final AbstractC2997b mo3697h() {
        return this.f6067Z;
    }

    /* renamed from: i */
    public final AbstractC1675M m3749i() {
        if (this.f6048G != null) {
            return this.f6049H;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    /* renamed from: j */
    public final Context m3750j() {
        C1713x c1713x = this.f6048G;
        if (c1713x == null) {
            return null;
        }
        return c1713x.f6093o;
    }

    /* renamed from: k */
    public final int m3751k() {
        EnumC6223p enumC6223p = this.f6066Y;
        return (enumC6223p == EnumC6223p.f24877n || this.f6050I == null) ? enumC6223p.ordinal() : Math.min(enumC6223p.ordinal(), this.f6050I.m3751k());
    }

    /* renamed from: l */
    public final AbstractC1675M m3752l() {
        AbstractC1675M abstractC1675M = this.f6047F;
        if (abstractC1675M != null) {
            return abstractC1675M;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    /* renamed from: m */
    public final void m3753m() {
        this.f6067Z = new C6232y(this);
        this.f6071d0 = new C0287d(this);
        this.f6070c0 = null;
        ArrayList arrayList = this.f6072e0;
        C1706q c1706q = this.f6073f0;
        if (arrayList.contains(c1706q)) {
            return;
        }
        if (this.f6074m >= 0) {
            c1706q.m3744a();
        } else {
            arrayList.add(c1706q);
        }
    }

    /* renamed from: n */
    public final void m3754n() {
        m3753m();
        this.f6065X = this.f6078q;
        this.f6078q = UUID.randomUUID().toString();
        this.f6084w = false;
        this.f6085x = false;
        this.f6087z = false;
        this.f6042A = false;
        this.f6044C = false;
        this.f6046E = 0;
        this.f6047F = null;
        this.f6049H = new C1676N();
        this.f6048G = null;
        this.f6051J = 0;
        this.f6052K = 0;
        this.f6053L = null;
        this.f6054M = false;
        this.f6055N = false;
    }

    /* renamed from: o */
    public final boolean m3755o() {
        if (this.f6054M) {
            return true;
        }
        AbstractC1675M abstractC1675M = this.f6047F;
        if (abstractC1675M != null) {
            AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = this.f6050I;
            abstractC1675M.getClass();
            if (abstractComponentCallbacksC1710u == null ? false : abstractComponentCallbacksC1710u.m3755o()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.f6058Q = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        C1713x c1713x = this.f6048G;
        MainActivity mainActivity = c1713x == null ? null : c1713x.f6092n;
        if (mainActivity != null) {
            mainActivity.onCreateContextMenu(contextMenu, view, contextMenuInfo);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.f6058Q = true;
    }

    /* renamed from: p */
    public final boolean m3756p() {
        return this.f6046E > 0;
    }

    /* renamed from: q */
    public abstract void mo3735q();

    /* renamed from: r */
    public void m3757r(int i8, int i9, Intent intent) {
        if (AbstractC1675M.m3610J(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i8 + " resultCode: " + i9 + " data: " + intent);
        }
    }

    /* renamed from: s */
    public void mo3736s(MainActivity mainActivity) {
        this.f6058Q = true;
        C1713x c1713x = this.f6048G;
        if ((c1713x == null ? null : c1713x.f6092n) != null) {
            this.f6058Q = true;
        }
    }

    /* renamed from: t */
    public abstract void mo3737t(Bundle bundle);

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.f6078q);
        if (this.f6051J != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f6051J));
        }
        if (this.f6053L != null) {
            sb.append(" tag=");
            sb.append(this.f6053L);
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: u */
    public abstract void mo3738u();

    /* renamed from: v */
    public abstract void mo3739v();

    /* renamed from: w */
    public LayoutInflater mo3740w(Bundle bundle) {
        C1713x c1713x = this.f6048G;
        if (c1713x == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        MainActivity mainActivity = c1713x.f6096r;
        LayoutInflater cloneInContext = mainActivity.getLayoutInflater().cloneInContext(mainActivity);
        AbstractC6581D.m11799x(cloneInContext, this.f6049H.f5876f);
        return cloneInContext;
    }

    /* renamed from: x */
    public abstract void mo3741x(Bundle bundle);

    /* renamed from: y */
    public abstract void mo3742y();

    /* renamed from: z */
    public abstract void mo3743z();
}
