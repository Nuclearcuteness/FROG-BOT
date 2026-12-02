package p269f1;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.p231ui.focus.C6094b;
import p062H0.AbstractC1382g;
import p062H0.C1351G;
import p062H0.C1410u;
import p295i0.AbstractC7737p;
import p333m0.AbstractC10108l;
import p342n0.C10263v;
import p342n0.InterfaceC10248g;
import p350o0.C10333c;
import p350o0.C10334d;

/* renamed from: f1.i */
/* loaded from: classes3.dex */
public abstract class AbstractC7082i {

    /* renamed from: a */
    public static final C7081h f28478a = new C7081h();

    /* renamed from: a */
    public static final boolean m12402a(View view, View view2) {
        for (ViewParent parent = view2.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == view.getParent()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static final Rect m12403b(InterfaceC10248g interfaceC10248g, View view, View view2) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        view2.getLocationOnScreen(iArr2);
        C10263v m16123b0 = AbstractC10108l.m16123b0(((C6094b) interfaceC10248g).f24518f);
        C10334d m16124c0 = m16123b0 != null ? AbstractC10108l.m16124c0(m16123b0) : null;
        if (m16124c0 == null) {
            return null;
        }
        int i8 = (int) m16124c0.f44135a;
        int i9 = iArr[0];
        int i10 = iArr2[0];
        int i11 = (int) m16124c0.f44136b;
        int i12 = iArr[1];
        int i13 = iArr2[1];
        return new Rect((i8 + i9) - i10, (i11 + i12) - i13, (((int) m16124c0.f44137c) + i9) - i10, (((int) m16124c0.f44138d) + i12) - i13);
    }

    /* renamed from: c */
    public static final View m12404c(AbstractC7737p abstractC7737p) {
        AbstractC7080g abstractC7080g = AbstractC1382g.m3016q(abstractC7737p.f31625m).f4674w;
        View interopView = abstractC7080g != null ? abstractC7080g.getInteropView() : null;
        if (interopView != null) {
            return interopView;
        }
        throw new IllegalStateException("Could not fetch interop view");
    }

    /* renamed from: d */
    public static final void m12405d(View view, C1351G c1351g) {
        long mo2085L = ((C1410u) c1351g.f4651J.f4808c).mo2085L(0L);
        int round = Math.round(C10333c.m16533f(mo2085L));
        int round2 = Math.round(C10333c.m16534g(mo2085L));
        view.layout(round, round2, view.getMeasuredWidth() + round, view.getMeasuredHeight() + round2);
    }

    /* renamed from: e */
    public static final float m12406e(int i8) {
        return i8 * (-1);
    }

    /* renamed from: f */
    public static final float m12407f(float f8) {
        return f8 * (-1.0f);
    }

    /* renamed from: g */
    public static final int m12408g(int i8) {
        return i8 == 0 ? 1 : 2;
    }
}
