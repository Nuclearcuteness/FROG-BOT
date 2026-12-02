package p234b0;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import p050F6.AbstractC1141j;
import p050F6.C1150s;
import p059G6.C1327e;
import p059G6.C1329g;
import p195W6.AbstractC5444k;

/* renamed from: b0.g */
/* loaded from: classes3.dex */
public final class C6286g extends AbstractC1141j {

    /* renamed from: m */
    public final /* synthetic */ int f25458m;

    /* renamed from: n */
    public final Object f25459n;

    public /* synthetic */ C6286g(int i8, Object obj) {
        this.f25458m = i8;
        this.f25459n = obj;
    }

    @Override // p050F6.AbstractC1141j
    /* renamed from: a */
    public final int mo2248a() {
        switch (this.f25458m) {
            case 0:
                C6284e c6284e = (C6284e) this.f25459n;
                c6284e.getClass();
                return c6284e.f25453r;
            case 1:
                C6284e c6284e2 = (C6284e) this.f25459n;
                c6284e2.getClass();
                return c6284e2.f25453r;
            default:
                return ((C1329g) this.f25459n).f4590u;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f25458m) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection collection) {
        switch (this.f25458m) {
            case 2:
                AbstractC5444k.m9028h(collection, "elements");
                throw new UnsupportedOperationException();
            default:
                return super.addAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f25458m) {
            case 0:
                ((C6284e) this.f25459n).clear();
                break;
            case 1:
                ((C6284e) this.f25459n).clear();
                break;
            default:
                ((C1329g) this.f25459n).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f25458m) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if ((entry != null ? entry : null) == null) {
                    return false;
                }
                Object key = entry.getKey();
                C6284e c6284e = (C6284e) this.f25459n;
                Object obj2 = c6284e.get(key);
                return obj2 != null ? obj2.equals(entry.getValue()) : entry.getValue() == null && c6284e.containsKey(entry.getKey());
            case 1:
                return ((C6284e) this.f25459n).containsKey(obj);
            default:
                return ((C1329g) this.f25459n).containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        switch (this.f25458m) {
            case 2:
                return ((C1329g) this.f25459n).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f25458m) {
            case 0:
                return new C1150s((C6284e) this.f25459n);
            case 1:
                AbstractC6295p[] abstractC6295pArr = new AbstractC6295p[8];
                for (int i8 = 0; i8 < 8; i8++) {
                    abstractC6295pArr[i8] = new C6297r(0);
                }
                return new C6287h((C6284e) this.f25459n, abstractC6295pArr);
            default:
                C1329g c1329g = (C1329g) this.f25459n;
                c1329g.getClass();
                return new C1327e(c1329g, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f25458m) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if ((entry != null ? entry : null) != null) {
                    return ((C6284e) this.f25459n).remove(entry.getKey(), entry.getValue());
                }
                return false;
            case 1:
                C6284e c6284e = (C6284e) this.f25459n;
                if (!c6284e.containsKey(obj)) {
                    return false;
                }
                c6284e.remove(obj);
                return true;
            default:
                C1329g c1329g = (C1329g) this.f25459n;
                c1329g.m2805d();
                int m2810i = c1329g.m2810i(obj);
                if (m2810i < 0) {
                    return false;
                }
                c1329g.m2814m(m2810i);
                return true;
        }
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        switch (this.f25458m) {
            case 2:
                AbstractC5444k.m9028h(collection, "elements");
                ((C1329g) this.f25459n).m2805d();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        switch (this.f25458m) {
            case 2:
                AbstractC5444k.m9028h(collection, "elements");
                ((C1329g) this.f25459n).m2805d();
                return super.retainAll(collection);
            default:
                return super.retainAll(collection);
        }
    }
}
