package dev.chrisbanes.haze;

import p015B6.C0368f;
import p015B6.C0377o;
import p015B6.C0378p;
import p062H0.AbstractC1368Y;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;

/* loaded from: classes3.dex */
final class HazeEffectNodeElement extends AbstractC1368Y {

    /* renamed from: m */
    public final C0377o f27723m;

    /* renamed from: n */
    public final C0378p f27724n;

    /* renamed from: o */
    public final InterfaceC5042c f27725o;

    public HazeEffectNodeElement(C0377o c0377o, C0378p c0378p, InterfaceC5042c interfaceC5042c) {
        AbstractC5444k.m9028h(c0377o, "state");
        AbstractC5444k.m9028h(c0378p, "style");
        this.f27723m = c0377o;
        this.f27724n = c0378p;
        this.f27725o = interfaceC5042c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HazeEffectNodeElement)) {
            return false;
        }
        HazeEffectNodeElement hazeEffectNodeElement = (HazeEffectNodeElement) obj;
        return AbstractC5444k.m9023c(this.f27723m, hazeEffectNodeElement.f27723m) && AbstractC5444k.m9023c(this.f27724n, hazeEffectNodeElement.f27724n) && AbstractC5444k.m9023c(this.f27725o, hazeEffectNodeElement.f27725o);
    }

    public final int hashCode() {
        int hashCode = (this.f27724n.hashCode() + (this.f27723m.hashCode() * 31)) * 31;
        InterfaceC5042c interfaceC5042c = this.f27725o;
        return hashCode + (interfaceC5042c == null ? 0 : interfaceC5042c.hashCode());
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        return new C0368f(this.f27723m, this.f27724n, this.f27725o);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C0368f c0368f = (C0368f) abstractC7737p;
        AbstractC5444k.m9028h(c0368f, "node");
        C0377o c0377o = this.f27723m;
        AbstractC5444k.m9028h(c0377o, "<set-?>");
        c0368f.f1277z = c0377o;
        C0378p c0378p = this.f27724n;
        AbstractC5444k.m9028h(c0378p, "value");
        if (!AbstractC5444k.m9023c(c0368f.f1264H, c0378p)) {
            c0368f.m871A0(c0368f.f1264H, c0378p);
            c0368f.f1264H = c0378p;
        }
        c0368f.f1257A = this.f27725o;
        c0368f.mo875I();
    }

    public final String toString() {
        return "HazeEffectNodeElement(state=" + this.f27723m + ", style=" + this.f27724n + ", block=" + this.f27725o + ")";
    }
}
