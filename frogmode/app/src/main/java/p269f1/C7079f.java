package p269f1;

import p041E6.C0900B;
import p062H0.C1399o0;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5445l;

/* renamed from: f1.f */
/* loaded from: classes3.dex */
public final class C7079f extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f28454n;

    /* renamed from: o */
    public final /* synthetic */ AbstractC7080g f28455o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7079f(AbstractC7080g abstractC7080g, int i8) {
        super(0);
        this.f28454n = i8;
        this.f28455o = abstractC7080g;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C1399o0 snapshotObserver;
        switch (this.f28454n) {
            case 0:
                this.f28455o.getLayoutNode().m2885y();
                break;
            default:
                AbstractC7080g abstractC7080g = this.f28455o;
                if (abstractC7080g.f28468q && abstractC7080g.isAttachedToWindow() && abstractC7080g.getView().getParent() == abstractC7080g) {
                    snapshotObserver = abstractC7080g.getSnapshotObserver();
                    snapshotObserver.m3095a(abstractC7080g, C7074a.f28435o, abstractC7080g.getUpdate());
                }
                break;
        }
        return C0900B.f3255a;
    }
}
