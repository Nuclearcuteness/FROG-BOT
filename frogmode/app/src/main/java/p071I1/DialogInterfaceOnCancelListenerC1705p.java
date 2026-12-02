package p071I1;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.AbstractC6195S;
import androidx.lifecycle.C6179B;
import androidx.lifecycle.C6180C;
import com.anilili.MainActivity;
import com.frogmode.skeleton.R;
import p020C2.C0445e;
import p037E2.RunnableC0732n;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p213Y6.AbstractC5779a;
import p251d.DialogC6804n;
import p349o.AbstractC10303E;
import p376r.C10735c;
import p376r.C10738f;

/* renamed from: I1.p */
/* loaded from: classes3.dex */
public class DialogInterfaceOnCancelListenerC1705p extends AbstractComponentCallbacksC1710u implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* renamed from: h0 */
    public final DialogInterfaceOnCancelListenerC1702m f6013h0;

    /* renamed from: i0 */
    public final DialogInterfaceOnDismissListenerC1703n f6014i0;

    /* renamed from: j0 */
    public int f6015j0;

    /* renamed from: k0 */
    public int f6016k0;

    /* renamed from: l0 */
    public boolean f6017l0;

    /* renamed from: m0 */
    public boolean f6018m0;

    /* renamed from: n0 */
    public int f6019n0;

    /* renamed from: o0 */
    public boolean f6020o0;

    /* renamed from: p0 */
    public final C0445e f6021p0;

    /* renamed from: q0 */
    public Dialog f6022q0;

    /* renamed from: r0 */
    public boolean f6023r0;

    /* renamed from: s0 */
    public boolean f6024s0;

    /* renamed from: t0 */
    public boolean f6025t0;

    /* renamed from: u0 */
    public boolean f6026u0;

    public DialogInterfaceOnCancelListenerC1705p() {
        new RunnableC0732n(5, this);
        this.f6013h0 = new DialogInterfaceOnCancelListenerC1702m(this);
        this.f6014i0 = new DialogInterfaceOnDismissListenerC1703n(this);
        this.f6015j0 = 0;
        this.f6016k0 = 0;
        this.f6017l0 = true;
        this.f6018m0 = true;
        this.f6019n0 = -1;
        this.f6021p0 = new C0445e(13, this);
        this.f6026u0 = false;
    }

    @Override // p071I1.AbstractComponentCallbacksC1710u
    /* renamed from: A */
    public final void mo3732A(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.mo3732A(layoutInflater, viewGroup, bundle);
        if (this.f6022q0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f6022q0.onRestoreInstanceState(bundle2);
    }

    /* renamed from: E */
    public Dialog mo3733E(Bundle bundle) {
        if (AbstractC1675M.m3610J(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new DialogC6804n(m3745B(), this.f6016k0);
    }

    @Override // p071I1.AbstractComponentCallbacksC1710u
    /* renamed from: c */
    public final AbstractC4759u mo3734c() {
        return new C1704o(this, new C1707r(this));
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (this.f6023r0) {
            return;
        }
        if (AbstractC1675M.m3610J(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        if (this.f6024s0) {
            return;
        }
        this.f6024s0 = true;
        this.f6025t0 = false;
        Dialog dialog = this.f6022q0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f6022q0.dismiss();
        }
        this.f6023r0 = true;
        if (this.f6019n0 >= 0) {
            AbstractC1675M m3752l = m3752l();
            int i8 = this.f6019n0;
            if (i8 < 0) {
                throw new IllegalArgumentException(AbstractC10303E.m16467u(i8, "Bad id: "));
            }
            m3752l.m3664y(new C1673K(m3752l, i8), true);
            this.f6019n0 = -1;
            return;
        }
        C1688a c1688a = new C1688a(m3752l());
        c1688a.f5968o = true;
        AbstractC1675M abstractC1675M = this.f6047F;
        if (abstractC1675M == null || abstractC1675M == c1688a.f5970q) {
            c1688a.m3706b(new C1683V(3, this));
            c1688a.m3709e(true, true);
        } else {
            throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + toString() + " is already attached to a FragmentManager.");
        }
    }

    @Override // p071I1.AbstractComponentCallbacksC1710u
    /* renamed from: q */
    public final void mo3735q() {
        this.f6058Q = true;
    }

    @Override // p071I1.AbstractComponentCallbacksC1710u
    /* renamed from: s */
    public final void mo3736s(MainActivity mainActivity) {
        Object obj;
        super.mo3736s(mainActivity);
        C6180C c6180c = this.f6069b0;
        c6180c.getClass();
        C6180C.m10560a("observeForever");
        C0445e c0445e = this.f6021p0;
        C6179B c6179b = new C6179B(c6180c, c0445e);
        C10738f c10738f = c6180c.f24776b;
        C10735c mo17206a = c10738f.mo17206a(c0445e);
        if (mo17206a != null) {
            obj = mo17206a.f45686n;
        } else {
            C10735c c10735c = new C10735c(c0445e, c6179b);
            c10738f.f45695p++;
            C10735c c10735c2 = c10738f.f45693n;
            if (c10735c2 == null) {
                c10738f.f45692m = c10735c;
                c10738f.f45693n = c10735c;
            } else {
                c10735c2.f45687o = c10735c;
                c10735c.f45688p = c10735c2;
                c10738f.f45693n = c10735c;
            }
            obj = null;
        }
        if (((C6179B) obj) == null) {
            c6179b.m10559a(true);
        }
        if (this.f6025t0) {
            return;
        }
        this.f6024s0 = false;
    }

    @Override // p071I1.AbstractComponentCallbacksC1710u
    /* renamed from: t */
    public final void mo3737t(Bundle bundle) {
        Bundle bundle2;
        this.f6058Q = true;
        Bundle bundle3 = this.f6075n;
        if (bundle3 != null && (bundle2 = bundle3.getBundle("childFragmentManager")) != null) {
            this.f6049H.m3630U(bundle2);
            C1676N c1676n = this.f6049H;
            c1676n.f5862H = false;
            c1676n.f5863I = false;
            c1676n.f5869O.f5913g = false;
            c1676n.m3660u(1);
        }
        C1676N c1676n2 = this.f6049H;
        if (c1676n2.f5892v < 1) {
            c1676n2.f5862H = false;
            c1676n2.f5863I = false;
            c1676n2.f5869O.f5913g = false;
            c1676n2.m3660u(1);
        }
        new Handler();
        this.f6018m0 = this.f6052K == 0;
        if (bundle != null) {
            this.f6015j0 = bundle.getInt("android:style", 0);
            this.f6016k0 = bundle.getInt("android:theme", 0);
            this.f6017l0 = bundle.getBoolean("android:cancelable", true);
            this.f6018m0 = bundle.getBoolean("android:showsDialog", this.f6018m0);
            this.f6019n0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // p071I1.AbstractComponentCallbacksC1710u
    /* renamed from: u */
    public final void mo3738u() {
        this.f6058Q = true;
        Dialog dialog = this.f6022q0;
        if (dialog != null) {
            this.f6023r0 = true;
            dialog.setOnDismissListener(null);
            this.f6022q0.dismiss();
            if (!this.f6024s0) {
                onDismiss(this.f6022q0);
            }
            this.f6022q0 = null;
            this.f6026u0 = false;
        }
    }

    @Override // p071I1.AbstractComponentCallbacksC1710u
    /* renamed from: v */
    public final void mo3739v() {
        this.f6058Q = true;
        if (!this.f6025t0 && !this.f6024s0) {
            this.f6024s0 = true;
        }
        C6180C c6180c = this.f6069b0;
        c6180c.getClass();
        C6180C.m10560a("removeObserver");
        C6179B c6179b = (C6179B) c6180c.f24776b.mo17207b(this.f6021p0);
        if (c6179b == null) {
            return;
        }
        c6179b.m10559a(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0048 A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:10:0x001a, B:12:0x0026, B:18:0x003e, B:20:0x0048, B:21:0x0052, B:23:0x0030, B:25:0x0036, B:26:0x003b, B:27:0x006a), top: B:9:0x001a }] */
    @Override // p071I1.AbstractComponentCallbacksC1710u
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final LayoutInflater mo3740w(Bundle bundle) {
        Context m3750j;
        LayoutInflater mo3740w = super.mo3740w(bundle);
        boolean z8 = this.f6018m0;
        if (z8 && !this.f6020o0) {
            if (z8 && !this.f6026u0) {
                try {
                    this.f6020o0 = true;
                    Dialog mo3733E = mo3733E(bundle);
                    this.f6022q0 = mo3733E;
                    if (this.f6018m0) {
                        int i8 = this.f6015j0;
                        if (i8 != 1 && i8 != 2) {
                            if (i8 == 3) {
                                Window window = mo3733E.getWindow();
                                if (window != null) {
                                    window.addFlags(24);
                                }
                            } else {
                                m3750j = m3750j();
                                if (AbstractC5147m.m8426E(m3750j)) {
                                    this.f6022q0.setOwnerActivity((Activity) m3750j);
                                }
                                this.f6022q0.setCancelable(this.f6017l0);
                                this.f6022q0.setOnCancelListener(this.f6013h0);
                                this.f6022q0.setOnDismissListener(this.f6014i0);
                                this.f6026u0 = true;
                            }
                        }
                        mo3733E.requestWindowFeature(1);
                        m3750j = m3750j();
                        if (AbstractC5147m.m8426E(m3750j)) {
                        }
                        this.f6022q0.setCancelable(this.f6017l0);
                        this.f6022q0.setOnCancelListener(this.f6013h0);
                        this.f6022q0.setOnDismissListener(this.f6014i0);
                        this.f6026u0 = true;
                    } else {
                        this.f6022q0 = null;
                    }
                    this.f6020o0 = false;
                } catch (Throwable th) {
                    this.f6020o0 = false;
                    throw th;
                }
            }
            if (AbstractC1675M.m3610J(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.f6022q0;
            if (dialog != null) {
                return mo3740w.cloneInContext(dialog.getContext());
            }
        } else if (AbstractC1675M.m3610J(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.f6018m0) {
                Log.d("FragmentManager", "mShowsDialog = false: " + str);
                return mo3740w;
            }
            Log.d("FragmentManager", "mCreatingDialog = true: " + str);
        }
        return mo3740w;
    }

    @Override // p071I1.AbstractComponentCallbacksC1710u
    /* renamed from: x */
    public final void mo3741x(Bundle bundle) {
        Dialog dialog = this.f6022q0;
        if (dialog != null) {
            Bundle onSaveInstanceState = dialog.onSaveInstanceState();
            onSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", onSaveInstanceState);
        }
        int i8 = this.f6015j0;
        if (i8 != 0) {
            bundle.putInt("android:style", i8);
        }
        int i9 = this.f6016k0;
        if (i9 != 0) {
            bundle.putInt("android:theme", i9);
        }
        boolean z8 = this.f6017l0;
        if (!z8) {
            bundle.putBoolean("android:cancelable", z8);
        }
        boolean z9 = this.f6018m0;
        if (!z9) {
            bundle.putBoolean("android:showsDialog", z9);
        }
        int i10 = this.f6019n0;
        if (i10 != -1) {
            bundle.putInt("android:backStackId", i10);
        }
    }

    @Override // p071I1.AbstractComponentCallbacksC1710u
    /* renamed from: y */
    public final void mo3742y() {
        this.f6058Q = true;
        Dialog dialog = this.f6022q0;
        if (dialog != null) {
            this.f6023r0 = false;
            dialog.show();
            View decorView = this.f6022q0.getWindow().getDecorView();
            AbstractC6195S.m10582k(decorView, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            AbstractC5779a.m9572O(decorView, this);
        }
    }

    @Override // p071I1.AbstractComponentCallbacksC1710u
    /* renamed from: z */
    public void mo3743z() {
        this.f6058Q = true;
        Dialog dialog = this.f6022q0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }
}
