package p320k5;

import java.util.ArrayList;
import java.util.List;
import p041E6.C0900B;
import p050F6.C1119A;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p317k2.C8991t;

/* renamed from: k5.g4 */
/* loaded from: classes3.dex */
public final class C9292g4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C9352m4 f39170q;

    /* renamed from: r */
    public ArrayList f39171r;

    /* renamed from: s */
    public int f39172s;

    /* renamed from: t */
    public final /* synthetic */ List f39173t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9292g4(List list, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39173t = list;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9292g4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9292g4(this.f39173t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        ArrayList arrayList;
        C9352m4 c9352m4;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f39172s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            List list = this.f39173t;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (((C9150R3) obj2).m15284c()) {
                    arrayList2.add(obj2);
                }
            }
            if (arrayList2.isEmpty()) {
                return C1119A.f3913m;
            }
            C9352m4 c9352m42 = C9352m4.f39410a;
            this.f39170q = c9352m42;
            this.f39171r = arrayList2;
            this.f39172s = 1;
            Object m15579e = c9352m42.m15579e(this);
            if (m15579e == enumC2975a) {
                return enumC2975a;
            }
            arrayList = arrayList2;
            c9352m4 = c9352m42;
            obj = m15579e;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            arrayList = this.f39171r;
            c9352m4 = this.f39170q;
            AbstractC4759u.m7881Y(obj);
        }
        C8991t c8991t = ((C9133P3) obj).f38376c;
        C9352m4 c9352m43 = C9352m4.f39410a;
        return c9352m4.m15577F(arrayList, c8991t);
    }
}
