package p349o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* renamed from: o.j */
/* loaded from: classes3.dex */
public final class C10314j extends BaseAdapter {

    /* renamed from: m */
    public final MenuC10317m f44041m;

    /* renamed from: n */
    public int f44042n = -1;

    /* renamed from: o */
    public boolean f44043o;

    /* renamed from: p */
    public final boolean f44044p;

    /* renamed from: q */
    public final LayoutInflater f44045q;

    /* renamed from: r */
    public final int f44046r;

    public C10314j(MenuC10317m menuC10317m, LayoutInflater layoutInflater, boolean z8, int i8) {
        this.f44044p = z8;
        this.f44045q = layoutInflater;
        this.f44041m = menuC10317m;
        this.f44046r = i8;
        m16495a();
    }

    /* renamed from: a */
    public final void m16495a() {
        MenuC10317m menuC10317m = this.f44041m;
        C10319o c10319o = menuC10317m.f44069v;
        if (c10319o != null) {
            menuC10317m.m16502i();
            ArrayList arrayList = menuC10317m.f44057j;
            int size = arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                if (((C10319o) arrayList.get(i8)) == c10319o) {
                    this.f44042n = i8;
                    return;
                }
            }
        }
        this.f44042n = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C10319o getItem(int i8) {
        ArrayList m16503l;
        MenuC10317m menuC10317m = this.f44041m;
        if (this.f44044p) {
            menuC10317m.m16502i();
            m16503l = menuC10317m.f44057j;
        } else {
            m16503l = menuC10317m.m16503l();
        }
        int i9 = this.f44042n;
        if (i9 >= 0 && i8 >= i9) {
            i8++;
        }
        return (C10319o) m16503l.get(i8);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList m16503l;
        MenuC10317m menuC10317m = this.f44041m;
        if (this.f44044p) {
            menuC10317m.m16502i();
            m16503l = menuC10317m.f44057j;
        } else {
            m16503l = menuC10317m.m16503l();
        }
        return this.f44042n < 0 ? m16503l.size() : m16503l.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i8) {
        return i8;
    }

    @Override // android.widget.Adapter
    public final View getView(int i8, View view, ViewGroup viewGroup) {
        boolean z8 = false;
        if (view == null) {
            view = this.f44045q.inflate(this.f44046r, viewGroup, false);
        }
        int i9 = getItem(i8).f44079b;
        int i10 = i8 - 1;
        int i11 = i10 >= 0 ? getItem(i10).f44079b : i9;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f44041m.mo16478m() && i9 != i11) {
            z8 = true;
        }
        listMenuItemView.setGroupDividerEnabled(z8);
        InterfaceC10330z interfaceC10330z = (InterfaceC10330z) view;
        if (this.f44043o) {
            listMenuItemView.setForceShowIcon(true);
        }
        interfaceC10330z.mo10112a(getItem(i8));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        m16495a();
        super.notifyDataSetChanged();
    }
}
