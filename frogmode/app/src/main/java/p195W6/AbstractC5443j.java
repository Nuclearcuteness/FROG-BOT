package p195W6;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: W6.j */
/* loaded from: classes.dex */
public abstract class AbstractC5443j {

    /* renamed from: a */
    public static final Object[] f22105a = new Object[0];

    /* renamed from: a */
    public static final Object[] m9019a(Collection collection) {
        AbstractC5444k.m9028h(collection, "collection");
        int size = collection.size();
        Object[] objArr = f22105a;
        if (size == 0) {
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            return objArr;
        }
        Object[] objArr2 = new Object[size];
        int i8 = 0;
        while (true) {
            int i9 = i8 + 1;
            objArr2[i8] = it.next();
            if (i9 >= objArr2.length) {
                if (!it.hasNext()) {
                    return objArr2;
                }
                int i10 = ((i9 * 3) + 1) >>> 1;
                if (i10 <= i9) {
                    i10 = 2147483645;
                    if (i9 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArr2 = Arrays.copyOf(objArr2, i10);
                AbstractC5444k.m9027g(objArr2, "copyOf(...)");
            } else if (!it.hasNext()) {
                Object[] copyOf = Arrays.copyOf(objArr2, i9);
                AbstractC5444k.m9027g(copyOf, "copyOf(...)");
                return copyOf;
            }
            i8 = i9;
        }
    }

    /* renamed from: b */
    public static final Object[] m9020b(Collection collection, Object[] objArr) {
        Object[] objArr2;
        AbstractC5444k.m9028h(collection, "collection");
        objArr.getClass();
        int size = collection.size();
        int i8 = 0;
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                if (size <= objArr.length) {
                    objArr2 = objArr;
                } else {
                    Object newInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
                    AbstractC5444k.m9026f(newInstance, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                    objArr2 = (Object[]) newInstance;
                }
                while (true) {
                    int i9 = i8 + 1;
                    objArr2[i8] = it.next();
                    if (i9 >= objArr2.length) {
                        if (!it.hasNext()) {
                            return objArr2;
                        }
                        int i10 = ((i9 * 3) + 1) >>> 1;
                        if (i10 <= i9) {
                            i10 = 2147483645;
                            if (i9 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArr2 = Arrays.copyOf(objArr2, i10);
                        AbstractC5444k.m9027g(objArr2, "copyOf(...)");
                    } else if (!it.hasNext()) {
                        if (objArr2 == objArr) {
                            objArr[i9] = null;
                            return objArr;
                        }
                        Object[] copyOf = Arrays.copyOf(objArr2, i9);
                        AbstractC5444k.m9027g(copyOf, "copyOf(...)");
                        return copyOf;
                    }
                    i8 = i9;
                }
            } else if (objArr.length > 0) {
                objArr[0] = null;
            }
        } else if (objArr.length > 0) {
            objArr[0] = null;
            return objArr;
        }
        return objArr;
    }
}
