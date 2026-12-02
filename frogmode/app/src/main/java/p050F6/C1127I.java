package p050F6;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p195W6.AbstractC5444k;
import p241b7.C6434f;
import p266e7.C7045l;
import p349o.AbstractC10303E;

/* renamed from: F6.I */
/* loaded from: classes.dex */
public final class C1127I extends AbstractC1137f {

    /* renamed from: m */
    public final /* synthetic */ int f3920m = 1;

    /* renamed from: n */
    public final Object f3921n;

    public C1127I(C7045l c7045l) {
        this.f3921n = c7045l;
    }

    @Override // p050F6.AbstractC1132a
    /* renamed from: a */
    public final int mo2237a() {
        switch (this.f3920m) {
            case 0:
                return ((List) this.f3921n).size();
            default:
                return ((C7045l) this.f3921n).f28383a.groupCount() + 1;
        }
    }

    @Override // p050F6.AbstractC1132a, java.util.Collection, java.util.List
    public /* bridge */ boolean contains(Object obj) {
        switch (this.f3920m) {
            case 1:
                if (obj instanceof String) {
                    return super.contains((String) obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.List
    public final Object get(int i8) {
        switch (this.f3920m) {
            case 0:
                if (i8 >= 0 && i8 <= AbstractC1148q.m2344g0(this)) {
                    return ((List) this.f3921n).get(AbstractC1148q.m2344g0(this) - i8);
                }
                StringBuilder m16470x = AbstractC10303E.m16470x("Element index ", i8, " must be in range [");
                m16470x.append(new C6434f(0, AbstractC1148q.m2344g0(this), 1));
                m16470x.append("].");
                throw new IndexOutOfBoundsException(m16470x.toString());
            default:
                String group = ((C7045l) this.f3921n).f28383a.group(i8);
                return group == null ? "" : group;
        }
    }

    @Override // p050F6.AbstractC1137f, java.util.List
    public /* bridge */ int indexOf(Object obj) {
        switch (this.f3920m) {
            case 1:
                if (obj instanceof String) {
                    return super.indexOf((String) obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // p050F6.AbstractC1137f, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        switch (this.f3920m) {
            case 0:
                return new C1126H(this, 0);
            default:
                return super.iterator();
        }
    }

    @Override // p050F6.AbstractC1137f, java.util.List
    public /* bridge */ int lastIndexOf(Object obj) {
        switch (this.f3920m) {
            case 1:
                if (obj instanceof String) {
                    return super.lastIndexOf((String) obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // p050F6.AbstractC1137f, java.util.List
    public ListIterator listIterator() {
        switch (this.f3920m) {
            case 0:
                return new C1126H(this, 0);
            default:
                return super.listIterator();
        }
    }

    @Override // p050F6.AbstractC1137f, java.util.List
    public ListIterator listIterator(int i8) {
        switch (this.f3920m) {
            case 0:
                return new C1126H(this, i8);
            default:
                return super.listIterator(i8);
        }
    }

    public C1127I(List list) {
        AbstractC5444k.m9028h(list, "delegate");
        this.f3921n = list;
    }
}
