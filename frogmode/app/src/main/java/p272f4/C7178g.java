package p272f4;

import androidx.work.impl.workers.ConstraintTrackingWorker;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p166T3.AbstractC4520u;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5144k0;
import p247c4.C6510s;
import p293h7.InterfaceC7631D;

/* renamed from: f4.g */
/* loaded from: classes3.dex */
public final class C7178g extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f28883q;

    /* renamed from: r */
    public final /* synthetic */ ConstraintTrackingWorker f28884r;

    /* renamed from: s */
    public final /* synthetic */ AbstractC4520u f28885s;

    /* renamed from: t */
    public final /* synthetic */ C5144k0 f28886t;

    /* renamed from: u */
    public final /* synthetic */ C6510s f28887u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7178g(ConstraintTrackingWorker constraintTrackingWorker, AbstractC4520u abstractC4520u, C5144k0 c5144k0, C6510s c6510s, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f28884r = constraintTrackingWorker;
        this.f28885s = abstractC4520u;
        this.f28886t = c5144k0;
        this.f28887u = c6510s;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7178g) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7178g(this.f28884r, this.f28885s, this.f28886t, this.f28887u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f28883q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        this.f28883q = 1;
        Object m10837g = ConstraintTrackingWorker.m10837g(this.f28884r, this.f28885s, this.f28886t, this.f28887u, this);
        return m10837g == enumC2975a ? enumC2975a : m10837g;
    }
}
