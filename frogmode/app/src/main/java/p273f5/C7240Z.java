package p273f5;

import android.content.Context;
import java.util.List;
import p005A4.C0170r;
import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5443j;
import p260e.C6922j;
import p293h7.InterfaceC7631D;
import p446z4.C12447k;

/* renamed from: f5.Z */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7240Z extends AbstractC5442i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ C5136g0 f29414A;

    /* renamed from: B */
    public final /* synthetic */ C6922j f29415B;

    /* renamed from: C */
    public final /* synthetic */ Context f29416C;

    /* renamed from: D */
    public final /* synthetic */ C5136g0 f29417D;

    /* renamed from: u */
    public final /* synthetic */ C5136g0 f29418u;

    /* renamed from: v */
    public final /* synthetic */ C5136g0 f29419v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC7631D f29420w;

    /* renamed from: x */
    public final /* synthetic */ C5136g0 f29421x;

    /* renamed from: y */
    public final /* synthetic */ C5136g0 f29422y;

    /* renamed from: z */
    public final /* synthetic */ C5136g0 f29423z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7240Z(C5136g0 c5136g0, C5136g0 c5136g02, InterfaceC7631D interfaceC7631D, C5136g0 c5136g03, C5136g0 c5136g04, C5136g0 c5136g05, C5136g0 c5136g06, C6922j c6922j, Context context, C5136g0 c5136g07) {
        super(2, AbstractC5443j.class, "startBackup", "SettingsScreen$startBackup(Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/activity/compose/ManagedActivityResultLauncher;Landroid/content/Context;Landroidx/compose/runtime/MutableState;Ljava/lang/String;Z)V", 0);
        this.f29418u = c5136g0;
        this.f29419v = c5136g02;
        this.f29420w = interfaceC7631D;
        this.f29421x = c5136g03;
        this.f29422y = c5136g04;
        this.f29423z = c5136g05;
        this.f29414A = c5136g06;
        this.f29415B = c6922j;
        this.f29416C = context;
        this.f29417D = c5136g07;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        String str = (String) obj;
        boolean booleanValue = ((Boolean) obj2).booleanValue();
        List list = AbstractC7277l1.f29576a;
        Boolean bool = Boolean.FALSE;
        C5136g0 c5136g0 = this.f29418u;
        c5136g0.setValue(bool);
        this.f29419v.setValue(bool);
        if (booleanValue) {
            C0170r c0170r = C0170r.f609a;
            C12447k c12447k = C12447k.f52458a;
            String m19686k = C12447k.m19686k(24);
            String m19686k2 = C12447k.m19686k(32);
            if (str == null) {
                str = "";
            }
            this.f29417D.setValue(new C7305v(m19686k, m19686k2, str));
        } else {
            Context context = this.f29416C;
            AbstractC7277l1.m12586l(this.f29420w, this.f29421x, c5136g0, this.f29422y, this.f29423z, this.f29414A, this.f29415B, context, str, null);
        }
        return C0900B.f3255a;
    }
}
