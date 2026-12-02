package p185V5;

import android.os.IBinder;
import android.os.IInterface;
import java.lang.reflect.Field;
import p134P5.AbstractC3556s;
import p229a6.AbstractBinderC6024a;
import p349o.AbstractC10303E;

/* renamed from: V5.b */
/* loaded from: classes3.dex */
public final class BinderC5038b extends AbstractBinderC6024a implements InterfaceC5037a {

    /* renamed from: f */
    public final Object f20450f;

    public BinderC5038b(Object obj) {
        super("com.google.android.gms.dynamic.IObjectWrapper", 0);
        this.f20450f = obj;
    }

    /* renamed from: Q1 */
    public static InterfaceC5037a m8218Q1(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
        return queryLocalInterface instanceof InterfaceC5037a ? (InterfaceC5037a) queryLocalInterface : new C5039c(iBinder, "com.google.android.gms.dynamic.IObjectWrapper", 1);
    }

    /* renamed from: R1 */
    public static Object m8219R1(InterfaceC5037a interfaceC5037a) {
        if (interfaceC5037a instanceof BinderC5038b) {
            return ((BinderC5038b) interfaceC5037a).f20450f;
        }
        IBinder asBinder = interfaceC5037a.asBinder();
        Field[] declaredFields = asBinder.getClass().getDeclaredFields();
        Field field = null;
        int i8 = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i8++;
                field = field2;
            }
        }
        if (i8 != 1) {
            throw new IllegalArgumentException(AbstractC10303E.m16467u(declaredFields.length, "Unexpected number of IObjectWrapper declared fields: "));
        }
        AbstractC3556s.m6544e(field);
        if (field.isAccessible()) {
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        field.setAccessible(true);
        try {
            return field.get(asBinder);
        } catch (IllegalAccessException e3) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e3);
        } catch (NullPointerException e8) {
            throw new IllegalArgumentException("Binder object is null.", e8);
        }
    }
}
