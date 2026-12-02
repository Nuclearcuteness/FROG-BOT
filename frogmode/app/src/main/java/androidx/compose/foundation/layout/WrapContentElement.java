package androidx.compose.foundation.layout;

import p008B.C0204L0;
import p062H0.AbstractC1368Y;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p295i0.AbstractC7737p;
import p395t2.AbstractC10980c;
import p407v.AbstractC11375i;

/* loaded from: classes.dex */
final class WrapContentElement extends AbstractC1368Y {

    /* renamed from: m */
    public final int f24399m;

    /* renamed from: n */
    public final boolean f24400n;

    /* renamed from: o */
    public final AbstractC5445l f24401o;

    /* renamed from: p */
    public final Object f24402p;

    /* JADX WARN: Multi-variable type inference failed */
    public WrapContentElement(int i8, boolean z8, InterfaceC5044e interfaceC5044e, Object obj) {
        this.f24399m = i8;
        this.f24400n = z8;
        this.f24401o = (AbstractC5445l) interfaceC5044e;
        this.f24402p = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || WrapContentElement.class != obj.getClass()) {
            return false;
        }
        WrapContentElement wrapContentElement = (WrapContentElement) obj;
        return this.f24399m == wrapContentElement.f24399m && this.f24400n == wrapContentElement.f24400n && AbstractC5444k.m9023c(this.f24402p, wrapContentElement.f24402p);
    }

    public final int hashCode() {
        return this.f24402p.hashCode() + ((AbstractC10980c.m17930l(this.f24400n) + (AbstractC11375i.m18602c(this.f24399m) * 31)) * 31);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [V6.e, W6.l] */
    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        return new C0204L0(this.f24399m, this.f24401o, this.f24400n);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [V6.e, W6.l] */
    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C0204L0 c0204l0 = (C0204L0) abstractC7737p;
        c0204l0.m528z0(this.f24399m);
        c0204l0.m526A0(this.f24400n);
        c0204l0.m527y0(this.f24401o);
    }
}
