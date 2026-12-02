package p059G6;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p036E1.AbstractC0718c;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5668a;

/* renamed from: G6.e */
/* loaded from: classes.dex */
public final class C1327e extends AbstractC0718c implements Iterator, InterfaceC5668a {

    /* renamed from: q */
    public final /* synthetic */ int f4577q;

    public C1327e(C1329g c1329g, int i8) {
        this.f4577q = i8;
        AbstractC5444k.m9028h(c1329g, "map");
        this.f2508p = c1329g;
        this.f2506n = -1;
        this.f2507o = c1329g.f4589t;
        m1580d();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f4577q) {
            case 0:
                m1579c();
                int i8 = this.f2505m;
                C1329g c1329g = (C1329g) this.f2508p;
                if (i8 >= c1329g.f4587r) {
                    throw new NoSuchElementException();
                }
                this.f2505m = i8 + 1;
                this.f2506n = i8;
                C1328f c1328f = new C1328f(c1329g, i8);
                m1580d();
                return c1328f;
            case 1:
                m1579c();
                int i9 = this.f2505m;
                C1329g c1329g2 = (C1329g) this.f2508p;
                if (i9 >= c1329g2.f4587r) {
                    throw new NoSuchElementException();
                }
                this.f2505m = i9 + 1;
                this.f2506n = i9;
                Object obj = c1329g2.f4582m[i9];
                m1580d();
                return obj;
            default:
                m1579c();
                int i10 = this.f2505m;
                C1329g c1329g3 = (C1329g) this.f2508p;
                if (i10 >= c1329g3.f4587r) {
                    throw new NoSuchElementException();
                }
                this.f2505m = i10 + 1;
                this.f2506n = i10;
                Object[] objArr = c1329g3.f4583n;
                AbstractC5444k.m9025e(objArr);
                Object obj2 = objArr[this.f2506n];
                m1580d();
                return obj2;
        }
    }
}
