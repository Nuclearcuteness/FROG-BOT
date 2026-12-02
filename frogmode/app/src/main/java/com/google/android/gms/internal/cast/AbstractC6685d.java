package com.google.android.gms.internal.cast;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
import p049F5.AbstractBinderC1106n;
import p049F5.C1095c;
import p049F5.C1097e;
import p049F5.C1105m;
import p049F5.InterfaceC1107o;
import p083J5.C1930b;
import p185V5.BinderC5038b;
import p194W5.C5424b;
import p194W5.C5425c;

/* renamed from: com.google.android.gms.internal.cast.d */
/* loaded from: classes3.dex */
public abstract class AbstractC6685d {

    /* renamed from: a */
    public static final C1930b f26976a = new C1930b("CastDynamiteModule", null);

    /* renamed from: a */
    public static InterfaceC1107o m11929a(Context context, C1095c c1095c, BinderC6737q binderC6737q, HashMap hashMap) {
        InterfaceC1107o c1105m;
        C6697g m11930b = m11930b(context);
        BinderC5038b binderC5038b = new BinderC5038b(context.getApplicationContext());
        Parcel m9630k0 = m11930b.m9630k0();
        AbstractC6753u.m12047d(m9630k0, binderC5038b);
        AbstractC6753u.m12046c(m9630k0, c1095c);
        AbstractC6753u.m12047d(m9630k0, binderC6737q);
        m9630k0.writeMap(hashMap);
        Parcel m9626D0 = m11930b.m9626D0(m9630k0, 1);
        IBinder readStrongBinder = m9626D0.readStrongBinder();
        int i8 = AbstractBinderC1106n.f3909f;
        if (readStrongBinder == null) {
            c1105m = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            c1105m = queryLocalInterface instanceof InterfaceC1107o ? (InterfaceC1107o) queryLocalInterface : new C1105m(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", 2);
        }
        m9626D0.recycle();
        return c1105m;
    }

    /* renamed from: b */
    public static C6697g m11930b(Context context) {
        try {
            try {
                IBinder iBinder = (IBinder) C5425c.m8884a(C5425c.f22059b, context, "com.google.android.gms.cast.framework.dynamite").f22070a.getClassLoader().loadClass("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl").newInstance();
                if (iBinder == null) {
                    return null;
                }
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
                return queryLocalInterface instanceof C6697g ? (C6697g) queryLocalInterface : new C6697g(iBinder, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", 2);
            } catch (ClassNotFoundException e3) {
                e = e3;
                throw new C5424b("Failed to instantiate module class: ".concat("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl"), e);
            } catch (IllegalAccessException e8) {
                e = e8;
                throw new C5424b("Failed to instantiate module class: ".concat("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl"), e);
            } catch (InstantiationException e9) {
                e = e9;
                throw new C5424b("Failed to instantiate module class: ".concat("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl"), e);
            }
        } catch (C5424b e10) {
            throw new C1097e(e10);
        }
    }
}
