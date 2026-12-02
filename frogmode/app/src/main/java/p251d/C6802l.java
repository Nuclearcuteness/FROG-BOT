package p251d;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.C6198V;
import p017C.C0399L;
import p109M4.RunnableC3045h0;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;

/* renamed from: d.l */
/* loaded from: classes.dex */
public final class C6802l extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f27261n;

    /* renamed from: o */
    public final /* synthetic */ AbstractActivityC6803m f27262o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6802l(AbstractActivityC6803m abstractActivityC6803m, int i8) {
        super(0);
        this.f27261n = i8;
        this.f27262o = abstractActivityC6803m;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f27261n) {
            case 0:
                AbstractActivityC6803m abstractActivityC6803m = this.f27262o;
                return new C6198V(abstractActivityC6803m.getApplication(), abstractActivityC6803m, abstractActivityC6803m.getIntent() != null ? abstractActivityC6803m.getIntent().getExtras() : null);
            case 1:
                AbstractActivityC6803m abstractActivityC6803m2 = this.f27262o;
                return new C6812v(abstractActivityC6803m2.f27273r, new C0399L(18, abstractActivityC6803m2));
            default:
                AbstractActivityC6803m abstractActivityC6803m3 = this.f27262o;
                C6786J c6786j = new C6786J(new RunnableC6794d(abstractActivityC6803m3, 1));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (AbstractC5444k.m9023c(Looper.myLooper(), Looper.getMainLooper())) {
                        abstractActivityC6803m3.f37197m.mo5282a(new C6796f(c6786j, abstractActivityC6803m3));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new RunnableC3045h0(abstractActivityC6803m3, 3, c6786j));
                    }
                }
                return c6786j;
        }
    }
}
