package p109M4;

import java.util.Iterator;
import p050F6.InterfaceC1121C;
import p166T3.C4494J;
import p193W4.C5318Y;

/* renamed from: M4.m0 */
/* loaded from: classes3.dex */
public final class C3055m0 implements InterfaceC1121C {

    /* renamed from: m */
    public final /* synthetic */ int f11006m;

    /* renamed from: n */
    public final /* synthetic */ Iterable f11007n;

    public /* synthetic */ C3055m0(Iterable iterable, int i8) {
        this.f11006m = i8;
        this.f11007n = iterable;
    }

    @Override // p050F6.InterfaceC1121C
    /* renamed from: b */
    public final Object mo1050b(Object obj) {
        switch (this.f11006m) {
            case 0:
                return ((C4494J) obj).f17397b.name();
            default:
                return ((C5318Y) obj).m8810b();
        }
    }

    @Override // p050F6.InterfaceC1121C
    /* renamed from: f */
    public final Iterator mo1051f() {
        switch (this.f11006m) {
        }
        return this.f11007n.iterator();
    }
}
