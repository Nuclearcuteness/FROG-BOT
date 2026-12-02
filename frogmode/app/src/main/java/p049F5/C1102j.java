package p049F5;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.AbstractC6753u;
import com.google.android.gms.internal.cast.C6642S1;
import com.google.android.gms.internal.cast.C6676a3;
import p003A2.C0047P;
import p007A7.C0178b;
import p058G5.C1305h;

/* renamed from: F5.j */
/* loaded from: classes3.dex */
public final class C1102j {

    /* renamed from: a */
    public final /* synthetic */ C1096d f3905a;

    public C1102j(C1096d c1096d) {
        this.f3905a = c1096d;
    }

    /* renamed from: a */
    public final void m2220a() {
        C1096d c1096d = this.f3905a;
        if (c1096d.f3891e == null) {
            return;
        }
        try {
            C1305h c1305h = c1096d.f3896j;
            if (c1305h != null) {
                c1305h.m2772t();
            }
            C1108p c1108p = (C1108p) c1096d.f3891e;
            Parcel m9630k0 = c1108p.m9630k0();
            int i8 = AbstractC6753u.f27176a;
            m9630k0.writeInt(0);
            c1108p.m9627P1(m9630k0, 1);
        } catch (RemoteException e3) {
            C1096d.f3888m.m3976a(e3, "Unable to call %s on %s.", "onConnected", InterfaceC1110r.class.getSimpleName());
        }
        C6642S1 c6642s1 = c1096d.f3898l;
        if (c6642s1 != null) {
            C0178b.m427A(c6642s1.f26882m, new C6676a3(new C0047P(3, 8)));
        }
    }
}
