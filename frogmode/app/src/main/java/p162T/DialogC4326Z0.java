package p162T;

import android.content.Context;
import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.lifecycle.AbstractC6195S;
import com.frogmode.skeleton.R;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.UUID;
import p009B0.C0307x;
import p041E6.C0907f;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p251d.DialogC6804n;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10102f;
import p340m7.C10207e;
import p394t1.C10957n0;
import p394t1.C10959o0;
import p394t1.C10961p0;
import p394t1.C10965r0;
import p394t1.C10967s0;
import p407v.C11363c;

/* renamed from: T.Z0 */
/* loaded from: classes3.dex */
public final class DialogC4326Z0 extends DialogC6804n {

    /* renamed from: p */
    public InterfaceC5040a f16455p;

    /* renamed from: q */
    public C4421s1 f16456q;

    /* renamed from: r */
    public final View f16457r;

    /* renamed from: s */
    public final C4314W0 f16458s;

    public DialogC4326Z0(InterfaceC5040a interfaceC5040a, C4421s1 c4421s1, View view, EnumC6458m enumC6458m, InterfaceC6447b interfaceC6447b, UUID uuid, C11363c c11363c, C10207e c10207e, boolean z8) {
        super(new ContextThemeWrapper(view.getContext(), R.style.EdgeToEdgeFloatingDialogWindowTheme), 0);
        this.f16455p = interfaceC5040a;
        this.f16456q = c4421s1;
        this.f16457r = view;
        float f8 = 8;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window");
        }
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        AbstractC10102f.m16078z0(window, false);
        Context context = getContext();
        this.f16456q.getClass();
        C4314W0 c4314w0 = new C4314W0(context, window, this.f16455p, c11363c, c10207e);
        c4314w0.setTag(R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
        c4314w0.setClipChildren(false);
        c4314w0.setElevation(interfaceC6447b.mo627y(f8));
        c4314w0.setOutlineProvider(new C4318X0(0));
        this.f16458s = c4314w0;
        setContentView(c4314w0);
        AbstractC6195S.m10582k(c4314w0, AbstractC6195S.m10577f(view));
        c4314w0.setTag(R.id.view_tree_view_model_store_owner, AbstractC6195S.m10578g(view));
        AbstractC5779a.m9572O(c4314w0, AbstractC5779a.m9600s(view));
        m7452e(this.f16455p, this.f16456q, enumC6458m);
        C0307x c0307x = new C0307x(window.getDecorView());
        int i8 = Build.VERSION.SDK_INT;
        AbstractC8970b c10967s0 = i8 >= 35 ? new C10967s0(window, c0307x) : i8 >= 30 ? new C10965r0(window, c0307x) : i8 >= 26 ? new C10961p0(window, c0307x) : i8 >= 23 ? new C10959o0(window, c0307x) : new C10957n0(window, c0307x);
        boolean z9 = !z8;
        c10967s0.mo15044O(z9);
        c10967s0.mo15043N(z9);
        AbstractC6577C.m11737y(this.f27284o, this, new C4322Y0(this, 0));
    }

    /* renamed from: e */
    public final void m7452e(InterfaceC5040a interfaceC5040a, C4421s1 c4421s1, EnumC6458m enumC6458m) {
        this.f16455p = interfaceC5040a;
        this.f16456q = c4421s1;
        c4421s1.getClass();
        ViewGroup.LayoutParams layoutParams = this.f16457r.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        int i8 = 0;
        boolean z8 = (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
        Window window = getWindow();
        AbstractC5444k.m9025e(window);
        window.setFlags(z8 ? 8192 : -8193, 8192);
        int ordinal = enumC6458m.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                throw new C0907f();
            }
            i8 = 1;
        }
        this.f16458s.setLayoutDirection(i8);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setLayout(-1, -1);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setSoftInputMode(Build.VERSION.SDK_INT >= 30 ? 48 : 16);
        }
    }

    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if (onTouchEvent) {
            this.f16455p.mo15a();
        }
        return onTouchEvent;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }
}
