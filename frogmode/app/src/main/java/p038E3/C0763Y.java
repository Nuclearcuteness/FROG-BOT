package p038E3;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;
import p009B0.C0307x;
import p394t1.C10932b;
import p401u1.C11212g;

/* renamed from: E3.Y */
/* loaded from: classes3.dex */
public final class C0763Y extends C10932b {

    /* renamed from: d */
    public final C0764Z f2678d;

    /* renamed from: e */
    public final WeakHashMap f2679e = new WeakHashMap();

    public C0763Y(C0764Z c0764z) {
        this.f2678d = c0764z;
    }

    @Override // p394t1.C10932b
    /* renamed from: a */
    public final boolean mo1723a(View view, AccessibilityEvent accessibilityEvent) {
        C10932b c10932b = (C10932b) this.f2679e.get(view);
        return c10932b != null ? c10932b.mo1723a(view, accessibilityEvent) : this.f46546a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // p394t1.C10932b
    /* renamed from: b */
    public final C0307x mo1724b(View view) {
        C10932b c10932b = (C10932b) this.f2679e.get(view);
        return c10932b != null ? c10932b.mo1724b(view) : super.mo1724b(view);
    }

    @Override // p394t1.C10932b
    /* renamed from: c */
    public final void mo1725c(View view, AccessibilityEvent accessibilityEvent) {
        C10932b c10932b = (C10932b) this.f2679e.get(view);
        if (c10932b != null) {
            c10932b.mo1725c(view, accessibilityEvent);
        } else {
            super.mo1725c(view, accessibilityEvent);
        }
    }

    @Override // p394t1.C10932b
    /* renamed from: d */
    public final void mo1726d(View view, C11212g c11212g) {
        C0764Z c0764z = this.f2678d;
        boolean m10736H = c0764z.f2680d.m10736H();
        View.AccessibilityDelegate accessibilityDelegate = this.f46546a;
        AccessibilityNodeInfo accessibilityNodeInfo = c11212g.f47666a;
        if (!m10736H) {
            RecyclerView recyclerView = c0764z.f2680d;
            if (recyclerView.getLayoutManager() != null) {
                recyclerView.getLayoutManager().m1639R(view, c11212g);
                C10932b c10932b = (C10932b) this.f2679e.get(view);
                if (c10932b != null) {
                    c10932b.mo1726d(view, c11212g);
                    return;
                } else {
                    accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                    return;
                }
            }
        }
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
    }

    @Override // p394t1.C10932b
    /* renamed from: e */
    public final void mo1727e(View view, AccessibilityEvent accessibilityEvent) {
        C10932b c10932b = (C10932b) this.f2679e.get(view);
        if (c10932b != null) {
            c10932b.mo1727e(view, accessibilityEvent);
        } else {
            super.mo1727e(view, accessibilityEvent);
        }
    }

    @Override // p394t1.C10932b
    /* renamed from: f */
    public final boolean mo1728f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        C10932b c10932b = (C10932b) this.f2679e.get(viewGroup);
        return c10932b != null ? c10932b.mo1728f(viewGroup, view, accessibilityEvent) : this.f46546a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    @Override // p394t1.C10932b
    /* renamed from: g */
    public final boolean mo1729g(View view, int i8, Bundle bundle) {
        C0764Z c0764z = this.f2678d;
        if (!c0764z.f2680d.m10736H()) {
            RecyclerView recyclerView = c0764z.f2680d;
            if (recyclerView.getLayoutManager() != null) {
                C10932b c10932b = (C10932b) this.f2679e.get(view);
                if (c10932b != null) {
                    if (c10932b.mo1729g(view, i8, bundle)) {
                        return true;
                    }
                } else if (super.mo1729g(view, i8, bundle)) {
                    return true;
                }
                C0753N c0753n = recyclerView.getLayoutManager().f2604b.f25335o;
                return false;
            }
        }
        return super.mo1729g(view, i8, bundle);
    }

    @Override // p394t1.C10932b
    /* renamed from: h */
    public final void mo1730h(View view, int i8) {
        C10932b c10932b = (C10932b) this.f2679e.get(view);
        if (c10932b != null) {
            c10932b.mo1730h(view, i8);
        } else {
            super.mo1730h(view, i8);
        }
    }

    @Override // p394t1.C10932b
    /* renamed from: i */
    public final void mo1731i(View view, AccessibilityEvent accessibilityEvent) {
        C10932b c10932b = (C10932b) this.f2679e.get(view);
        if (c10932b != null) {
            c10932b.mo1731i(view, accessibilityEvent);
        } else {
            super.mo1731i(view, accessibilityEvent);
        }
    }
}
