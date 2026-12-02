package p320k5;

import java.util.LinkedHashMap;
import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: k5.S1 */
/* loaded from: classes3.dex */
public final class C9157S1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C9193W1 f38498q;

    /* renamed from: r */
    public final /* synthetic */ List f38499r;

    /* renamed from: s */
    public final /* synthetic */ LinkedHashMap f38500s;

    /* renamed from: t */
    public final /* synthetic */ LinkedHashMap f38501t;

    /* renamed from: u */
    public final /* synthetic */ LinkedHashMap f38502u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9157S1(C9193W1 c9193w1, List list, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, LinkedHashMap linkedHashMap3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38498q = c9193w1;
        this.f38499r = list;
        this.f38500s = linkedHashMap;
        this.f38501t = linkedHashMap2;
        this.f38502u = linkedHashMap3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C9157S1 c9157s1 = (C9157S1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c9157s1.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        LinkedHashMap linkedHashMap = this.f38501t;
        LinkedHashMap linkedHashMap2 = this.f38502u;
        return new C9157S1(this.f38498q, this.f38499r, this.f38500s, linkedHashMap, linkedHashMap2, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        List list = this.f38499r;
        C9193W1 c9193w1 = this.f38498q;
        c9193w1.f38730d.setValue(list);
        c9193w1.f38731e.setValue(this.f38500s);
        c9193w1.f38719D.setValue(this.f38501t);
        c9193w1.f38720E = this.f38502u;
        c9193w1.f38716A.setValue(null);
        return C0900B.f3255a;
    }
}
