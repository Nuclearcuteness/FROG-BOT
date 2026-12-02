package p273f5;

import android.content.Context;
import java.util.List;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p188W.C5136g0;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5443j;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: f5.z0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7318z0 extends AbstractC5442i implements InterfaceC5040a {

    /* renamed from: u */
    public final /* synthetic */ InterfaceC7631D f30068u;

    /* renamed from: v */
    public final /* synthetic */ C5136g0 f30069v;

    /* renamed from: w */
    public final /* synthetic */ Context f30070w;

    /* renamed from: x */
    public final /* synthetic */ C5136g0 f30071x;

    /* renamed from: y */
    public final /* synthetic */ C5136g0 f30072y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7318z0(InterfaceC7631D interfaceC7631D, C5136g0 c5136g0, Context context, C5136g0 c5136g02, C5136g0 c5136g03) {
        super(0, AbstractC5443j.class, "clearCache", "SettingsScreen$clearCache(Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;Landroid/content/Context;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)V", 0);
        this.f30068u = interfaceC7631D;
        this.f30069v = c5136g0;
        this.f30070w = context;
        this.f30071x = c5136g02;
        this.f30072y = c5136g03;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        List list = AbstractC7277l1.f29576a;
        C5136g0 c5136g0 = this.f30069v;
        if (!((Boolean) c5136g0.getValue()).booleanValue()) {
            AbstractC7635F.m13243x(this.f30068u, null, null, new C7241Z0(this.f30070w, c5136g0, this.f30071x, this.f30072y, null), 3);
        }
        return C0900B.f3255a;
    }
}
