package p184V4;

import com.anilili.data.model.Media;
import java.util.ArrayList;
import p017C.C0396I;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p247c4.C6505n;
import p291h5.EnumC7597b;

/* renamed from: V4.w1 */
/* loaded from: classes3.dex */
public final class C5027w1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f20407q;

    /* renamed from: r */
    public /* synthetic */ Object f20408r;

    /* renamed from: s */
    public final /* synthetic */ C0396I f20409s;

    /* renamed from: t */
    public final /* synthetic */ ArrayList f20410t;

    /* renamed from: u */
    public final /* synthetic */ Media f20411u;

    /* renamed from: v */
    public final /* synthetic */ int f20412v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5027w1(C0396I c0396i, ArrayList arrayList, Media media, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f20409s = c0396i;
        this.f20410t = arrayList;
        this.f20411u = media;
        this.f20412v = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5027w1) mo4m((InterfaceC2717d) obj2, (EnumC7597b) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5027w1 c5027w1 = new C5027w1(this.f20409s, this.f20410t, this.f20411u, this.f20412v, interfaceC2717d);
        c5027w1.f20408r = obj;
        return c5027w1;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006f A[RETURN] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f20407q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 != 0) {
            if (i8 == 1) {
                AbstractC4759u.m7881Y(obj);
                return c0900b;
            }
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        int ordinal = ((EnumC7597b) this.f20408r).ordinal();
        EnumC5007q enumC5007q = ordinal != 0 ? ordinal != 1 ? null : EnumC5007q.f20258s : EnumC5007q.f20257r;
        C0396I c0396i = this.f20409s;
        if (enumC5007q == null) {
            this.f20407q = 1;
            C6505n c6505n = C0396I.f1340x;
            return c0396i.m964f(0, 0, this) == enumC2975a ? enumC2975a : c0900b;
        }
        Integer num = new Integer(this.f20410t.indexOf(enumC5007q));
        Integer num2 = num.intValue() >= 0 ? num : null;
        if (num2 != null) {
            int intValue = (this.f20411u == null ? 0 : 1) + num2.intValue();
            int i9 = -this.f20412v;
            this.f20407q = 2;
            if (c0396i.m964f(intValue, i9, this) == enumC2975a) {
            }
        }
    }
}
