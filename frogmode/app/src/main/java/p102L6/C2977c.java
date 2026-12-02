package p102L6;

import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5433A;
import p195W6.AbstractC5444k;

/* renamed from: L6.c */
/* loaded from: classes3.dex */
public final class C2977c extends AbstractC3097c {

    /* renamed from: p */
    public int f10731p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5044e f10732q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC2717d f10733r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2977c(InterfaceC2717d interfaceC2717d, InterfaceC2723j interfaceC2723j, InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d2) {
        super(interfaceC2717d, interfaceC2723j);
        this.f10732q = interfaceC5044e;
        this.f10733r = interfaceC2717d2;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        int i8 = this.f10731p;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f10731p = 2;
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        this.f10731p = 1;
        AbstractC4759u.m7881Y(obj);
        InterfaceC5044e interfaceC5044e = this.f10732q;
        AbstractC5444k.m9026f(interfaceC5044e, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
        AbstractC5433A.m9010d(2, interfaceC5044e);
        return interfaceC5044e.mo3i(this.f10733r, this);
    }
}
