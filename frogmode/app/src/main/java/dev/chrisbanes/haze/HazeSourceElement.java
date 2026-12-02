package dev.chrisbanes.haze;

import p015B6.C0364b;
import p015B6.C0376n;
import p015B6.C0377o;
import p062H0.AbstractC1368Y;
import p195W6.AbstractC5444k;
import p223a0.AbstractC5855c;
import p295i0.AbstractC7737p;
import p395t2.AbstractC10980c;

/* loaded from: classes3.dex */
public final class HazeSourceElement extends AbstractC1368Y {

    /* renamed from: m */
    public final C0377o f27726m;

    public HazeSourceElement(C0377o c0377o) {
        AbstractC5444k.m9028h(c0377o, "state");
        this.f27726m = c0377o;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HazeSourceElement) {
            return AbstractC5444k.m9023c(this.f27726m, ((HazeSourceElement) obj).f27726m) && Float.compare(0.0f, 0.0f) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC10980c.m17928j(0.0f, this.f27726m.hashCode() * 31, 31);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        return new C0376n(this.f27726m);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C0376n c0376n = (C0376n) abstractC7737p;
        AbstractC5444k.m9028h(c0376n, "node");
        C0377o c0377o = this.f27726m;
        AbstractC5444k.m9028h(c0377o, "value");
        AbstractC5855c abstractC5855c = c0376n.f1288C.f1290a.m12737k().f30197c;
        C0364b c0364b = c0376n.f1286A;
        boolean contains = abstractC5855c.contains(c0364b);
        if (contains) {
            C0377o c0377o2 = c0376n.f1288C;
            c0377o2.getClass();
            AbstractC5444k.m9028h(c0364b, "area");
            c0377o2.f1290a.remove(c0364b);
        }
        c0376n.f1288C = c0377o;
        if (contains) {
            AbstractC5444k.m9028h(c0364b, "area");
            c0377o.f1290a.add(c0364b);
        }
        c0376n.f1287B.setValue(Float.valueOf(0.0f));
        c0364b.getClass();
    }

    public final String toString() {
        return "HazeSourceElement(state=" + this.f27726m + ", zIndex=0.0, key=null)";
    }
}
