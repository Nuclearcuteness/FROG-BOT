package p043F;

import com.google.android.gms.internal.cast.AbstractC6581D;
import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: F.i */
/* loaded from: classes3.dex */
public final class C0970i extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f3518q;

    /* renamed from: r */
    public final /* synthetic */ C0283N f3519r;

    /* renamed from: s */
    public final /* synthetic */ C0966e f3520s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0970i(C0283N c0283n, C0966e c0966e, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f3519r = c0283n;
        this.f3520s = c0966e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0970i) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C0970i(this.f3519r, this.f3520s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f3518q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0969h c0969h = new C0969h(this.f3520s, null);
            this.f3518q = 1;
            if (AbstractC6581D.m11788m(this.f3519r, c0969h, this) == enumC2975a) {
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
