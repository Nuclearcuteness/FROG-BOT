package p039E4;

import java.util.ArrayList;
import java.util.List;
import p005A4.C0159g;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.C1157z;
import p159S4.AbstractC4069E1;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;
import p414v7.AbstractC11572P;
import p442z0.AbstractC12295c;

/* renamed from: E4.c */
/* loaded from: classes3.dex */
public final class C0827c {
    public static final C0825b Companion = new C0825b();

    /* renamed from: d */
    public static final InterfaceC0908g[] f2970d = {null, AbstractC12295c.m19506A(EnumC0909h.f3265n, new C0159g(11)), null};

    /* renamed from: a */
    public final String f2971a;

    /* renamed from: b */
    public final List f2972b;

    /* renamed from: c */
    public final long f2973c;

    public /* synthetic */ C0827c(int i8, long j8, String str, List list) {
        if (1 != (i8 & 1)) {
            AbstractC11572P.m18854e(i8, 1, C0823a.INSTANCE.getDescriptor());
            throw null;
        }
        this.f2971a = str;
        if ((i8 & 2) == 0) {
            this.f2972b = C1157z.f3959m;
        } else {
            this.f2972b = list;
        }
        if ((i8 & 4) == 0) {
            this.f2973c = 0L;
        } else {
            this.f2973c = j8;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* renamed from: a */
    public static C0827c m1883a(C0827c c0827c, String str, ArrayList arrayList, int i8) {
        if ((i8 & 1) != 0) {
            str = c0827c.f2971a;
        }
        ArrayList arrayList2 = arrayList;
        if ((i8 & 2) != 0) {
            arrayList2 = c0827c.f2972b;
        }
        long j8 = c0827c.f2973c;
        c0827c.getClass();
        AbstractC5444k.m9028h(str, "name");
        AbstractC5444k.m9028h(arrayList2, "entries");
        return new C0827c(str, arrayList2, j8);
    }

    /* renamed from: b */
    public final String m1884b() {
        return this.f2971a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0827c)) {
            return false;
        }
        C0827c c0827c = (C0827c) obj;
        return AbstractC5444k.m9023c(this.f2971a, c0827c.f2971a) && AbstractC5444k.m9023c(this.f2972b, c0827c.f2972b) && this.f2973c == c0827c.f2973c;
    }

    public final int hashCode() {
        int m16462p = AbstractC10303E.m16462p(this.f2971a.hashCode() * 31, 31, this.f2972b);
        long j8 = this.f2973c;
        return m16462p + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomList(name=");
        sb.append(this.f2971a);
        sb.append(", entries=");
        sb.append(this.f2972b);
        sb.append(", createdAt=");
        return AbstractC4069E1.m7230p(this.f2973c, ")", sb);
    }

    public C0827c(String str, List list, long j8) {
        AbstractC5444k.m9028h(list, "entries");
        this.f2971a = str;
        this.f2972b = list;
        this.f2973c = j8;
    }
}
