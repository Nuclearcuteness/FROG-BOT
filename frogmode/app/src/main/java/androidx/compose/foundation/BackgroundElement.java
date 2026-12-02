package androidx.compose.foundation;

import p062H0.AbstractC1368Y;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;
import p295i0.AbstractC7737p;
import p359p0.AbstractC10543s;
import p359p0.C10548x;
import p359p0.InterfaceC10521b0;
import p395t2.AbstractC10980c;
import p415w.C11688q;

/* loaded from: classes.dex */
final class BackgroundElement extends AbstractC1368Y {

    /* renamed from: m */
    public final long f24299m;

    /* renamed from: n */
    public final AbstractC10543s f24300n;

    /* renamed from: o */
    public final float f24301o;

    /* renamed from: p */
    public final InterfaceC10521b0 f24302p;

    public BackgroundElement(long j8, AbstractC10543s abstractC10543s, InterfaceC10521b0 interfaceC10521b0, int i8) {
        j8 = (i8 & 1) != 0 ? C10548x.f44721i : j8;
        abstractC10543s = (i8 & 2) != 0 ? null : abstractC10543s;
        this.f24299m = j8;
        this.f24300n = abstractC10543s;
        this.f24301o = 1.0f;
        this.f24302p = interfaceC10521b0;
    }

    public final boolean equals(Object obj) {
        BackgroundElement backgroundElement = obj instanceof BackgroundElement ? (BackgroundElement) obj : null;
        return backgroundElement != null && C10548x.m17062d(this.f24299m, backgroundElement.f24299m) && AbstractC5444k.m9023c(this.f24300n, backgroundElement.f24300n) && this.f24301o == backgroundElement.f24301o && AbstractC5444k.m9023c(this.f24302p, backgroundElement.f24302p);
    }

    public final int hashCode() {
        int i8 = C10548x.f44722j;
        int m12518l = AbstractC7166j.m12518l(this.f24299m) * 31;
        AbstractC10543s abstractC10543s = this.f24300n;
        return this.f24302p.hashCode() + AbstractC10980c.m17928j(this.f24301o, (m12518l + (abstractC10543s != null ? abstractC10543s.hashCode() : 0)) * 31, 31);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C11688q c11688q = new C11688q();
        c11688q.f49498z = this.f24299m;
        c11688q.f49491A = this.f24300n;
        c11688q.f49492B = this.f24301o;
        c11688q.f49493C = this.f24302p;
        c11688q.f49494D = 9205357640488583168L;
        return c11688q;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C11688q c11688q = (C11688q) abstractC7737p;
        c11688q.f49498z = this.f24299m;
        c11688q.f49491A = this.f24300n;
        c11688q.f49492B = this.f24301o;
        c11688q.f49493C = this.f24302p;
    }
}
