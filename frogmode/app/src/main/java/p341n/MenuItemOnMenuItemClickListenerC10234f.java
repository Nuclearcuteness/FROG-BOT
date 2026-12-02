package p341n;

import android.view.MenuItem;
import java.lang.reflect.Method;

/* renamed from: n.f */
/* loaded from: classes3.dex */
public final class MenuItemOnMenuItemClickListenerC10234f implements MenuItem.OnMenuItemClickListener {

    /* renamed from: c */
    public static final Class[] f43636c = {MenuItem.class};

    /* renamed from: a */
    public Object f43637a;

    /* renamed from: b */
    public Method f43638b;

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        Method method = this.f43638b;
        try {
            Class<?> returnType = method.getReturnType();
            Class<?> cls = Boolean.TYPE;
            Object obj = this.f43637a;
            if (returnType == cls) {
                return ((Boolean) method.invoke(obj, menuItem)).booleanValue();
            }
            method.invoke(obj, menuItem);
            return true;
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }
}
