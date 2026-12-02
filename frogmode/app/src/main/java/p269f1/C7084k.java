package p269f1;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import p062H0.InterfaceC1395m0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.C5151o;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p268f0.InterfaceC7069k;

/* renamed from: f1.k */
/* loaded from: classes3.dex */
public final class C7084k extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ Context f28487n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5042c f28488o;

    /* renamed from: p */
    public final /* synthetic */ C5151o f28489p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC7069k f28490q;

    /* renamed from: r */
    public final /* synthetic */ int f28491r;

    /* renamed from: s */
    public final /* synthetic */ View f28492s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7084k(Context context, InterfaceC5042c interfaceC5042c, C5151o c5151o, InterfaceC7069k interfaceC7069k, int i8, View view) {
        super(0);
        this.f28487n = context;
        this.f28488o = interfaceC5042c;
        this.f28489p = c5151o;
        this.f28490q = interfaceC7069k;
        this.f28491r = i8;
        this.f28492s = view;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        KeyEvent.Callback callback = this.f28492s;
        AbstractC5444k.m9026f(callback, "null cannot be cast to non-null type androidx.compose.ui.node.Owner");
        InterfaceC1395m0 interfaceC1395m0 = (InterfaceC1395m0) callback;
        return new C7088o(this.f28487n, this.f28488o, this.f28489p, this.f28490q, this.f28491r, interfaceC1395m0).getLayoutNode();
    }
}
