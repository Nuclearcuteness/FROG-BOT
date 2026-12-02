package p044F0;

import p005A4.AbstractC0165m;
import p062H0.AbstractC1364U;
import p062H0.InterfaceC1418y;
import p186V6.InterfaceC5045f;
import p244c1.C6446a;
import p295i0.AbstractC7737p;

/* renamed from: F0.v */
/* loaded from: classes.dex */
public final class C1045v extends AbstractC7737p implements InterfaceC1418y {

    /* renamed from: z */
    public InterfaceC5045f f3700z;

    @Override // p062H0.InterfaceC1418y
    /* renamed from: a */
    public final /* synthetic */ int mo471a(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC0165m.m400l(this, abstractC1364U, interfaceC0996I, i8);
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: e */
    public final /* synthetic */ int mo472e(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC0165m.m391c(this, abstractC1364U, interfaceC0996I, i8);
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: f */
    public final /* synthetic */ int mo473f(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC0165m.m397i(this, abstractC1364U, interfaceC0996I, i8);
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: g */
    public final InterfaceC0998K mo474g(InterfaceC0999L interfaceC0999L, InterfaceC0996I interfaceC0996I, long j8) {
        return (InterfaceC0998K) this.f3700z.mo360e(interfaceC0999L, interfaceC0996I, new C6446a(j8));
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: h */
    public final /* synthetic */ int mo475h(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC0165m.m394f(this, abstractC1364U, interfaceC0996I, i8);
    }

    public final String toString() {
        return "LayoutModifierImpl(measureBlock=" + this.f3700z + ')';
    }
}
