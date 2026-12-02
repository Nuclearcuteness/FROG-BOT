package p322k7;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p186V6.InterfaceC5044e;
import p313j7.EnumC8943a;
import p313j7.InterfaceC8960r;
import p331l7.AbstractC10075g;

/* renamed from: k7.e */
/* loaded from: classes.dex */
public class C9511e extends AbstractC10075g {

    /* renamed from: p */
    public final AbstractC3103i f40107p;

    /* JADX WARN: Multi-variable type inference failed */
    public C9511e(InterfaceC5044e interfaceC5044e, InterfaceC2723j interfaceC2723j, int i8, EnumC8943a enumC8943a) {
        super(interfaceC2723j, i8, enumC8943a);
        this.f40107p = (AbstractC3103i) interfaceC5044e;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [M6.i, V6.e] */
    @Override // p331l7.AbstractC10075g
    /* renamed from: d */
    public Object mo15765d(InterfaceC8960r interfaceC8960r, InterfaceC2717d interfaceC2717d) {
        Object mo3i = this.f40107p.mo3i(interfaceC8960r, interfaceC2717d);
        return mo3i == EnumC2975a.f10724m ? mo3i : C0900B.f3255a;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [M6.i, V6.e] */
    @Override // p331l7.AbstractC10075g
    /* renamed from: e */
    public AbstractC10075g mo15766e(InterfaceC2723j interfaceC2723j, int i8, EnumC8943a enumC8943a) {
        return new C9511e(this.f40107p, interfaceC2723j, i8, enumC8943a);
    }

    @Override // p331l7.AbstractC10075g
    public final String toString() {
        return "block[" + this.f40107p + "] -> " + super.toString();
    }
}
