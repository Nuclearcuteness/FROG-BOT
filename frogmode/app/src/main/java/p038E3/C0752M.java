package p038E3;

import android.util.SparseArray;
import java.util.Set;

/* renamed from: E3.M */
/* loaded from: classes3.dex */
public final class C0752M {

    /* renamed from: a */
    public SparseArray f2625a;

    /* renamed from: b */
    public int f2626b;

    /* renamed from: c */
    public Set f2627c;

    /* renamed from: a */
    public final C0751L m1691a(int i8) {
        SparseArray sparseArray = this.f2625a;
        C0751L c0751l = (C0751L) sparseArray.get(i8);
        if (c0751l != null) {
            return c0751l;
        }
        C0751L c0751l2 = new C0751L();
        sparseArray.put(i8, c0751l2);
        return c0751l2;
    }
}
