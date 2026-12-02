package p085J7;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p195W6.AbstractC5444k;

/* renamed from: J7.i */
/* loaded from: classes3.dex */
public final class C1962i implements InvocationHandler {

    /* renamed from: a */
    public final ArrayList f7082a;

    /* renamed from: b */
    public boolean f7083b;

    /* renamed from: c */
    public String f7084c;

    public C1962i(ArrayList arrayList) {
        this.f7082a = arrayList;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        AbstractC5444k.m9028h(obj, "proxy");
        AbstractC5444k.m9028h(method, "method");
        if (objArr == null) {
            objArr = new Object[0];
        }
        String name = method.getName();
        Class<?> returnType = method.getReturnType();
        if (AbstractC5444k.m9023c(name, "supports") && AbstractC5444k.m9023c(Boolean.TYPE, returnType)) {
            return Boolean.TRUE;
        }
        if (AbstractC5444k.m9023c(name, "unsupported") && AbstractC5444k.m9023c(Void.TYPE, returnType)) {
            this.f7083b = true;
            return null;
        }
        boolean m9023c = AbstractC5444k.m9023c(name, "protocols");
        ArrayList arrayList = this.f7082a;
        if (m9023c && objArr.length == 0) {
            return arrayList;
        }
        if ((AbstractC5444k.m9023c(name, "selectProtocol") || AbstractC5444k.m9023c(name, "select")) && String.class.equals(returnType) && objArr.length == 1) {
            Object obj2 = objArr[0];
            if (obj2 instanceof List) {
                AbstractC5444k.m9026f(obj2, "null cannot be cast to non-null type kotlin.collections.List<*>");
                List list = (List) obj2;
                int size = list.size();
                if (size >= 0) {
                    int i8 = 0;
                    while (true) {
                        Object obj3 = list.get(i8);
                        AbstractC5444k.m9026f(obj3, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj3;
                        if (!arrayList.contains(str)) {
                            if (i8 == size) {
                                break;
                            }
                            i8++;
                        } else {
                            this.f7084c = str;
                            return str;
                        }
                    }
                }
                String str2 = (String) arrayList.get(0);
                this.f7084c = str2;
                return str2;
            }
        }
        if ((!AbstractC5444k.m9023c(name, "protocolSelected") && !AbstractC5444k.m9023c(name, "selected")) || objArr.length != 1) {
            return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
        }
        Object obj4 = objArr[0];
        AbstractC5444k.m9026f(obj4, "null cannot be cast to non-null type kotlin.String");
        this.f7084c = (String) obj4;
        return null;
    }
}
