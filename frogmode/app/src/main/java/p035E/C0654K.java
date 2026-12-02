package p035E;

import p041E6.C0900B;
import p070I0.C1661z0;
import p188W.InterfaceC5087H;
import p260e.C6913a;
import p260e.C6918f;
import p260e.C6925m;
import p276g.C7337h;

/* renamed from: E.K */
/* loaded from: classes.dex */
public final class C0654K implements InterfaceC5087H {

    /* renamed from: a */
    public final /* synthetic */ int f2323a;

    /* renamed from: b */
    public final /* synthetic */ Object f2324b;

    public /* synthetic */ C0654K(int i8, Object obj) {
        this.f2323a = i8;
        this.f2324b = obj;
    }

    @Override // p188W.InterfaceC5087H
    /* renamed from: a */
    public final void mo353a() {
        C0900B c0900b;
        switch (this.f2323a) {
            case 0:
                ((C0655L) this.f2324b).f2328d = null;
                return;
            case 1:
                ((C0676d0) this.f2324b).f2388c = null;
                return;
            case 2:
                C0667Y c0667y = (C0667Y) this.f2324b;
                int m8389f = c0667y.f2361d.m8389f();
                for (int i8 = 0; i8 < m8389f; i8++) {
                    c0667y.m1538b();
                }
                return;
            case 3:
                ((C1661z0) this.f2324b).f5829a.mo15a();
                return;
            case 4:
                C7337h c7337h = ((C6913a) this.f2324b).f27727a;
                if (c7337h != null) {
                    c7337h.m12667t0();
                    c0900b = C0900B.f3255a;
                } else {
                    c0900b = null;
                }
                if (c0900b == null) {
                    throw new IllegalStateException("Launcher has not been initialized");
                }
                return;
            case 5:
                ((C6918f) this.f2324b).m12106e();
                return;
            default:
                ((C6925m) this.f2324b).m12106e();
                return;
        }
    }
}
