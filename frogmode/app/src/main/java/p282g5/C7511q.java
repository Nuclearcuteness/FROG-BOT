package p282g5;

import p100L4.EnumC2892f2;
import p100L4.EnumC2896g2;
import p100L4.EnumC2900h2;
import p100L4.EnumC2908j2;
import p195W6.AbstractC5444k;
import p395t2.AbstractC10980c;

/* renamed from: g5.q */
/* loaded from: classes.dex */
public final class C7511q {

    /* renamed from: a */
    public final EnumC2896g2 f30975a;

    /* renamed from: b */
    public final EnumC2892f2 f30976b;

    /* renamed from: c */
    public final EnumC2908j2 f30977c;

    /* renamed from: d */
    public final EnumC2900h2 f30978d;

    /* renamed from: e */
    public final boolean f30979e;

    /* renamed from: f */
    public final int f30980f;

    public C7511q(EnumC2896g2 enumC2896g2, EnumC2892f2 enumC2892f2, EnumC2908j2 enumC2908j2, EnumC2900h2 enumC2900h2, boolean z8, int i8) {
        AbstractC5444k.m9028h(enumC2896g2, "background");
        AbstractC5444k.m9028h(enumC2892f2, "accent");
        AbstractC5444k.m9028h(enumC2908j2, "style");
        AbstractC5444k.m9028h(enumC2900h2, "contrast");
        this.f30975a = enumC2896g2;
        this.f30976b = enumC2892f2;
        this.f30977c = enumC2908j2;
        this.f30978d = enumC2900h2;
        this.f30979e = z8;
        this.f30980f = i8;
    }

    /* renamed from: a */
    public static C7511q m13034a(C7511q c7511q, int i8) {
        EnumC2892f2 enumC2892f2 = EnumC2892f2.f10398t;
        EnumC2896g2 enumC2896g2 = c7511q.f30975a;
        EnumC2908j2 enumC2908j2 = c7511q.f30977c;
        EnumC2900h2 enumC2900h2 = c7511q.f30978d;
        boolean z8 = c7511q.f30979e;
        c7511q.getClass();
        AbstractC5444k.m9028h(enumC2896g2, "background");
        AbstractC5444k.m9028h(enumC2908j2, "style");
        AbstractC5444k.m9028h(enumC2900h2, "contrast");
        return new C7511q(enumC2896g2, enumC2892f2, enumC2908j2, enumC2900h2, z8, i8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7511q)) {
            return false;
        }
        C7511q c7511q = (C7511q) obj;
        return this.f30975a == c7511q.f30975a && this.f30976b == c7511q.f30976b && this.f30977c == c7511q.f30977c && this.f30978d == c7511q.f30978d && this.f30979e == c7511q.f30979e && this.f30980f == c7511q.f30980f;
    }

    public final int hashCode() {
        return ((AbstractC10980c.m17930l(this.f30979e) + ((this.f30978d.hashCode() + ((this.f30977c.hashCode() + ((this.f30976b.hashCode() + (this.f30975a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31) + this.f30980f;
    }

    public final String toString() {
        return "ThemeSpec(background=" + this.f30975a + ", accent=" + this.f30976b + ", style=" + this.f30977c + ", contrast=" + this.f30978d + ", playerAccent=" + this.f30979e + ", customSeed=" + this.f30980f + ")";
    }

    public /* synthetic */ C7511q(EnumC2896g2 enumC2896g2, EnumC2892f2 enumC2892f2, EnumC2908j2 enumC2908j2, EnumC2900h2 enumC2900h2, int i8) {
        this((i8 & 1) != 0 ? EnumC2896g2.f10422q : enumC2896g2, (i8 & 2) != 0 ? EnumC2892f2.f10395q : enumC2892f2, (i8 & 4) != 0 ? EnumC2908j2.f10477q : enumC2908j2, (i8 & 8) != 0 ? EnumC2900h2.f10436r : enumC2900h2, false, -11743881);
    }
}
