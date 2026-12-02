package p445z3;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.C6198V;
import androidx.lifecycle.EnumC6223p;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5445l;
import p195W6.AbstractC5458y;
import p195W6.C5438e;
import p247c4.C6491A;

/* renamed from: z3.l */
/* loaded from: classes.dex */
public final class C12390l extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f52287n;

    /* renamed from: o */
    public final /* synthetic */ C12391m f52288o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C12390l(C12391m c12391m, int i8) {
        super(0);
        this.f52287n = i8;
        this.f52288o = c12391m;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f52287n) {
            case 0:
                C12391m c12391m = this.f52288o;
                Context context = c12391m.f52289m;
                Context applicationContext = context != null ? context.getApplicationContext() : null;
                return new C6198V(applicationContext instanceof Application ? (Application) applicationContext : null, c12391m, c12391m.m19630c());
            default:
                C12391m c12391m2 = this.f52288o;
                if (!c12391m2.f52298v) {
                    throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
                }
                if (c12391m2.f52296t.f24891d == EnumC6223p.f24876m) {
                    throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle after the NavBackStackEntry is destroyed.");
                }
                C6491A c6491a = new C6491A(c12391m2.mo3696g(), new C12388j(c12391m2), c12391m2.mo3694e());
                C5438e m9035a = AbstractC5458y.m9035a(C12389k.class);
                String m9016b = m9035a.m9016b();
                if (m9016b != null) {
                    return ((C12389k) c6491a.m11272D(m9035a, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(m9016b))).m19629e();
                }
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
    }
}
