package p430x6;

import java.util.HashMap;
import p422w6.AbstractC11834a;
import p422w6.C11835b;

/* renamed from: x6.a */
/* loaded from: classes.dex */
public final class C11899a {

    /* renamed from: a */
    public final double f50301a;

    /* renamed from: b */
    public final double f50302b;

    /* renamed from: c */
    public final HashMap f50303c = new HashMap();

    public C11899a(double d8, double d9) {
        this.f50301a = d8;
        this.f50302b = d9;
    }

    /* renamed from: a */
    public final double m19071a(int i8) {
        HashMap hashMap = this.f50303c;
        Integer valueOf = Integer.valueOf(i8);
        Object obj = hashMap.get(valueOf);
        if (obj == null) {
            obj = Double.valueOf(new C11835b(AbstractC11834a.m19031f(this.f50301a, 200.0d, i8)).f50117c);
            hashMap.put(valueOf, obj);
        }
        return ((Number) obj).doubleValue();
    }
}
