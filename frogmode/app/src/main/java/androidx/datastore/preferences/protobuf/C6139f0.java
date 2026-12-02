package androidx.datastore.preferences.protobuf;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import p384s.C10823c;
import p384s.C10825e;

/* renamed from: androidx.datastore.preferences.protobuf.f0 */
/* loaded from: classes3.dex */
public class C6139f0 extends AbstractSet {

    /* renamed from: m */
    public final /* synthetic */ int f24689m;

    /* renamed from: n */
    public final /* synthetic */ Map f24690n;

    public /* synthetic */ C6139f0(int i8, Map map) {
        this.f24689m = i8;
        this.f24690n = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        switch (this.f24689m) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                if (contains(entry)) {
                    return false;
                }
                ((C6133c0) this.f24690n).put((Comparable) entry.getKey(), entry.getValue());
                return true;
            default:
                return super.add(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        switch (this.f24689m) {
            case 0:
                ((C6133c0) this.f24690n).clear();
                break;
            default:
                super.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        switch (this.f24689m) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = ((C6133c0) this.f24690n).get(entry.getKey());
                Object value = entry.getValue();
                return obj2 == value || (obj2 != null && obj2.equals(value));
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        switch (this.f24689m) {
            case 0:
                return new C6137e0((C6133c0) this.f24690n);
            default:
                return new C10823c((C10825e) this.f24690n);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        switch (this.f24689m) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                if (!contains(entry)) {
                    return false;
                }
                ((C6133c0) this.f24690n).remove(entry.getKey());
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f24689m) {
            case 0:
                return ((C6133c0) this.f24690n).size();
            default:
                return ((C10825e) this.f24690n).f46025o;
        }
    }
}
