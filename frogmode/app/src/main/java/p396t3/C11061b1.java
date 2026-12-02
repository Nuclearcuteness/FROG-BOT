package p396t3;

import p270f2.C7107T;
import p279g2.C7472y;

/* renamed from: t3.b1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C11061b1 implements InterfaceC11079h1 {

    /* renamed from: m */
    public final /* synthetic */ int f47048m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC11079h1 f47049n;

    public /* synthetic */ C11061b1(InterfaceC11079h1 interfaceC11079h1, int i8) {
        this.f47048m = i8;
        this.f47049n = interfaceC11079h1;
    }

    @Override // p396t3.InterfaceC11079h1
    /* renamed from: f */
    public final Object mo319f(C11008B0 c11008b0, C11114t0 c11114t0, int i8) {
        switch (this.f47048m) {
            case 0:
                if (c11008b0 != null) {
                    throw new ClassCastException();
                }
                BinderC11082i1.m18224P1(null, c11114t0, i8, this.f47049n, new C7107T(c11114t0, i8, 5));
                throw null;
            default:
                return BinderC11082i1.m18224P1(c11008b0, c11114t0, i8, this.f47049n, new C7472y(c11008b0, c11114t0, i8, 5));
        }
    }
}
