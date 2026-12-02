package androidx.compose.foundation;

import p000A.C0013n;
import p062H0.AbstractC1368Y;
import p121O0.C3220h;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;
import p395t2.AbstractC10980c;
import p415w.C11704y;
import p415w.InterfaceC11667f0;

/* loaded from: classes.dex */
final class ClickableElement extends AbstractC1368Y {

    /* renamed from: m */
    public final C0013n f24306m;

    /* renamed from: n */
    public final InterfaceC11667f0 f24307n;

    /* renamed from: o */
    public final boolean f24308o;

    /* renamed from: p */
    public final String f24309p;

    /* renamed from: q */
    public final C3220h f24310q;

    /* renamed from: r */
    public final InterfaceC5040a f24311r;

    public ClickableElement(C0013n c0013n, InterfaceC11667f0 interfaceC11667f0, boolean z8, String str, C3220h c3220h, InterfaceC5040a interfaceC5040a) {
        this.f24306m = c0013n;
        this.f24307n = interfaceC11667f0;
        this.f24308o = z8;
        this.f24309p = str;
        this.f24310q = c3220h;
        this.f24311r = interfaceC5040a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ClickableElement.class != obj.getClass()) {
            return false;
        }
        ClickableElement clickableElement = (ClickableElement) obj;
        return AbstractC5444k.m9023c(this.f24306m, clickableElement.f24306m) && AbstractC5444k.m9023c(this.f24307n, clickableElement.f24307n) && this.f24308o == clickableElement.f24308o && AbstractC5444k.m9023c(this.f24309p, clickableElement.f24309p) && AbstractC5444k.m9023c(this.f24310q, clickableElement.f24310q) && this.f24311r == clickableElement.f24311r;
    }

    public final int hashCode() {
        C0013n c0013n = this.f24306m;
        int hashCode = (c0013n != null ? c0013n.hashCode() : 0) * 31;
        InterfaceC11667f0 interfaceC11667f0 = this.f24307n;
        int m17930l = (AbstractC10980c.m17930l(this.f24308o) + ((hashCode + (interfaceC11667f0 != null ? interfaceC11667f0.hashCode() : 0)) * 31)) * 31;
        String str = this.f24309p;
        int hashCode2 = (m17930l + (str != null ? str.hashCode() : 0)) * 31;
        C3220h c3220h = this.f24310q;
        return this.f24311r.hashCode() + ((hashCode2 + (c3220h != null ? c3220h.f11591a : 0)) * 31);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        return new C11704y(this.f24306m, this.f24307n, this.f24308o, this.f24309p, this.f24310q, this.f24311r);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        ((C11704y) abstractC7737p).m18894F0(this.f24306m, this.f24307n, this.f24308o, this.f24309p, this.f24310q, this.f24311r);
    }
}
