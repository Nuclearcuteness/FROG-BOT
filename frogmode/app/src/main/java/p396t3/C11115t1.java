package p396t3;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashSet;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p301i6.AbstractC8323W;
import p304j$.util.Objects;

/* renamed from: t3.t1 */
/* loaded from: classes3.dex */
public final class C11115t1 {

    /* renamed from: b */
    public static final C11115t1 f47314b = new C11115t1(new HashSet());

    /* renamed from: c */
    public static final String f47315c;

    /* renamed from: a */
    public final AbstractC8323W f47316a;

    static {
        String str = AbstractC5617G.f22445a;
        f47315c = Integer.toString(0, 36);
    }

    public C11115t1(HashSet hashSet) {
        this.f47316a = AbstractC8323W.m13942p(hashSet);
    }

    /* renamed from: a */
    public static C11115t1 m18370a(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f47315c);
        if (parcelableArrayList == null) {
            AbstractC5622e.m9364k("SessionCommands", "Missing commands. Creating an empty SessionCommands");
            return f47314b;
        }
        HashSet hashSet = new HashSet();
        for (int i8 = 0; i8 < parcelableArrayList.size(); i8++) {
            hashSet.add(C11112s1.m18367a((Bundle) parcelableArrayList.get(i8)));
        }
        return new C11115t1(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C11115t1) {
            return this.f47316a.equals(((C11115t1) obj).f47316a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f47316a);
    }
}
