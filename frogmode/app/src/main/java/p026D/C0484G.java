package p026D;

import java.util.Collection;
import java.util.List;
import p035E.AbstractC0678e0;
import p035E.C0672b0;
import p035E.C0676d0;
import p035E.C0702q0;
import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p195W6.C5457x;
import p247c4.C6491A;
import p277g0.AbstractC7354g;
import p277g0.AbstractC7366s;
import p333m0.AbstractC10102f;
import p342n0.C10263v;

/* renamed from: D.G */
/* loaded from: classes3.dex */
public final class C0484G extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f1721n;

    /* renamed from: o */
    public final /* synthetic */ int f1722o;

    /* renamed from: p */
    public final /* synthetic */ Object f1723p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0484G(int i8, Collection collection) {
        super(1);
        this.f1721n = 1;
        this.f1722o = i8;
        this.f1723p = collection;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f1721n) {
            case 0:
                C0672b0 c0672b0 = (C0672b0) obj;
                C0493a c0493a = ((C0488K) this.f1723p).f1734a;
                AbstractC7354g m12742c = AbstractC7366s.m12742c();
                AbstractC7366s.m12746g(m12742c, AbstractC7366s.m12743d(m12742c), m12742c != null ? m12742c.mo12681f() : null);
                int i8 = 0;
                while (true) {
                    c0493a.getClass();
                    if (i8 >= 2) {
                        return C0900B.f3255a;
                    }
                    int i9 = this.f1722o + i8;
                    c0672b0.getClass();
                    long j8 = AbstractC0678e0.f2389a;
                    C0676d0 c0676d0 = c0672b0.f2379b;
                    C6491A c6491a = c0676d0.f2388c;
                    if (c6491a != null) {
                        c0672b0.f2378a.add(new C0702q0(c6491a, i9, j8, c0676d0.f2387b));
                    }
                    i8++;
                }
            case 1:
                return Boolean.valueOf(((List) obj).addAll(this.f1722o, (Collection) this.f1723p));
            default:
                Boolean m16075w0 = AbstractC10102f.m16075w0((C10263v) obj, this.f1722o);
                ((C5457x) this.f1723p).f22113m = m16075w0;
                return Boolean.valueOf(m16075w0 != null ? m16075w0.booleanValue() : false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0484G(Object obj, int i8, int i9) {
        super(1);
        this.f1721n = i9;
        this.f1723p = obj;
        this.f1722o = i8;
    }
}
