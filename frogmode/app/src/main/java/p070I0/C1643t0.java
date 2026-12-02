package p070I0;

import android.graphics.Matrix;
import android.view.View;
import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p195W6.AbstractC5445l;

/* renamed from: I0.t0 */
/* loaded from: classes.dex */
public final class C1643t0 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: o */
    public static final C1643t0 f5706o = new C1643t0(2, 0);

    /* renamed from: p */
    public static final C1643t0 f5707p = new C1643t0(2, 1);

    /* renamed from: n */
    public final /* synthetic */ int f5708n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1643t0(int i8, int i9) {
        super(i8);
        this.f5708n = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f5708n) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                }
                break;
            default:
                ((Matrix) obj2).set(((View) obj).getMatrix());
                break;
        }
        return C0900B.f3255a;
    }
}
