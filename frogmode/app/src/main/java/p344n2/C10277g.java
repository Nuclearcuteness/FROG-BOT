package p344n2;

import android.os.SystemClock;
import java.util.List;
import p011B2.InterfaceC0329m;
import p029D2.AbstractC0563d;

/* renamed from: n2.g */
/* loaded from: classes3.dex */
public final class C10277g extends AbstractC0563d {

    /* renamed from: g */
    public int f43770g;

    @Override // p029D2.InterfaceC0583x
    /* renamed from: j */
    public final void mo143j(long j8, long j9, long j10, List list, InterfaceC0329m[] interfaceC0329mArr) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (mo137d(this.f43770g, elapsedRealtime)) {
            for (int i8 = this.f1969b - 1; i8 >= 0; i8--) {
                if (!mo137d(i8, elapsedRealtime)) {
                    this.f43770g = i8;
                    return;
                }
            }
            throw new IllegalStateException();
        }
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: n */
    public final int mo147n() {
        return 0;
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: o */
    public final int mo148o() {
        return this.f43770g;
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: r */
    public final Object mo151r() {
        return null;
    }
}
