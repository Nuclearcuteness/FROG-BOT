package p137Q0;

import java.util.ArrayList;
import java.util.List;
import p050F6.AbstractC1147p;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p247c4.C6505n;

/* renamed from: Q0.f */
/* loaded from: classes.dex */
public final class C3625f implements CharSequence {

    /* renamed from: m */
    public final String f13147m;

    /* renamed from: n */
    public final List f13148n;

    /* renamed from: o */
    public final List f13149o;

    /* renamed from: p */
    public final List f13150p;

    static {
        C6505n c6505n = AbstractC3607C.f13052a;
    }

    public C3625f(String str, List list, List list2, List list3) {
        this.f13147m = str;
        this.f13148n = list;
        this.f13149o = list2;
        this.f13150p = list3;
        if (list2 != null) {
            List m2324j1 = AbstractC1147p.m2324j1(list2, new C3624e());
            int size = m2324j1.size();
            int i8 = -1;
            int i9 = 0;
            while (i9 < size) {
                C3623d c3623d = (C3623d) m2324j1.get(i9);
                if (c3623d.f13144b < i8) {
                    throw new IllegalArgumentException("ParagraphStyle should not overlap");
                }
                int length = this.f13147m.length();
                int i10 = c3623d.f13145c;
                if (i10 > length) {
                    throw new IllegalArgumentException(("ParagraphStyle range [" + c3623d.f13144b + ", " + i10 + ") is out of boundary").toString());
                }
                i9++;
                i8 = i10;
            }
        }
    }

    /* renamed from: a */
    public final List m6744a(int i8) {
        List list = this.f13150p;
        if (list == null) {
            return C1157z.f3959m;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            Object obj = list.get(i9);
            C3623d c3623d = (C3623d) obj;
            if ((c3623d.f13143a instanceof AbstractC3632m) && AbstractC3626g.m6749c(0, i8, c3623d.f13144b, c3623d.f13145c)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public final List m6745b() {
        List list = this.f13148n;
        return list == null ? C1157z.f3959m : list;
    }

    @Override // java.lang.CharSequence
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final C3625f subSequence(int i8, int i9) {
        if (i8 > i9) {
            throw new IllegalArgumentException(("start (" + i8 + ") should be less or equal to end (" + i9 + ')').toString());
        }
        String str = this.f13147m;
        if (i8 == 0 && i9 == str.length()) {
            return this;
        }
        String substring = str.substring(i8, i9);
        AbstractC5444k.m9027g(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return new C3625f(substring, AbstractC3626g.m6747a(i8, i9, this.f13148n), AbstractC3626g.m6747a(i8, i9, this.f13149o), AbstractC3626g.m6747a(i8, i9, this.f13150p));
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i8) {
        return this.f13147m.charAt(i8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3625f)) {
            return false;
        }
        C3625f c3625f = (C3625f) obj;
        return AbstractC5444k.m9023c(this.f13147m, c3625f.f13147m) && AbstractC5444k.m9023c(this.f13148n, c3625f.f13148n) && AbstractC5444k.m9023c(this.f13149o, c3625f.f13149o) && AbstractC5444k.m9023c(this.f13150p, c3625f.f13150p);
    }

    public final int hashCode() {
        int hashCode = this.f13147m.hashCode() * 31;
        List list = this.f13148n;
        int hashCode2 = (hashCode + (list != null ? list.hashCode() : 0)) * 31;
        List list2 = this.f13149o;
        int hashCode3 = (hashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List list3 = this.f13150p;
        return hashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f13147m.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f13147m;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [F6.z] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3625f(String str, ArrayList arrayList, int i8) {
        this(str, r3.isEmpty() ? null : r3, null, null);
        ArrayList arrayList2 = (i8 & 2) != 0 ? C1157z.f3959m : arrayList;
    }
}
