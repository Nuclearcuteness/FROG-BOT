package p218Z3;

import p093K6.C2724k;
import p166T3.C4503d;
import p195W6.AbstractC5444k;
import p227a4.AbstractC5914g;
import p247c4.C6510s;
import p313j7.EnumC8943a;
import p322k7.C9507c;

/* renamed from: Z3.c */
/* loaded from: classes.dex */
public abstract class AbstractC5792c implements InterfaceC5794e {

    /* renamed from: a */
    public final AbstractC5914g f22909a;

    public AbstractC5792c(AbstractC5914g abstractC5914g) {
        AbstractC5444k.m9028h(abstractC5914g, "tracker");
        this.f22909a = abstractC5914g;
    }

    @Override // p218Z3.InterfaceC5794e
    /* renamed from: b */
    public final boolean mo9550b(C6510s c6510s) {
        return mo9549a(c6510s) && mo9614e(this.f22909a.mo9783c());
    }

    @Override // p218Z3.InterfaceC5794e
    /* renamed from: c */
    public final C9507c mo9551c(C4503d c4503d) {
        AbstractC5444k.m9028h(c4503d, "constraints");
        return new C9507c(new C5791b(this, null), C2724k.f9706m, -2, EnumC8943a.f37468m);
    }

    /* renamed from: d */
    public abstract int mo9613d();

    /* renamed from: e */
    public abstract boolean mo9614e(Object obj);
}
