package p194W5;

import android.os.Parcel;
import p185V5.BinderC5038b;
import p185V5.InterfaceC5037a;
import p220Z5.AbstractC5843a;
import p229a6.AbstractC6025b;

/* renamed from: W5.i */
/* loaded from: classes3.dex */
public final class C5431i extends AbstractC5843a {
    /* renamed from: R1 */
    public final InterfaceC5037a m9001R1(BinderC5038b binderC5038b, String str, int i8) {
        Parcel m9630k0 = m9630k0();
        AbstractC6025b.m9887c(m9630k0, binderC5038b);
        m9630k0.writeString(str);
        m9630k0.writeInt(i8);
        Parcel m9629W = m9629W(m9630k0, 2);
        InterfaceC5037a m8218Q1 = BinderC5038b.m8218Q1(m9629W.readStrongBinder());
        m9629W.recycle();
        return m8218Q1;
    }

    /* renamed from: S1 */
    public final InterfaceC5037a m9002S1(BinderC5038b binderC5038b, String str, int i8, BinderC5038b binderC5038b2) {
        Parcel m9630k0 = m9630k0();
        AbstractC6025b.m9887c(m9630k0, binderC5038b);
        m9630k0.writeString(str);
        m9630k0.writeInt(i8);
        AbstractC6025b.m9887c(m9630k0, binderC5038b2);
        Parcel m9629W = m9629W(m9630k0, 8);
        InterfaceC5037a m8218Q1 = BinderC5038b.m8218Q1(m9629W.readStrongBinder());
        m9629W.recycle();
        return m8218Q1;
    }

    /* renamed from: T1 */
    public final InterfaceC5037a m9003T1(BinderC5038b binderC5038b, String str, int i8) {
        Parcel m9630k0 = m9630k0();
        AbstractC6025b.m9887c(m9630k0, binderC5038b);
        m9630k0.writeString(str);
        m9630k0.writeInt(i8);
        Parcel m9629W = m9629W(m9630k0, 4);
        InterfaceC5037a m8218Q1 = BinderC5038b.m8218Q1(m9629W.readStrongBinder());
        m9629W.recycle();
        return m8218Q1;
    }

    /* renamed from: U1 */
    public final InterfaceC5037a m9004U1(BinderC5038b binderC5038b, String str, boolean z8, long j8) {
        Parcel m9630k0 = m9630k0();
        AbstractC6025b.m9887c(m9630k0, binderC5038b);
        m9630k0.writeString(str);
        m9630k0.writeInt(z8 ? 1 : 0);
        m9630k0.writeLong(j8);
        Parcel m9629W = m9629W(m9630k0, 7);
        InterfaceC5037a m8218Q1 = BinderC5038b.m8218Q1(m9629W.readStrongBinder());
        m9629W.recycle();
        return m8218Q1;
    }
}
