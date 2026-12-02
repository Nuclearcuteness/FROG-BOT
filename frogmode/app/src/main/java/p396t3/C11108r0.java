package p396t3;

import android.util.SparseBooleanArray;
import java.util.HashSet;
import p129P.AbstractC3489c;
import p172U1.C4674Z;
import p172U1.C4676a0;
import p172U1.C4707q;
import p301i6.AbstractC8318Q;
import p301i6.C8354n0;

/* renamed from: t3.r0 */
/* loaded from: classes3.dex */
public final class C11108r0 {

    /* renamed from: e */
    public static final C11115t1 f47277e;

    /* renamed from: f */
    public static final C4676a0 f47278f;

    /* renamed from: a */
    public final C11115t1 f47279a;

    /* renamed from: b */
    public final C4676a0 f47280b;

    /* renamed from: c */
    public final AbstractC8318Q f47281c;

    /* renamed from: d */
    public final AbstractC8318Q f47282d;

    static {
        HashSet hashSet = new HashSet();
        C8354n0 c8354n0 = C11112s1.f47297d;
        for (int i8 = 0; i8 < c8354n0.size(); i8++) {
            hashSet.add(new C11112s1(((Integer) c8354n0.get(i8)).intValue()));
        }
        f47277e = new C11115t1(hashSet);
        HashSet hashSet2 = new HashSet();
        C8354n0 c8354n02 = C11112s1.f47298e;
        for (int i9 = 0; i9 < c8354n02.size(); i9++) {
            hashSet2.add(new C11112s1(((Integer) c8354n02.get(i9)).intValue()));
        }
        for (int i10 = 0; i10 < c8354n0.size(); i10++) {
            hashSet2.add(new C11112s1(((Integer) c8354n0.get(i10)).intValue()));
        }
        new C11115t1(hashSet2);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i11 : C4674Z.f18261b) {
            AbstractC3489c.m6426F(!false);
            sparseBooleanArray.append(i11, true);
        }
        AbstractC3489c.m6426F(!false);
        f47278f = new C4676a0(new C4707q(sparseBooleanArray));
    }

    public C11108r0(C11115t1 c11115t1, C4676a0 c4676a0, AbstractC8318Q abstractC8318Q, AbstractC8318Q abstractC8318Q2) {
        this.f47279a = c11115t1;
        this.f47280b = c4676a0;
        this.f47281c = abstractC8318Q;
        this.f47282d = abstractC8318Q2;
    }
}
