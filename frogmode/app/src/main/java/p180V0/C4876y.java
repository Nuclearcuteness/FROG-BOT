package p180V0;

import p181V1.AbstractC4881d;
import p195W6.AbstractC5444k;

/* renamed from: V0.y */
/* loaded from: classes3.dex */
public final class C4876y {

    /* renamed from: a */
    public final int f19482a;

    /* renamed from: b */
    public final C4871t f19483b;

    /* renamed from: c */
    public final C4870s f19484c;

    public C4876y(int i8, C4871t c4871t, C4870s c4870s) {
        this.f19482a = i8;
        this.f19483b = c4871t;
        this.f19484c = c4870s;
    }

    /* renamed from: a */
    public final C4870s m8035a() {
        return this.f19484c;
    }

    /* renamed from: b */
    public final C4871t m8036b() {
        return this.f19483b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4876y)) {
            return false;
        }
        C4876y c4876y = (C4876y) obj;
        return this.f19482a == c4876y.f19482a && AbstractC5444k.m9023c(this.f19483b, c4876y.f19483b) && this.f19484c.equals(c4876y.f19484c);
    }

    public final int hashCode() {
        return this.f19484c.f19466a.hashCode() + (((this.f19482a * 31) + this.f19483b.f19477m) * 29791);
    }

    public final String toString() {
        return "ResourceFont(resId=" + this.f19482a + ", weight=" + this.f19483b + ", style=" + ((Object) "Normal") + ", loadingStrategy=" + ((Object) AbstractC4881d.m8098c0(0)) + ')';
    }
}
