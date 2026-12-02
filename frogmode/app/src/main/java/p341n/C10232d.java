package p341n;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
import p003A2.C0064d0;
import p288h2.C7541b;
import p349o.InterfaceC10315k;
import p349o.MenuC10317m;
import p358p.C10457j;

/* renamed from: n.d */
/* loaded from: classes3.dex */
public final class C10232d extends AbstractC10229a implements InterfaceC10315k {

    /* renamed from: o */
    public Context f43628o;

    /* renamed from: p */
    public ActionBarContextView f43629p;

    /* renamed from: q */
    public C7541b f43630q;

    /* renamed from: r */
    public WeakReference f43631r;

    /* renamed from: s */
    public boolean f43632s;

    /* renamed from: t */
    public MenuC10317m f43633t;

    @Override // p349o.InterfaceC10315k
    /* renamed from: E */
    public final void mo14676E(MenuC10317m menuC10317m) {
        mo14683g();
        C10457j c10457j = this.f43629p.f24174p;
        if (c10457j != null) {
            c10457j.m16757l();
        }
    }

    @Override // p341n.AbstractC10229a
    /* renamed from: a */
    public final void mo14677a() {
        if (this.f43632s) {
            return;
        }
        this.f43632s = true;
        this.f43630q.m13062n(this);
    }

    @Override // p341n.AbstractC10229a
    /* renamed from: b */
    public final View mo14678b() {
        WeakReference weakReference = this.f43631r;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // p341n.AbstractC10229a
    /* renamed from: c */
    public final MenuC10317m mo14679c() {
        return this.f43633t;
    }

    @Override // p341n.AbstractC10229a
    /* renamed from: d */
    public final C10236h mo14680d() {
        return new C10236h(this.f43629p.getContext());
    }

    @Override // p341n.AbstractC10229a
    /* renamed from: e */
    public final CharSequence mo14681e() {
        return this.f43629p.getSubtitle();
    }

    @Override // p341n.AbstractC10229a
    /* renamed from: f */
    public final CharSequence mo14682f() {
        return this.f43629p.getTitle();
    }

    @Override // p341n.AbstractC10229a
    /* renamed from: g */
    public final void mo14683g() {
        this.f43630q.m13063o(this, this.f43633t);
    }

    @Override // p341n.AbstractC10229a
    /* renamed from: h */
    public final boolean mo14684h() {
        return this.f43629p.f24169E;
    }

    @Override // p341n.AbstractC10229a
    /* renamed from: i */
    public final void mo14685i(View view) {
        this.f43629p.setCustomView(view);
        this.f43631r = view != null ? new WeakReference(view) : null;
    }

    @Override // p341n.AbstractC10229a
    /* renamed from: j */
    public final void mo14686j(int i8) {
        mo14687k(this.f43628o.getString(i8));
    }

    @Override // p341n.AbstractC10229a
    /* renamed from: k */
    public final void mo14687k(CharSequence charSequence) {
        this.f43629p.setSubtitle(charSequence);
    }

    @Override // p341n.AbstractC10229a
    /* renamed from: l */
    public final void mo14688l(int i8) {
        mo14689m(this.f43628o.getString(i8));
    }

    @Override // p341n.AbstractC10229a
    /* renamed from: m */
    public final void mo14689m(CharSequence charSequence) {
        this.f43629p.setTitle(charSequence);
    }

    @Override // p341n.AbstractC10229a
    /* renamed from: n */
    public final void mo14690n(boolean z8) {
        this.f43623n = z8;
        this.f43629p.setTitleOptional(z8);
    }

    @Override // p349o.InterfaceC10315k
    /* renamed from: r */
    public final boolean mo14691r(MenuC10317m menuC10317m, MenuItem menuItem) {
        return ((C0064d0) this.f43630q.f31039m).m197B(this, menuItem);
    }
}
