package p359p0;

import p004A3.C0109A;
import p004A3.C0113E;
import p005A4.AbstractC0165m;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p050F6.C1119A;
import p062H0.AbstractC1364U;
import p062H0.InterfaceC1418y;
import p295i0.AbstractC7737p;
import p395t2.AbstractC10980c;

/* renamed from: p0.c0 */
/* loaded from: classes.dex */
public final class C10523c0 extends AbstractC7737p implements InterfaceC1418y {

    /* renamed from: A */
    public float f44665A;

    /* renamed from: B */
    public float f44666B;

    /* renamed from: C */
    public float f44667C;

    /* renamed from: D */
    public float f44668D;

    /* renamed from: E */
    public float f44669E;

    /* renamed from: F */
    public long f44670F;

    /* renamed from: G */
    public InterfaceC10521b0 f44671G;

    /* renamed from: H */
    public boolean f44672H;

    /* renamed from: I */
    public long f44673I;

    /* renamed from: J */
    public long f44674J;

    /* renamed from: K */
    public C0109A f44675K;

    /* renamed from: z */
    public float f44676z;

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
        AbstractC1007U mo2100d = interfaceC0996I.mo2100d(j8);
        return interfaceC0999L.mo1534l0(mo2100d.f3638m, mo2100d.f3639n, C1119A.f3913m, new C0113E(mo2100d, 19, this));
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: h */
    public final /* synthetic */ int mo475h(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC0165m.m394f(this, abstractC1364U, interfaceC0996I, i8);
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: n0 */
    public final boolean mo881n0() {
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimpleGraphicsLayerModifier(scaleX=");
        sb.append(this.f44676z);
        sb.append(", scaleY=");
        sb.append(this.f44665A);
        sb.append(", alpha = ");
        sb.append(this.f44666B);
        sb.append(", translationX=0.0, translationY=0.0, shadowElevation=");
        sb.append(this.f44667C);
        sb.append(", rotationX=0.0, rotationY=0.0, rotationZ=");
        sb.append(this.f44668D);
        sb.append(", cameraDistance=");
        sb.append(this.f44669E);
        sb.append(", transformOrigin=");
        sb.append((Object) C10529f0.m17028d(this.f44670F));
        sb.append(", shape=");
        sb.append(this.f44671G);
        sb.append(", clip=");
        sb.append(this.f44672H);
        sb.append(", renderEffect=null, ambientShadowColor=");
        AbstractC10980c.m17934p(this.f44673I, ", spotShadowColor=", sb);
        sb.append((Object) C10548x.m17068j(this.f44674J));
        sb.append(", compositingStrategy=CompositingStrategy(value=0))");
        return sb.toString();
    }
}
