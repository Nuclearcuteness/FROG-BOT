package p270f2;

import java.util.concurrent.CountDownLatch;
import p091K4.C2385c7;

/* renamed from: f2.u */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7151u implements InterfaceC7145p0 {

    /* renamed from: a */
    public final /* synthetic */ int f28770a;

    /* renamed from: b */
    public final /* synthetic */ Object f28771b;

    public /* synthetic */ C7151u(int i8, Object obj) {
        this.f28770a = i8;
        this.f28771b = obj;
    }

    @Override // p270f2.InterfaceC7145p0
    public final void run() {
        switch (this.f28770a) {
            case 0:
                ((CountDownLatch) this.f28771b).countDown();
                break;
            case 1:
                ((C7094F) this.f28771b).flush();
                break;
            case 2:
                C2385c7 c2385c7 = ((C7131i0) this.f28771b).f28692p;
                c2385c7.getClass();
                c2385c7.m4588h();
                AbstractC7128h.m12463c();
                break;
            case 3:
                ((C2385c7) this.f28771b).mo810R();
                break;
            default:
                ((AbstractC7133j0) this.f28771b).mo12414b();
                break;
        }
    }
}
