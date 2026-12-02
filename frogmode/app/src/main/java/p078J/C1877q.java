package p078J;

import android.R;
import android.content.Context;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p195W6.AbstractC5445l;

/* renamed from: J.q */
/* loaded from: classes3.dex */
public final class C1877q extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f6743n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1877q(int i8) {
        super(2);
        this.f6743n = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8;
        C5155q c5155q = (C5155q) obj;
        ((Number) obj2).intValue();
        c5155q.m8506Y(-1451087197);
        int i9 = this.f6743n;
        if (i9 == 1) {
            i8 = R.string.cut;
        } else if (i9 == 2) {
            i8 = R.string.copy;
        } else if (i9 == 3) {
            i8 = R.string.paste;
        } else {
            if (i9 != 4) {
                throw null;
            }
            i8 = R.string.selectAll;
        }
        c5155q.m8530l(AndroidCompositionLocals_androidKt.f24547a);
        String string = ((Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b)).getResources().getString(i8);
        c5155q.m8536q(false);
        return string;
    }
}
