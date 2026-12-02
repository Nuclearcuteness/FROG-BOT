package p239b5;

import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p342n0.C10257p;

/* renamed from: b5.c0 */
/* loaded from: classes3.dex */
public final class C6380c0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f25781q;

    /* renamed from: r */
    public final /* synthetic */ C10257p f25782r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f25783s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6380c0(InterfaceC2717d interfaceC2717d, InterfaceC5122Z interfaceC5122Z, C10257p c10257p) {
        super(2, interfaceC2717d);
        this.f25782r = c10257p;
        this.f25783s = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6380c0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C6380c0(interfaceC2717d, this.f25783s, this.f25782r);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f25781q;
        InterfaceC5122Z interfaceC5122Z = this.f25783s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            List list = AbstractC6426z0.f25929a;
            if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                this.f25781q = 1;
                if (AbstractC6426z0.m10999y(this.f25782r, this) == enumC2975a) {
                    return enumC2975a;
                }
            }
            return C0900B.f3255a;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        List list2 = AbstractC6426z0.f25929a;
        interfaceC5122Z.setValue(Boolean.FALSE);
        return C0900B.f3255a;
    }
}
