package p278g1;

import p041E6.C0900B;
import p078J.C1883t;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;

/* renamed from: g1.a */
/* loaded from: classes3.dex */
public final class C7374a extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f30239n;

    /* renamed from: o */
    public final /* synthetic */ DialogC7390q f30240o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7374a(DialogC7390q dialogC7390q, int i8) {
        super(1);
        this.f30239n = i8;
        this.f30240o = dialogC7390q;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f30239n) {
            case 0:
                DialogC7390q dialogC7390q = this.f30240o;
                dialogC7390q.show();
                return new C1883t(4, dialogC7390q);
            default:
                DialogC7390q dialogC7390q2 = this.f30240o;
                if (dialogC7390q2.f30281q.f30275a) {
                    dialogC7390q2.f30280p.mo15a();
                }
                return C0900B.f3255a;
        }
    }
}
