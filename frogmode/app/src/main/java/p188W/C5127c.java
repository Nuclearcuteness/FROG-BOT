package p188W;

import p008B.AbstractC0203L;

/* renamed from: W.c */
/* loaded from: classes.dex */
public final class C5127c {

    /* renamed from: a */
    public int f20662a;

    public C5127c(int i8) {
        this.f20662a = i8;
    }

    /* renamed from: a */
    public final boolean m8384a() {
        return this.f20662a != Integer.MIN_VALUE;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("{ location = ");
        return AbstractC0203L.m514o(sb, this.f20662a, " }");
    }
}
