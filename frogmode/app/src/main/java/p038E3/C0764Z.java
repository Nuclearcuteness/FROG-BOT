package p038E3;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import p394t1.C10932b;
import p401u1.C11212g;

/* renamed from: E3.Z */
/* loaded from: classes3.dex */
public final class C0764Z extends C10932b {

    /* renamed from: d */
    public final RecyclerView f2680d;

    /* renamed from: e */
    public final C0763Y f2681e;

    public C0764Z(RecyclerView recyclerView) {
        this.f2680d = recyclerView;
        C0763Y c0763y = this.f2681e;
        if (c0763y != null) {
            this.f2681e = c0763y;
        } else {
            this.f2681e = new C0763Y(this);
        }
    }

    @Override // p394t1.C10932b
    /* renamed from: c */
    public final void mo1725c(View view, AccessibilityEvent accessibilityEvent) {
        super.mo1725c(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || this.f2680d.m10736H()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().mo1636O(accessibilityEvent);
        }
    }

    @Override // p394t1.C10932b
    /* renamed from: d */
    public final void mo1726d(View view, C11212g c11212g) {
        this.f46546a.onInitializeAccessibilityNodeInfo(view, c11212g.f47666a);
        RecyclerView recyclerView = this.f2680d;
        if (recyclerView.m10736H() || recyclerView.getLayoutManager() == null) {
            return;
        }
        AbstractC0747H layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.f2604b;
        layoutManager.mo1637P(recyclerView2.f25335o, recyclerView2.f25338p0, c11212g);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00a3 A[ADDED_TO_REGION] */
    @Override // p394t1.C10932b
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo1729g(View view, int i8, Bundle bundle) {
        int m1627B;
        int m1689z;
        if (super.mo1729g(view, i8, bundle)) {
            return true;
        }
        RecyclerView recyclerView = this.f2680d;
        if (!recyclerView.m10736H() && recyclerView.getLayoutManager() != null) {
            AbstractC0747H layoutManager = recyclerView.getLayoutManager();
            C0753N c0753n = layoutManager.f2604b.f25335o;
            int i9 = layoutManager.f2616n;
            int i10 = layoutManager.f2615m;
            Rect rect = new Rect();
            if (layoutManager.f2604b.getMatrix().isIdentity() && layoutManager.f2604b.getGlobalVisibleRect(rect)) {
                i9 = rect.height();
                i10 = rect.width();
            }
            if (i8 == 4096) {
                m1627B = layoutManager.f2604b.canScrollVertically(1) ? (i9 - layoutManager.m1627B()) - layoutManager.m1688y() : 0;
                if (layoutManager.f2604b.canScrollHorizontally(1)) {
                    m1689z = (i10 - layoutManager.m1689z()) - layoutManager.m1626A();
                    if (m1627B == 0) {
                    }
                    layoutManager.f2604b.m10753Y(m1689z, m1627B, true);
                    return true;
                }
                m1689z = 0;
                if (m1627B == 0) {
                }
                layoutManager.f2604b.m10753Y(m1689z, m1627B, true);
                return true;
            }
            if (i8 != 8192) {
                m1627B = 0;
            } else {
                m1627B = layoutManager.f2604b.canScrollVertically(-1) ? -((i9 - layoutManager.m1627B()) - layoutManager.m1688y()) : 0;
                if (layoutManager.f2604b.canScrollHorizontally(-1)) {
                    m1689z = -((i10 - layoutManager.m1689z()) - layoutManager.m1626A());
                    if (m1627B == 0 || m1689z != 0) {
                        layoutManager.f2604b.m10753Y(m1689z, m1627B, true);
                        return true;
                    }
                }
            }
            m1689z = 0;
            if (m1627B == 0) {
            }
            layoutManager.f2604b.m10753Y(m1689z, m1627B, true);
            return true;
        }
        return false;
    }
}
