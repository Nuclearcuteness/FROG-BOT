package com.google.android.gms.internal.cast;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p049F5.AbstractBinderC1109q;
import p049F5.AbstractBinderC1113u;
import p049F5.AbstractBinderC1116x;
import p049F5.BinderC1085A;
import p049F5.C1095c;
import p049F5.C1108p;
import p049F5.C1112t;
import p049F5.C1115w;
import p049F5.InterfaceC1110r;
import p049F5.InterfaceC1114v;
import p049F5.InterfaceC1117y;
import p067H5.AbstractBinderC1477d;
import p067H5.C1476c;
import p067H5.InterfaceC1478e;
import p185V5.BinderC5038b;
import p185V5.InterfaceC5037a;
import p220Z5.AbstractC5843a;

/* renamed from: com.google.android.gms.internal.cast.g */
/* loaded from: classes3.dex */
public final class C6697g extends AbstractC5843a {
    /* renamed from: R1 */
    public final InterfaceC1110r m11990R1(C1095c c1095c, InterfaceC5037a interfaceC5037a, BinderC1085A binderC1085A) {
        InterfaceC1110r c1108p;
        Parcel m9630k0 = m9630k0();
        AbstractC6753u.m12046c(m9630k0, c1095c);
        AbstractC6753u.m12047d(m9630k0, interfaceC5037a);
        AbstractC6753u.m12047d(m9630k0, binderC1085A);
        Parcel m9626D0 = m9626D0(m9630k0, 3);
        IBinder readStrongBinder = m9626D0.readStrongBinder();
        int i8 = AbstractBinderC1109q.f3910f;
        if (readStrongBinder == null) {
            c1108p = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            c1108p = queryLocalInterface instanceof InterfaceC1110r ? (InterfaceC1110r) queryLocalInterface : new C1108p(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", 2);
        }
        m9626D0.recycle();
        return c1108p;
    }

    /* renamed from: S1 */
    public final InterfaceC1114v m11991S1(BinderC5038b binderC5038b, InterfaceC5037a interfaceC5037a, InterfaceC5037a interfaceC5037a2) {
        InterfaceC1114v c1112t;
        Parcel m9630k0 = m9630k0();
        AbstractC6753u.m12047d(m9630k0, binderC5038b);
        AbstractC6753u.m12047d(m9630k0, interfaceC5037a);
        AbstractC6753u.m12047d(m9630k0, interfaceC5037a2);
        Parcel m9626D0 = m9626D0(m9630k0, 5);
        IBinder readStrongBinder = m9626D0.readStrongBinder();
        int i8 = AbstractBinderC1113u.f3911f;
        if (readStrongBinder == null) {
            c1112t = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            c1112t = queryLocalInterface instanceof InterfaceC1114v ? (InterfaceC1114v) queryLocalInterface : new C1112t(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", 2);
        }
        m9626D0.recycle();
        return c1112t;
    }

    /* renamed from: T1 */
    public final InterfaceC1117y m11992T1(String str, String str2, BinderC1085A binderC1085A) {
        InterfaceC1117y c1115w;
        Parcel m9630k0 = m9630k0();
        m9630k0.writeString(str);
        m9630k0.writeString(str2);
        AbstractC6753u.m12047d(m9630k0, binderC1085A);
        Parcel m9626D0 = m9626D0(m9630k0, 2);
        IBinder readStrongBinder = m9626D0.readStrongBinder();
        int i8 = AbstractBinderC1116x.f3912f;
        if (readStrongBinder == null) {
            c1115w = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            c1115w = queryLocalInterface instanceof InterfaceC1117y ? (InterfaceC1117y) queryLocalInterface : new C1115w(readStrongBinder, "com.google.android.gms.cast.framework.ISession", 2);
        }
        m9626D0.recycle();
        return c1115w;
    }

    /* renamed from: U1 */
    public final InterfaceC1478e m11993U1(BinderC5038b binderC5038b, BinderC1085A binderC1085A, int i8, int i9) {
        InterfaceC1478e c1476c;
        Parcel m9630k0 = m9630k0();
        AbstractC6753u.m12047d(m9630k0, binderC5038b);
        AbstractC6753u.m12047d(m9630k0, binderC1085A);
        m9630k0.writeInt(i8);
        m9630k0.writeInt(i9);
        m9630k0.writeInt(0);
        m9630k0.writeLong(2097152L);
        m9630k0.writeInt(5);
        m9630k0.writeInt(333);
        m9630k0.writeInt(10000);
        Parcel m9626D0 = m9626D0(m9630k0, 6);
        IBinder readStrongBinder = m9626D0.readStrongBinder();
        int i10 = AbstractBinderC1477d.f5151f;
        if (readStrongBinder == null) {
            c1476c = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            c1476c = queryLocalInterface instanceof InterfaceC1478e ? (InterfaceC1478e) queryLocalInterface : new C1476c(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", 2);
        }
        m9626D0.recycle();
        return c1476c;
    }

    /* renamed from: V1 */
    public final InterfaceC1478e m11994V1(BinderC5038b binderC5038b, BinderC5038b binderC5038b2, BinderC1085A binderC1085A, int i8, int i9) {
        InterfaceC1478e c1476c;
        Parcel m9630k0 = m9630k0();
        AbstractC6753u.m12047d(m9630k0, binderC5038b);
        AbstractC6753u.m12047d(m9630k0, binderC5038b2);
        AbstractC6753u.m12047d(m9630k0, binderC1085A);
        m9630k0.writeInt(i8);
        m9630k0.writeInt(i9);
        m9630k0.writeInt(0);
        m9630k0.writeLong(2097152L);
        m9630k0.writeInt(5);
        m9630k0.writeInt(333);
        m9630k0.writeInt(10000);
        Parcel m9626D0 = m9626D0(m9630k0, 7);
        IBinder readStrongBinder = m9626D0.readStrongBinder();
        int i10 = AbstractBinderC1477d.f5151f;
        if (readStrongBinder == null) {
            c1476c = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            c1476c = queryLocalInterface instanceof InterfaceC1478e ? (InterfaceC1478e) queryLocalInterface : new C1476c(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", 2);
        }
        m9626D0.recycle();
        return c1476c;
    }
}
