package p210Y3;

import android.net.ConnectivityManager;
import p093K6.C2724k;
import p166T3.C4503d;
import p195W6.AbstractC5444k;
import p218Z3.InterfaceC5794e;
import p247c4.C6510s;
import p313j7.EnumC8943a;
import p322k7.C9507c;

/* renamed from: Y3.g */
/* loaded from: classes.dex */
public final class C5750g implements InterfaceC5794e {

    /* renamed from: a */
    public final ConnectivityManager f22766a;

    public C5750g(ConnectivityManager connectivityManager) {
        this.f22766a = connectivityManager;
    }

    @Override // p218Z3.InterfaceC5794e
    /* renamed from: a */
    public final boolean mo9549a(C6510s c6510s) {
        AbstractC5444k.m9028h(c6510s, "workSpec");
        return c6510s.f26283j.f17437b.f27382a != null;
    }

    @Override // p218Z3.InterfaceC5794e
    /* renamed from: b */
    public final boolean mo9550b(C6510s c6510s) {
        if (mo9549a(c6510s)) {
            throw new IllegalStateException("isCurrentlyConstrained() must never be called onNetworkRequestConstraintController. isCurrentlyConstrained() is called only on older platforms where NetworkRequest isn't supported");
        }
        return false;
    }

    @Override // p218Z3.InterfaceC5794e
    /* renamed from: c */
    public final C9507c mo9551c(C4503d c4503d) {
        AbstractC5444k.m9028h(c4503d, "constraints");
        return new C9507c(new C5749f(c4503d, this, null), C2724k.f9706m, -2, EnumC8943a.f37468m);
    }
}
