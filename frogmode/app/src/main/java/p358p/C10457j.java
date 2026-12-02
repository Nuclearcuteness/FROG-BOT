package p358p;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.frogmode.skeleton.R;
import java.util.ArrayList;
import org.chromium.net.C10375b;
import p349o.AbstractC10325u;
import p349o.ActionProviderVisibilityListenerC10320p;
import p349o.C10319o;
import p349o.InterfaceC10299A;
import p349o.InterfaceC10328x;
import p349o.InterfaceC10329y;
import p349o.InterfaceC10330z;
import p349o.MenuC10317m;
import p349o.SubMenuC10304F;

/* renamed from: p.j */
/* loaded from: classes3.dex */
public final class C10457j implements InterfaceC10329y {

    /* renamed from: A */
    public int f44482A;

    /* renamed from: B */
    public int f44483B;

    /* renamed from: C */
    public boolean f44484C;

    /* renamed from: E */
    public C10445f f44486E;

    /* renamed from: F */
    public C10445f f44487F;

    /* renamed from: G */
    public RunnableC10451h f44488G;

    /* renamed from: H */
    public C10448g f44489H;

    /* renamed from: m */
    public final Context f44491m;

    /* renamed from: n */
    public Context f44492n;

    /* renamed from: o */
    public MenuC10317m f44493o;

    /* renamed from: p */
    public final LayoutInflater f44494p;

    /* renamed from: q */
    public InterfaceC10328x f44495q;

    /* renamed from: t */
    public InterfaceC10299A f44498t;

    /* renamed from: u */
    public C10454i f44499u;

    /* renamed from: v */
    public Drawable f44500v;

    /* renamed from: w */
    public boolean f44501w;

    /* renamed from: x */
    public boolean f44502x;

    /* renamed from: y */
    public boolean f44503y;

    /* renamed from: z */
    public int f44504z;

    /* renamed from: r */
    public final int f44496r = R.layout.abc_action_menu_layout;

    /* renamed from: s */
    public final int f44497s = R.layout.abc_action_menu_item_layout;

    /* renamed from: D */
    public final SparseBooleanArray f44485D = new SparseBooleanArray();

    /* renamed from: I */
    public final C10375b f44490I = new C10375b(1, this);

    public C10457j(Context context) {
        this.f44491m = context;
        this.f44494p = LayoutInflater.from(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v4, types: [o.z] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* renamed from: a */
    public final View m16754a(C10319o c10319o, View view, ViewGroup viewGroup) {
        View actionView = c10319o.getActionView();
        if (actionView == null || c10319o.m16514e()) {
            ActionMenuItemView actionMenuItemView = view instanceof InterfaceC10330z ? (InterfaceC10330z) view : (InterfaceC10330z) this.f44494p.inflate(this.f44497s, viewGroup, false);
            actionMenuItemView.mo10112a(c10319o);
            ActionMenuItemView actionMenuItemView2 = actionMenuItemView;
            actionMenuItemView2.setItemInvoker((ActionMenuView) this.f44498t);
            if (this.f44489H == null) {
                this.f44489H = new C10448g(this);
            }
            actionMenuItemView2.setPopupCallback(this.f44489H);
            actionView = actionMenuItemView;
        }
        actionView.setVisibility(c10319o.f44077C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof C10465m)) {
            actionView.setLayoutParams(ActionMenuView.m10141j(layoutParams));
        }
        return actionView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p349o.InterfaceC10329y
    /* renamed from: b */
    public final void mo16424b() {
        int i8;
        ViewGroup viewGroup = (ViewGroup) this.f44498t;
        ArrayList arrayList = null;
        boolean z8 = false;
        if (viewGroup != null) {
            MenuC10317m menuC10317m = this.f44493o;
            if (menuC10317m != null) {
                menuC10317m.m16502i();
                ArrayList m16503l = this.f44493o.m16503l();
                int size = m16503l.size();
                i8 = 0;
                for (int i9 = 0; i9 < size; i9++) {
                    C10319o c10319o = (C10319o) m16503l.get(i9);
                    if ((c10319o.f44101x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i8);
                        C10319o itemData = childAt instanceof InterfaceC10330z ? ((InterfaceC10330z) childAt).getItemData() : null;
                        View m16754a = m16754a(c10319o, childAt, viewGroup);
                        if (c10319o != itemData) {
                            m16754a.setPressed(false);
                            m16754a.jumpDrawablesToCurrentState();
                        }
                        if (m16754a != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) m16754a.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(m16754a);
                            }
                            ((ViewGroup) this.f44498t).addView(m16754a, i8);
                        }
                        i8++;
                    }
                }
            } else {
                i8 = 0;
            }
            while (i8 < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i8) == this.f44499u) {
                    i8++;
                } else {
                    viewGroup.removeViewAt(i8);
                }
            }
        }
        ((View) this.f44498t).requestLayout();
        MenuC10317m menuC10317m2 = this.f44493o;
        if (menuC10317m2 != null) {
            menuC10317m2.m16502i();
            ArrayList arrayList2 = menuC10317m2.f44056i;
            int size2 = arrayList2.size();
            for (int i10 = 0; i10 < size2; i10++) {
                ActionProviderVisibilityListenerC10320p actionProviderVisibilityListenerC10320p = ((C10319o) arrayList2.get(i10)).f44075A;
            }
        }
        MenuC10317m menuC10317m3 = this.f44493o;
        if (menuC10317m3 != null) {
            menuC10317m3.m16502i();
            arrayList = menuC10317m3.f44057j;
        }
        if (this.f44502x && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z8 = !((C10319o) arrayList.get(0)).f44077C;
            } else if (size3 > 0) {
                z8 = true;
            }
        }
        if (z8) {
            if (this.f44499u == null) {
                this.f44499u = new C10454i(this, this.f44491m);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.f44499u.getParent();
            if (viewGroup3 != this.f44498t) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.f44499u);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f44498t;
                C10454i c10454i = this.f44499u;
                actionMenuView.getClass();
                C10465m m10140i = ActionMenuView.m10140i();
                m10140i.f44511a = true;
                actionMenuView.addView(c10454i, m10140i);
            }
        } else {
            C10454i c10454i2 = this.f44499u;
            if (c10454i2 != null) {
                Object parent = c10454i2.getParent();
                Object obj = this.f44498t;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f44499u);
                }
            }
        }
        ((ActionMenuView) this.f44498t).setOverflowReserved(this.f44502x);
    }

    /* renamed from: c */
    public final boolean m16755c() {
        Object obj;
        RunnableC10451h runnableC10451h = this.f44488G;
        if (runnableC10451h != null && (obj = this.f44498t) != null) {
            ((View) obj).removeCallbacks(runnableC10451h);
            this.f44488G = null;
            return true;
        }
        C10445f c10445f = this.f44486E;
        if (c10445f == null) {
            return false;
        }
        if (c10445f.m16519b()) {
            c10445f.f44124i.dismiss();
        }
        return true;
    }

    @Override // p349o.InterfaceC10329y
    /* renamed from: d */
    public final boolean mo16492d(C10319o c10319o) {
        return false;
    }

    @Override // p349o.InterfaceC10329y
    /* renamed from: e */
    public final void mo16425e(MenuC10317m menuC10317m, boolean z8) {
        m16755c();
        C10445f c10445f = this.f44487F;
        if (c10445f != null && c10445f.m16519b()) {
            c10445f.f44124i.dismiss();
        }
        InterfaceC10328x interfaceC10328x = this.f44495q;
        if (interfaceC10328x != null) {
            interfaceC10328x.mo14704e(menuC10317m, z8);
        }
    }

    /* renamed from: f */
    public final boolean m16756f() {
        C10445f c10445f = this.f44486E;
        return c10445f != null && c10445f.m16519b();
    }

    @Override // p349o.InterfaceC10329y
    /* renamed from: g */
    public final void mo16426g(InterfaceC10328x interfaceC10328x) {
        throw null;
    }

    @Override // p349o.InterfaceC10329y
    /* renamed from: h */
    public final void mo16493h(Context context, MenuC10317m menuC10317m) {
        this.f44492n = context;
        LayoutInflater.from(context);
        this.f44493o = menuC10317m;
        Resources resources = context.getResources();
        if (!this.f44503y) {
            this.f44502x = true;
        }
        int i8 = 2;
        this.f44504z = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i9 = configuration.screenWidthDp;
        int i10 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i9 > 600 || ((i9 > 960 && i10 > 720) || (i9 > 720 && i10 > 960))) {
            i8 = 5;
        } else if (i9 >= 500 || ((i9 > 640 && i10 > 480) || (i9 > 480 && i10 > 640))) {
            i8 = 4;
        } else if (i9 >= 360) {
            i8 = 3;
        }
        this.f44483B = i8;
        int i11 = this.f44504z;
        if (this.f44502x) {
            if (this.f44499u == null) {
                C10454i c10454i = new C10454i(this, this.f44491m);
                this.f44499u = c10454i;
                if (this.f44501w) {
                    c10454i.setImageDrawable(this.f44500v);
                    this.f44500v = null;
                    this.f44501w = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f44499u.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i11 -= this.f44499u.getMeasuredWidth();
        } else {
            this.f44499u = null;
        }
        this.f44482A = i11;
        float f8 = resources.getDisplayMetrics().density;
    }

    @Override // p349o.InterfaceC10329y
    /* renamed from: i */
    public final boolean mo16427i() {
        ArrayList arrayList;
        int i8;
        int i9;
        boolean z8;
        C10457j c10457j = this;
        MenuC10317m menuC10317m = c10457j.f44493o;
        if (menuC10317m != null) {
            arrayList = menuC10317m.m16503l();
            i8 = arrayList.size();
        } else {
            arrayList = null;
            i8 = 0;
        }
        int i10 = c10457j.f44483B;
        int i11 = c10457j.f44482A;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) c10457j.f44498t;
        int i12 = 0;
        boolean z9 = false;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            i9 = 2;
            z8 = true;
            if (i12 >= i8) {
                break;
            }
            C10319o c10319o = (C10319o) arrayList.get(i12);
            int i15 = c10319o.f44102y;
            if ((i15 & 2) == 2) {
                i13++;
            } else if ((i15 & 1) == 1) {
                i14++;
            } else {
                z9 = true;
            }
            if (c10457j.f44484C && c10319o.f44077C) {
                i10 = 0;
            }
            i12++;
        }
        if (c10457j.f44502x && (z9 || i14 + i13 > i10)) {
            i10--;
        }
        int i16 = i10 - i13;
        SparseBooleanArray sparseBooleanArray = c10457j.f44485D;
        sparseBooleanArray.clear();
        int i17 = 0;
        int i18 = 0;
        while (i17 < i8) {
            C10319o c10319o2 = (C10319o) arrayList.get(i17);
            int i19 = c10319o2.f44102y;
            boolean z10 = (i19 & 2) == i9;
            int i20 = c10319o2.f44079b;
            if (z10) {
                View m16754a = c10457j.m16754a(c10319o2, null, viewGroup);
                m16754a.measure(makeMeasureSpec, makeMeasureSpec);
                int measuredWidth = m16754a.getMeasuredWidth();
                i11 -= measuredWidth;
                if (i18 == 0) {
                    i18 = measuredWidth;
                }
                if (i20 != 0) {
                    sparseBooleanArray.put(i20, z8);
                }
                c10319o2.m16515f(z8);
            } else if ((i19 & 1) == z8) {
                boolean z11 = sparseBooleanArray.get(i20);
                boolean z12 = (i16 > 0 || z11) && i11 > 0;
                if (z12) {
                    View m16754a2 = c10457j.m16754a(c10319o2, null, viewGroup);
                    m16754a2.measure(makeMeasureSpec, makeMeasureSpec);
                    int measuredWidth2 = m16754a2.getMeasuredWidth();
                    i11 -= measuredWidth2;
                    if (i18 == 0) {
                        i18 = measuredWidth2;
                    }
                    z12 &= i11 + i18 > 0;
                }
                if (z12 && i20 != 0) {
                    sparseBooleanArray.put(i20, true);
                } else if (z11) {
                    sparseBooleanArray.put(i20, false);
                    for (int i21 = 0; i21 < i17; i21++) {
                        C10319o c10319o3 = (C10319o) arrayList.get(i21);
                        if (c10319o3.f44079b == i20) {
                            if ((c10319o3.f44101x & 32) == 32) {
                                i16++;
                            }
                            c10319o3.m16515f(false);
                        }
                    }
                }
                if (z12) {
                    i16--;
                }
                c10319o2.m16515f(z12);
            } else {
                c10319o2.m16515f(false);
                i17++;
                i9 = 2;
                c10457j = this;
                z8 = true;
            }
            i17++;
            i9 = 2;
            c10457j = this;
            z8 = true;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p349o.InterfaceC10329y
    /* renamed from: j */
    public final boolean mo16428j(SubMenuC10304F subMenuC10304F) {
        boolean z8;
        if (subMenuC10304F.hasVisibleItems()) {
            SubMenuC10304F subMenuC10304F2 = subMenuC10304F;
            while (true) {
                MenuC10317m menuC10317m = subMenuC10304F2.f43982z;
                if (menuC10317m == this.f44493o) {
                    break;
                }
                subMenuC10304F2 = (SubMenuC10304F) menuC10317m;
            }
            ViewGroup viewGroup = (ViewGroup) this.f44498t;
            View view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                int i8 = 0;
                while (true) {
                    if (i8 >= childCount) {
                        break;
                    }
                    View childAt = viewGroup.getChildAt(i8);
                    if ((childAt instanceof InterfaceC10330z) && ((InterfaceC10330z) childAt).getItemData() == subMenuC10304F2.f43981A) {
                        view = childAt;
                        break;
                    }
                    i8++;
                }
            }
            if (view != null) {
                subMenuC10304F.f43981A.getClass();
                int size = subMenuC10304F.f44053f.size();
                int i9 = 0;
                while (true) {
                    if (i9 >= size) {
                        z8 = false;
                        break;
                    }
                    MenuItem item = subMenuC10304F.getItem(i9);
                    if (item.isVisible() && item.getIcon() != null) {
                        z8 = true;
                        break;
                    }
                    i9++;
                }
                C10445f c10445f = new C10445f(this, this.f44492n, subMenuC10304F, view);
                this.f44487F = c10445f;
                c10445f.f44122g = z8;
                AbstractC10325u abstractC10325u = c10445f.f44124i;
                if (abstractC10325u != null) {
                    abstractC10325u.mo16431o(z8);
                }
                C10445f c10445f2 = this.f44487F;
                if (!c10445f2.m16519b()) {
                    if (c10445f2.f44120e == null) {
                        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
                    }
                    c10445f2.m16521d(0, 0, false, false);
                }
                InterfaceC10328x interfaceC10328x = this.f44495q;
                if (interfaceC10328x != null) {
                    interfaceC10328x.mo14705v(subMenuC10304F);
                }
                return true;
            }
        }
        return false;
    }

    @Override // p349o.InterfaceC10329y
    /* renamed from: k */
    public final boolean mo16494k(C10319o c10319o) {
        return false;
    }

    /* renamed from: l */
    public final boolean m16757l() {
        MenuC10317m menuC10317m;
        if (!this.f44502x || m16756f() || (menuC10317m = this.f44493o) == null || this.f44498t == null || this.f44488G != null) {
            return false;
        }
        menuC10317m.m16502i();
        if (menuC10317m.f44057j.isEmpty()) {
            return false;
        }
        RunnableC10451h runnableC10451h = new RunnableC10451h(this, new C10445f(this, this.f44492n, this.f44493o, this.f44499u));
        this.f44488G = runnableC10451h;
        ((View) this.f44498t).post(runnableC10451h);
        return true;
    }
}
