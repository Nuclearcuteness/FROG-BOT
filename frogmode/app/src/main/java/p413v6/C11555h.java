package p413v6;

import p395t2.AbstractC10980c;

/* renamed from: v6.h */
/* loaded from: classes.dex */
public final class C11555h {

    /* renamed from: a */
    public final C11549b f49164a;

    /* renamed from: b */
    public final C11549b f49165b;

    public C11555h(C11549b c11549b, C11549b c11549b2) {
        EnumC11556i enumC11556i = EnumC11556i.f49166m;
        this.f49164a = c11549b;
        this.f49165b = c11549b2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11555h)) {
            return false;
        }
        C11555h c11555h = (C11555h) obj;
        if (!this.f49164a.equals(c11555h.f49164a) || !this.f49165b.equals(c11555h.f49165b) || Double.compare(10.0d, 10.0d) != 0) {
            return false;
        }
        EnumC11556i enumC11556i = EnumC11556i.f49166m;
        return true;
    }

    public final int hashCode() {
        return ((EnumC11556i.f49166m.hashCode() + ((AbstractC10980c.m17926h() + ((this.f49165b.hashCode() + (this.f49164a.hashCode() * 31)) * 31)) * 31)) * 31) + 1237;
    }

    public final String toString() {
        return "ToneDeltaPair(roleA=" + this.f49164a + ", roleB=" + this.f49165b + ", delta=10.0, polarity=" + EnumC11556i.f49166m + ", stayTogether=false)";
    }
}
