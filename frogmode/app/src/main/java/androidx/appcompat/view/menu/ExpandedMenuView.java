package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import p335m2.C10127h;
import p349o.C10319o;
import p349o.InterfaceC10299A;
import p349o.InterfaceC10316l;
import p349o.MenuC10317m;

/* loaded from: classes3.dex */
public final class ExpandedMenuView extends ListView implements InterfaceC10316l, InterfaceC10299A, AdapterView.OnItemClickListener {

    /* renamed from: n */
    public static final int[] f24137n = {R.attr.background, R.attr.divider};

    /* renamed from: m */
    public MenuC10317m f24138m;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        C10127h m16219C = C10127h.m16219C(context, attributeSet, f24137n, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) m16219C.f43375o;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(m16219C.m16244w(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(m16219C.m16244w(1));
        }
        m16219C.m16223D();
    }

    @Override // p349o.InterfaceC10299A
    /* renamed from: a */
    public final void mo10117a(MenuC10317m menuC10317m) {
        this.f24138m = menuC10317m;
    }

    @Override // p349o.InterfaceC10316l
    /* renamed from: b */
    public final boolean mo10118b(C10319o c10319o) {
        return this.f24138m.m16505q(c10319o, null, 0);
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i8, long j8) {
        mo10118b((C10319o) getAdapter().getItem(i8));
    }
}
