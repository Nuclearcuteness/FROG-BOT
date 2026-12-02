package p425x0;

import com.google.android.gms.internal.cast.AbstractC6569A;
import p070I0.C1660z;

/* renamed from: x0.b */
/* loaded from: classes.dex */
public final class C11885b implements InterfaceC11884a {

    /* renamed from: a */
    public final C1660z f50225a;

    public C11885b(C1660z c1660z) {
        this.f50225a = c1660z;
    }

    /* renamed from: a */
    public final void m19065a(int i8) {
        boolean m11634M = AbstractC6569A.m11634M(i8, 0);
        C1660z c1660z = this.f50225a;
        if (m11634M) {
            c1660z.performHapticFeedback(0);
        } else if (AbstractC6569A.m11634M(i8, 9)) {
            c1660z.performHapticFeedback(9);
        }
    }
}
