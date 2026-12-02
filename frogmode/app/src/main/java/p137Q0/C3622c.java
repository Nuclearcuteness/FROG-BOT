package p137Q0;

import java.util.ArrayList;
import java.util.List;
import p129P.AbstractC3487a;

/* renamed from: Q0.c */
/* loaded from: classes3.dex */
public final class C3622c implements Appendable {

    /* renamed from: m */
    public final StringBuilder f13138m;

    /* renamed from: n */
    public final ArrayList f13139n;

    /* renamed from: o */
    public final ArrayList f13140o;

    /* renamed from: p */
    public final ArrayList f13141p;

    /* renamed from: q */
    public final ArrayList f13142q;

    public C3622c() {
        this.f13138m = new StringBuilder(16);
        this.f13139n = new ArrayList();
        this.f13140o = new ArrayList();
        this.f13141p = new ArrayList();
        this.f13142q = new ArrayList();
    }

    /* renamed from: a */
    public final void m6738a(C3608D c3608d, int i8, int i9) {
        this.f13139n.add(new C3621b(c3608d, i8, i9, 8));
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence instanceof C3625f) {
            m6739b((C3625f) charSequence);
            return this;
        }
        this.f13138m.append(charSequence);
        return this;
    }

    /* renamed from: b */
    public final void m6739b(C3625f c3625f) {
        StringBuilder sb = this.f13138m;
        int length = sb.length();
        sb.append(c3625f.f13147m);
        List list = c3625f.f13148n;
        if (list != null) {
            int size = list.size();
            for (int i8 = 0; i8 < size; i8++) {
                C3623d c3623d = (C3623d) list.get(i8);
                m6738a((C3608D) c3623d.f13143a, c3623d.f13144b + length, c3623d.f13145c + length);
            }
        }
        List list2 = c3625f.f13149o;
        if (list2 != null) {
            int size2 = list2.size();
            for (int i9 = 0; i9 < size2; i9++) {
                C3623d c3623d2 = (C3623d) list2.get(i9);
                this.f13140o.add(new C3621b((C3640u) c3623d2.f13143a, c3623d2.f13144b + length, c3623d2.f13145c + length, 8));
            }
        }
        List list3 = c3625f.f13150p;
        if (list3 != null) {
            int size3 = list3.size();
            for (int i10 = 0; i10 < size3; i10++) {
                C3623d c3623d3 = (C3623d) list3.get(i10);
                this.f13141p.add(new C3621b(c3623d3.f13143a, c3623d3.f13144b + length, c3623d3.f13145c + length, c3623d3.f13146d));
            }
        }
    }

    /* renamed from: c */
    public final void m6740c(String str) {
        this.f13138m.append(str);
    }

    /* renamed from: d */
    public final void m6741d(int i8) {
        ArrayList arrayList = this.f13142q;
        if (i8 >= arrayList.size()) {
            throw new IllegalStateException((i8 + " should be less than " + arrayList.size()).toString());
        }
        while (arrayList.size() - 1 >= i8) {
            if (arrayList.isEmpty()) {
                throw new IllegalStateException("Nothing to pop.");
            }
            ((C3621b) arrayList.remove(arrayList.size() - 1)).f13136c = this.f13138m.length();
        }
    }

    /* renamed from: e */
    public final int m6742e(C3608D c3608d) {
        C3621b c3621b = new C3621b(c3608d, this.f13138m.length(), 0, 12);
        this.f13142q.add(c3621b);
        this.f13139n.add(c3621b);
        return r5.size() - 1;
    }

    /* renamed from: f */
    public final C3625f m6743f() {
        StringBuilder sb = this.f13138m;
        String sb2 = sb.toString();
        ArrayList arrayList = this.f13139n;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            arrayList2.add(((C3621b) arrayList.get(i8)).m6737a(sb.length()));
        }
        if (arrayList2.isEmpty()) {
            arrayList2 = null;
        }
        ArrayList arrayList3 = this.f13140o;
        ArrayList arrayList4 = new ArrayList(arrayList3.size());
        int size2 = arrayList3.size();
        for (int i9 = 0; i9 < size2; i9++) {
            arrayList4.add(((C3621b) arrayList3.get(i9)).m6737a(sb.length()));
        }
        if (arrayList4.isEmpty()) {
            arrayList4 = null;
        }
        ArrayList arrayList5 = this.f13141p;
        ArrayList arrayList6 = new ArrayList(arrayList5.size());
        int size3 = arrayList5.size();
        for (int i10 = 0; i10 < size3; i10++) {
            arrayList6.add(((C3621b) arrayList5.get(i10)).m6737a(sb.length()));
        }
        return new C3625f(sb2, arrayList2, arrayList4, arrayList6.isEmpty() ? null : arrayList6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.util.List] */
    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i8, int i9) {
        ?? r8;
        List list;
        ?? r12;
        boolean z8 = charSequence instanceof C3625f;
        StringBuilder sb = this.f13138m;
        if (z8) {
            C3625f c3625f = (C3625f) charSequence;
            int length = sb.length();
            sb.append((CharSequence) c3625f.f13147m, i8, i9);
            List m6748b = AbstractC3626g.m6748b(c3625f, i8, i9);
            if (m6748b != null) {
                int size = m6748b.size();
                for (int i10 = 0; i10 < size; i10++) {
                    C3623d c3623d = (C3623d) m6748b.get(i10);
                    m6738a((C3608D) c3623d.f13143a, c3623d.f13144b + length, c3623d.f13145c + length);
                }
            }
            String str = c3625f.f13147m;
            if (i8 == i9 || (r8 = c3625f.f13149o) == 0) {
                r8 = 0;
            } else if (i8 != 0 || i9 < str.length()) {
                ArrayList arrayList = new ArrayList(r8.size());
                int size2 = r8.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    Object obj = r8.get(i11);
                    C3623d c3623d2 = (C3623d) obj;
                    if (AbstractC3626g.m6749c(i8, i9, c3623d2.f13144b, c3623d2.f13145c)) {
                        arrayList.add(obj);
                    }
                }
                r8 = new ArrayList(arrayList.size());
                int size3 = arrayList.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    C3623d c3623d3 = (C3623d) arrayList.get(i12);
                    r8.add(new C3623d(c3623d3.f13143a, AbstractC3487a.m6301E(c3623d3.f13144b, i8, i9) - i8, AbstractC3487a.m6301E(c3623d3.f13145c, i8, i9) - i8));
                }
            }
            if (r8 != 0) {
                int size4 = r8.size();
                for (int i13 = 0; i13 < size4; i13++) {
                    C3623d c3623d4 = (C3623d) r8.get(i13);
                    this.f13140o.add(new C3621b((C3640u) c3623d4.f13143a, c3623d4.f13144b + length, c3623d4.f13145c + length, 8));
                }
            }
            if (i8 == i9 || (r12 = c3625f.f13150p) == 0) {
                list = null;
            } else {
                if (i8 != 0 || i9 < str.length()) {
                    ArrayList arrayList2 = new ArrayList(r12.size());
                    int size5 = r12.size();
                    for (int i14 = 0; i14 < size5; i14++) {
                        Object obj2 = r12.get(i14);
                        C3623d c3623d5 = (C3623d) obj2;
                        if (AbstractC3626g.m6749c(i8, i9, c3623d5.f13144b, c3623d5.f13145c)) {
                            arrayList2.add(obj2);
                        }
                    }
                    r12 = new ArrayList(arrayList2.size());
                    int size6 = arrayList2.size();
                    for (int i15 = 0; i15 < size6; i15++) {
                        C3623d c3623d6 = (C3623d) arrayList2.get(i15);
                        r12.add(new C3623d(c3623d6.f13143a, AbstractC3487a.m6301E(c3623d6.f13144b, i8, i9) - i8, AbstractC3487a.m6301E(c3623d6.f13145c, i8, i9) - i8, c3623d6.f13146d));
                    }
                }
                list = r12;
            }
            if (list != null) {
                int size7 = list.size();
                for (int i16 = 0; i16 < size7; i16++) {
                    C3623d c3623d7 = (C3623d) list.get(i16);
                    this.f13141p.add(new C3621b(c3623d7.f13143a, c3623d7.f13144b + length, c3623d7.f13145c + length, c3623d7.f13146d));
                }
            }
            return this;
        }
        sb.append(charSequence, i8, i9);
        return this;
    }

    public C3622c(C3625f c3625f) {
        this();
        m6739b(c3625f);
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c6) {
        this.f13138m.append(c6);
        return this;
    }
}
