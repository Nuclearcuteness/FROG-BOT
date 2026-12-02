package p358p;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import p341n.InterfaceC10230b;
import p349o.C10319o;
import p349o.C10321q;
import p349o.InterfaceC10329y;
import p349o.MenuC10317m;
import p349o.SubMenuC10304F;

/* renamed from: p.X0 */
/* loaded from: classes3.dex */
public final class C10425X0 implements InterfaceC10329y {

    /* renamed from: m */
    public MenuC10317m f44402m;

    /* renamed from: n */
    public C10319o f44403n;

    /* renamed from: o */
    public final /* synthetic */ Toolbar f44404o;

    public C10425X0(Toolbar toolbar) {
        this.f44404o = toolbar;
    }

    @Override // p349o.InterfaceC10329y
    /* renamed from: b */
    public final void mo16424b() {
        if (this.f44403n != null) {
            MenuC10317m menuC10317m = this.f44402m;
            if (menuC10317m != null) {
                int size = menuC10317m.f44053f.size();
                for (int i8 = 0; i8 < size; i8++) {
                    if (this.f44402m.getItem(i8) == this.f44403n) {
                        return;
                    }
                }
            }
            mo16494k(this.f44403n);
        }
    }

    @Override // p349o.InterfaceC10329y
    /* renamed from: d */
    public final boolean mo16492d(C10319o c10319o) {
        Toolbar toolbar = this.f44404o;
        toolbar.m10153c();
        ViewParent parent = toolbar.f24278t.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.f24278t);
            }
            toolbar.addView(toolbar.f24278t);
        }
        View actionView = c10319o.getActionView();
        toolbar.f24279u = actionView;
        this.f44403n = c10319o;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.f24279u);
            }
            C10427Y0 m10147h = Toolbar.m10147h();
            m10147h.f44405a = (toolbar.f24284z & 112) | 8388611;
            m10147h.f44406b = 2;
            toolbar.f24279u.setLayoutParams(m10147h);
            toolbar.addView(toolbar.f24279u);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((C10427Y0) childAt.getLayoutParams()).f44406b != 2 && childAt != toolbar.f24271m) {
                toolbar.removeViewAt(childCount);
                toolbar.f24258Q.add(childAt);
            }
        }
        toolbar.requestLayout();
        c10319o.f44077C = true;
        c10319o.f44091n.m16504p(false);
        KeyEvent.Callback callback = toolbar.f24279u;
        if (callback instanceof InterfaceC10230b) {
            ((C10321q) ((InterfaceC10230b) callback)).f44107m.onActionViewExpanded();
        }
        toolbar.m10166t();
        return true;
    }

    @Override // p349o.InterfaceC10329y
    /* renamed from: h */
    public final void mo16493h(Context context, MenuC10317m menuC10317m) {
        C10319o c10319o;
        MenuC10317m menuC10317m2 = this.f44402m;
        if (menuC10317m2 != null && (c10319o = this.f44403n) != null) {
            menuC10317m2.mo16473d(c10319o);
        }
        this.f44402m = menuC10317m;
    }

    @Override // p349o.InterfaceC10329y
    /* renamed from: i */
    public final boolean mo16427i() {
        return false;
    }

    @Override // p349o.InterfaceC10329y
    /* renamed from: j */
    public final boolean mo16428j(SubMenuC10304F subMenuC10304F) {
        return false;
    }

    @Override // p349o.InterfaceC10329y
    /* renamed from: k */
    public final boolean mo16494k(C10319o c10319o) {
        Toolbar toolbar = this.f44404o;
        KeyEvent.Callback callback = toolbar.f24279u;
        if (callback instanceof InterfaceC10230b) {
            ((C10321q) ((InterfaceC10230b) callback)).f44107m.onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.f24279u);
        toolbar.removeView(toolbar.f24278t);
        toolbar.f24279u = null;
        ArrayList arrayList = toolbar.f24258Q;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.f44403n = null;
        toolbar.requestLayout();
        c10319o.f44077C = false;
        c10319o.f44091n.m16504p(false);
        toolbar.m10166t();
        return true;
    }

    @Override // p349o.InterfaceC10329y
    /* renamed from: e */
    public final void mo16425e(MenuC10317m menuC10317m, boolean z8) {
    }
}
