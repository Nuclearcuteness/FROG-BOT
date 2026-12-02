package p184V4;

import java.util.ArrayList;
import p017C.C0396I;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p291h5.EnumC7597b;

/* renamed from: V4.f0 */
/* loaded from: classes3.dex */
public final class C4975f0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f20036q;

    /* renamed from: r */
    public /* synthetic */ Object f20037r;

    /* renamed from: s */
    public final /* synthetic */ ArrayList f20038s;

    /* renamed from: t */
    public final /* synthetic */ C0396I f20039t;

    /* renamed from: u */
    public final /* synthetic */ int f20040u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4975f0(ArrayList arrayList, C0396I c0396i, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f20038s = arrayList;
        this.f20039t = c0396i;
        this.f20040u = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4975f0) mo4m((InterfaceC2717d) obj2, (EnumC7597b) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4975f0 c4975f0 = new C4975f0(this.f20038s, this.f20039t, this.f20040u, interfaceC2717d);
        c4975f0.f20037r = obj;
        return c4975f0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f20036q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        int ordinal = ((EnumC7597b) this.f20037r).ordinal();
        ArrayList arrayList = this.f20038s;
        EnumC5007q enumC5007q = ordinal != 0 ? ordinal != 1 ? ordinal != 2 ? null : (EnumC5007q) AbstractC1147p.m2301M0(arrayList) : EnumC5007q.f20258s : EnumC5007q.f20257r;
        if (enumC5007q != null) {
            Integer num = new Integer(arrayList.indexOf(enumC5007q));
            Integer num2 = num.intValue() >= 0 ? num : null;
            if (num2 != null) {
                int intValue = num2.intValue() + 1;
                int i9 = -this.f20040u;
                this.f20036q = 1;
                if (this.f20039t.m964f(intValue, i9, this) == enumC2975a) {
                    return enumC2975a;
                }
            }
        }
        return c0900b;
    }
}
