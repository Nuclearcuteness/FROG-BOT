package p172U1;

import android.os.Bundle;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;

/* renamed from: U1.a0 */
/* loaded from: classes3.dex */
public final class C4676a0 {

    /* renamed from: b */
    public static final C4676a0 f18285b;

    /* renamed from: c */
    public static final String f18286c;

    /* renamed from: a */
    public final C4707q f18287a;

    static {
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        AbstractC3489c.m6426F(!false);
        f18285b = new C4676a0(new C4707q(sparseBooleanArray));
        String str = AbstractC5617G.f22445a;
        f18286c = Integer.toString(0, 36);
    }

    public C4676a0(C4707q c4707q) {
        this.f18287a = c4707q;
    }

    /* renamed from: b */
    public static C4676a0 m7754b(Bundle bundle) {
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(f18286c);
        if (integerArrayList == null) {
            return f18285b;
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i8 = 0; i8 < integerArrayList.size(); i8++) {
            int intValue = integerArrayList.get(i8).intValue();
            AbstractC3489c.m6426F(!false);
            sparseBooleanArray.append(intValue, true);
        }
        AbstractC3489c.m6426F(!false);
        return new C4676a0(new C4707q(sparseBooleanArray));
    }

    /* renamed from: a */
    public final boolean m7755a(int i8) {
        return this.f18287a.f18446a.get(i8);
    }

    /* renamed from: c */
    public final Bundle m7756c() {
        Bundle bundle = new Bundle();
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i8 = 0;
        while (true) {
            C4707q c4707q = this.f18287a;
            if (i8 >= c4707q.f18446a.size()) {
                bundle.putIntegerArrayList(f18286c, arrayList);
                return bundle;
            }
            arrayList.add(Integer.valueOf(c4707q.m7799b(i8)));
            i8++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4676a0) {
            return this.f18287a.equals(((C4676a0) obj).f18287a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f18287a.hashCode();
    }
}
