package p424x;

import com.google.android.gms.internal.cast.AbstractC6581D;
import p008B.C0208P;
import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: x.c */
/* loaded from: classes3.dex */
public final class C11872c extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f50193q;

    /* renamed from: r */
    public /* synthetic */ Object f50194r;

    /* renamed from: s */
    public final /* synthetic */ C11881l f50195s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11872c(C11881l c11881l, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50195s = c11881l;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11872c) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C11872c c11872c = new C11872c(this.f50195s, interfaceC2717d);
        c11872c.f50194r = obj;
        return c11872c;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f50193q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        C0283N c0283n = (C0283N) this.f50194r;
        C0208P c0208p = new C0208P(28, this.f50195s);
        this.f50193q = 1;
        Object m11788m = AbstractC6581D.m11788m(c0283n, new C11873d(c0208p, null), this);
        if (m11788m != enumC2975a) {
            m11788m = c0900b;
        }
        return m11788m == enumC2975a ? enumC2975a : c0900b;
    }
}
