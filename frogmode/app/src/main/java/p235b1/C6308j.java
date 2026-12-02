package p235b1;

import java.util.ArrayList;
import p129P.AbstractC3488b;
import p188W.AbstractC5147m;

/* renamed from: b1.j */
/* loaded from: classes.dex */
public final class C6308j {

    /* renamed from: b */
    public static final C6308j f25491b = new C6308j(0);

    /* renamed from: c */
    public static final C6308j f25492c = new C6308j(1);

    /* renamed from: d */
    public static final C6308j f25493d = new C6308j(2);

    /* renamed from: a */
    public final int f25494a;

    public C6308j(int i8) {
        this.f25494a = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C6308j) {
            return this.f25494a == ((C6308j) obj).f25494a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f25494a;
    }

    public final String toString() {
        int i8 = this.f25494a;
        if (i8 == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((i8 & 1) != 0) {
            arrayList.add("Underline");
        }
        if ((i8 & 2) != 0) {
            arrayList.add("LineThrough");
        }
        if (arrayList.size() != 1) {
            return AbstractC5147m.m8447r(new StringBuilder("TextDecoration["), AbstractC3488b.m6361B(arrayList, ", ", null, 62), ']');
        }
        return "TextDecoration." + ((String) arrayList.get(0));
    }
}
