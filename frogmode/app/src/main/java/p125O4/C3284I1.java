package p125O4;

import android.support.v4.media.session.C6062z;
import java.util.function.BiFunction;
import java.util.function.Function;
import p093K6.C2715b;
import p186V6.InterfaceC5044e;
import p300i5.C8097f6;
import p304j$.util.function.BiFunction$CC;
import p329l5.C9912j5;
import p437y4.C12144J1;
import p437y4.C12150L1;
import p437y4.C12156N1;
import p437y4.C12159O1;

/* renamed from: O4.I1 */
/* loaded from: classes.dex */
public final /* synthetic */ class C3284I1 implements BiFunction {

    /* renamed from: a */
    public final /* synthetic */ int f11828a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC5044e f11829b;

    public /* synthetic */ C3284I1(InterfaceC5044e interfaceC5044e, int i8) {
        this.f11828a = i8;
        this.f11829b = interfaceC5044e;
    }

    public final /* synthetic */ BiFunction andThen(Function function) {
        int i8 = this.f11828a;
        return BiFunction$CC.$default$andThen(this, function);
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        switch (this.f11828a) {
            case 0:
                return C6062z.m10067a((C2715b) this.f11829b, obj, obj2);
            case 1:
                return C12144J1.m19368a((C8097f6) this.f11829b, obj, obj2);
            case 2:
                return (C12156N1) ((C9912j5) this.f11829b).mo3i(obj, obj2);
            default:
                return (C12159O1) ((C12150L1) this.f11829b).mo3i(obj, obj2);
        }
    }
}
