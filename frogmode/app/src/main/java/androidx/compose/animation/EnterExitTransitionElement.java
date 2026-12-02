package androidx.compose.animation;

import p062H0.AbstractC1368Y;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;
import p399u.C11150D;
import p399u.C11159M;
import p399u.C11160N;
import p399u.C11161O;
import p407v.C11388o0;
import p407v.C11400u0;

/* loaded from: classes.dex */
final class EnterExitTransitionElement extends AbstractC1368Y {

    /* renamed from: m */
    public final C11400u0 f24289m;

    /* renamed from: n */
    public final C11388o0 f24290n;

    /* renamed from: o */
    public final C11388o0 f24291o;

    /* renamed from: p */
    public final C11388o0 f24292p;

    /* renamed from: q */
    public final C11160N f24293q;

    /* renamed from: r */
    public final C11161O f24294r;

    /* renamed from: s */
    public final InterfaceC5040a f24295s;

    /* renamed from: t */
    public final C11150D f24296t;

    public EnterExitTransitionElement(C11400u0 c11400u0, C11388o0 c11388o0, C11388o0 c11388o02, C11388o0 c11388o03, C11160N c11160n, C11161O c11161o, InterfaceC5040a interfaceC5040a, C11150D c11150d) {
        this.f24289m = c11400u0;
        this.f24290n = c11388o0;
        this.f24291o = c11388o02;
        this.f24292p = c11388o03;
        this.f24293q = c11160n;
        this.f24294r = c11161o;
        this.f24295s = interfaceC5040a;
        this.f24296t = c11150d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterExitTransitionElement)) {
            return false;
        }
        EnterExitTransitionElement enterExitTransitionElement = (EnterExitTransitionElement) obj;
        return AbstractC5444k.m9023c(this.f24289m, enterExitTransitionElement.f24289m) && AbstractC5444k.m9023c(this.f24290n, enterExitTransitionElement.f24290n) && AbstractC5444k.m9023c(this.f24291o, enterExitTransitionElement.f24291o) && AbstractC5444k.m9023c(this.f24292p, enterExitTransitionElement.f24292p) && AbstractC5444k.m9023c(this.f24293q, enterExitTransitionElement.f24293q) && AbstractC5444k.m9023c(this.f24294r, enterExitTransitionElement.f24294r) && AbstractC5444k.m9023c(this.f24295s, enterExitTransitionElement.f24295s) && AbstractC5444k.m9023c(this.f24296t, enterExitTransitionElement.f24296t);
    }

    public final int hashCode() {
        int hashCode = this.f24289m.hashCode() * 31;
        C11388o0 c11388o0 = this.f24290n;
        int hashCode2 = (hashCode + (c11388o0 == null ? 0 : c11388o0.hashCode())) * 31;
        C11388o0 c11388o02 = this.f24291o;
        int hashCode3 = (hashCode2 + (c11388o02 == null ? 0 : c11388o02.hashCode())) * 31;
        C11388o0 c11388o03 = this.f24292p;
        return this.f24296t.hashCode() + ((this.f24295s.hashCode() + ((this.f24294r.hashCode() + ((this.f24293q.hashCode() + ((hashCode3 + (c11388o03 != null ? c11388o03.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        return new C11159M(this.f24289m, this.f24290n, this.f24291o, this.f24292p, this.f24293q, this.f24294r, this.f24295s, this.f24296t);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C11159M c11159m = (C11159M) abstractC7737p;
        c11159m.f47499z = this.f24289m;
        c11159m.f47488A = this.f24290n;
        c11159m.f47489B = this.f24291o;
        c11159m.f47490C = this.f24292p;
        c11159m.f47491D = this.f24293q;
        c11159m.f47492E = this.f24294r;
        c11159m.f47493F = this.f24295s;
        c11159m.f47494G = this.f24296t;
    }

    public final String toString() {
        return "EnterExitTransitionElement(transition=" + this.f24289m + ", sizeAnimation=" + this.f24290n + ", offsetAnimation=" + this.f24291o + ", slideAnimation=" + this.f24292p + ", enter=" + this.f24293q + ", exit=" + this.f24294r + ", isEnabled=" + this.f24295s + ", graphicsLayerBlock=" + this.f24296t + ')';
    }
}
