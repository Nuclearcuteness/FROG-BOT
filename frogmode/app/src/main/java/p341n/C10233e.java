package p341n;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import p349o.MenuC10300B;

/* renamed from: n.e */
/* loaded from: classes3.dex */
public final class C10233e extends ActionMode {

    /* renamed from: a */
    public final Context f43634a;

    /* renamed from: b */
    public final AbstractC10229a f43635b;

    public C10233e(Context context, AbstractC10229a abstractC10229a) {
        this.f43634a = context;
        this.f43635b = abstractC10229a;
    }

    @Override // android.view.ActionMode
    public final void finish() {
        this.f43635b.mo14677a();
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return this.f43635b.mo14678b();
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return new MenuC10300B(this.f43634a, this.f43635b.mo14679c());
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return this.f43635b.mo14680d();
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return this.f43635b.mo14681e();
    }

    @Override // android.view.ActionMode
    public final Object getTag() {
        return this.f43635b.f43622m;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return this.f43635b.mo14682f();
    }

    @Override // android.view.ActionMode
    public final boolean getTitleOptionalHint() {
        return this.f43635b.f43623n;
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
        this.f43635b.mo14683g();
    }

    @Override // android.view.ActionMode
    public final boolean isTitleOptional() {
        return this.f43635b.mo14684h();
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
        this.f43635b.mo14685i(view);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
        this.f43635b.mo14687k(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTag(Object obj) {
        this.f43635b.f43622m = obj;
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
        this.f43635b.mo14689m(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTitleOptionalHint(boolean z8) {
        this.f43635b.mo14690n(z8);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int i8) {
        this.f43635b.mo14686j(i8);
    }

    @Override // android.view.ActionMode
    public final void setTitle(int i8) {
        this.f43635b.mo14688l(i8);
    }
}
