package p291h5;

import com.google.android.gms.internal.cast.AbstractC6581D;
import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: h5.o */
/* loaded from: classes3.dex */
public final class C7610o extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f31399q;

    /* renamed from: r */
    public /* synthetic */ Object f31400r;

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7610o) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7610o c7610o = new C7610o(2, interfaceC2717d);
        c7610o.f31400r = obj;
        return c7610o;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f31399q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0283N c0283n = (C0283N) this.f31400r;
            C7609n c7609n = new C7609n(2, null);
            this.f31399q = 1;
            if (AbstractC6581D.m11788m(c0283n, c7609n, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return C0900B.f3255a;
    }
}
