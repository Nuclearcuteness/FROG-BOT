package p303j;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
import p003A2.C0064d0;
import p288h2.C7541b;
import p341n.AbstractC10229a;
import p341n.C10236h;
import p349o.InterfaceC10315k;
import p349o.MenuC10317m;
import p358p.C10457j;

/* renamed from: j.C */
/* loaded from: classes3.dex */
public final class C8855C extends AbstractC10229a implements InterfaceC10315k {

    /* renamed from: o */
    public final Context f36998o;

    /* renamed from: p */
    public final MenuC10317m f36999p;

    /* renamed from: q */
    public C7541b f37000q;

    /* renamed from: r */
    public WeakReference f37001r;

    /* renamed from: s */
    public final /* synthetic */ C8856D f37002s;

    public C8855C(C8856D c8856d, Context context, C7541b c7541b) {
        this.f37002s = c8856d;
        this.f36998o = context;
        this.f37000q = c7541b;
        MenuC10317m menuC10317m = new MenuC10317m(context);
        menuC10317m.f44059l = 1;
        this.f36999p = menuC10317m;
        menuC10317m.f44052e = this;
    }

    @Override // p349o.InterfaceC10315k
    /* renamed from: E */
    public final void mo14676E(MenuC10317m menuC10317m) {
        if (this.f37000q == null) {
            return;
        }
        mo14683g();
        C10457j c10457j = this.f37002s.f37010f.f24174p;
        if (c10457j != null) {
            c10457j.m16757l();
        }
    }

    @Override // p341n.AbstractC10229a
    /* renamed from: a */
    public final void mo14677a() {
        C8856D c8856d = this.f37002s;
        if (c8856d.f37013i != this) {
            return;
        }
        if (c8856d.f37020p) {
            c8856d.f37014j = this;
            c8856d.f37015k = this.f37000q;
        } else {
            this.f37000q.m13062n(this);
        }
        this.f37000q = null;
        c8856d.m14692Z(false);
        ActionBarContextView actionBarContextView = c8856d.f37010f;
        if (actionBarContextView.f24181w == null) {
            actionBarContextView.m10125e();
        }
        c8856d.f37007c.setHideOnContentScrollEnabled(c8856d.f37024t);
        c8856d.f37013i = null;
    }

    @Override // p341n.AbstractC10229a
    /* renamed from: b */
    public final View mo14678b() {
        WeakReference weakReference = this.f37001r;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // p341n.AbstractC10229a
    /* renamed from: c */
    public final MenuC10317m mo14679c() {
        return this.f36999p;
    }

    @Override // p341n.AbstractC10229a
    /* renamed from: d */
    public final C10236h mo14680d() {
        return new C10236h(this.f36998o);
    }

    @Override // p341n.AbstractC10229a
    /* renamed from: e */
    public final CharSequence mo14681e() {
        return this.f37002s.f37010f.getSubtitle();
    }

    @Override // p341n.AbstractC10229a
    /* renamed from: f */
    public final CharSequence mo14682f() {
        return this.f37002s.f37010f.getTitle();
    }

    @Override // p341n.AbstractC10229a
    /* renamed from: g */
    public final void mo14683g() {
        if (this.f37002s.f37013i != this) {
            return;
        }
        MenuC10317m menuC10317m = this.f36999p;
        menuC10317m.m16511w();
        try {
            this.f37000q.m13063o(this, menuC10317m);
        } finally {
            menuC10317m.m16510v();
        }
    }

    @Override // p341n.AbstractC10229a
    /* renamed from: h */
    public final boolean mo14684h() {
        return this.f37002s.f37010f.f24169E;
    }

    @Override // p341n.AbstractC10229a
    /* renamed from: i */
    public final void mo14685i(View view) {
        this.f37002s.f37010f.setCustomView(view);
        this.f37001r = new WeakReference(view);
    }

    @Override // p341n.AbstractC10229a
    /* renamed from: j */
    public final void mo14686j(int i8) {
        mo14687k(this.f37002s.f37005a.getResources().getString(i8));
    }

    @Override // p341n.AbstractC10229a
    /* renamed from: k */
    public final void mo14687k(CharSequence charSequence) {
        this.f37002s.f37010f.setSubtitle(charSequence);
    }

    @Override // p341n.AbstractC10229a
    /* renamed from: l */
    public final void mo14688l(int i8) {
        mo14689m(this.f37002s.f37005a.getResources().getString(i8));
    }

    @Override // p341n.AbstractC10229a
    /* renamed from: m */
    public final void mo14689m(CharSequence charSequence) {
        this.f37002s.f37010f.setTitle(charSequence);
    }

    @Override // p341n.AbstractC10229a
    /* renamed from: n */
    public final void mo14690n(boolean z8) {
        this.f43623n = z8;
        this.f37002s.f37010f.setTitleOptional(z8);
    }

    @Override // p349o.InterfaceC10315k
    /* renamed from: r */
    public final boolean mo14691r(MenuC10317m menuC10317m, MenuItem menuItem) {
        C7541b c7541b = this.f37000q;
        if (c7541b != null) {
            return ((C0064d0) c7541b.f31039m).m197B(this, menuItem);
        }
        return false;
    }
}
