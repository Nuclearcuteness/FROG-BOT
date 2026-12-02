package p028D1;

import android.os.Build;
import java.util.ArrayList;
import p213Y6.AbstractC5779a;
import p247c4.C6491A;
import p247c4.C6502k;
import p442z0.AbstractC12295c;

/* renamed from: D1.f */
/* loaded from: classes.dex */
public final class C0534f extends AbstractC5779a {

    /* renamed from: g */
    public final /* synthetic */ C0535g f1887g;

    public C0534f(C0535g c0535g) {
        this.f1887g = c0535g;
    }

    @Override // p213Y6.AbstractC5779a
    /* renamed from: G */
    public final void mo1330G(Throwable th) {
        this.f1887g.f1888a.m1339e(th);
    }

    @Override // p213Y6.AbstractC5779a
    /* renamed from: H */
    public final void mo1331H(C6502k c6502k) {
        C0535g c0535g = this.f1887g;
        c0535g.f1890c = c6502k;
        C6502k c6502k2 = c0535g.f1890c;
        C0539k c0539k = c0535g.f1888a;
        c0535g.f1889b = new C6491A(c6502k2, c0539k.f1901g, c0539k.f1903i, Build.VERSION.SDK_INT >= 34 ? AbstractC0545q.m1356a() : AbstractC12295c.m19543t());
        C0539k c0539k2 = c0535g.f1888a;
        c0539k2.getClass();
        ArrayList arrayList = new ArrayList();
        c0539k2.f1895a.writeLock().lock();
        try {
            c0539k2.f1897c = 1;
            arrayList.addAll(c0539k2.f1896b);
            c0539k2.f1896b.clear();
            c0539k2.f1895a.writeLock().unlock();
            c0539k2.f1898d.post(new RunnableC0537i(arrayList, c0539k2.f1897c, null));
        } catch (Throwable th) {
            c0539k2.f1895a.writeLock().unlock();
            throw th;
        }
    }
}
