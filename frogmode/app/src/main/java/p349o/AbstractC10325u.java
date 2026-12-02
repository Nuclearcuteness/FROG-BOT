package p349o;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;

/* renamed from: o.u */
/* loaded from: classes3.dex */
public abstract class AbstractC10325u implements InterfaceC10301C, InterfaceC10329y, AdapterView.OnItemClickListener {

    /* renamed from: m */
    public Rect f44114m;

    /* renamed from: m */
    public static int m16516m(ListAdapter listAdapter, Context context, int i8) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        FrameLayout frameLayout = null;
        View view = null;
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < count; i11++) {
            int itemViewType = listAdapter.getItemViewType(i11);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            if (frameLayout == null) {
                frameLayout = new FrameLayout(context);
            }
            view = listAdapter.getView(i11, view, frameLayout);
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i8) {
                return i8;
            }
            if (measuredWidth > i9) {
                i9 = measuredWidth;
            }
        }
        return i9;
    }

    /* renamed from: u */
    public static boolean m16517u(MenuC10317m menuC10317m) {
        int size = menuC10317m.f44053f.size();
        for (int i8 = 0; i8 < size; i8++) {
            MenuItem item = menuC10317m.getItem(i8);
            if (item.isVisible() && item.getIcon() != null) {
                return true;
            }
        }
        return false;
    }

    @Override // p349o.InterfaceC10329y
    /* renamed from: d */
    public final boolean mo16492d(C10319o c10319o) {
        return false;
    }

    @Override // p349o.InterfaceC10329y
    /* renamed from: k */
    public final boolean mo16494k(C10319o c10319o) {
        return false;
    }

    /* renamed from: l */
    public abstract void mo16429l(MenuC10317m menuC10317m);

    /* renamed from: n */
    public abstract void mo16430n(View view);

    /* renamed from: o */
    public abstract void mo16431o(boolean z8);

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i8, long j8) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        (listAdapter instanceof HeaderViewListAdapter ? (C10314j) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter() : (C10314j) listAdapter).f44041m.m16505q((MenuItem) listAdapter.getItem(i8), this, !(this instanceof ViewOnKeyListenerC10311g) ? 0 : 4);
    }

    /* renamed from: p */
    public abstract void mo16432p(int i8);

    /* renamed from: q */
    public abstract void mo16433q(int i8);

    /* renamed from: r */
    public abstract void mo16434r(PopupWindow.OnDismissListener onDismissListener);

    /* renamed from: s */
    public abstract void mo16435s(boolean z8);

    /* renamed from: t */
    public abstract void mo16436t(int i8);

    @Override // p349o.InterfaceC10329y
    /* renamed from: h */
    public final void mo16493h(Context context, MenuC10317m menuC10317m) {
    }
}
