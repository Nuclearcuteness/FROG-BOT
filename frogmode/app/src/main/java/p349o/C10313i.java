package p349o;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
import p270f2.C7148r;
import p303j.C8863g;
import p303j.DialogInterfaceC8864h;

/* renamed from: o.i */
/* loaded from: classes3.dex */
public final class C10313i implements InterfaceC10329y, AdapterView.OnItemClickListener {

    /* renamed from: m */
    public Context f44035m;

    /* renamed from: n */
    public LayoutInflater f44036n;

    /* renamed from: o */
    public MenuC10317m f44037o;

    /* renamed from: p */
    public ExpandedMenuView f44038p;

    /* renamed from: q */
    public InterfaceC10328x f44039q;

    /* renamed from: r */
    public C10312h f44040r;

    public C10313i(Context context) {
        this.f44035m = context;
        this.f44036n = LayoutInflater.from(context);
    }

    @Override // p349o.InterfaceC10329y
    /* renamed from: b */
    public final void mo16424b() {
        C10312h c10312h = this.f44040r;
        if (c10312h != null) {
            c10312h.notifyDataSetChanged();
        }
    }

    @Override // p349o.InterfaceC10329y
    /* renamed from: d */
    public final boolean mo16492d(C10319o c10319o) {
        return false;
    }

    @Override // p349o.InterfaceC10329y
    /* renamed from: e */
    public final void mo16425e(MenuC10317m menuC10317m, boolean z8) {
        InterfaceC10328x interfaceC10328x = this.f44039q;
        if (interfaceC10328x != null) {
            interfaceC10328x.mo14704e(menuC10317m, z8);
        }
    }

    @Override // p349o.InterfaceC10329y
    /* renamed from: g */
    public final void mo16426g(InterfaceC10328x interfaceC10328x) {
        throw null;
    }

    @Override // p349o.InterfaceC10329y
    /* renamed from: h */
    public final void mo16493h(Context context, MenuC10317m menuC10317m) {
        if (this.f44035m != null) {
            this.f44035m = context;
            if (this.f44036n == null) {
                this.f44036n = LayoutInflater.from(context);
            }
        }
        this.f44037o = menuC10317m;
        C10312h c10312h = this.f44040r;
        if (c10312h != null) {
            c10312h.notifyDataSetChanged();
        }
    }

    @Override // p349o.InterfaceC10329y
    /* renamed from: i */
    public final boolean mo16427i() {
        return false;
    }

    @Override // p349o.InterfaceC10329y
    /* renamed from: j */
    public final boolean mo16428j(SubMenuC10304F subMenuC10304F) {
        if (!subMenuC10304F.hasVisibleItems()) {
            return false;
        }
        DialogInterfaceOnKeyListenerC10318n dialogInterfaceOnKeyListenerC10318n = new DialogInterfaceOnKeyListenerC10318n();
        dialogInterfaceOnKeyListenerC10318n.f44072m = subMenuC10304F;
        Context context = subMenuC10304F.f44048a;
        C8863g c8863g = new C8863g(context);
        C10313i c10313i = new C10313i(c8863g.getContext());
        dialogInterfaceOnKeyListenerC10318n.f44074o = c10313i;
        c10313i.f44039q = dialogInterfaceOnKeyListenerC10318n;
        subMenuC10304F.m16498b(c10313i, context);
        C10313i c10313i2 = dialogInterfaceOnKeyListenerC10318n.f44074o;
        if (c10313i2.f44040r == null) {
            c10313i2.f44040r = new C10312h(c10313i2);
        }
        C10312h c10312h = c10313i2.f44040r;
        C7148r c7148r = c8863g.f37067a;
        c7148r.f28762m = c10312h;
        c7148r.f28763n = dialogInterfaceOnKeyListenerC10318n;
        View view = subMenuC10304F.f44062o;
        if (view != null) {
            c7148r.f28756g = view;
        } else {
            c7148r.f28754e = subMenuC10304F.f44061n;
            c8863g.setTitle(subMenuC10304F.f44060m);
        }
        c7148r.f28761l = dialogInterfaceOnKeyListenerC10318n;
        DialogInterfaceC8864h create = c8863g.create();
        dialogInterfaceOnKeyListenerC10318n.f44073n = create;
        create.setOnDismissListener(dialogInterfaceOnKeyListenerC10318n);
        WindowManager.LayoutParams attributes = dialogInterfaceOnKeyListenerC10318n.f44073n.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        dialogInterfaceOnKeyListenerC10318n.f44073n.show();
        InterfaceC10328x interfaceC10328x = this.f44039q;
        if (interfaceC10328x == null) {
            return true;
        }
        interfaceC10328x.mo14705v(subMenuC10304F);
        return true;
    }

    @Override // p349o.InterfaceC10329y
    /* renamed from: k */
    public final boolean mo16494k(C10319o c10319o) {
        return false;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i8, long j8) {
        this.f44037o.m16505q(this.f44040r.getItem(i8), this, 0);
    }
}
