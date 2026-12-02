package p300i5;

import android.content.Context;
import android.view.KeyEvent;
import android.widget.Toast;
import androidx.lifecycle.AbstractC6195S;
import p109M4.C3057n0;
import p141Q4.C3679c;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.C7636F0;
import p333m0.AbstractC10108l;
import p349o.AbstractC10303E;
import p442z0.AbstractC12295c;
import p442z0.C12293a;
import p442z0.C12294b;

/* renamed from: i5.K7 */
/* loaded from: classes3.dex */
public final class C7902K7 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ C3679c f32707m;

    /* renamed from: n */
    public final /* synthetic */ boolean f32708n;

    /* renamed from: o */
    public final /* synthetic */ Context f32709o;

    /* renamed from: p */
    public final /* synthetic */ C7893J8 f32710p;

    public C7902K7(C3679c c3679c, boolean z8, Context context, C7893J8 c7893j8) {
        this.f32707m = c3679c;
        this.f32708n = z8;
        this.f32709o = context;
        this.f32710p = c7893j8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        KeyEvent keyEvent = ((C12294b) obj).f51955a;
        AbstractC5444k.m9028h(keyEvent, "event");
        if (!this.f32707m.m6847i() || !C12293a.m19504a(AbstractC10108l.m16107J(keyEvent.getKeyCode()), C12293a.f51949v)) {
            return Boolean.FALSE;
        }
        if (AbstractC12295c.m19546w(keyEvent) == 1) {
            boolean z8 = this.f32708n;
            Context context = this.f32709o;
            if (z8) {
                Toast.makeText(context, "Already refreshing…", 0).show();
            } else {
                Toast.makeText(context, "Refreshing episodes and servers…", 0).show();
                C7893J8 c7893j8 = this.f32710p;
                int i8 = c7893j8.f32595g;
                if (i8 > 0) {
                    AbstractC10303E.m16439C("Watch catalog refresh requested id=", i8, C3057n0.f11008a);
                    C7636F0 c7636f0 = c7893j8.f32588c0;
                    if (c7636f0 != null) {
                        c7636f0.mo13203c(null);
                    }
                    c7893j8.f32590d0 = true;
                    c7893j8.m13523Z(true);
                    c7893j8.f32588c0 = AbstractC7635F.m13243x(AbstractC6195S.m10581j(c7893j8), null, null, new C8249u8(i8, null, c7893j8), 3);
                }
            }
        }
        return Boolean.TRUE;
    }
}
