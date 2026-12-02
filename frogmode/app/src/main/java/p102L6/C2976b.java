package p102L6;

import p093K6.InterfaceC2717d;
import p111M6.AbstractC3101g;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5433A;
import p195W6.AbstractC5444k;

/* renamed from: L6.b */
/* loaded from: classes3.dex */
public final class C2976b extends AbstractC3101g {

    /* renamed from: n */
    public int f10728n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5044e f10729o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC2717d f10730p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2976b(InterfaceC2717d interfaceC2717d, InterfaceC2717d interfaceC2717d2, InterfaceC5044e interfaceC5044e) {
        super(interfaceC2717d);
        this.f10729o = interfaceC5044e;
        this.f10730p = interfaceC2717d2;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        int i8 = this.f10728n;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f10728n = 2;
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        this.f10728n = 1;
        AbstractC4759u.m7881Y(obj);
        InterfaceC5044e interfaceC5044e = this.f10729o;
        AbstractC5444k.m9026f(interfaceC5044e, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
        AbstractC5433A.m9010d(2, interfaceC5044e);
        return interfaceC5044e.mo3i(this.f10730p, this);
    }
}
