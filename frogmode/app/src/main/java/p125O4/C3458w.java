package p125O4;

import java.util.ArrayList;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: O4.w */
/* loaded from: classes3.dex */
public final class C3458w extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ ArrayList f12483q;

    /* renamed from: r */
    public final /* synthetic */ EnumC3380f1 f12484r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3458w(ArrayList arrayList, EnumC3380f1 enumC3380f1, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f12483q = arrayList;
        this.f12484r = enumC3380f1;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C3458w c3458w = (C3458w) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c3458w.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3458w(this.f12483q, this.f12484r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        ArrayList arrayList = this.f12483q;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj2 = arrayList.get(i8);
            i8++;
            ((InterfaceC5042c) obj2).mo350c(this.f12484r);
        }
        return C0900B.f3255a;
    }
}
