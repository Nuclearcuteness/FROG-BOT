package p223a0;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import p050F6.AbstractC1145n;
import p129P.AbstractC3487a;
import p195W6.AbstractC5444k;

/* renamed from: a0.j */
/* loaded from: classes.dex */
public final class C5862j extends AbstractC5855c {

    /* renamed from: n */
    public static final C5862j f23101n = new C5862j(new Object[0]);

    /* renamed from: m */
    public final Object[] f23102m;

    public C5862j(Object[] objArr) {
        this.f23102m = objArr;
    }

    @Override // p050F6.AbstractC1132a
    /* renamed from: a */
    public final int mo2237a() {
        return this.f23102m.length;
    }

    @Override // java.util.List
    public final Object get(int i8) {
        AbstractC3487a.m6351r(i8, mo2237a());
        return this.f23102m[i8];
    }

    @Override // p223a0.AbstractC5855c
    /* renamed from: h */
    public final AbstractC5855c mo9688h(int i8, Object obj) {
        Object[] objArr = this.f23102m;
        AbstractC3487a.m6354u(i8, objArr.length);
        if (i8 == objArr.length) {
            return mo9689j(obj);
        }
        if (objArr.length < 32) {
            Object[] objArr2 = new Object[objArr.length + 1];
            AbstractC1145n.m2269c0(0, i8, 6, objArr, objArr2);
            AbstractC1145n.m2266Z(i8 + 1, i8, objArr.length, objArr, objArr2);
            objArr2[i8] = obj;
            return new C5862j(objArr2);
        }
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        AbstractC5444k.m9027g(copyOf, "copyOf(this, size)");
        AbstractC1145n.m2266Z(i8 + 1, i8, objArr.length - 1, objArr, copyOf);
        copyOf[i8] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = objArr[31];
        return new C5857e(objArr.length + 1, 0, copyOf, objArr3);
    }

    @Override // p050F6.AbstractC1137f, java.util.List
    public final int indexOf(Object obj) {
        return AbstractC1145n.m2279m0(this.f23102m, obj);
    }

    @Override // p223a0.AbstractC5855c
    /* renamed from: j */
    public final AbstractC5855c mo9689j(Object obj) {
        Object[] objArr = this.f23102m;
        if (objArr.length >= 32) {
            Object[] objArr2 = new Object[32];
            objArr2[0] = obj;
            return new C5857e(objArr.length + 1, 0, objArr, objArr2);
        }
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length + 1);
        AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
        copyOf[objArr.length] = obj;
        return new C5862j(copyOf);
    }

    @Override // p223a0.AbstractC5855c
    /* renamed from: k */
    public final AbstractC5855c mo9690k(Collection collection) {
        Object[] objArr = this.f23102m;
        if (collection.size() + objArr.length > 32) {
            C5858f mo9691l = mo9691l();
            mo9691l.addAll(collection);
            return mo9691l.m9718j();
        }
        Object[] copyOf = Arrays.copyOf(objArr, collection.size() + objArr.length);
        AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
        int length = objArr.length;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            copyOf[length] = it.next();
            length++;
        }
        return new C5862j(copyOf);
    }

    @Override // p223a0.AbstractC5855c
    /* renamed from: l */
    public final C5858f mo9691l() {
        return new C5858f(this, null, this.f23102m, 0);
    }

    @Override // p050F6.AbstractC1137f, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr = this.f23102m;
        AbstractC5444k.m9028h(objArr, "<this>");
        if (obj == null) {
            int length = objArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i8 = length - 1;
                    if (objArr[length] == null) {
                        return length;
                    }
                    if (i8 < 0) {
                        break;
                    }
                    length = i8;
                }
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i9 = length2 - 1;
                    if (obj.equals(objArr[length2])) {
                        return length2;
                    }
                    if (i9 < 0) {
                        break;
                    }
                    length2 = i9;
                }
            }
        }
        return -1;
    }

    @Override // p050F6.AbstractC1137f, java.util.List
    public final ListIterator listIterator(int i8) {
        Object[] objArr = this.f23102m;
        AbstractC3487a.m6354u(i8, objArr.length);
        return new C5856d(objArr, i8, objArr.length);
    }

    @Override // p223a0.AbstractC5855c
    /* renamed from: m */
    public final AbstractC5855c mo9692m(C5854b c5854b) {
        Object[] objArr = this.f23102m;
        int length = objArr.length;
        int length2 = objArr.length;
        Object[] objArr2 = objArr;
        boolean z8 = false;
        for (int i8 = 0; i8 < length2; i8++) {
            Object obj = objArr[i8];
            if (((Boolean) c5854b.mo350c(obj)).booleanValue()) {
                if (!z8) {
                    objArr2 = Arrays.copyOf(objArr, objArr.length);
                    AbstractC5444k.m9027g(objArr2, "copyOf(this, size)");
                    z8 = true;
                    length = i8;
                }
            } else if (z8) {
                objArr2[length] = obj;
                length++;
            }
        }
        return length == objArr.length ? this : length == 0 ? f23101n : new C5862j(AbstractC1145n.m2272f0(objArr2, 0, length));
    }

    @Override // p223a0.AbstractC5855c
    /* renamed from: n */
    public final AbstractC5855c mo9693n(int i8) {
        Object[] objArr = this.f23102m;
        AbstractC3487a.m6351r(i8, objArr.length);
        if (objArr.length == 1) {
            return f23101n;
        }
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length - 1);
        AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
        AbstractC1145n.m2266Z(i8, i8 + 1, objArr.length, objArr, copyOf);
        return new C5862j(copyOf);
    }

    @Override // p223a0.AbstractC5855c
    /* renamed from: o */
    public final AbstractC5855c mo9694o(int i8, Object obj) {
        Object[] objArr = this.f23102m;
        AbstractC3487a.m6351r(i8, objArr.length);
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        AbstractC5444k.m9027g(copyOf, "copyOf(this, size)");
        copyOf[i8] = obj;
        return new C5862j(copyOf);
    }
}
