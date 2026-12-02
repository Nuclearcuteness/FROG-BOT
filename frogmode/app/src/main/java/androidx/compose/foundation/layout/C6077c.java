package androidx.compose.foundation.layout;

import p008B.InterfaceC0262w;
import p044F0.InterfaceC1030i0;
import p195W6.AbstractC5444k;
import p244c1.C6446a;
import p271f3.AbstractC7166j;
import p295i0.InterfaceC7725d;
import p295i0.InterfaceC7738q;

/* renamed from: androidx.compose.foundation.layout.c */
/* loaded from: classes.dex */
public final class C6077c implements InterfaceC0262w {

    /* renamed from: a */
    public final InterfaceC1030i0 f24404a;

    /* renamed from: b */
    public final long f24405b;

    public C6077c(InterfaceC1030i0 interfaceC1030i0, long j8) {
        this.f24404a = interfaceC1030i0;
        this.f24405b = j8;
    }

    @Override // p008B.InterfaceC0262w
    /* renamed from: a */
    public final InterfaceC7738q mo590a(InterfaceC7738q interfaceC7738q, InterfaceC7725d interfaceC7725d) {
        BoxChildDataElement boxChildDataElement = new BoxChildDataElement(interfaceC7725d, false);
        interfaceC7738q.mo483j(boxChildDataElement);
        return boxChildDataElement;
    }

    /* renamed from: b */
    public final float m10203b() {
        long j8 = this.f24405b;
        if (!C6446a.m11056c(j8)) {
            return Float.POSITIVE_INFINITY;
        }
        return this.f24404a.mo622i0(C6446a.m11060g(j8));
    }

    /* renamed from: c */
    public final float m10204c() {
        long j8 = this.f24405b;
        if (!C6446a.m11057d(j8)) {
            return Float.POSITIVE_INFINITY;
        }
        return this.f24404a.mo622i0(C6446a.m11061h(j8));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6077c)) {
            return false;
        }
        C6077c c6077c = (C6077c) obj;
        return AbstractC5444k.m9023c(this.f24404a, c6077c.f24404a) && C6446a.m11055b(this.f24405b, c6077c.f24405b);
    }

    public final int hashCode() {
        return AbstractC7166j.m12518l(this.f24405b) + (this.f24404a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.f24404a + ", constraints=" + ((Object) C6446a.m11065l(this.f24405b)) + ')';
    }
}
