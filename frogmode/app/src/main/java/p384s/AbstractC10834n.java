package p384s;

import java.lang.reflect.Array;

/* renamed from: s.n */
/* loaded from: classes3.dex */
public abstract class AbstractC10834n {

    /* renamed from: a */
    public static final Object f46060a = new Object();

    /* renamed from: b */
    public static final Object[] f46061b = new Object[0];

    /* renamed from: b */
    public static Object[] m17401b(int i8, Object[] objArr) {
        if (objArr.length < i8) {
            return (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i8);
        }
        if (objArr.length > i8) {
            objArr[i8] = null;
        }
        return objArr;
    }
}
