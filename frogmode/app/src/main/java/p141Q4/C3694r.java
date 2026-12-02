package p141Q4;

import android.text.Editable;
import android.text.TextWatcher;
import p050F6.C1144m;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;

/* renamed from: Q4.r */
/* loaded from: classes3.dex */
public final class C3694r implements TextWatcher {

    /* renamed from: m */
    public final C3698v f13409m;

    /* renamed from: n */
    public InterfaceC5042c f13410n;

    /* renamed from: o */
    public final C1144m f13411o;

    public C3694r(C3698v c3698v, InterfaceC5042c interfaceC5042c) {
        AbstractC5444k.m9028h(interfaceC5042c, "onValueChange");
        this.f13409m = c3698v;
        this.f13410n = interfaceC5042c;
        this.f13411o = new C1144m();
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String obj = editable != null ? editable.toString() : null;
        if (obj == null) {
            obj = "";
        }
        C1144m c1144m = this.f13411o;
        c1144m.addLast(obj);
        while (c1144m.f3951o > 32) {
            c1144m.removeFirst();
        }
        this.f13410n.mo350c(obj);
        this.f13409m.postInvalidate();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i8, int i9, int i10) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i8, int i9, int i10) {
    }
}
