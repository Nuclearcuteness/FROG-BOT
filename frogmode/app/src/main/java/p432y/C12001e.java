package p432y;

import android.content.Context;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import p009B0.AbstractC0277H;
import p009B0.C0305v;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5157r;
import p188W.C5115V0;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5445l;
import p261e0.C6932e;

/* renamed from: y.e */
/* loaded from: classes.dex */
public final class C12001e extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: o */
    public static final C12001e f50660o = new C12001e(1, 0);

    /* renamed from: p */
    public static final C12001e f50661p = new C12001e(1, 1);

    /* renamed from: n */
    public final /* synthetic */ int f50662n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C12001e(int i8, int i9) {
        super(i8);
        this.f50662n = i9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f50662n) {
            case 0:
                C5115V0 c5115v0 = AndroidCompositionLocals_androidKt.f24548b;
                C6932e c6932e = (C6932e) ((InterfaceC5142j0) obj);
                c6932e.getClass();
                if (((Context) AbstractC5157r.m8569X(c6932e, c5115v0)).getPackageManager().hasSystemFeature("android.software.leanback")) {
                    return AbstractC12007g.f50681b;
                }
                InterfaceC11998d.f50655a.getClass();
                return C11995c.f50646c;
            default:
                return Boolean.valueOf(!AbstractC0277H.m600e(((C0305v) obj).m704k(), 2));
        }
    }
}
