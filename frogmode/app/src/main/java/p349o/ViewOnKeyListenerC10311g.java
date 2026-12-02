package p349o;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.frogmode.skeleton.R;
import java.lang.reflect.Method;
import java.util.ArrayList;
import p188W.AbstractC5147m;
import p189W0.C5179E;
import p358p.AbstractC10392G0;
import p358p.AbstractC10394H0;
import p358p.C10379A;
import p358p.C10398J0;
import p358p.C10476r0;

/* renamed from: o.g */
/* loaded from: classes3.dex */
public final class ViewOnKeyListenerC10311g extends AbstractC10325u implements View.OnKeyListener, PopupWindow.OnDismissListener {

    /* renamed from: A */
    public View f44008A;

    /* renamed from: B */
    public int f44009B;

    /* renamed from: C */
    public boolean f44010C;

    /* renamed from: D */
    public boolean f44011D;

    /* renamed from: E */
    public int f44012E;

    /* renamed from: F */
    public int f44013F;

    /* renamed from: H */
    public boolean f44015H;

    /* renamed from: I */
    public InterfaceC10328x f44016I;

    /* renamed from: J */
    public ViewTreeObserver f44017J;

    /* renamed from: K */
    public C10326v f44018K;

    /* renamed from: L */
    public boolean f44019L;

    /* renamed from: n */
    public final Context f44020n;

    /* renamed from: o */
    public final int f44021o;

    /* renamed from: p */
    public final int f44022p;

    /* renamed from: q */
    public final boolean f44023q;

    /* renamed from: r */
    public final Handler f44024r;

    /* renamed from: u */
    public final ViewTreeObserverOnGlobalLayoutListenerC10308d f44027u;

    /* renamed from: v */
    public final ViewOnAttachStateChangeListenerC10309e f44028v;

    /* renamed from: z */
    public View f44032z;

    /* renamed from: s */
    public final ArrayList f44025s = new ArrayList();

    /* renamed from: t */
    public final ArrayList f44026t = new ArrayList();

    /* renamed from: w */
    public final C5179E f44029w = new C5179E(27, this);

    /* renamed from: x */
    public int f44030x = 0;

    /* renamed from: y */
    public int f44031y = 0;

    /* renamed from: G */
    public boolean f44014G = false;

    public ViewOnKeyListenerC10311g(Context context, View view, int i8, boolean z8) {
        int i9 = 0;
        this.f44027u = new ViewTreeObserverOnGlobalLayoutListenerC10308d(i9, this);
        this.f44028v = new ViewOnAttachStateChangeListenerC10309e(this, i9);
        this.f44020n = context;
        this.f44032z = view;
        this.f44022p = i8;
        this.f44023q = z8;
        this.f44009B = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f44021o = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f44024r = new Handler();
    }

    @Override // p349o.InterfaceC10301C
    /* renamed from: a */
    public final boolean mo16421a() {
        ArrayList arrayList = this.f44026t;
        return arrayList.size() > 0 && ((C10310f) arrayList.get(0)).f44005a.f44305K.isShowing();
    }

    @Override // p349o.InterfaceC10329y
    /* renamed from: b */
    public final void mo16424b() {
        ArrayList arrayList = this.f44026t;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            ListAdapter adapter = ((C10310f) obj).f44005a.f44308o.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((C10314j) adapter).notifyDataSetChanged();
        }
    }

    @Override // p349o.InterfaceC10301C
    /* renamed from: c */
    public final void mo16422c() {
        if (mo16421a()) {
            return;
        }
        ArrayList arrayList = this.f44025s;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            m16489v((MenuC10317m) obj);
        }
        arrayList.clear();
        View view = this.f44032z;
        this.f44008A = view;
        if (view != null) {
            boolean z8 = this.f44017J == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f44017J = viewTreeObserver;
            if (z8) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f44027u);
            }
            this.f44008A.addOnAttachStateChangeListener(this.f44028v);
        }
    }

    @Override // p349o.InterfaceC10301C
    public final void dismiss() {
        ArrayList arrayList = this.f44026t;
        int size = arrayList.size();
        if (size > 0) {
            C10310f[] c10310fArr = (C10310f[]) arrayList.toArray(new C10310f[size]);
            for (int i8 = size - 1; i8 >= 0; i8--) {
                C10310f c10310f = c10310fArr[i8];
                if (c10310f.f44005a.f44305K.isShowing()) {
                    c10310f.f44005a.dismiss();
                }
            }
        }
    }

    @Override // p349o.InterfaceC10329y
    /* renamed from: e */
    public final void mo16425e(MenuC10317m menuC10317m, boolean z8) {
        ArrayList arrayList = this.f44026t;
        int size = arrayList.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                i8 = -1;
                break;
            } else if (menuC10317m == ((C10310f) arrayList.get(i8)).f44006b) {
                break;
            } else {
                i8++;
            }
        }
        if (i8 < 0) {
            return;
        }
        int i9 = i8 + 1;
        if (i9 < arrayList.size()) {
            ((C10310f) arrayList.get(i9)).f44006b.m16499c(false);
        }
        C10310f c10310f = (C10310f) arrayList.remove(i8);
        c10310f.f44006b.m16506r(this);
        boolean z9 = this.f44019L;
        C10398J0 c10398j0 = c10310f.f44005a;
        if (z9) {
            if (Build.VERSION.SDK_INT >= 23) {
                AbstractC10392G0.m16661b(c10398j0.f44305K, null);
            }
            c10398j0.f44305K.setAnimationStyle(0);
        }
        c10398j0.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.f44009B = ((C10310f) arrayList.get(size2 - 1)).f44007c;
        } else {
            this.f44009B = this.f44032z.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z8) {
                ((C10310f) arrayList.get(0)).f44006b.m16499c(false);
                return;
            }
            return;
        }
        dismiss();
        InterfaceC10328x interfaceC10328x = this.f44016I;
        if (interfaceC10328x != null) {
            interfaceC10328x.mo14704e(menuC10317m, true);
        }
        ViewTreeObserver viewTreeObserver = this.f44017J;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f44017J.removeGlobalOnLayoutListener(this.f44027u);
            }
            this.f44017J = null;
        }
        this.f44008A.removeOnAttachStateChangeListener(this.f44028v);
        this.f44018K.onDismiss();
    }

    @Override // p349o.InterfaceC10301C
    /* renamed from: f */
    public final C10476r0 mo16423f() {
        ArrayList arrayList = this.f44026t;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((C10310f) AbstractC5147m.m8441l(1, arrayList)).f44005a.f44308o;
    }

    @Override // p349o.InterfaceC10329y
    /* renamed from: g */
    public final void mo16426g(InterfaceC10328x interfaceC10328x) {
        this.f44016I = interfaceC10328x;
    }

    @Override // p349o.InterfaceC10329y
    /* renamed from: i */
    public final boolean mo16427i() {
        return false;
    }

    @Override // p349o.InterfaceC10329y
    /* renamed from: j */
    public final boolean mo16428j(SubMenuC10304F subMenuC10304F) {
        ArrayList arrayList = this.f44026t;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            C10310f c10310f = (C10310f) obj;
            if (subMenuC10304F == c10310f.f44006b) {
                c10310f.f44005a.f44308o.requestFocus();
                return true;
            }
        }
        if (!subMenuC10304F.hasVisibleItems()) {
            return false;
        }
        mo16429l(subMenuC10304F);
        InterfaceC10328x interfaceC10328x = this.f44016I;
        if (interfaceC10328x != null) {
            interfaceC10328x.mo14705v(subMenuC10304F);
        }
        return true;
    }

    @Override // p349o.AbstractC10325u
    /* renamed from: l */
    public final void mo16429l(MenuC10317m menuC10317m) {
        menuC10317m.m16498b(this, this.f44020n);
        if (mo16421a()) {
            m16489v(menuC10317m);
        } else {
            this.f44025s.add(menuC10317m);
        }
    }

    @Override // p349o.AbstractC10325u
    /* renamed from: n */
    public final void mo16430n(View view) {
        if (this.f44032z != view) {
            this.f44032z = view;
            this.f44031y = Gravity.getAbsoluteGravity(this.f44030x, view.getLayoutDirection());
        }
    }

    @Override // p349o.AbstractC10325u
    /* renamed from: o */
    public final void mo16431o(boolean z8) {
        this.f44014G = z8;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        C10310f c10310f;
        ArrayList arrayList = this.f44026t;
        int size = arrayList.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                c10310f = null;
                break;
            }
            c10310f = (C10310f) arrayList.get(i8);
            if (!c10310f.f44005a.f44305K.isShowing()) {
                break;
            } else {
                i8++;
            }
        }
        if (c10310f != null) {
            c10310f.f44006b.m16499c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i8, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i8 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // p349o.AbstractC10325u
    /* renamed from: p */
    public final void mo16432p(int i8) {
        if (this.f44030x != i8) {
            this.f44030x = i8;
            this.f44031y = Gravity.getAbsoluteGravity(i8, this.f44032z.getLayoutDirection());
        }
    }

    @Override // p349o.AbstractC10325u
    /* renamed from: q */
    public final void mo16433q(int i8) {
        this.f44010C = true;
        this.f44012E = i8;
    }

    @Override // p349o.AbstractC10325u
    /* renamed from: r */
    public final void mo16434r(PopupWindow.OnDismissListener onDismissListener) {
        this.f44018K = (C10326v) onDismissListener;
    }

    @Override // p349o.AbstractC10325u
    /* renamed from: s */
    public final void mo16435s(boolean z8) {
        this.f44015H = z8;
    }

    @Override // p349o.AbstractC10325u
    /* renamed from: t */
    public final void mo16436t(int i8) {
        this.f44011D = true;
        this.f44013F = i8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0143, code lost:
    
        if (((r3.getWidth() + r10[0]) + r6) > r9.right) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0145, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0148, code lost:
    
        r3 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x014f, code lost:
    
        if ((r10[0] - r6) < 0) goto L63;
     */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m16489v(MenuC10317m menuC10317m) {
        char c6;
        View view;
        C10310f c10310f;
        int i8;
        int i9;
        int i10;
        MenuItem menuItem;
        C10314j c10314j;
        int i11;
        int firstVisiblePosition;
        Context context = this.f44020n;
        LayoutInflater from = LayoutInflater.from(context);
        C10314j c10314j2 = new C10314j(menuC10317m, from, this.f44023q, R.layout.abc_cascading_menu_item_layout);
        if (!mo16421a() && this.f44014G) {
            c10314j2.f44043o = true;
        } else if (mo16421a()) {
            c10314j2.f44043o = AbstractC10325u.m16517u(menuC10317m);
        }
        int m16516m = AbstractC10325u.m16516m(c10314j2, context, this.f44021o);
        C10398J0 c10398j0 = new C10398J0(context, null, this.f44022p);
        C10379A c10379a = c10398j0.f44305K;
        c10398j0.f44338O = this.f44029w;
        c10398j0.f44296B = this;
        c10379a.setOnDismissListener(this);
        c10398j0.f44295A = this.f44032z;
        c10398j0.f44317x = this.f44031y;
        c10398j0.f44304J = true;
        c10379a.setFocusable(true);
        c10379a.setInputMethodMode(2);
        c10398j0.mo16655p(c10314j2);
        c10398j0.m16657r(m16516m);
        c10398j0.f44317x = this.f44031y;
        ArrayList arrayList = this.f44026t;
        if (arrayList.size() > 0) {
            c10310f = (C10310f) AbstractC5147m.m8441l(1, arrayList);
            MenuC10317m menuC10317m2 = c10310f.f44006b;
            int size = menuC10317m2.f44053f.size();
            int i12 = 0;
            while (true) {
                if (i12 >= size) {
                    menuItem = null;
                    break;
                }
                menuItem = menuC10317m2.getItem(i12);
                if (menuItem.hasSubMenu() && menuC10317m == menuItem.getSubMenu()) {
                    break;
                } else {
                    i12++;
                }
            }
            if (menuItem == null) {
                view = null;
                c6 = 0;
            } else {
                C10476r0 c10476r0 = c10310f.f44005a.f44308o;
                ListAdapter adapter = c10476r0.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i11 = headerViewListAdapter.getHeadersCount();
                    c10314j = (C10314j) headerViewListAdapter.getWrappedAdapter();
                } else {
                    c10314j = (C10314j) adapter;
                    i11 = 0;
                }
                int count = c10314j.getCount();
                int i13 = 0;
                c6 = 0;
                while (true) {
                    if (i13 >= count) {
                        i13 = -1;
                        break;
                    } else if (menuItem == c10314j.getItem(i13)) {
                        break;
                    } else {
                        i13++;
                    }
                }
                view = (i13 != -1 && (firstVisiblePosition = (i13 + i11) - c10476r0.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < c10476r0.getChildCount()) ? c10476r0.getChildAt(firstVisiblePosition) : null;
            }
        } else {
            c6 = 0;
            view = null;
            c10310f = null;
        }
        if (view != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = C10398J0.f44337P;
                if (method != null) {
                    try {
                        Object[] objArr = new Object[1];
                        objArr[c6] = Boolean.FALSE;
                        method.invoke(c10379a, objArr);
                    } catch (Exception unused) {
                        Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                    }
                }
            } else {
                AbstractC10394H0.m16662a(c10379a, false);
            }
            int i14 = Build.VERSION.SDK_INT;
            if (i14 >= 23) {
                AbstractC10392G0.m16660a(c10379a, null);
            }
            C10476r0 c10476r02 = ((C10310f) AbstractC5147m.m8441l(1, arrayList)).f44005a.f44308o;
            int[] iArr = new int[2];
            c10476r02.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.f44008A.getWindowVisibleDisplayFrame(rect);
            if (this.f44009B == 1) {
            }
            boolean z8 = i8 == 1;
            this.f44009B = i8;
            if (i14 >= 26) {
                c10398j0.f44295A = view;
                i9 = 0;
                i10 = 0;
            } else {
                int[] iArr2 = new int[2];
                this.f44032z.getLocationOnScreen(iArr2);
                int[] iArr3 = new int[2];
                view.getLocationOnScreen(iArr3);
                if ((this.f44031y & 7) == 5) {
                    iArr2[0] = this.f44032z.getWidth() + iArr2[0];
                    iArr3[0] = view.getWidth() + iArr3[0];
                }
                int i15 = iArr3[0] - iArr2[0];
                i9 = iArr3[1] - iArr2[1];
                i10 = i15;
            }
            c10398j0.f44311r = (this.f44031y & 5) == 5 ? z8 ? i10 + m16516m : i10 - view.getWidth() : z8 ? i10 + view.getWidth() : i10 - m16516m;
            c10398j0.f44316w = true;
            c10398j0.f44315v = true;
            c10398j0.m16652i(i9);
        } else {
            if (this.f44010C) {
                c10398j0.f44311r = this.f44012E;
            }
            if (this.f44011D) {
                c10398j0.m16652i(this.f44013F);
            }
            Rect rect2 = this.f44114m;
            c10398j0.f44303I = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new C10310f(c10398j0, menuC10317m, this.f44009B));
        c10398j0.mo16422c();
        C10476r0 c10476r03 = c10398j0.f44308o;
        c10476r03.setOnKeyListener(this);
        if (c10310f == null && this.f44015H && menuC10317m.f44060m != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) c10476r03, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(menuC10317m.f44060m);
            c10476r03.addHeaderView(frameLayout, null, false);
            c10398j0.mo16422c();
        }
    }
}
