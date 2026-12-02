package p205X7;

import p187V7.AbstractC5065q;
import p187V7.C5060l;

/* renamed from: X7.e */
/* loaded from: classes3.dex */
public final class C5682e extends AbstractC5699v {
    public C5682e(int i8) {
        super(i8);
    }

    @Override // p205X7.AbstractC5699v
    /* renamed from: a */
    public final AbstractC5065q mo9479a(int i8) {
        return (C5060l) super.mo9479a(i8);
    }

    @Override // p205X7.AbstractC5699v
    /* renamed from: b */
    public final C5682e mo9480b() {
        int size = size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = get(i8);
            i8++;
            ((AbstractC5065q) obj).m8286H();
        }
        return this;
    }

    @Override // java.util.ArrayList
    public final Object clone() {
        C5682e c5682e = new C5682e(size());
        int size = size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = get(i8);
            i8++;
            c5682e.add(((C5060l) obj).mo8241n());
        }
        return c5682e;
    }

    @Override // p205X7.AbstractC5699v
    /* renamed from: h */
    public final AbstractC5065q mo9481h(int i8, AbstractC5065q abstractC5065q) {
        return (C5060l) super.mo9481h(i8, (C5060l) abstractC5065q);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final Object remove(int i8) {
        return (C5060l) super.mo9479a(i8);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final Object set(int i8, Object obj) {
        return (C5060l) super.mo9481h(i8, (C5060l) obj);
    }
}
