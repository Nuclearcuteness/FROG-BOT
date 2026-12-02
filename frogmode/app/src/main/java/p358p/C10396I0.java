package p358p;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import p349o.C10314j;
import p349o.C10319o;
import p349o.MenuC10317m;

/* renamed from: p.I0 */
/* loaded from: classes3.dex */
public final class C10396I0 extends C10476r0 {

    /* renamed from: A */
    public InterfaceC10390F0 f44329A;

    /* renamed from: B */
    public C10319o f44330B;

    /* renamed from: y */
    public final int f44331y;

    /* renamed from: z */
    public final int f44332z;

    public C10396I0(Context context, boolean z8) {
        super(context, z8);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.f44331y = 21;
            this.f44332z = 22;
        } else {
            this.f44331y = 22;
            this.f44332z = 21;
        }
    }

    @Override // p358p.C10476r0, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        C10314j c10314j;
        int i8;
        int pointToPosition;
        int i9;
        if (this.f44329A != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i8 = headerViewListAdapter.getHeadersCount();
                c10314j = (C10314j) headerViewListAdapter.getWrappedAdapter();
            } else {
                c10314j = (C10314j) adapter;
                i8 = 0;
            }
            C10319o item = (motionEvent.getAction() == 10 || (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i9 = pointToPosition - i8) < 0 || i9 >= c10314j.getCount()) ? null : c10314j.getItem(i9);
            C10319o c10319o = this.f44330B;
            if (c10319o != item) {
                MenuC10317m menuC10317m = c10314j.f44041m;
                if (c10319o != null) {
                    this.f44329A.mo8664n(menuC10317m, c10319o);
                }
                this.f44330B = item;
                if (item != null) {
                    this.f44329A.mo8658d(menuC10317m, item);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i8, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i8 == this.f44331y) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i8 != this.f44332z) {
            return super.onKeyDown(i8, keyEvent);
        }
        setSelection(-1);
        ListAdapter adapter = getAdapter();
        (adapter instanceof HeaderViewListAdapter ? (C10314j) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (C10314j) adapter).f44041m.m16499c(false);
        return true;
    }

    public void setHoverListener(InterfaceC10390F0 interfaceC10390F0) {
        this.f44329A = interfaceC10390F0;
    }

    @Override // p358p.C10476r0, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
