package p349o;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.frogmode.skeleton.R;
import java.util.ArrayList;

/* renamed from: o.h */
/* loaded from: classes3.dex */
public final class C10312h extends BaseAdapter {

    /* renamed from: m */
    public int f44033m = -1;

    /* renamed from: n */
    public final /* synthetic */ C10313i f44034n;

    public C10312h(C10313i c10313i) {
        this.f44034n = c10313i;
        m16490a();
    }

    /* renamed from: a */
    public final void m16490a() {
        MenuC10317m menuC10317m = this.f44034n.f44037o;
        C10319o c10319o = menuC10317m.f44069v;
        if (c10319o != null) {
            menuC10317m.m16502i();
            ArrayList arrayList = menuC10317m.f44057j;
            int size = arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                if (((C10319o) arrayList.get(i8)) == c10319o) {
                    this.f44033m = i8;
                    return;
                }
            }
        }
        this.f44033m = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C10319o getItem(int i8) {
        C10313i c10313i = this.f44034n;
        MenuC10317m menuC10317m = c10313i.f44037o;
        menuC10317m.m16502i();
        ArrayList arrayList = menuC10317m.f44057j;
        c10313i.getClass();
        int i9 = this.f44033m;
        if (i9 >= 0 && i8 >= i9) {
            i8++;
        }
        return (C10319o) arrayList.get(i8);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        C10313i c10313i = this.f44034n;
        MenuC10317m menuC10317m = c10313i.f44037o;
        menuC10317m.m16502i();
        int size = menuC10317m.f44057j.size();
        c10313i.getClass();
        return this.f44033m < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i8) {
        return i8;
    }

    @Override // android.widget.Adapter
    public final View getView(int i8, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f44034n.f44036n.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((InterfaceC10330z) view).mo10112a(getItem(i8));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        m16490a();
        super.notifyDataSetChanged();
    }
}
