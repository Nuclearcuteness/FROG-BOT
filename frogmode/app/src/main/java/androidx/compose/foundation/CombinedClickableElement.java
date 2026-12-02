package androidx.compose.foundation;

import p000A.C0013n;
import p009B0.C0283N;
import p062H0.AbstractC1368Y;
import p062H0.AbstractC1382g;
import p121O0.C3220h;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;
import p415w.C11630C;
import p415w.InterfaceC11667f0;

/* loaded from: classes.dex */
final class CombinedClickableElement extends AbstractC1368Y {

    /* renamed from: m */
    public final C0013n f24312m;

    /* renamed from: n */
    public final InterfaceC11667f0 f24313n;

    /* renamed from: o */
    public final String f24314o;

    /* renamed from: p */
    public final C3220h f24315p;

    /* renamed from: q */
    public final InterfaceC5040a f24316q;

    /* renamed from: r */
    public final String f24317r;

    /* renamed from: s */
    public final InterfaceC5040a f24318s;

    public CombinedClickableElement(C0013n c0013n, InterfaceC11667f0 interfaceC11667f0, String str, C3220h c3220h, InterfaceC5040a interfaceC5040a, String str2, InterfaceC5040a interfaceC5040a2) {
        this.f24312m = c0013n;
        this.f24313n = interfaceC11667f0;
        this.f24314o = str;
        this.f24315p = c3220h;
        this.f24316q = interfaceC5040a;
        this.f24317r = str2;
        this.f24318s = interfaceC5040a2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || CombinedClickableElement.class != obj.getClass()) {
            return false;
        }
        CombinedClickableElement combinedClickableElement = (CombinedClickableElement) obj;
        return AbstractC5444k.m9023c(this.f24312m, combinedClickableElement.f24312m) && AbstractC5444k.m9023c(this.f24313n, combinedClickableElement.f24313n) && AbstractC5444k.m9023c(this.f24314o, combinedClickableElement.f24314o) && AbstractC5444k.m9023c(this.f24315p, combinedClickableElement.f24315p) && this.f24316q == combinedClickableElement.f24316q && AbstractC5444k.m9023c(this.f24317r, combinedClickableElement.f24317r) && this.f24318s == combinedClickableElement.f24318s;
    }

    public final int hashCode() {
        C0013n c0013n = this.f24312m;
        int hashCode = (c0013n != null ? c0013n.hashCode() : 0) * 31;
        InterfaceC11667f0 interfaceC11667f0 = this.f24313n;
        int hashCode2 = (((hashCode + (interfaceC11667f0 != null ? interfaceC11667f0.hashCode() : 0)) * 31) + 1231) * 31;
        String str = this.f24314o;
        int hashCode3 = (hashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        C3220h c3220h = this.f24315p;
        int hashCode4 = (this.f24316q.hashCode() + ((hashCode3 + (c3220h != null ? c3220h.f11591a : 0)) * 31)) * 31;
        String str2 = this.f24317r;
        int hashCode5 = (hashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31;
        InterfaceC5040a interfaceC5040a = this.f24318s;
        return (hashCode5 + (interfaceC5040a != null ? interfaceC5040a.hashCode() : 0)) * 31;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C11630C c11630c = new C11630C(this.f24312m, this.f24313n, true, this.f24314o, this.f24315p, this.f24316q);
        c11630c.f49294T = this.f24317r;
        c11630c.f49295U = this.f24318s;
        return c11630c;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C0283N c0283n;
        C11630C c11630c = (C11630C) abstractC7737p;
        String str = c11630c.f49294T;
        String str2 = this.f24317r;
        if (!AbstractC5444k.m9023c(str, str2)) {
            c11630c.f49294T = str2;
            AbstractC1382g.m3011l(c11630c);
        }
        boolean z8 = false;
        boolean z9 = c11630c.f49295U == null;
        InterfaceC5040a interfaceC5040a = this.f24318s;
        if (z9 != (interfaceC5040a == null)) {
            c11630c.m18892D0();
            AbstractC1382g.m3011l(c11630c);
            z8 = true;
        }
        c11630c.f49295U = interfaceC5040a;
        boolean z10 = !c11630c.f49430F ? true : z8;
        c11630c.m18894F0(this.f24312m, this.f24313n, true, this.f24314o, this.f24315p, this.f24316q);
        if (!z10 || (c0283n = c11630c.f49434J) == null) {
            return;
        }
        c0283n.m628A0();
    }
}
