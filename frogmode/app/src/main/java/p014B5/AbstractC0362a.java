package p014B5;

import android.util.SparseArray;
import java.util.HashMap;
import p347n5.EnumC10297c;
import p349o.AbstractC10303E;

/* renamed from: B5.a */
/* loaded from: classes3.dex */
public abstract class AbstractC0362a {

    /* renamed from: a */
    public static final SparseArray f1242a = new SparseArray();

    /* renamed from: b */
    public static final HashMap f1243b;

    static {
        HashMap hashMap = new HashMap();
        f1243b = hashMap;
        hashMap.put(EnumC10297c.f43957m, 0);
        hashMap.put(EnumC10297c.f43958n, 1);
        hashMap.put(EnumC10297c.f43959o, 2);
        for (EnumC10297c enumC10297c : hashMap.keySet()) {
            f1242a.append(((Integer) f1243b.get(enumC10297c)).intValue(), enumC10297c);
        }
    }

    /* renamed from: a */
    public static int m865a(EnumC10297c enumC10297c) {
        Integer num = (Integer) f1243b.get(enumC10297c);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + enumC10297c);
    }

    /* renamed from: b */
    public static EnumC10297c m866b(int i8) {
        EnumC10297c enumC10297c = (EnumC10297c) f1242a.get(i8);
        if (enumC10297c != null) {
            return enumC10297c;
        }
        throw new IllegalArgumentException(AbstractC10303E.m16467u(i8, "Unknown Priority for value "));
    }
}
