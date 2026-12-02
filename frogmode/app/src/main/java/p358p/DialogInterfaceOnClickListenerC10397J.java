package p358p;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;
import p270f2.C7148r;
import p303j.C8863g;
import p303j.DialogInterfaceC8864h;

/* renamed from: p.J */
/* loaded from: classes3.dex */
public final class DialogInterfaceOnClickListenerC10397J implements InterfaceC10409P, DialogInterface.OnClickListener {

    /* renamed from: m */
    public DialogInterfaceC8864h f44333m;

    /* renamed from: n */
    public C10399K f44334n;

    /* renamed from: o */
    public CharSequence f44335o;

    /* renamed from: p */
    public final /* synthetic */ C10411Q f44336p;

    public DialogInterfaceOnClickListenerC10397J(C10411Q c10411q) {
        this.f44336p = c10411q;
    }

    @Override // p358p.InterfaceC10409P
    /* renamed from: a */
    public final boolean mo16664a() {
        DialogInterfaceC8864h dialogInterfaceC8864h = this.f44333m;
        if (dialogInterfaceC8864h != null) {
            return dialogInterfaceC8864h.isShowing();
        }
        return false;
    }

    @Override // p358p.InterfaceC10409P
    /* renamed from: b */
    public final int mo16665b() {
        return 0;
    }

    @Override // p358p.InterfaceC10409P
    public final void dismiss() {
        DialogInterfaceC8864h dialogInterfaceC8864h = this.f44333m;
        if (dialogInterfaceC8864h != null) {
            dialogInterfaceC8864h.dismiss();
            this.f44333m = null;
        }
    }

    @Override // p358p.InterfaceC10409P
    /* renamed from: e */
    public final Drawable mo16666e() {
        return null;
    }

    @Override // p358p.InterfaceC10409P
    /* renamed from: g */
    public final void mo16667g(CharSequence charSequence) {
        this.f44335o = charSequence;
    }

    @Override // p358p.InterfaceC10409P
    /* renamed from: h */
    public final void mo16668h(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // p358p.InterfaceC10409P
    /* renamed from: i */
    public final void mo16669i(int i8) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // p358p.InterfaceC10409P
    /* renamed from: j */
    public final void mo16670j(int i8) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // p358p.InterfaceC10409P
    /* renamed from: k */
    public final void mo16671k(int i8) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // p358p.InterfaceC10409P
    /* renamed from: l */
    public final void mo16672l(int i8, int i9) {
        if (this.f44334n == null) {
            return;
        }
        C10411Q c10411q = this.f44336p;
        C8863g c8863g = new C8863g(c10411q.getPopupContext());
        CharSequence charSequence = this.f44335o;
        if (charSequence != null) {
            c8863g.setTitle(charSequence);
        }
        C10399K c10399k = this.f44334n;
        int selectedItemPosition = c10411q.getSelectedItemPosition();
        C7148r c7148r = c8863g.f37067a;
        c7148r.f28762m = c10399k;
        c7148r.f28763n = this;
        c7148r.f28751b = selectedItemPosition;
        c7148r.f28750a = true;
        DialogInterfaceC8864h create = c8863g.create();
        this.f44333m = create;
        AlertController$RecycleListView alertController$RecycleListView = create.f37069r.f37045e;
        alertController$RecycleListView.setTextDirection(i8);
        alertController$RecycleListView.setTextAlignment(i9);
        this.f44333m.show();
    }

    @Override // p358p.InterfaceC10409P
    /* renamed from: m */
    public final int mo16673m() {
        return 0;
    }

    @Override // p358p.InterfaceC10409P
    /* renamed from: o */
    public final CharSequence mo16674o() {
        return this.f44335o;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i8) {
        C10411Q c10411q = this.f44336p;
        c10411q.setSelection(i8);
        if (c10411q.getOnItemClickListener() != null) {
            c10411q.performItemClick(null, i8, this.f44334n.getItemId(i8));
        }
        dismiss();
    }

    @Override // p358p.InterfaceC10409P
    /* renamed from: p */
    public final void mo16655p(ListAdapter listAdapter) {
        this.f44334n = (C10399K) listAdapter;
    }
}
