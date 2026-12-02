package p278g1;

import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.AbstractC6195S;
import com.frogmode.skeleton.R;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.UUID;
import p041E6.C0907f;
import p162T.C4318X0;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p251d.DialogC6804n;
import p333m0.AbstractC10102f;
import p407v.AbstractC11375i;

/* renamed from: g1.q */
/* loaded from: classes3.dex */
public final class DialogC7390q extends DialogC6804n {

    /* renamed from: p */
    public InterfaceC5040a f30280p;

    /* renamed from: q */
    public C7388o f30281q;

    /* renamed from: r */
    public final View f30282r;

    /* renamed from: s */
    public final C7387n f30283s;

    /* renamed from: t */
    public final int f30284t;

    public DialogC7390q(InterfaceC5040a interfaceC5040a, C7388o c7388o, View view, EnumC6458m enumC6458m, InterfaceC6447b interfaceC6447b, UUID uuid) {
        super(new ContextThemeWrapper(view.getContext(), (Build.VERSION.SDK_INT >= 31 || c7388o.f30279e) ? R.style.DialogWindowTheme : R.style.FloatingDialogWindowTheme), 0);
        this.f30280p = interfaceC5040a;
        this.f30281q = c7388o;
        this.f30282r = view;
        float f8 = 8;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window");
        }
        this.f30284t = window.getAttributes().softInputMode & 240;
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        AbstractC10102f.m16078z0(window, this.f30281q.f30279e);
        C7387n c7387n = new C7387n(getContext(), window);
        c7387n.setTag(R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
        c7387n.setClipChildren(false);
        c7387n.setElevation(interfaceC6447b.mo627y(f8));
        c7387n.setOutlineProvider(new C4318X0(1));
        this.f30283s = c7387n;
        View decorView = window.getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            m12766e(viewGroup);
        }
        setContentView(c7387n);
        AbstractC6195S.m10582k(c7387n, AbstractC6195S.m10577f(view));
        c7387n.setTag(R.id.view_tree_view_model_store_owner, AbstractC6195S.m10578g(view));
        AbstractC5779a.m9572O(c7387n, AbstractC5779a.m9600s(view));
        m12767f(this.f30280p, this.f30281q, enumC6458m);
        AbstractC6577C.m11737y(this.f27284o, this, new C7374a(this, 1));
    }

    /* renamed from: e */
    public static final void m12766e(ViewGroup viewGroup) {
        viewGroup.setClipChildren(false);
        if (viewGroup instanceof C7387n) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = viewGroup.getChildAt(i8);
            ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            if (viewGroup2 != null) {
                m12766e(viewGroup2);
            }
        }
    }

    /* renamed from: f */
    public final void m12767f(InterfaceC5040a interfaceC5040a, C7388o c7388o, EnumC6458m enumC6458m) {
        Window window;
        this.f30280p = interfaceC5040a;
        this.f30281q = c7388o;
        int i8 = c7388o.f30277c;
        boolean m12762b = AbstractC7382i.m12762b(this.f30282r);
        int m18602c = AbstractC11375i.m18602c(i8);
        int i9 = 0;
        if (m18602c != 0) {
            if (m18602c == 1) {
                m12762b = true;
            } else {
                if (m18602c != 2) {
                    throw new C0907f();
                }
                m12762b = false;
            }
        }
        Window window2 = getWindow();
        AbstractC5444k.m9025e(window2);
        window2.setFlags(m12762b ? 8192 : -8193, 8192);
        int ordinal = enumC6458m.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                throw new C0907f();
            }
            i9 = 1;
        }
        C7387n c7387n = this.f30283s;
        c7387n.setLayoutDirection(i9);
        boolean z8 = c7388o.f30278d;
        if (z8 && !c7387n.f30273w && (window = getWindow()) != null) {
            window.setLayout(-2, -2);
        }
        c7387n.f30273w = z8;
        if (Build.VERSION.SDK_INT < 31) {
            if (c7388o.f30279e) {
                Window window3 = getWindow();
                if (window3 != null) {
                    window3.setSoftInputMode(this.f30284t);
                    return;
                }
                return;
            }
            Window window4 = getWindow();
            if (window4 != null) {
                window4.setSoftInputMode(16);
            }
        }
    }

    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if (onTouchEvent && this.f30281q.f30276b) {
            this.f30280p.mo15a();
        }
        return onTouchEvent;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }
}
